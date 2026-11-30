package io.flutter.plugins;

import br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin;
import com.adobe.marketing.mobile.flutter.FlutterACPCorePlugin;
import com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin;
import com.disney.adobe_sdk.flutter_adobe_sdk.FlutterAdobeSdkPlugin;
import com.disney.flutter.oneid_flutter.OneidFlutterPlugin;
import com.disney.flutter.permissions.dse_flutter_permissions.DseFlutterPermissionsPlugin;
import com.disney.flutter.scanning.scanning_lib.ScanningLibPlugin;
import com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin;
import com.disney.ore_connectivity.OreConnectivityPlugin;
import com.disney.ore_get_version.OreGetVersionPlugin;
import com.disney.ore_self_encode_plugin.OreSelfEncodePlugin;
import com.disney.orem.ore_mobile_digitalkey_ui.OreMobileDigitalkeyUiPlugin;
import com.disney.wdpr_digital_key_plugin.WdprDigitalKeyPlugin;
import com.github.dart_lang.jni.JniPlugin;
import com.github.dart_lang.jni_flutter.JniFlutterPlugin;
import com.it_nomads.fluttersecurestorage.FlutterSecureStoragePlugin;
import com.jrai.flutter_keyboard_visibility.FlutterKeyboardVisibilityPlugin;
import com.llfbandit.app_links.AppLinksPlugin;
import com.lyokone.location.LocationPlugin;
import com.mr.flutter.plugin.filepicker.FilePickerPlugin;
import com.newrelic.newrelic_mobile.NewrelicMobilePlugin;
import com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFlutterPlugin;
import com.tekartik.sqflite.SqflitePlugin;
import dev.fluttercommunity.plus.packageinfo.PackageInfoPlugin;
import dev.fluttercommunity.plus.sensors.SensorsPlugin;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugins.flutter_plugin_android_lifecycle.FlutterAndroidLifecyclePlugin;
import io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin;
import io.flutter.plugins.urllauncher.UrlLauncherPlugin;
import io.flutter.plugins.videoplayer.VideoPlayerPlugin;
import io.flutter.plugins.webviewflutter.WebViewFlutterPlugin;
import net.cubiclab.clipboard.ClipboardPlugin;
import xyz.luan.audioplayers.AudioplayersPlugin;
import zyz.flutter.plugin.screen_brightness_util_android.ScreenBrightnessUtilAndroidPlugin;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class GeneratedPluginRegistrant {
    private static final String TAG = "GeneratedPluginRegistrant";

    public static void registerWith(FlutterEngine flutterEngine) {
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new AppLinksPlugin());
        } catch (Exception e) {
            Log.e(TAG, "Error registering plugin app_links, com.llfbandit.app_links.AppLinksPlugin", e);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new AudioplayersPlugin());
        } catch (Exception e2) {
            Log.e(TAG, "Error registering plugin audioplayers_android, xyz.luan.audioplayers.AudioplayersPlugin", e2);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new ClipboardPlugin());
        } catch (Exception e3) {
            Log.e(TAG, "Error registering plugin clipboard, net.cubiclab.clipboard.ClipboardPlugin", e3);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new DseFlutterPermissionsPlugin());
        } catch (Exception e4) {
            Log.e(TAG, "Error registering plugin dse_flutter_permissions, com.disney.flutter.permissions.dse_flutter_permissions.DseFlutterPermissionsPlugin", e4);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new FilePickerPlugin());
        } catch (Exception e5) {
            Log.e(TAG, "Error registering plugin file_picker, com.mr.flutter.plugin.filepicker.FilePickerPlugin", e5);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new FlutterACPCorePlugin());
        } catch (Exception e6) {
            Log.e(TAG, "Error registering plugin flutter_acpcore, com.adobe.marketing.mobile.flutter.FlutterACPCorePlugin", e6);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new FlutterAdobeSdkPlugin());
        } catch (Exception e7) {
            Log.e(TAG, "Error registering plugin flutter_adobe_sdk, com.disney.adobe_sdk.flutter_adobe_sdk.FlutterAdobeSdkPlugin", e7);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new FlutterAEPCorePlugin());
        } catch (Exception e8) {
            Log.e(TAG, "Error registering plugin flutter_aepcore, com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin", e8);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new FlutterBranchSdkPlugin());
        } catch (Exception e9) {
            Log.e(TAG, "Error registering plugin flutter_branch_sdk, br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin", e9);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new FlutterIdentitySdkPlugin());
        } catch (Exception e10) {
            Log.e(TAG, "Error registering plugin flutter_identity_sdk, com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin", e10);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new InAppWebViewFlutterPlugin());
        } catch (Exception e11) {
            Log.e(TAG, "Error registering plugin flutter_inappwebview_android, com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFlutterPlugin", e11);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new FlutterKeyboardVisibilityPlugin());
        } catch (Exception e12) {
            Log.e(TAG, "Error registering plugin flutter_keyboard_visibility, com.jrai.flutter_keyboard_visibility.FlutterKeyboardVisibilityPlugin", e12);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterAndroidLifecyclePlugin());
        } catch (Exception e13) {
            Log.e(TAG, "Error registering plugin flutter_plugin_android_lifecycle, io.flutter.plugins.flutter_plugin_android_lifecycle.FlutterAndroidLifecyclePlugin", e13);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new FlutterSecureStoragePlugin());
        } catch (Exception e14) {
            Log.e(TAG, "Error registering plugin flutter_secure_storage, com.it_nomads.fluttersecurestorage.FlutterSecureStoragePlugin", e14);
        }
        try {
            flutterEngine.getPlugins().add(new JniPlugin());
        } catch (Exception e15) {
            Log.e(TAG, "Error registering plugin jni, com.github.dart_lang.jni.JniPlugin", e15);
        }
        try {
            flutterEngine.getPlugins().add(new JniFlutterPlugin());
        } catch (Exception e16) {
            Log.e(TAG, "Error registering plugin jni_flutter, com.github.dart_lang.jni_flutter.JniFlutterPlugin", e16);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new LocationPlugin());
        } catch (Exception e17) {
            Log.e(TAG, "Error registering plugin location, com.lyokone.location.LocationPlugin", e17);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new NewrelicMobilePlugin());
        } catch (Exception e18) {
            Log.e(TAG, "Error registering plugin newrelic_mobile, com.newrelic.newrelic_mobile.NewrelicMobilePlugin", e18);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new OneidFlutterPlugin());
        } catch (Exception e19) {
            Log.e(TAG, "Error registering plugin oneid_flutter, com.disney.flutter.oneid_flutter.OneidFlutterPlugin", e19);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new OreConnectivityPlugin());
        } catch (Exception e20) {
            Log.e(TAG, "Error registering plugin ore_connectivity, com.disney.ore_connectivity.OreConnectivityPlugin", e20);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new OreGetVersionPlugin());
        } catch (Exception e21) {
            Log.e(TAG, "Error registering plugin ore_get_version, com.disney.ore_get_version.OreGetVersionPlugin", e21);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new OreMobileDigitalkeyUiPlugin());
        } catch (Exception e22) {
            Log.e(TAG, "Error registering plugin ore_mobile_digitalkey_ui, com.disney.orem.ore_mobile_digitalkey_ui.OreMobileDigitalkeyUiPlugin", e22);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new OreSelfEncodePlugin());
        } catch (Exception e23) {
            Log.e(TAG, "Error registering plugin ore_self_encode_plugin, com.disney.ore_self_encode_plugin.OreSelfEncodePlugin", e23);
        }
        try {
            flutterEngine.getPlugins().add(new PackageInfoPlugin());
        } catch (Exception e24) {
            Log.e(TAG, "Error registering plugin package_info_plus, dev.fluttercommunity.plus.packageinfo.PackageInfoPlugin", e24);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new ScanningLibPlugin());
        } catch (Exception e25) {
            Log.e(TAG, "Error registering plugin scanning_lib, com.disney.flutter.scanning.scanning_lib.ScanningLibPlugin", e25);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new ScreenBrightnessUtilAndroidPlugin());
        } catch (Exception e26) {
            Log.e(TAG, "Error registering plugin screen_brightness_util_android, zyz.flutter.plugin.screen_brightness_util_android.ScreenBrightnessUtilAndroidPlugin", e26);
        }
        try {
            flutterEngine.getPlugins().add(new SensorsPlugin());
        } catch (Exception e27) {
            Log.e(TAG, "Error registering plugin sensors_plus, dev.fluttercommunity.plus.sensors.SensorsPlugin", e27);
        }
        try {
            flutterEngine.getPlugins().add(new SharedPreferencesPlugin());
        } catch (Exception e28) {
            Log.e(TAG, "Error registering plugin shared_preferences_android, io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", e28);
        }
        try {
            flutterEngine.getPlugins().add(new SqflitePlugin());
        } catch (Exception e29) {
            Log.e(TAG, "Error registering plugin sqflite_android, com.tekartik.sqflite.SqflitePlugin", e29);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new UrlLauncherPlugin());
        } catch (Exception e30) {
            Log.e(TAG, "Error registering plugin url_launcher_android, io.flutter.plugins.urllauncher.UrlLauncherPlugin", e30);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new VideoPlayerPlugin());
        } catch (Exception e31) {
            Log.e(TAG, "Error registering plugin video_player_android, io.flutter.plugins.videoplayer.VideoPlayerPlugin", e31);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new WdprDigitalKeyPlugin());
        } catch (Exception e32) {
            Log.e(TAG, "Error registering plugin wdpr_digital_key_plugin, com.disney.wdpr_digital_key_plugin.WdprDigitalKeyPlugin", e32);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new WebViewFlutterPlugin());
        } catch (Exception e33) {
            Log.e(TAG, "Error registering plugin webview_flutter_android, io.flutter.plugins.webviewflutter.WebViewFlutterPlugin", e33);
        }
    }
}
