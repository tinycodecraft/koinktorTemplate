package com.radnerv.goodtemplate.tool


import kotlinx.datetime.Clock
import kotlinx.datetime.DateTimePeriod
import kotlinx.datetime.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format.MonthNames
import kotlinx.datetime.format.char
import kotlinx.datetime.periodUntil
import kotlinx.datetime.toLocalDateTime
import kotlinx.datetime.LocalDate
import kotlin.math.pow

operator fun Int.get(digit:Int): Int =
    div(10.0.pow(digit.toDouble()))
        .rem(10)
        .toInt()


operator fun LocalDate.component1() = year
operator fun LocalDate.component2() = month
operator fun LocalDate.component3() = dayOfMonth

fun test()
{
    val date = LocalDate.parse("2016-05-05")
    val (year, month, day) = date

}

fun Long?.toFormattedDateString(): String {
    val instant = Instant.fromEpochMilliseconds(this ?: System.currentTimeMillis())
    val date = instant.toLocalDateTime(TimeZone.currentSystemDefault()).date

    val formatter = kotlinx.datetime.LocalDate.Format {
        monthName(MonthNames.ENGLISH_ABBREVIATED)
        char(' ')
        dayOfMonth()
        char(',')
        char(' ')
        year()
    }
    return formatter.format(date)
}

fun Long?.periodUntil(): DateTimePeriod {
    val timeZone = TimeZone.currentSystemDefault()
    val fromInstant = Instant.fromEpochMilliseconds(this ?: System.currentTimeMillis())
    val toInstant = Clock.System.now()

    return fromInstant.periodUntil(toInstant, timeZone)
}