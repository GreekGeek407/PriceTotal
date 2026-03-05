package com.example.pricetotal

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class TotalViewModel : ViewModel(){
    var price1 by mutableStateOf("")
    var price2 by mutableStateOf("")
    var price3 by mutableStateOf("")
    var subtotal by mutableDoubleStateOf(0.0)
    var tax by mutableDoubleStateOf(0.0)
    var total by mutableDoubleStateOf(0.0)
}