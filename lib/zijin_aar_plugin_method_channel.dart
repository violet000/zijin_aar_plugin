import 'package:flutter/foundation.dart';
import 'package:flutter/services.dart';

import 'zijin_aar_plugin_platform_interface.dart';

/// An implementation of [ZijinAarPluginPlatform] that uses method channels.
class MethodChannelZijinAarPlugin extends ZijinAarPluginPlatform {
  /// The method channel used to interact with the native platform.
  @visibleForTesting
  final methodChannel = const MethodChannel('zijin_aar_plugin');

  @override
  Future<String?> getPlatformVersion() async {
    final version = await methodChannel.invokeMethod<String>('getPlatformVersion');
    return version;
  }
}
