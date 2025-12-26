import 'package:flutter_test/flutter_test.dart';
import 'package:zijin_aar_plugin/zijin_aar_plugin.dart';
import 'package:zijin_aar_plugin/zijin_aar_plugin_platform_interface.dart';
import 'package:zijin_aar_plugin/zijin_aar_plugin_method_channel.dart';
import 'package:plugin_platform_interface/plugin_platform_interface.dart';

class MockZijinAarPluginPlatform
    with MockPlatformInterfaceMixin
    implements ZijinAarPluginPlatform {

  @override
  Future<String?> getPlatformVersion() => Future.value('42');
}

void main() {
  final ZijinAarPluginPlatform initialPlatform = ZijinAarPluginPlatform.instance;

  test('$MethodChannelZijinAarPlugin is the default instance', () {
    expect(initialPlatform, isInstanceOf<MethodChannelZijinAarPlugin>());
  });

  test('getPlatformVersion', () async {
    ZijinAarPlugin zijinAarPlugin = ZijinAarPlugin();
    MockZijinAarPluginPlatform fakePlatform = MockZijinAarPluginPlatform();
    ZijinAarPluginPlatform.instance = fakePlatform;

    expect(await zijinAarPlugin.getPlatformVersion(), '42');
  });
}
