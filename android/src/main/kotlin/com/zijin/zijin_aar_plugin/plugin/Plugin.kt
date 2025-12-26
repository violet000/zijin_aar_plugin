package com.zijin.zijin_aar_plugin.plugin

interface Plugin {
    val pluginId: String
    fun getName(): String
    fun initialize()
    fun release()
}
