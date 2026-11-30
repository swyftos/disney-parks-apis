package io.flutter.plugins;

import androidx.annotation.Keep;
import com.disney.chassis_camera.chassis_camera.ChassisCameraPlugin;
import com.disney.chassis_device_info.chassis_device_info.ChassisDeviceInfoPlugin;
import com.disney.dpep_analytics.DpepAnalyticsPlugin;
import com.disney.dpep_badge_counter.DpepBadgeCounterPlugin;
import com.disney.dpep_core.DpepCorePlugin;
import com.disney.dpep_database.DpepDatabasePlugin;
import com.disney.dpep_navigation.DpepNavigationPlugin;
import com.disney.dpep_networking.DpepNetworkingPlugin;
import com.disney.dpep_plans.DpepPlansPlugin;
import com.disney.dpep_profile.DpepProfilePlugin;
import com.disney.dpep_ui.DpepUiPlugin;
import com.disney.native_wallet.NativeWalletPlugin;
import com.github.dart_lang.jni.JniPlugin;
import com.github.dart_lang.jni_flutter.JniFlutterPlugin;
import com.lyokone.location.b;
import el0.h;
import fl0.f;
import gl0.a;
import ik.i;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugins.camera.CameraPlugin;
import io.flutter.plugins.flutter_plugin_android_lifecycle.FlutterAndroidLifecyclePlugin;
import io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin;
import io.flutter.plugins.urllauncher.UrlLauncherPlugin;
import io.flutter.plugins.videoplayer.VideoPlayerPlugin;
import io.flutter.plugins.webviewflutter.WebViewFlutterPlugin;
import jl0.e;
import km.c;
import mh0.d;
import te.m;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Keep
public final class GeneratedPluginRegistrant {
    private static final String TAG = "GeneratedPluginRegistrant";

