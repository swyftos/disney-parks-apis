package com.disney.chassis_device_info.chassis_device_info;

import android.content.Context;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0018\u001a\u00020\u00192\b\b\u0001\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u0004\u0018\u00010#R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/chassis_device_info/chassis_device_info/ChassisDeviceInfoPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "methodChannel", "Lio/flutter/plugin/common/MethodChannel;", "powerManager", "Landroid/os/PowerManager;", "batteryManager", "Landroid/os/BatteryManager;", "isLowPowerChannel", "Lio/flutter/plugin/common/EventChannel;", "broadcastReceiverStreamHandler", "Lcom/disney/chassis_device_info/chassis_device_info/BroadcastReceiverStreamHandler;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "captioningManager", "Landroid/view/accessibility/CaptioningManager;", "sensorStreamHandler", "Lcom/disney/chassis_device_info/chassis_device_info/SensorStreamHandler;", "compassSensorChannel", "onAttachedToEngine", C4Constants.LogDomain.DEFAULT, "flutterPluginBinding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onDetachedFromEngine", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", UXProxyConstants.Telemetry.RESULT_KEY, "Lio/flutter/plugin/common/MethodChannel$Result;", "getAndroidID", C4Constants.LogDomain.DEFAULT, "Companion", "chassis_device_info_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ChassisDeviceInfoPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {

    @NotNull
    private static final String COMPASS_SENSOR_CHANNEL = "com.disney.chassis_device_info/compass";

    @NotNull
    private static final String LOW_POWER_CHANNEL = "com.disney.chassis_device_info/isLowPowerMode";

    @NotNull
    private static final String METHOD_CHANNEL = "com.disney.chassis_device_info";
    private AccessibilityManager accessibilityManager;
    private BatteryManager batteryManager;

    @Nullable
    private BroadcastReceiverStreamHandler broadcastReceiverStreamHandler;
    private CaptioningManager captioningManager;

    @Nullable
    private EventChannel compassSensorChannel;
    private Context context;

    @Nullable
    private EventChannel isLowPowerChannel;

    @Nullable
    private MethodChannel methodChannel;
    private PowerManager powerManager;

    @Nullable
    private SensorStreamHandler sensorStreamHandler;

    @Nullable
    public final String getAndroidID() {
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            context = null;
        }
        return Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
        Context context = null;
        if (applicationContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            applicationContext = null;
        }
        Object systemService = applicationContext.getSystemService((Class<Object>) PowerManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        this.powerManager = (PowerManager) systemService;
        Context context2 = this.context;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            context2 = null;
        }
        Object systemService2 = context2.getSystemService((Class<Object>) BatteryManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService2, "getSystemService(...)");
        this.batteryManager = (BatteryManager) systemService2;
        Context context3 = this.context;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            context3 = null;
        }
        Object systemService3 = context3.getSystemService((Class<Object>) AccessibilityManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService3, "getSystemService(...)");
        this.accessibilityManager = (AccessibilityManager) systemService3;
        Context context4 = this.context;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            context4 = null;
        }
        Object systemService4 = context4.getSystemService((Class<Object>) CaptioningManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService4, "getSystemService(...)");
        this.captioningManager = (CaptioningManager) systemService4;
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), METHOD_CHANNEL);
        this.methodChannel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.isLowPowerChannel = new EventChannel(flutterPluginBinding.getBinaryMessenger(), LOW_POWER_CHANNEL);
        Context context5 = this.context;
        if (context5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            context5 = null;
        }
        BroadcastReceiverStreamHandler broadcastReceiverStreamHandler = new BroadcastReceiverStreamHandler(context5);
        this.broadcastReceiverStreamHandler = broadcastReceiverStreamHandler;
        EventChannel eventChannel = this.isLowPowerChannel;
        if (eventChannel != null) {
            eventChannel.setStreamHandler(broadcastReceiverStreamHandler);
        }
        this.compassSensorChannel = new EventChannel(flutterPluginBinding.getBinaryMessenger(), COMPASS_SENSOR_CHANNEL);
        Context context6 = this.context;
        if (context6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        } else {
            context = context6;
        }
        SensorStreamHandler sensorStreamHandler = new SensorStreamHandler(context);
        this.sensorStreamHandler = sensorStreamHandler;
        EventChannel eventChannel2 = this.compassSensorChannel;
        if (eventChannel2 != null) {
            eventChannel2.setStreamHandler(sensorStreamHandler);
        }
    }

    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        EventChannel eventChannel = this.isLowPowerChannel;
        if (eventChannel != null) {
            eventChannel.setStreamHandler((EventChannel.StreamHandler) null);
        }
        this.broadcastReceiverStreamHandler = null;
        this.isLowPowerChannel = null;
        EventChannel eventChannel2 = this.compassSensorChannel;
        if (eventChannel2 != null) {
            eventChannel2.setStreamHandler((EventChannel.StreamHandler) null);
        }
        this.sensorStreamHandler = null;
        this.compassSensorChannel = null;
        this.methodChannel = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
        String str = call.method;
        if (str != null) {
            BatteryManager batteryManager = null;
            Context context = null;
            CaptioningManager captioningManager = null;
            AccessibilityManager accessibilityManager = null;
            PowerManager powerManager = null;
            Context context2 = null;
            switch (str.hashCode()) {
                case -1879240569:
                    if (str.equals("batteryPercentage")) {
                        BatteryManager batteryManager2 = this.batteryManager;
                        if (batteryManager2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("batteryManager");
                        } else {
                            batteryManager = batteryManager2;
                        }
                        result.success(String.valueOf(batteryManager.getIntProperty(4)));
                        return;
                    }
                    break;
                case -1677054106:
                    if (str.equals("isHighContrastTextEnabled")) {
                        Context context3 = this.context;
                        if (context3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
                        } else {
                            context2 = context3;
                        }
                        result.success(Boolean.valueOf(Settings.Secure.getInt(context2.getContentResolver(), "high_text_contrast_enabled", 0) == 1));
                        return;
                    }
                    break;
                case -1097462182:
                    if (str.equals("locale")) {
                        result.success(Locale.getDefault().toString());
                        return;
                    }
                    break;
                case -659744354:
                    if (str.equals("isLowPowerMode")) {
                        PowerManager powerManager2 = this.powerManager;
                        if (powerManager2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("powerManager");
                        } else {
                            powerManager = powerManager2;
                        }
                        result.success(Boolean.valueOf(powerManager.isPowerSaveMode()));
                        return;
                    }
                    break;
                case 135765171:
                    if (str.equals("isTouchExplorationEnabled")) {
                        AccessibilityManager accessibilityManager2 = this.accessibilityManager;
                        if (accessibilityManager2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
                        } else {
                            accessibilityManager = accessibilityManager2;
                        }
                        result.success(Boolean.valueOf(accessibilityManager.isTouchExplorationEnabled()));
                        return;
                    }
                    break;
                case 550288079:
                    if (str.equals("isClosedCaptioningEnabled")) {
                        CaptioningManager captioningManager2 = this.captioningManager;
                        if (captioningManager2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("captioningManager");
                        } else {
                            captioningManager = captioningManager2;
                        }
                        result.success(Boolean.valueOf(captioningManager.isEnabled()));
                        return;
                    }
                    break;
                case 1479065522:
                    if (str.equals("isInvertedColorsEnabled")) {
                        Context context4 = this.context;
                        if (context4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
                        } else {
                            context = context4;
                        }
                        result.success(Boolean.valueOf(Settings.Secure.getInt(context.getContentResolver(), "accessibility_display_inversion_enabled", 0) == 1));
                        return;
                    }
                    break;
                case 1551386195:
                    if (str.equals("uniqueOSGroupIdentifier")) {
                        result.success(getAndroidID());
                        return;
                    }
                    break;
                case 1691340165:
                    if (str.equals("osBuildID")) {
                        result.success(Build.ID);
                        return;
                    }
                    break;
                case 1812004436:
                    if (str.equals("osVersion")) {
                        result.success(String.valueOf(Build.VERSION.SDK_INT));
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }
}
