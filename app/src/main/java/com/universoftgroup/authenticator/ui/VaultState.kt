package com.universoftgroup.authenticator.ui

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import com.universoftgroup.authenticator.core.Account
import com.universoftgroup.authenticator.store.VaultStore

class VaultState(private val store: VaultStore, private val loadError: (String) -> String) {
    val accounts = mutableStateListOf<Account>()
    val error = mutableStateOf<String?>(null)

    /** True while a system file picker opened by the app is on screen: leaving for it must not lock the vault. */
    var pickerOpen = false

    fun reload() {
        accounts.clear()
        try {
            accounts.addAll(store.load())
            error.value = null
        } catch (e: Exception) {
            error.value = loadError(e.message.orEmpty())
        }
    }

    fun clear() = accounts.clear()

    /** Adds the accounts not already present (same secret and label); returns how many were added. */
    fun addAll(incoming: List<Account>): Int {
        // Base on the stored list, not the in-memory one: a cleared list would otherwise overwrite the vault.
        val current = store.load()
        val fresh = incoming.filter { n -> current.none { it.secret == n.secret && it.label == n.label } }
        if (fresh.isEmpty()) return 0
        persist(current + fresh)
        return fresh.size
    }

    fun remove(account: Account) = persist(accounts.filter { it.id != account.id })

    fun rename(account: Account, issuer: String, label: String) =
        persist(accounts.map { if (it.id == account.id) it.copy(issuer = issuer.trim(), label = label.trim()) else it })

    private fun persist(next: List<Account>) {
        store.save(next)
        accounts.clear()
        accounts.addAll(next)
    }
}
