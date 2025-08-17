package edu.unikom.suweorajamuapps.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides // Pastikan ini di-import
import dagger.hilt.InstallIn
// import dagger.hilt.android.internal.Contexts // Hapus baris ini
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import edu.unikom.suweorajamuapps.data.dao.TransaksiDao
import edu.unikom.suweorajamuapps.data.db.AppDatabase
import edu.unikom.suweorajamuapps.repository.SuweOraJamuRepository
import edu.unikom.suweorajamuapps.data.dao.BarangDao
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext appContext: Context): AppDatabase {
        return Room.databaseBuilder(
            appContext,
            AppDatabase::class.java,
            "suweorajamu_db"
        ).build()
    }

    @Provides // <-- Tambahkan ini!
    fun provideBarangDao(db: AppDatabase): BarangDao = db.barangDao()

    @Provides // <-- Tambahkan ini!
    fun provideTransaksiDao(db: AppDatabase): TransaksiDao = db.transaksiDao()

    @Provides // <-- Tambahkan ini!
    fun provideRepository(
        barangDao: BarangDao,
        transaksiDao: TransaksiDao
    ): SuweOraJamuRepository {
        return SuweOraJamuRepository(barangDao, transaksiDao)
    }
}