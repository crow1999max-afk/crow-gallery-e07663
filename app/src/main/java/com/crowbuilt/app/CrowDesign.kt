package com.crowbuilt.app

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.View

/** نظام تصميم الغراب: هوية داكنة فخمة، RTL، Material 3 بروحه،
 *  خط عربي مميز (Cairo/Tajawal OFL يُدمج في res/font عند توفره،
 *  وإلا خط النظام العربي بوزن واضح). */
object CrowDesign {
    val bg = Color.rgb(11, 5, 7)
    val surface = Color.rgb(28, 16, 22)
    val surfaceHigh = Color.rgb(42, 24, 32)
    val accent = Color.rgb(224, 27, 60)
    val gold = Color.rgb(212, 175, 55)
    val text = Color.WHITE
    val dim = Color.rgb(190, 175, 182)
    val success = Color.rgb(155, 231, 196)
    const val spaceS = 8; const val spaceM = 16; const val spaceL = 24
    const val radius = 20f; const val touchMin = 48
    val arabicFont: Typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
    val arabicFontBold: Typeface = Typeface.create("sans-serif-medium", Typeface.BOLD)
    fun card(): GradientDrawable = GradientDrawable().apply {
        setColor(surface); cornerRadius = radius
        setStroke(2, Color.rgb(70, 38, 48))
    }
    fun primary(): GradientDrawable = GradientDrawable(
        GradientDrawable.Orientation.LEFT_RIGHT,
        intArrayOf(accent, Color.rgb(150, 10, 45))).apply {
        cornerRadius = radius }
    fun ghost(): GradientDrawable = GradientDrawable().apply {
        setColor(surfaceHigh); cornerRadius = radius
        setStroke(2, Color.rgb(90, 48, 62)) }
    fun input(): GradientDrawable = GradientDrawable().apply {
        setColor(Color.rgb(20, 10, 14)); cornerRadius = 14f
        setStroke(2, Color.rgb(90, 48, 62)) }
    fun hero(): GradientDrawable = GradientDrawable(
        GradientDrawable.Orientation.TL_BR,
        intArrayOf(Color.rgb(94, 10, 28), accent,
            Color.rgb(212, 175, 55))).apply { cornerRadius = 28f }
    fun chip(active: Boolean): GradientDrawable =
        GradientDrawable().apply {
            setColor(if (active) accent else surfaceHigh)
            cornerRadius = 999f
            setStroke(2, if (active) gold
                else Color.rgb(90, 48, 62)) }
    fun art(seed: Int): GradientDrawable {
        val palettes = arrayOf(
            intArrayOf(Color.rgb(94,10,28), accent),
            intArrayOf(Color.rgb(20,40,80), Color.rgb(40,140,220)),
            intArrayOf(Color.rgb(60,30,110), Color.rgb(160,90,255)),
            intArrayOf(Color.rgb(10,80,60), Color.rgb(40,200,150)),
            intArrayOf(Color.rgb(120,70,10), gold),
            intArrayOf(Color.rgb(90,20,70), Color.rgb(255,90,170)))
        val pair = palettes[Math.abs(seed) % palettes.size]
        return GradientDrawable(
            GradientDrawable.Orientation.TL_BR, pair).apply {
            cornerRadius = radius } }
    fun rtl(view: View) { view.layoutDirection = View.LAYOUT_DIRECTION_RTL }
}
