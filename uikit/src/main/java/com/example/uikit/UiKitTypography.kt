package com.example.uikit

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Объект с типографией как на макете
 *
 * Дата созздания: 22.12.2026
 *
 * Автор: Участник №1
 */

object UiKitTypography {
    val sansVar = FontFamily(Font(R.font.public_sans_var))
    val poppinsBold = FontFamily(Font(R.font.poppins_bold))
    val poppinsReg = FontFamily(Font(R.font.poppins_reg))


    val title1SemiBold = TextStyle(
        fontSize = 24.sp,
        fontWeight = FontWeight(600),
        fontFamily = sansVar
    )
    val title1ExtraBold = TextStyle(
        fontSize = 24.sp,
        fontWeight = FontWeight(800),
        fontFamily = sansVar
    )

    val title2regular = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight(400),
        fontFamily = sansVar
    )
    val title2SemiBold = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight(600),
        fontFamily = sansVar
    )
    val title2ExtraBold = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight(800),
        fontFamily = sansVar
    )

    val title3Regular = TextStyle(
        fontSize = 17.sp,
        fontWeight = FontWeight(400),
        fontFamily = sansVar
    )
    val title3Medium = TextStyle(
        fontSize = 17.sp,
        fontWeight = FontWeight(500),
        fontFamily = sansVar
    )
    val title3SemiBold = TextStyle(
        fontSize = 17.sp,
        fontWeight = FontWeight(600),
        fontFamily = sansVar
    )

    val headLineRegular = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight(400),
        fontFamily = sansVar
    )
    val headLineMedium = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight(500),
        fontFamily = sansVar
    )

    val textRegular = TextStyle(
        fontSize = 15.sp,
        fontWeight = FontWeight(400),
        fontFamily = sansVar
    )
    val textMedium = TextStyle(
        fontSize = 15.sp,
        fontWeight = FontWeight(400),
        fontFamily = sansVar
    )

    val captionRegular = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight(400),
        fontFamily = sansVar
    )
    val captionSemiBold = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight(600),
        fontFamily = sansVar
    )

    val caption2Regular = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight(400),
        fontFamily = sansVar
    )
    val caption2Bold = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight(700),
        fontFamily = sansVar
    )

}