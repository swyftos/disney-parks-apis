package com.adobe.marketing.mobile.flutter.flutter_aepcore;

import android.util.Log;
import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Identity;
import com.adobe.marketing.mobile.VisitorID;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class FlutterAEPIdentityPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private String TAG = "FlutterAEPIdentityPlugin";
    private MethodChannel channel;

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_aepidentity");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = this.channel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        }
    }

    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if ("extensionVersion".equals(methodCall.method)) {
            result.success(Identity.extensionVersion());
            return;
        }
        if ("appendToUrl".equals(methodCall.method)) {
            handleAppendToUrl(result, methodCall.arguments);
            return;
        }
        if ("getIdentifiers".equals(methodCall.method)) {
            handleGetIdentifiers(result);
            return;
        }
        if ("getExperienceCloudId".equals(methodCall.method)) {
            handleGetExperienceCloudId(result);
            return;
        }
        if ("syncIdentifier".equals(methodCall.method)) {
            handleSyncIdentifier(methodCall.arguments);
            result.success((Object) null);
            return;
        }
        if ("syncIdentifiers".equals(methodCall.method)) {
            handleSyncIdentifiers(methodCall.arguments);
            result.success((Object) null);
        } else if ("syncIdentifiersWithAuthState".equals(methodCall.method)) {
            handleSyncIdentifiersWithAuthState(methodCall.arguments);
            result.success((Object) null);
        } else if ("urlVariables".equals(methodCall.method)) {
            handleUrlVariables(result);
        } else {
            result.notImplemented();
        }
    }

    private void handleAppendToUrl(MethodChannel.Result result, Object obj) {
        if (!(obj instanceof String)) {
            Log.e(this.TAG, "Failed to handle append to url, url is not string");
            result.error(Integer.toString(AdobeError.UNEXPECTED_ERROR.getErrorCode()), AdobeError.UNEXPECTED_ERROR.getErrorName(), (Object) null);
        } else {
            Identity.appendVisitorInfoForURL((String) obj, new AnonymousClass1(result));
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPIdentityPlugin$1, reason: invalid class name */
    class AnonymousClass1 implements AdobeCallbackWithError<String> {
        final /* synthetic */ MethodChannel.Result val$result;

        AnonymousClass1(MethodChannel.Result result) {
            this.val$result = result;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public void call(final String str) {
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPIdentityPlugin$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    result.success(str);
                }
            });
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void fail(final AdobeError adobeError) {
            if (adobeError == null) {
                adobeError = AdobeError.UNEXPECTED_ERROR;
            }
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPIdentityPlugin$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MethodChannel.Result result2 = result;
                    AdobeError adobeError2 = adobeError;
                    result2.error(Integer.toString(adobeError2.getErrorCode()), "getIdentifiers - Failed to retrieve Identifiers", adobeError2.getErrorName());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPIdentityPlugin$2, reason: invalid class name */
    class AnonymousClass2 implements AdobeCallbackWithError<List<VisitorID>> {
        final /* synthetic */ MethodChannel.Result val$result;

        AnonymousClass2(MethodChannel.Result result) {
            this.val$result = result;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public void call(List<VisitorID> list) {
            final ArrayList arrayList = new ArrayList();
            Iterator<VisitorID> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(FlutterAEPIdentityDataBridge.mapFromVisitorIdentifier(it.next()));
            }
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPIdentityPlugin$2$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    result.success(arrayList);
                }
            });
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void fail(final AdobeError adobeError) {
            if (adobeError == null) {
                adobeError = AdobeError.UNEXPECTED_ERROR;
            }
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPIdentityPlugin$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MethodChannel.Result result2 = result;
                    AdobeError adobeError2 = adobeError;
                    result2.error(Integer.toString(adobeError2.getErrorCode()), "getIdentifiers - Failed to retrieve Identifiers", adobeError2.getErrorName());
                }
            });
        }
    }

    private void handleGetIdentifiers(MethodChannel.Result result) {
        Identity.getIdentifiers(new AnonymousClass2(result));
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPIdentityPlugin$3, reason: invalid class name */
    class AnonymousClass3 implements AdobeCallbackWithError<String> {
        final /* synthetic */ MethodChannel.Result val$result;

        AnonymousClass3(MethodChannel.Result result) {
            this.val$result = result;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public void call(final String str) {
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPIdentityPlugin$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    result.success(str);
                }
            });
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void fail(final AdobeError adobeError) {
            if (adobeError == null) {
                adobeError = AdobeError.UNEXPECTED_ERROR;
            }
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPIdentityPlugin$3$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MethodChannel.Result result2 = result;
                    AdobeError adobeError2 = adobeError;
                    result2.error(Integer.toString(adobeError2.getErrorCode()), "getExperienceCloudId - Failed to retrieve Experience Cloud Id", adobeError2.getErrorName());
                }
            });
        }
    }

    private void handleGetExperienceCloudId(MethodChannel.Result result) {
        Identity.getExperienceCloudId(new AnonymousClass3(result));
    }

    private void handleSyncIdentifier(Object obj) {
        if (!(obj instanceof Map)) {
            Log.e(this.TAG, "Sync identifier failed because arguments were invalid");
            return;
        }
        Map map = (Map) obj;
        if (!(map.get("identifierType") instanceof String) || !(map.get("identifier") instanceof String) || !(map.get("authState") instanceof String)) {
            Log.e(this.TAG, "Sync identifier failed because arguments were invalid");
        } else {
            Identity.syncIdentifier((String) map.get("identifierType"), (String) map.get("identifier"), FlutterAEPIdentityDataBridge.authenticationStateFromString((String) map.get("authState")));
        }
    }

    private void handleSyncIdentifiers(Object obj) {
        if (!(obj instanceof Map)) {
            Log.e(this.TAG, "Sync identifiers failed because arguments were invalid");
        } else {
            Identity.syncIdentifiers((Map) obj);
        }
    }

    private void handleSyncIdentifiersWithAuthState(Object obj) {
        if (!(obj instanceof Map)) {
            Log.e(this.TAG, "Sync identifiers failed because arguments were invalid");
            return;
        }
        Map map = (Map) obj;
        if (!(map.get("identifiers") instanceof Map) && !(map.get("authState") instanceof String)) {
            Log.e(this.TAG, "Sync identifier failed because arguments were invalid");
        } else {
            Identity.syncIdentifiers((Map) map.get("identifiers"), FlutterAEPIdentityDataBridge.authenticationStateFromString((String) map.get("authState")));
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPIdentityPlugin$4, reason: invalid class name */
    class AnonymousClass4 implements AdobeCallbackWithError<String> {
        final /* synthetic */ MethodChannel.Result val$result;

        AnonymousClass4(MethodChannel.Result result) {
            this.val$result = result;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public void call(final String str) {
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPIdentityPlugin$4$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    result.success(str);
                }
            });
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void fail(final AdobeError adobeError) {
            if (adobeError == null) {
                adobeError = AdobeError.UNEXPECTED_ERROR;
            }
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPIdentityPlugin$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MethodChannel.Result result2 = result;
                    AdobeError adobeError2 = adobeError;
                    result2.error(Integer.toString(adobeError2.getErrorCode()), "getUrlVariables - failed to retrieve the URL variables", adobeError2.getErrorName());
                }
            });
        }
    }

    private void handleUrlVariables(MethodChannel.Result result) {
        Identity.getUrlVariables(new AnonymousClass4(result));
    }
}
