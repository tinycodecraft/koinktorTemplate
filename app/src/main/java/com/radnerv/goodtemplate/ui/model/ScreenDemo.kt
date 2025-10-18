package com.radnerv.goodtemplate.ui.model

import kotlinx.serialization.Serializable

@Serializable
object ScreenA

@Serializable
data class ScreenB(
    val key: Int,
    val name: String?,
    val age: Int
)