    public static void registerWith(FlutterEngine flutterEngine) {
        try {
            flutterEngine.getPlugins().add(new CameraPlugin());
        } catch (Exception e) {
            Log.e(TAG, "Error registering plugin camera_android, io.flutter.plugins.camera.CameraPlugin", e);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new ChassisCameraPlugin());
        } catch (Exception e2) {
            Log.e(TAG, "Error registering plugin chassis_camera, com.disney.chassis_camera.chassis_camera.ChassisCameraPlugin", e2);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new ChassisDeviceInfoPlugin());
        } catch (Exception e3) {
            Log.e(TAG, "Error registering plugin chassis_device_info, com.disney.chassis_device_info.chassis_device_info.ChassisDeviceInfoPlugin", e3);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new i());
        } catch (Exception e4) {
            Log.e(TAG, "Error registering plugin chassis_permissions, com.disney.chassis_permissions.ChassisBlePlugin", e4);
        }
        try {
            flutterEngine.getPlugins().add(new f());
        } catch (Exception e5) {
            Log.e(TAG, "Error registering plugin connectivity_plus, dev.fluttercommunity.plus.connectivity.ConnectivityPlugin", e5);
        }
        try {
            flutterEngine.getPlugins().add(new a());
        } catch (Exception e6) {
            Log.e(TAG, "Error registering plugin device_info_plus, dev.fluttercommunity.plus.device_info.DeviceInfoPlusPlugin", e6);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new oh0.a());
        } catch (Exception e7) {
            Log.e(TAG, "Error registering plugin disk_space_plus, com.piccmaq.disk_space_plus.DiskSpacePlusPlugin", e7);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new DpepAnalyticsPlugin());
        } catch (Exception e8) {
            Log.e(TAG, "Error registering plugin dpep_analytics, com.disney.dpep_analytics.DpepAnalyticsPlugin", e8);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new DpepBadgeCounterPlugin());
        } catch (Exception e9) {
            Log.e(TAG, "Error registering plugin dpep_badge_counter, com.disney.dpep_badge_counter.DpepBadgeCounterPlugin", e9);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new DpepCorePlugin());
        } catch (Exception e10) {
            Log.e(TAG, "Error registering plugin dpep_core, com.disney.dpep_core.DpepCorePlugin", e10);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new DpepDatabasePlugin());
        } catch (Exception e11) {
            Log.e(TAG, "Error registering plugin dpep_database, com.disney.dpep_database.DpepDatabasePlugin", e11);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new xk.a());
        } catch (Exception e12) {
            Log.e(TAG, "Error registering plugin dpep_lifecycle, com.disney.dpep_lifecycle.DpepLifecyclePlugin", e12);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new DpepNavigationPlugin());
        } catch (Exception e13) {
            Log.e(TAG, "Error registering plugin dpep_navigation, com.disney.dpep_navigation.DpepNavigationPlugin", e13);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new DpepNetworkingPlugin());
        } catch (Exception e14) {
            Log.e(TAG, "Error registering plugin dpep_networking, com.disney.dpep_networking.DpepNetworkingPlugin", e14);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new DpepPlansPlugin());
        } catch (Exception e15) {
            Log.e(TAG, "Error registering plugin dpep_plans, com.disney.dpep_plans.DpepPlansPlugin", e15);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new DpepProfilePlugin());
        } catch (Exception e16) {
            Log.e(TAG, "Error registering plugin dpep_profile, com.disney.dpep_profile.DpepProfilePlugin", e16);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new yk.a());
        } catch (Exception e17) {
            Log.e(TAG, "Error registering plugin dpep_secret_settings, com.disney.dpep_secret_settings.DpepSecretSettingsPlugin", e17);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new DpepUiPlugin());
        } catch (Exception e18) {
            Log.e(TAG, "Error registering plugin dpep_ui, com.disney.dpep_ui.DpepUiPlugin", e18);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new d());
        } catch (Exception e19) {
            Log.e(TAG, "Error registering plugin file_picker, com.mr.flutter.plugin.filepicker.FilePickerPlugin", e19);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterAndroidLifecyclePlugin());
        } catch (Exception e20) {
            Log.e(TAG, "Error registering plugin flutter_plugin_android_lifecycle, io.flutter.plugins.flutter_plugin_android_lifecycle.FlutterAndroidLifecyclePlugin", e20);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new com.baseflow.geolocator.a());
        } catch (Exception e21) {
            Log.e(TAG, "Error registering plugin geolocator_android, com.baseflow.geolocator.GeolocatorPlugin", e21);
        }
        try {
            flutterEngine.getPlugins().add(new h());
        } catch (Exception e22) {
            Log.e(TAG, "Error registering plugin integration_test, dev.flutter.plugins.integration_test.IntegrationTestPlugin", e22);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new JniPlugin());
        } catch (Exception e23) {
            Log.e(TAG, "Error registering plugin jni, com.github.dart_lang.jni.JniPlugin", e23);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new JniFlutterPlugin());
        } catch (Exception e24) {
            Log.e(TAG, "Error registering plugin jni_flutter, com.github.dart_lang.jni_flutter.JniFlutterPlugin", e24);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new b());
        } catch (Exception e25) {
            Log.e(TAG, "Error registering plugin location, com.lyokone.location.LocationPlugin", e25);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new c());
        } catch (Exception e26) {
            Log.e(TAG, "Error registering plugin native_map, com.disney.native_map.NativeMapPlugin", e26);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new NativeWalletPlugin());
        } catch (Exception e27) {
            Log.e(TAG, "Error registering plugin native_wallet, com.disney.native_wallet.NativeWalletPlugin", e27);
        }
        try {
            flutterEngine.getPlugins().add(new hl0.a());
        } catch (Exception e28) {
            Log.e(TAG, "Error registering plugin package_info_plus, dev.fluttercommunity.plus.packageinfo.PackageInfoPlugin", e28);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new m());
        } catch (Exception e29) {
            Log.e(TAG, "Error registering plugin permission_handler_android, com.baseflow.permissionhandler.PermissionHandlerPlugin", e29);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new ra.a());
        } catch (Exception e30) {
            Log.e(TAG, "Error registering plugin rive_native, app.rive.rive_native.RiveNativePlugin", e30);
        }
        try {
            flutterEngine.getPlugins().add((FlutterPlugin) new xb.a());
        } catch (Exception e31) {
            Log.e(TAG, "Error registering plugin screen_brightness_android, com.aaassseee.screen_brightness_android.ScreenBrightnessAndroidPlugin", e31);
        }
        try {
            flutterEngine.getPlugins().add(new il0.b());
        } catch (Exception e32) {
            Log.e(TAG, "Error registering plugin sensors_plus, dev.fluttercommunity.plus.sensors.SensorsPlugin", e32);
        }
        try {
            flutterEngine.getPlugins().add(new e());
        } catch (Exception e33) {
            Log.e(TAG, "Error registering plugin share_plus, dev.fluttercommunity.plus.share.SharePlusPlugin", e33);
        }
        try {
            flutterEngine.getPlugins().add(new SharedPreferencesPlugin());
        } catch (Exception e34) {
            Log.e(TAG, "Error registering plugin shared_preferences_android, io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", e34);
        }
        try {
            flutterEngine.getPlugins().add(new UrlLauncherPlugin());
        } catch (Exception e35) {
            Log.e(TAG, "Error registering plugin url_launcher_android, io.flutter.plugins.urllauncher.UrlLauncherPlugin", e35);
        }
        try {
            flutterEngine.getPlugins().add(new VideoPlayerPlugin());
        } catch (Exception e36) {
            Log.e(TAG, "Error registering plugin video_player_android, io.flutter.plugins.videoplayer.VideoPlayerPlugin", e36);
        }
        try {
            flutterEngine.getPlugins().add(new WebViewFlutterPlugin());
        } catch (Exception e37) {
            Log.e(TAG, "Error registering plugin webview_flutter_android, io.flutter.plugins.webviewflutter.WebViewFlutterPlugin", e37);
        }
    }
}
