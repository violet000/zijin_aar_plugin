
import 'zijin_aar_plugin_platform_interface.dart';

class ZijinAarPlugin {
  Future<String?> getPlatformVersion() {
    return ZijinAarPluginPlatform.instance.getPlatformVersion();
  }
}
