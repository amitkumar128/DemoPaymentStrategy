package com.amit.recyclerviewpagination.di.paymentmodule

import com.amit.recyclerviewpagination.data.repository.PaymentRepository
import com.amit.recyclerviewpagination.data.repository.PaymentRepositoryImpl
import com.amit.recyclerviewpagination.data.strategy.BhimStrategy
import com.amit.recyclerviewpagination.data.strategy.GooglePayStrategy
import com.amit.recyclerviewpagination.data.strategy.PhonePeStrategy
import com.amit.recyclerviewpagination.data.strategy.UpiPaymentStrategy
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object PaymentModule {

    @Provides
    fun provideUpiStrategy(): UpiPaymentStrategy = UpiPaymentStrategy()


    @Provides
    fun provideGooglePayStrategy(): GooglePayStrategy = GooglePayStrategy()

    @Provides
    fun providePhonePeStrategy(): PhonePeStrategy = PhonePeStrategy()

    @Provides
    fun provideBhimStrategy(): BhimStrategy = BhimStrategy()

    @Provides
    fun providePaymentRepository(
        upi: UpiPaymentStrategy,
        gpay: GooglePayStrategy,
        phonePe: PhonePeStrategy,
        bhim: BhimStrategy
    ): PaymentRepository = PaymentRepositoryImpl(upi,gpay,phonePe, bhim)


}