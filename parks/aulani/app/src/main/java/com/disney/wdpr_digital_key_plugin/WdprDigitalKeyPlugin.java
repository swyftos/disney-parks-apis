package com.disney.wdpr_digital_key_plugin;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Guest;
import com.disney.wdpr_digital_key_plugin.controller.DigitalKeyPluginController;
import com.disney.wdpr_digital_key_plugin.di.WdprDigitalKeyPluginDaggerWrapper;
import com.disney.wdpr_digital_key_plugin.utils.Configuration;
import com.disney.wdpr_digital_key_plugin.utils.MethodChannelConstants;
import com.disney.wdpr_digital_key_plugin.utils.PermissionHandler;
import com.disney.wdpr_digital_key_plugin.utils.PermissionUtilKt;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WdprDigitalKeyPlugin.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000£\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u001d\u0018\u0000 E2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0001EB\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u001f\u001a\u00020 2\b\b\u0001\u0010!\u001a\u00020\"H\u0016J\u001c\u0010#\u001a\u00020 2\b\b\u0001\u0010$\u001a\u00020%2\b\b\u0001\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\"H\u0016J\u001c\u0010)\u001a\u00020 2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010-\u001a\u00020 2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J-\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u000e\u00102\u001a\n\u0012\u0006\b\u0001\u0012\u000204032\u0006\u00105\u001a\u000206H\u0016¢\u0006\u0002\u00107J\u0010\u00108\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u00109\u001a\u00020 H\u0016J\u0010\u0010:\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010;\u001a\u00020 H\u0016J\b\u0010<\u001a\u00020 H\u0016J\b\u0010=\u001a\u00020 H\u0016J\"\u0010>\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u0010?\u001a\u0002012\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\u0006\u0010B\u001a\u00020 J\u0006\u0010C\u001a\u00020 J\b\u0010D\u001a\u00020 H\u0016R\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001e¨\u0006F"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/WdprDigitalKeyPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Lio/flutter/plugin/common/PluginRegistry$RequestPermissionsResultListener;", "Lio/flutter/plugin/common/PluginRegistry$ActivityResultListener;", "Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController$LocationPermissionHandler;", "Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController$BluetoothActivationHandler;", "Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController$CallGuestServiceHandler;", "<init>", "()V", "controller", "Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController;", "getController", "()Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController;", "setController", "(Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController;)V", "channel", "Lio/flutter/plugin/common/MethodChannel;", "eventChannel", "Lio/flutter/plugin/common/EventChannel;", "eventSink", "Lio/flutter/plugin/common/EventChannel$EventSink;", "mActivity", "Landroid/app/Activity;", "binding", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "lifecycleListener", "com/disney/wdpr_digital_key_plugin/WdprDigitalKeyPlugin$lifecycleListener$1", "Lcom/disney/wdpr_digital_key_plugin/WdprDigitalKeyPlugin$lifecycleListener$1;", "onAttachedToEngine", "", "flutterPluginBinding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "onDetachedFromEngine", "onListen", "arguments", "", "events", "onCancel", "onRequestPermissionsResult", "", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)Z", "onAttachedToActivity", "onDetachedFromActivityForConfigChanges", "onReattachedToActivityForConfigChanges", "onDetachedFromActivity", "requestLocationPermission", "requestBluetoothEnable", "onActivityResult", "resultCode", Guest.DATA, "Landroid/content/Intent;", "activateKeysBySilentPush", "deactivateKeysBySilentPush", "callGuestService", "Companion", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class WdprDigitalKeyPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, EventChannel.StreamHandler, ActivityAware, PluginRegistry.RequestPermissionsResultListener, PluginRegistry.ActivityResultListener, DigitalKeyPluginController.LocationPermissionHandler, DigitalKeyPluginController.BluetoothActivationHandler, DigitalKeyPluginController.CallGuestServiceHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile WdprDigitalKeyPlugin INSTANCE;
    private ActivityPluginBinding binding;
    private MethodChannel channel;

    @Inject
    public DigitalKeyPluginController controller;
    private EventChannel eventChannel;
    private EventChannel.EventSink eventSink;
    private WdprDigitalKeyPlugin$lifecycleListener$1 lifecycleListener = new Application.ActivityLifecycleCallbacks() { // from class: com.disney.wdpr_digital_key_plugin.WdprDigitalKeyPlugin$lifecycleListener$1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Class<?> cls;
            String simpleName;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Log.d("DK PLUGIN ON PAUSE", activity.getClass().getSimpleName().toString());
            String string = activity.getClass().getSimpleName().toString();
            Activity activity2 = this.this$0.mActivity;
            if (Intrinsics.areEqual(string, (activity2 == null || (cls = activity2.getClass()) == null || (simpleName = cls.getSimpleName()) == null) ? null : simpleName.toString())) {
                this.this$0.getController().onDetachedFromView();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Class<?> cls;
            String simpleName;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Log.d("DK PLUGIN ON RESUMED", activity.getClass().getSimpleName().toString());
            String string = activity.getClass().getSimpleName().toString();
            Activity activity2 = this.this$0.mActivity;
            if (Intrinsics.areEqual(string, (activity2 == null || (cls = activity2.getClass()) == null || (simpleName = cls.getSimpleName()) == null) ? null : simpleName.toString())) {
                this.this$0.getController().onAttachedToView();
            }
        }
    };
    private Activity mActivity;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.wdpr_digital_key_plugin.WdprDigitalKeyPlugin$lifecycleListener$1] */
    public WdprDigitalKeyPlugin() {
        WdprDigitalKeyPluginDaggerWrapper.getDigitalKeyPluginComponent().inject(this);
        INSTANCE = this;
    }

    public final DigitalKeyPluginController getController() {
        DigitalKeyPluginController digitalKeyPluginController = this.controller;
        if (digitalKeyPluginController != null) {
            return digitalKeyPluginController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("controller");
        return null;
    }

    public final void setController(DigitalKeyPluginController digitalKeyPluginController) {
        Intrinsics.checkNotNullParameter(digitalKeyPluginController, "<set-?>");
        this.controller = digitalKeyPluginController;
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(this.lifecycleListener);
        this.channel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), MethodChannelConstants.METHOD_CHANNEL_NAME);
        EventChannel eventChannel = new EventChannel(flutterPluginBinding.getBinaryMessenger(), MethodChannelConstants.EVENT_CHANNEL_NAME);
        this.eventChannel = eventChannel;
        eventChannel.setStreamHandler(this);
        MethodChannel methodChannel = this.channel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(this);
        }
        DigitalKeyPluginController controller = getController();
        Context applicationContext2 = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        controller.onPluginAttached(applicationContext2);
        getController().setLocationPermissionHandler(this);
        getController().setBluetoothActivationHandler(this);
        getController().setCallGuestServiceHandler(this);
    }

    /* JADX INFO: compiled from: WdprDigitalKeyPlugin.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/WdprDigitalKeyPlugin$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/disney/wdpr_digital_key_plugin/WdprDigitalKeyPlugin;", "getInstance", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WdprDigitalKeyPlugin getInstance() {
            WdprDigitalKeyPlugin wdprDigitalKeyPlugin;
            WdprDigitalKeyPlugin wdprDigitalKeyPlugin2 = WdprDigitalKeyPlugin.INSTANCE;
            if (wdprDigitalKeyPlugin2 != null) {
                return wdprDigitalKeyPlugin2;
            }
            synchronized (this) {
                wdprDigitalKeyPlugin = new WdprDigitalKeyPlugin();
                Companion companion = WdprDigitalKeyPlugin.INSTANCE;
                WdprDigitalKeyPlugin.INSTANCE = wdprDigitalKeyPlugin;
            }
            return wdprDigitalKeyPlugin;
        }
    }

    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        getController().onMethodCall(call, result);
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Context applicationContext = binding.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this.lifecycleListener);
        getController().onPluginDetached();
        MethodChannel methodChannel = this.channel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        }
        EventChannel eventChannel = this.eventChannel;
        if (eventChannel != null) {
            eventChannel.setStreamHandler((EventChannel.StreamHandler) null);
        }
        this.channel = null;
        this.eventChannel = null;
    }

    public void onListen(Object arguments, EventChannel.EventSink events) {
        this.eventSink = events;
        getController().setEventSink(this.eventSink);
    }

    public void onCancel(Object arguments) {
        this.eventSink = null;
        getController().setEventSink(null);
    }

    public boolean onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode != 150 || ArraysKt.first(grantResults) != 0) {
            return false;
        }
        getController().onLocationPermissionGranted();
        PermissionHandler.INSTANCE.setUserAskedPermissionBefore(false);
        return true;
    }

    public void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.mActivity = binding.getActivity();
        ActivityPluginBinding activityPluginBinding = this.binding;
        if (activityPluginBinding != null) {
            activityPluginBinding.addRequestPermissionsResultListener(this);
        }
        ActivityPluginBinding activityPluginBinding2 = this.binding;
        if (activityPluginBinding2 != null) {
            activityPluginBinding2.addActivityResultListener(this);
        }
    }

    public void onDetachedFromActivityForConfigChanges() {
        ActivityPluginBinding activityPluginBinding = this.binding;
        if (activityPluginBinding != null) {
            activityPluginBinding.removeRequestPermissionsResultListener(this);
        }
        ActivityPluginBinding activityPluginBinding2 = this.binding;
        if (activityPluginBinding2 != null) {
            activityPluginBinding2.removeActivityResultListener(this);
        }
        this.binding = null;
        this.mActivity = null;
    }

    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.mActivity = binding.getActivity();
        ActivityPluginBinding activityPluginBinding = this.binding;
        if (activityPluginBinding != null) {
            activityPluginBinding.addRequestPermissionsResultListener(this);
        }
        ActivityPluginBinding activityPluginBinding2 = this.binding;
        if (activityPluginBinding2 != null) {
            activityPluginBinding2.addActivityResultListener(this);
        }
    }

    public void onDetachedFromActivity() {
        ActivityPluginBinding activityPluginBinding = this.binding;
        if (activityPluginBinding != null) {
            activityPluginBinding.removeRequestPermissionsResultListener(this);
        }
        this.mActivity = null;
    }

    @Override // com.disney.wdpr_digital_key_plugin.controller.DigitalKeyPluginController.LocationPermissionHandler
    public void requestLocationPermission() {
        Activity activity = this.mActivity;
        if (activity != null) {
            PermissionUtilKt.requestLocationPermissionWithHandler(activity);
        }
    }

    @Override // com.disney.wdpr_digital_key_plugin.controller.DigitalKeyPluginController.BluetoothActivationHandler
    public void requestBluetoothEnable() {
        Activity activity = this.mActivity;
        if (activity != null) {
            PermissionUtilKt.requestBluetoothEnable(activity);
        }
    }

    public boolean onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 150) {
            Activity activity = this.mActivity;
            if (activity != null && PermissionUtilKt.isLocationPermissionGranted(activity)) {
                PermissionHandler.INSTANCE.setUserAskedPermissionBefore(false);
                getController().onLocationPermissionGranted();
            }
        } else if (requestCode == 300 && resultCode == -1) {
            getController().onBluetoothTurnOn();
            return true;
        }
        return false;
    }

    public final void activateKeysBySilentPush() {
        getController().getManager().activateKeysBySilentPush();
    }

    public final void deactivateKeysBySilentPush() {
        getController().getManager().deactivateDevice();
    }

    @Override // com.disney.wdpr_digital_key_plugin.controller.DigitalKeyPluginController.CallGuestServiceHandler
    public void callGuestService() {
        Activity activity = this.mActivity;
        if (activity != null) {
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.setData(Uri.parse("tel:" + Configuration.INSTANCE.getGuestServicesPhone()));
            activity.startActivity(intent);
        }
    }
}
