package com.amit.recyclerviewpagination.data.repository

import com.amit.recyclerviewpagination.data.strategy.BhimStrategy
import com.amit.recyclerviewpagination.data.strategy.GooglePayStrategy
import com.amit.recyclerviewpagination.data.strategy.PhonePeStrategy
import com.amit.recyclerviewpagination.data.strategy.UpiPaymentStrategy
import com.amit.recyclerviewpagination.domain.paymentmethod.PaymentMethod
import com.amit.recyclerviewpagination.domain.paymentresult.PaymentResult
import javax.inject.Inject

class PaymentRepositoryImpl @Inject constructor(
    private val upiStrategy: UpiPaymentStrategy,
    private val gpayStrategy: GooglePayStrategy,
    private val phonePeStrategy: PhonePeStrategy,
    private val bhimStrategy: BhimStrategy,
) : PaymentRepository {
    override suspend fun makePayment(
        amount: Double,
        currency: String,
        method: PaymentMethod
    ): PaymentResult {
       return when(method){
           PaymentMethod.UPI -> upiStrategy.pay(amount,currency)
           PaymentMethod.GooglePAY -> gpayStrategy.pay(amount,currency)
           PaymentMethod.PhonePay -> phonePeStrategy.pay(amount,currency)
           PaymentMethod.BHIM -> bhimStrategy.pay(amount,currency)

       }
    }
}