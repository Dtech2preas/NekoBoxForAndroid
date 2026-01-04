package com.dtech.vpn.bg

import java.io.Closeable

interface AbstractInstance : Closeable {

    fun launch()

}