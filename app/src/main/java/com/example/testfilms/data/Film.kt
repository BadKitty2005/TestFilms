package com.example.testfilms.data

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

// Основная модель фильма из API
@Parcelize
data class Film(
    val id: Int,
    @SerializedName("localized_name")
    val localizedName: String?, // Некоторые поля могут приходить null, поэтому поставила nullable
    val name: String?,
    val year: Int?,
    val rating: Double?,
    @SerializedName("image_url")
    val imageUrl: String?,
    val description: String?,
    val genres: List<String>?
) : Parcelable