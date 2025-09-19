package com.amit.recyclerviewpagination.data.strategy

import com.amit.recyclerviewpagination.domain.paymentresult.PaymentResult
import com.amit.recyclerviewpagination.domain.respository.PaymentStrategy
import javax.inject.Inject

class GooglePayStrategy @Inject constructor() : PaymentStrategy {
    override suspend fun pay(
        amount: Double,
        currency: String
    ): PaymentResult {
        return PaymentResult.Pending("GPay -${System.currentTimeMillis()}")
    }
}