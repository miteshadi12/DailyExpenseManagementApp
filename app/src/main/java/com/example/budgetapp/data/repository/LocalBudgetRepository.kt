package com.example.budgetapp.data.repository

import android.content.Context
import com.example.budgetapp.domain.model.BudgetBucket
import com.example.budgetapp.domain.model.BudgetLedger
import com.example.budgetapp.domain.model.EntryType
import com.example.budgetapp.domain.model.MoneyEntry
import com.example.budgetapp.domain.repository.BudgetRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate
import java.util.UUID

class LocalBudgetRepository(context: Context) : BudgetRepository {
    private val preferences = context.applicationContext.getSharedPreferences("budget_ledger", Context.MODE_PRIVATE)
    private val lock = Any()
    private val ledger = MutableStateFlow(loadLedger() ?: sampleLedger())

    override fun observeLedger(): Flow<BudgetLedger> = ledger.asStateFlow()

    override suspend fun addEntry(type: EntryType, title: String, amount: Double, bucket: BudgetBucket) {
        synchronized(lock) {
            val entry = MoneyEntry(
                id = UUID.randomUUID().toString(),
                title = title,
                amount = amount,
                type = type,
                note = "Just now",
                bucket = if (type == EntryType.EXPENSE) bucket else null,
            )
            updateLedger(ledger.value.copy(entries = listOf(entry) + ledger.value.entries))
        }
    }

    override suspend fun deleteEntry(id: String) {
        synchronized(lock) {
            updateLedger(ledger.value.copy(entries = ledger.value.entries.filterNot { it.id == id }))
        }
    }

    private fun updateLedger(updated: BudgetLedger) {
        ledger.value = updated
        preferences.edit().putString(KEY_LEDGER, updated.toJson().toString()).apply()
    }

    private fun loadLedger(): BudgetLedger? = runCatching {
        val json = preferences.getString(KEY_LEDGER, null)?.let { JSONObject(it) } ?: return null
        val entriesJson = json.getJSONArray("entries")
        val entries = buildList {
            for (index in 0 until entriesJson.length()) {
                val item = entriesJson.getJSONObject(index)
                add(
                    MoneyEntry(
                        id = item.getString("id"),
                        title = item.getString("title"),
                        amount = item.getDouble("amount"),
                        type = EntryType.valueOf(item.getString("type")),
                        note = item.getString("note"),
                        bucket = item.optString("bucket").takeIf { it.isNotBlank() }?.let { BudgetBucket.valueOf(it) },
                        occurredAt = LocalDate.parse(item.getString("occurredAt")),
                    ),
                )
            }
        }
        BudgetLedger(json.getDouble("openingBalance"), entries)
    }.getOrNull()

    private fun BudgetLedger.toJson(): JSONObject = JSONObject().apply {
        put("openingBalance", openingBalance)
        put("entries", JSONArray().apply {
            this@toJson.entries.forEach { entry ->
                put(JSONObject().apply {
                    put("id", entry.id)
                    put("title", entry.title)
                    put("amount", entry.amount)
                    put("type", entry.type.name)
                    put("note", entry.note)
                    put("bucket", entry.bucket?.name.orEmpty())
                    put("occurredAt", entry.occurredAt.toString())
                })
            }
        })
    }

    private fun sampleLedger(): BudgetLedger = BudgetLedger(
        openingBalance = 57_105.0,
        entries = listOf(
            MoneyEntry(UUID.randomUUID().toString(), "Grocery store", 6_430.0, EntryType.EXPENSE, "Today · 10:42 AM", BudgetBucket.NEEDS),
            MoneyEntry(UUID.randomUUID().toString(), "Monthly salary", 32_500.0, EntryType.INCOME, "Yesterday · 9:15 AM"),
            MoneyEntry(UUID.randomUUID().toString(), "Coffee & pastry", 850.0, EntryType.EXPENSE, "Yesterday · 8:20 AM", BudgetBucket.WANTS),
            MoneyEntry(UUID.randomUUID().toString(), "Rent", 12_000.0, EntryType.EXPENSE, "This month", BudgetBucket.NEEDS),
            MoneyEntry(UUID.randomUUID().toString(), "Freelance work", 16_000.0, EntryType.INCOME, "This month"),
            MoneyEntry(UUID.randomUUID().toString(), "Transport", 2_120.0, EntryType.EXPENSE, "This month", BudgetBucket.NEEDS),
        ),
    )

    private companion object {
        const val KEY_LEDGER = "ledger_json"
    }
}
