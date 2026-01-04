package com.dtech.vpn.bg.proto

import com.dtech.vpn.database.DataStore
import com.dtech.vpn.database.ProxyEntity

class UrlTest {

    val link = DataStore.connectionTestURL
    private val timeout = 5000

    suspend fun doTest(profile: ProxyEntity): Int {
        return TestInstance(profile, link, timeout).doTest()
    }

}