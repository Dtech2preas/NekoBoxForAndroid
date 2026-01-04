package com.dtech.vpn.ui.profile

import com.dtech.vpn.fmt.http.HttpBean

class HttpSettingsActivity : StandardV2RaySettingsActivity() {

    override fun createEntity() = HttpBean()

}
