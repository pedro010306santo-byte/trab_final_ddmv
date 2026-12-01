package com.example.planejadorestudos

import android.os.Build
import android.view.View
import android.view.WindowInsets

@Suppress("DEPRECATION")
internal fun View.aplicarMargensDoSistema() {
    val esquerda = paddingLeft
    val superior = paddingTop
    val direita = paddingRight
    val inferior = paddingBottom
    setOnApplyWindowInsetsListener { view, insets ->
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val barras = insets.getInsets(WindowInsets.Type.systemBars() or WindowInsets.Type.ime())
            view.setPadding(esquerda + barras.left, superior + barras.top, direita + barras.right, inferior + barras.bottom)
        } else {
            view.setPadding(
                esquerda + insets.systemWindowInsetLeft, superior + insets.systemWindowInsetTop,
                direita + insets.systemWindowInsetRight, inferior + insets.systemWindowInsetBottom
            )
        }
        insets
    }
    requestApplyInsets()
}
