package com.amit.recyclerviewpagination.domain.paymentmethod

sealed class PaymentMethod {
    object UPI: PaymentMethod()
    object GooglePAY: PaymentMethod()
    object PhonePay: PaymentMethod()
    object BHIM: PaymentMethod()
}
