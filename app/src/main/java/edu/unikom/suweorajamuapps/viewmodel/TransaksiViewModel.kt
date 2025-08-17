package edu.unikom.suweorajamuapps.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.unikom.suweorajamuapps.data.model.Barang
import edu.unikom.suweorajamuapps.data.model.Transaksi
import edu.unikom.suweorajamuapps.data.model.TransaksiBarang
import edu.unikom.suweorajamuapps.repository.SuweOraJamuRepository
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class TransaksiViewModel @Inject constructor(
    private val repository: SuweOraJamuRepository
) : ViewModel() {

    private val _baranglist = MutableLiveData<List<Barang>>()
    val baranglist: LiveData<List<Barang>> = _baranglist

    private val _transaksilist = MutableLiveData<List<TransaksiBarang>>()
    val transaksilist: LiveData<List<TransaksiBarang>> = _transaksilist

    init {
        loadBarang()
        loadTransaksi()
    }

    fun loadBarang() {
        viewModelScope.launch {
            _baranglist.value = repository.getAllBarang()
        }

    }

    fun loadTransaksi() {
        viewModelScope.launch {
            _transaksilist.value = repository.getAllTransaksiWithBarang()

        }
    }

    fun addTransaksi(transaksi: Transaksi) {
        viewModelScope.launch {
            repository.insertTransaksi(transaksi)
            loadTransaksi()
        }

    }
    fun updateTransaksi(transaksi: Transaksi) {
        viewModelScope.launch {
            repository.updateTransaksi(transaksi)
            loadTransaksi()
        }
    }
    fun deleteTransaksi(transaksi: Transaksi) {
        viewModelScope.launch {
            repository.deleteTransaksi(transaksi)
            loadTransaksi()
        }

    }

}