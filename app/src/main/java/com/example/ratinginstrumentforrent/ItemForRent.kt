package com.example.ratinginstrumentforrent.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ItemForRent(
    val name: String,
    val price: String,
    val rating: Float,
    val imageRes: Int,
    val options: List<String>
) : Parcelable


