package com.amit.recyclerviewpagination

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.amit.recyclerviewpagination.presentation.theme.RecyclerViewPaginationTheme
import com.amit.recyclerviewpagination.presentation.ui.UserScreen
import com.amit.recyclerviewpagination.presentation.ui.paymentscreen.PaymentScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecyclerViewPaginationTheme {
               // UserScreen()
                PaymentScreen()
            }
        }
    }
}

