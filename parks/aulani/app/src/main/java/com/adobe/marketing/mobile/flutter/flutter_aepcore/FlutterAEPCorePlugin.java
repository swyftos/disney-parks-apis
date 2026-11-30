package com.adobe.marketing.mobile.flutter.flutter_aepcore;

import android.app.Application;
import android.content.Context;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.InitOptions;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.WrapperType;
import com.adobe.marketing.mobile.services.Log;
import com.disney.id.android.Guest;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class FlutterAEPCorePlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private static final String INITIALIZATION_ERROR = "INITIALIZATION_ERROR";
    private static final String INVALID_ARGUMENT = "INVALID_ARGUMENT";
    private static final String TAG = "FlutterAEPCorePlugin";
    private Application application;
    private MethodChannel channel;
    private final FlutterAEPIdentityPlugin flutterAEPIdentityPlugin = new FlutterAEPIdentityPlugin();
    private final FlutterAEPLifecyclePlugin flutterAEPLifecyclePlugin = new FlutterAEPLifecyclePlugin();
    private final FlutterAEPSignalPlugin flutterAEPSignalPlugin = new FlutterAEPSignalPlugin();

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_aepcore");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        if (applicationContext instanceof Application) {
            this.application = (Application) applicationContext;
        }
        MobileCore.setWrapperType(WrapperType.FLUTTER);
        this.flutterAEPIdentityPlugin.onAttachedToEngine(flutterPluginBinding);
        this.flutterAEPLifecyclePlugin.onAttachedToEngine(flutterPluginBinding);
        this.flutterAEPSignalPlugin.onAttachedToEngine(flutterPluginBinding);
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = this.channel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        }
        this.application = null;
        this.flutterAEPIdentityPlugin.onDetachedFromEngine(flutterPluginBinding);
        this.flutterAEPLifecyclePlugin.onDetachedFromEngine(flutterPluginBinding);
        this.flutterAEPSignalPlugin.onDetachedFromEngine(flutterPluginBinding);
    }

    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if ("extensionVersion".equals(methodCall.method)) {
            result.success(MobileCore.extensionVersion());
            return;
        }
        if ("initialize".equals(methodCall.method)) {
            handleInitialize(result, methodCall.arguments);
            return;
        }
        if ("track".equals(methodCall.method)) {
            handleTrackCall(methodCall.arguments);
            result.success((Object) null);
            return;
        }
        if ("setAdvertisingIdentifier".equals(methodCall.method)) {
            handleSetAdvertisingIdentifier(methodCall.arguments);
            result.success((Object) null);
            return;
        }
        if ("dispatchEvent".equals(methodCall.method)) {
            handleDispatchEvent(result, methodCall.arguments);
            return;
        }
        if ("dispatchEventWithResponseCallback".equals(methodCall.method)) {
            handleDispatchEventWithResponseCallback(result, methodCall.arguments);
            return;
        }
        if ("getSdkIdentities".equals(methodCall.method)) {
            getSdkIdentities(result);
            return;
        }
        if ("resetIdentities".equals(methodCall.method)) {
            handleResetIdentities();
            result.success((Object) null);
            return;
        }
        if ("getPrivacyStatus".equals(methodCall.method)) {
            getPrivacyStatus(result);
            return;
        }
        if ("setAppGroup".equals(methodCall.method)) {
            Log.debug(TAG, "AEPCORE", "setAppGroup() cannot be invoked on Android", new Object[0]);
            result.success((Object) null);
            return;
        }
        if ("setLogLevel".equals(methodCall.method)) {
            handleSetLogLevel(methodCall.arguments);
            result.success((Object) null);
            return;
        }
        if ("setPrivacyStatus".equals(methodCall.method)) {
            handleSetPrivacyStatus(methodCall.arguments);
            result.success((Object) null);
            return;
        }
        if ("updateConfiguration".equals(methodCall.method)) {
            handleUpdateConfiguration(methodCall.arguments);
            result.success((Object) null);
        } else if ("clearUpdatedConfiguration".equals(methodCall.method)) {
            handleClearUpdatedConfiguration();
            result.success((Object) null);
        } else if ("collectPii".equals(methodCall.method)) {
            handleCollectPii(methodCall.arguments);
            result.success((Object) null);
        } else {
            result.notImplemented();
        }
    }

    private void handleInitialize(final MethodChannel.Result result, Object obj) {
        if (!(obj instanceof Map)) {
            result.error(INVALID_ARGUMENT, "Initialize failed because arguments is not a Map", (Object) null);
            return;
        }
        if (this.application == null) {
            result.error(INITIALIZATION_ERROR, "Initialize failed because application is null", (Object) null);
            return;
        }
        InitOptions initOptionsInitOptionsFromMap = FlutterAEPCoreDataBridge.initOptionsFromMap(obj);
        if (initOptionsInitOptionsFromMap == null) {
            result.error(INITIALIZATION_ERROR, "Initialize failed because initOptions is null", (Object) null);
        } else {
            MobileCore.initialize(this.application, initOptionsInitOptionsFromMap, (AdobeCallback<?>) new AdobeCallback() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin.1
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public void call(Object obj2) {
                    result.success((Object) null);
                }
            });
        }
    }

    private void handleTrackCall(Object obj) {
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.containsKey("type") && map.containsKey("name")) {
                if (!(map.get("type") instanceof String)) {
                    android.util.Log.e(TAG, "Track action failed because type is invalid");
                    return;
                }
                if (!(map.get("name") instanceof String)) {
                    android.util.Log.e(TAG, "Track action failed because name is invalid");
                    return;
                }
                String str = (String) map.get("type");
                String str2 = (String) map.get("name");
                Map map2 = new HashMap();
                if (map.containsKey(Guest.DATA) && (map.get(Guest.DATA) instanceof Map)) {
                    map2 = (Map) map.get(Guest.DATA);
                }
                if ("state".equals(str)) {
                    MobileCore.trackState(str2, map2);
                    return;
                } else {
                    if ("action".equals(str)) {
                        MobileCore.trackAction(str2, map2);
                        return;
                    }
                    return;
                }
            }
        }
        android.util.Log.e(TAG, "Track action failed because arguments were invalid");
    }

    private void handleSetAdvertisingIdentifier(Object obj) {
        if (obj == null) {
            MobileCore.setAdvertisingIdentifier(null);
        }
        if (obj instanceof String) {
            MobileCore.setAdvertisingIdentifier((String) obj);
        }
    }

    private void handleDispatchEvent(MethodChannel.Result result, Object obj) {
        if (!(obj instanceof Map)) {
            android.util.Log.e(TAG, "Dispatch event failed because arguments were invalid");
            result.error(String.valueOf(AdobeError.UNEXPECTED_ERROR.getErrorCode()), AdobeError.UNEXPECTED_ERROR.getErrorName(), (Object) null);
            return;
        }
        Event eventEventFromMap = FlutterAEPCoreDataBridge.eventFromMap((Map) obj);
        if (eventEventFromMap == null) {
            android.util.Log.e(TAG, "Dispatch event failed because event is null");
            result.error(String.valueOf(AdobeError.UNEXPECTED_ERROR.getErrorCode()), AdobeError.UNEXPECTED_ERROR.getErrorName(), (Object) null);
        } else {
            MobileCore.dispatchEvent(eventEventFromMap);
            result.success((Object) null);
        }
    }

    private void handleDispatchEventWithResponseCallback(MethodChannel.Result result, Object obj) {
        if (!(obj instanceof Map)) {
            android.util.Log.e(TAG, "Dispatch event failed because arguments were invalid");
            result.error(String.valueOf(AdobeError.UNEXPECTED_ERROR.getErrorCode()), AdobeError.UNEXPECTED_ERROR.getErrorName(), (Object) null);
            return;
        }
        Map map = (Map) obj;
        try {
            long j = Long.parseLong(map.get("timeout").toString());
            if (!(map.get("eventData") instanceof Map)) {
                android.util.Log.e(TAG, "Dispatch event failed because the event data was invalid");
                result.error(String.valueOf(AdobeError.UNEXPECTED_ERROR.getErrorCode()), AdobeError.UNEXPECTED_ERROR.getErrorName(), (Object) null);
                return;
            }
            Event eventEventFromMap = FlutterAEPCoreDataBridge.eventFromMap((Map) map.get("eventData"));
            if (eventEventFromMap == null) {
                android.util.Log.e(TAG, "Dispatch event failed because event is null");
                result.error(String.valueOf(AdobeError.UNEXPECTED_ERROR.getErrorCode()), AdobeError.UNEXPECTED_ERROR.getErrorName(), (Object) null);
            } else {
                MobileCore.dispatchEventWithResponseCallback(eventEventFromMap, j, new AnonymousClass2(result));
            }
        } catch (Exception e) {
            android.util.Log.e(TAG, "Dispatch event failed because the timeout was invalid. Errors messages: " + e.getMessage());
            result.error(String.valueOf(AdobeError.UNEXPECTED_ERROR.getErrorCode()), AdobeError.UNEXPECTED_ERROR.getErrorName(), (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin$2, reason: invalid class name */
    class AnonymousClass2 implements AdobeCallbackWithError<Event> {
        final /* synthetic */ MethodChannel.Result val$result;

        AnonymousClass2(MethodChannel.Result result) {
            this.val$result = result;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void fail(final AdobeError adobeError) {
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin$2$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MethodChannel.Result result2 = result;
                    AdobeError adobeError2 = adobeError;
                    result2.error(String.valueOf(adobeError2.getErrorCode()), adobeError2.getErrorName(), (Object) null);
                }
            });
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public void call(final Event event) {
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    result.success(FlutterAEPCoreDataBridge.mapFromEvent(event));
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin$3, reason: invalid class name */
    class AnonymousClass3 implements AdobeCallback<String> {
        final /* synthetic */ MethodChannel.Result val$result;

        AnonymousClass3(MethodChannel.Result result) {
            this.val$result = result;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public void call(final String str) {
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    result.success(str);
                }
            });
        }
    }

    private void getSdkIdentities(MethodChannel.Result result) {
        MobileCore.getSdkIdentities(new AnonymousClass3(result));
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin$4, reason: invalid class name */
    class AnonymousClass4 implements AdobeCallback<MobilePrivacyStatus> {
        final /* synthetic */ MethodChannel.Result val$result;

        AnonymousClass4(MethodChannel.Result result) {
            this.val$result = result;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public void call(final MobilePrivacyStatus mobilePrivacyStatus) {
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    result.success(FlutterAEPCoreDataBridge.stringFromPrivacyStatus(mobilePrivacyStatus));
                }
            });
        }
    }

    private void getPrivacyStatus(MethodChannel.Result result) {
        MobileCore.getPrivacyStatus(new AnonymousClass4(result));
    }

    private void handleSetLogLevel(Object obj) {
        if (!(obj instanceof String)) {
            android.util.Log.e(TAG, "Setting log level failed, arguments are invalid");
        } else {
            MobileCore.setLogLevel(FlutterAEPCoreDataBridge.loggingModeFromString((String) obj));
        }
    }

    private void handleSetPrivacyStatus(Object obj) {
        if (!(obj instanceof String)) {
            android.util.Log.e(TAG, "Setting privacy failed, arguments are invalid");
        } else {
            MobileCore.setPrivacyStatus(FlutterAEPCoreDataBridge.privacyStatusFromString((String) obj));
        }
    }

    private void handleUpdateConfiguration(Object obj) {
        if (!(obj instanceof Map)) {
            android.util.Log.e(TAG, "Updating the configuration failed, arguments are invalid");
        } else {
            MobileCore.updateConfiguration((Map) obj);
        }
    }

    private void handleClearUpdatedConfiguration() {
        MobileCore.clearUpdatedConfiguration();
    }

    private void handleResetIdentities() {
        MobileCore.resetIdentities();
    }

    private void handleCollectPii(Object obj) {
        if (!(obj instanceof Map)) {
            android.util.Log.e(TAG, "CollectPii failed, arguments are invalid");
        } else {
            MobileCore.collectPii((Map) obj);
        }
    }
}
