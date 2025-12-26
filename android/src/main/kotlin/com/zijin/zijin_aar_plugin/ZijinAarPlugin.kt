package com.zijin.zijin_aar_plugin

import android.app.Activity
import android.content.Context
import android.util.Log
import androidx.annotation.NonNull
import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.embedding.engine.plugins.activity.ActivityAware
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
import io.flutter.plugin.common.MethodCall
import io.flutter.plugin.common.MethodChannel
import io.flutter.plugin.common.MethodChannel.MethodCallHandler
import io.flutter.plugin.common.MethodChannel.Result
import com.zijin.zijin_aar_plugin.plugin.PluginFactory
import com.zijin.zijin_aar_plugin.plugin.PluginManager

/** ZijinAarPlugin */
class ZijinAarPlugin: FlutterPlugin, MethodCallHandler, ActivityAware {
  private val TAG = "ZijinAarPlugin"
  
  /// The MethodChannel that will the communication between Flutter and native Android
  private lateinit var channel : MethodChannel
  private lateinit var context: Context
  private var activity: Activity? = null
  private var pluginFactory: PluginFactory? = null
  private var pluginManager: PluginManager? = null

  override fun onAttachedToEngine(@NonNull flutterPluginBinding: FlutterPlugin.FlutterPluginBinding) {
    context = flutterPluginBinding.applicationContext
    channel = MethodChannel(flutterPluginBinding.binaryMessenger, "zijin_aar_plugin")
    channel.setMethodCallHandler(this)
    
    Log.d(TAG, "插件已附加到Flutter引擎")
  }

  override fun onMethodCall(@NonNull call: MethodCall, @NonNull result: Result) {
    when (call.method) {
      "getPlatformVersion" -> {
        result.success("Android ${android.os.Build.VERSION.RELEASE}")
      }
      "initializePlugins" -> {
        try {
          initializePlugins()
          result.success(true)
        } catch (e: Exception) {
          Log.e(TAG, "初始化插件失败", e)
          result.error("INIT_ERROR", "初始化插件失败: ${e.message}", null)
        }
      }
      else -> {
        result.notImplemented()
      }
    }
  }

  override fun onDetachedFromEngine(@NonNull binding: FlutterPlugin.FlutterPluginBinding) {
    channel.setMethodCallHandler(null)
    releasePlugins()
    Log.d(TAG, "插件已从Flutter引擎分离")
  }

  override fun onAttachedToActivity(binding: ActivityPluginBinding) {
    activity = binding.activity
    Log.d(TAG, "插件已附加到Activity")
    
    // Activity可用后，可以初始化需要Activity的插件
    if (pluginManager != null && activity != null) {
      initializePlugins()
    }
  }

  override fun onDetachedFromActivityForConfigChanges() {
    activity = null
    Log.d(TAG, "插件已从Activity分离（配置变更）")
  }

  override fun onReattachedToActivityForConfigChanges(binding: ActivityPluginBinding) {
    activity = binding.activity
    Log.d(TAG, "插件已重新附加到Activity（配置变更）")
  }

  override fun onDetachedFromActivity() {
    activity = null
    releasePlugins()
    Log.d(TAG, "插件已从Activity分离")
  }

  /**
   * 初始化所有插件
   */
  private fun initializePlugins() {
    if (pluginManager != null) {
      Log.w(TAG, "插件已经初始化")
      return
    }

    try {
      val engine = (context as? io.flutter.embedding.engine.FlutterEngine)?.dartExecutor?.binaryMessenger?.let {
        // 需要从FlutterPluginBinding获取engine，这里简化处理
        null
      }
      
      // 由于无法直接获取FlutterEngine，我们延迟初始化
      // 实际使用时，插件会通过各自的MethodChannel和EventChannel工作
      Log.d(TAG, "插件系统准备就绪，等待具体调用时初始化")
      
    } catch (e: Exception) {
      Log.e(TAG, "初始化插件系统失败", e)
      throw e
    }
  }

  /**
   * 释放所有插件
   */
  private fun releasePlugins() {
    try {
      pluginManager?.releasePlugins()
      pluginManager = null
      pluginFactory = null
      Log.d(TAG, "插件资源已释放")
    } catch (e: Exception) {
      Log.e(TAG, "释放插件资源失败", e)
    }
  }
}
