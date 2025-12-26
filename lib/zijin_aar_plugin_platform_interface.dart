import 'package:plugin_platform_interface/plugin_platform_interface.dart';

import 'zijin_aar_plugin_method_channel.dart';

abstract class ZijinAarPluginPlatform extends PlatformInterface {
  /// Constructs a ZijinAarPluginPlatform.
  ZijinAarPluginPlatform() : super(token: _token);

  static final Object _token = Object();

  static ZijinAarPluginPlatform _instance = MethodChannelZijinAarPlugin();

  /// The default instance of [ZijinAarPluginPlatform] to use.
  ///
  /// Defaults to [MethodChannelZijinAarPlugin].
  static ZijinAarPluginPlatform get instance => _instance;

  /// Platform-specific implementations should set this with their own
  /// platform-specific class that extends [ZijinAarPluginPlatform] when
  /// they register themselves.
  static set instance(ZijinAarPluginPlatform instance) {
    PlatformInterface.verifyToken(instance, _token);
    _instance = instance;
  }

  Future<String?> getPlatformVersion() {
    throw UnimplementedError('platformVersion() has not been implemented.');
  }
}
