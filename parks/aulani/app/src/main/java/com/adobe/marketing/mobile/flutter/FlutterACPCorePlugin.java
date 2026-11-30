package com.adobe.marketing.mobile.flutter;

import android.util.Log;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionError;
import com.adobe.marketing.mobile.ExtensionErrorCallback;
import com.adobe.marketing.mobile.LoggingMode;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.disney.id.android.Guest;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class FlutterACPCorePlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private MethodChannel channel;
    private final String TAG = "FlutterACPCorePlugin";
    private final FlutterACPIdentityPlugin flutterACPIdentityPlugin = new FlutterACPIdentityPlugin();
    private final FlutterACPLifecyclePlugin flutterACPLifecyclePlugin = new FlutterACPLifecyclePlugin();
    private final FlutterACPSignalPlugin flutterACPSignalPlugin = new FlutterACPSignalPlugin();

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_acpcore");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(new FlutterACPCorePlugin());
        this.flutterACPIdentityPlugin.onAttachedToEngine(flutterPluginBinding);
        this.flutterACPLifecyclePlugin.onAttachedToEngine(flutterPluginBinding);
        this.flutterACPSignalPlugin.onAttachedToEngine(flutterPluginBinding);
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = this.channel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        }
        this.flutterACPIdentityPlugin.onDetachedFromEngine(flutterPluginBinding);
        this.flutterACPLifecyclePlugin.onDetachedFromEngine(flutterPluginBinding);
        this.flutterACPSignalPlugin.onDetachedFromEngine(flutterPluginBinding);
    }

    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if ("extensionVersion".equals(methodCall.method)) {
            result.success(MobileCore.extensionVersion());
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
        if ("dispatchResponseEvent".equals(methodCall.method)) {
            handleDispatchResponseEvent(result, methodCall.arguments);
            return;
        }
        if ("downloadRules".equals(methodCall.method)) {
            MobileCore.log(LoggingMode.DEBUG, "ACPCORE", "downloadRules() cannot be invoked on Android");
            result.success((Object) null);
            return;
        }
        if ("getSdkIdentities".equals(methodCall.method)) {
            getSdkIdentities(result);
            return;
        }
        if ("getPrivacyStatus".equals(methodCall.method)) {
            getPrivacyStatus(result);
            return;
        }
        if ("setAppGroup".equals(methodCall.method)) {
            MobileCore.log(LoggingMode.DEBUG, "ACPCORE", "setAppGroup() cannot be invoked on Android");
            result.success((Object) null);
            return;
        }
        if ("setLogLevel".equals(methodCall.method)) {
            setLogLevel(methodCall.arguments);
            result.success((Object) null);
        } else if ("setPrivacyStatus".equals(methodCall.method)) {
            handleSetPrivacyStatus(methodCall.arguments);
            result.success((Object) null);
        } else if ("updateConfiguration".equals(methodCall.method)) {
            handleUpdateConfiguration(methodCall.arguments);
            result.success((Object) null);
        } else {
            result.notImplemented();
        }
    }

    private void handleTrackCall(Object obj) {
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.containsKey("type") && map.containsKey("name")) {
                if (!(map.get("type") instanceof String)) {
                    Log.e("FlutterACPCorePlugin", "Track action failed because type is invalid");
                    return;
                }
                if (!(map.get("name") instanceof String)) {
                    Log.e("FlutterACPCorePlugin", "Track action failed because name is invalid");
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
        Log.e("FlutterACPCorePlugin", "Track action failed because arguments were invalid");
    }

    private void handleSetAdvertisingIdentifier(Object obj) {
        if (obj == null) {
            MobileCore.setAdvertisingIdentifier(null);
        }
        if (obj instanceof String) {
            MobileCore.setAdvertisingIdentifier((String) obj);
        }
    }

    private void handleDispatchEvent(final MethodChannel.Result result, Object obj) {
        if (!(obj instanceof Map)) {
            Log.e("FlutterACPCorePlugin", "Dispatch event failed because arguments were invalid");
            return;
        }
        Event eventEventFromMap = FlutterACPCoreDataBridge.eventFromMap((Map) obj);
        if (eventEventFromMap == null) {
            Log.e("FlutterACPCorePlugin", "Dispatch event failed because event is null");
        } else {
            MobileCore.dispatchEvent(eventEventFromMap, new ExtensionErrorCallback<ExtensionError>() { // from class: com.adobe.marketing.mobile.flutter.FlutterACPCorePlugin.1
                public void error(final ExtensionError extensionError) {
                    if (extensionError != null) {
                        AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.FlutterACPCorePlugin.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                result.error(String.valueOf(extensionError.getErrorCode()), extensionError.getErrorName(), (Object) null);
                            }
                        });
                    } else {
                        result.success((Object) null);
                    }
                }
            });
        }
    }

    private void handleDispatchEventWithResponseCallback(final MethodChannel.Result result, Object obj) {
        if (!(obj instanceof Map)) {
            Log.e("FlutterACPCorePlugin", "Dispatch event failed because arguments were invalid");
            return;
        }
        Event eventEventFromMap = FlutterACPCoreDataBridge.eventFromMap((Map) obj);
        if (eventEventFromMap == null) {
            Log.e("FlutterACPCorePlugin", "Dispatch event failed because event is null");
        } else {
            MobileCore.dispatchEventWithResponseCallback(eventEventFromMap, new AdobeCallback<Event>() { // from class: com.adobe.marketing.mobile.flutter.FlutterACPCorePlugin.2
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public void call(Event event) {
                    result.success(FlutterACPCoreDataBridge.mapFromEvent(event));
                }
            }, new ExtensionErrorCallback<ExtensionError>() { // from class: com.adobe.marketing.mobile.flutter.FlutterACPCorePlugin.3
                public void error(final ExtensionError extensionError) {
                    if (extensionError != null) {
                        AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.FlutterACPCorePlugin.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                result.error(String.valueOf(extensionError.getErrorCode()), extensionError.getErrorName(), (Object) null);
                            }
                        });
                    } else {
                        result.success((Object) null);
                    }
                }
            });
        }
    }

    private void handleDispatchResponseEvent(final MethodChannel.Result result, Object obj) {
        if (!(obj instanceof Map)) {
            Log.e("FlutterACPCorePlugin", "Dispatch event failed because arguments were invalid");
            return;
        }
        Map map = (Map) obj;
        Map map2 = (Map) map.get("responseEvent");
        Map map3 = (Map) map.get("requestEvent");
        Event eventEventFromMap = FlutterACPCoreDataBridge.eventFromMap(map2);
        Event eventEventFromMap2 = FlutterACPCoreDataBridge.eventFromMap(map3);
        if (eventEventFromMap == null || eventEventFromMap2 == null) {
            Log.e("FlutterACPCorePlugin", "Dispatch response event failed because responseEvent or requestEvent is null");
        } else {
            MobileCore.dispatchResponseEvent(eventEventFromMap, eventEventFromMap2, new ExtensionErrorCallback<ExtensionError>() { // from class: com.adobe.marketing.mobile.flutter.FlutterACPCorePlugin.4
                public void error(final ExtensionError extensionError) {
                    if (extensionError != null) {
                        AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.FlutterACPCorePlugin.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                result.error(String.valueOf(extensionError.getErrorCode()), extensionError.getErrorName(), (Object) null);
                            }
                        });
                    } else {
                        AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.FlutterACPCorePlugin.4.2
                            @Override // java.lang.Runnable
                            public void run() {
                                result.success((Object) null);
                            }
                        });
                    }
                }
            });
        }
    }

    private void getSdkIdentities(final MethodChannel.Result result) {
        MobileCore.getSdkIdentities(new AdobeCallback<String>() { // from class: com.adobe.marketing.mobile.flutter.FlutterACPCorePlugin.5
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(final String str) {
                AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.FlutterACPCorePlugin.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        result.success(str);
                    }
                });
            }
        });
    }

    private void getPrivacyStatus(final MethodChannel.Result result) {
        MobileCore.getPrivacyStatus(new AdobeCallback<MobilePrivacyStatus>() { // from class: com.adobe.marketing.mobile.flutter.FlutterACPCorePlugin.6
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(final MobilePrivacyStatus mobilePrivacyStatus) {
                AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.FlutterACPCorePlugin.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        result.success(FlutterACPCoreDataBridge.stringFromPrivacyStatus(mobilePrivacyStatus));
                    }
                });
            }
        });
    }

    private void setLogLevel(Object obj) {
        if (!(obj instanceof String)) {
            Log.e("FlutterACPCorePlugin", "Setting log level failed, arguments are invalid");
        } else {
            MobileCore.setLogLevel(FlutterACPCoreDataBridge.loggingModeFromString((String) obj));
        }
    }

    private void handleSetPrivacyStatus(Object obj) {
        if (!(obj instanceof String)) {
            Log.e("FlutterACPCorePlugin", "Setting privacy failed, arguments are invalid");
        } else {
            MobileCore.setPrivacyStatus(FlutterACPCoreDataBridge.privacyStatusFromString((String) obj));
        }
    }

    private void handleUpdateConfiguration(Object obj) {
        if (!(obj instanceof Map)) {
            Log.e("FlutterACPCorePlugin", "Updating the configuration failed, arguments are invalid");
        } else {
            MobileCore.updateConfiguration((Map) obj);
        }
    }
}
