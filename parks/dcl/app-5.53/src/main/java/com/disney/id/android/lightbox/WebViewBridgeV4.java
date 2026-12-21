package com.disney.id.android.lightbox;

import android.webkit.JavascriptInterface;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.id.android.NewslettersResult;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import com.disney.id.android.utils.GsonUtils;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: compiled from: WebViewBridgeV4.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\t\b\u0000\u0018\u0000 [2\u00020\u0001:\u0001[B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0019\u0010\nJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u001b\u0010\u0014J\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b \u0010\u0014J\u0017\u0010!\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b!\u0010\u0014J\u0017\u0010\"\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\"\u0010\u0014J\u000f\u0010#\u001a\u00020\bH\u0007¢\u0006\u0004\b#\u0010\nJ\u001f\u0010&\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u001cH\u0007¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b(\u0010\u0014J\u001f\u0010+\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0012H\u0007¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\bH\u0007¢\u0006\u0004\b-\u0010\nJ\u0017\u0010.\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b.\u0010\u0014J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0012H\u0007¢\u0006\u0004\b0\u0010\u0014J\u0017\u00101\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b1\u0010\u0014R\"\u00103\u001a\u0002028\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010C\u001a\u00020\u00128\u0016X\u0096D¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010K\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010HR\u0014\u0010M\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010HR\u0014\u0010O\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010HR\u0014\u0010Q\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010HR$\u0010V\u001a\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010S\u0018\u00010R8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0016\u0010Z\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010F¨\u0006\\"}, d2 = {"Lcom/disney/id/android/lightbox/WebViewBridgeV4;", "Lcom/disney/id/android/lightbox/WebViewBridge;", "Lcom/disney/id/android/lightbox/LightboxWebView;", "webView", "Lcom/disney/id/android/lightbox/JavascriptExecutor;", "javascriptExecutor", "<init>", "(Lcom/disney/id/android/lightbox/LightboxWebView;Lcom/disney/id/android/lightbox/JavascriptExecutor;)V", "", "bridgeInjected", "()V", "Lcom/disney/id/android/lightbox/LightboxWebView$LightboxPage;", "page", "Lcom/disney/id/android/tracker/OneIDTrackerEvent;", "event", "showPage", "(Lcom/disney/id/android/lightbox/LightboxWebView$LightboxPage;Lcom/disney/id/android/tracker/OneIDTrackerEvent;)V", "clearLightboxEvents", "", "addLightboxEvent", "(Ljava/lang/String;)V", "Lcom/disney/id/android/NewslettersResult;", "newslettersResult", "setNewslettersResult", "(Lcom/disney/id/android/NewslettersResult;)V", "bridgeReady", "jsonBody", "getConfig", "", "show", "showLoader", "(Z)V", "getData", "setData", "clearData", "close", "showCloseButton", "stopCloseEvent", "setCloseBehavior", "(ZZ)V", "sendLogs", Constants.BRAZE_WEBVIEW_URL_EXTRA, "options", "openUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "logout", "biometricCheck", Guest.DATA, "pageReady", "fireEvent", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/tracker/Tracker;", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "Lcom/disney/id/android/lightbox/WebToNativeBridgeBase;", "baseBridge", "Lcom/disney/id/android/lightbox/WebToNativeBridgeBase;", "bundleVersion", "Ljava/lang/String;", "getBundleVersion", "()Ljava/lang/String;", "getSuccessful", "()Z", "successful", "getAccountCreated", "accountCreated", "getAccountDeleted", "accountDeleted", "getDidReauth", "didReauth", "getDidLogout", "didLogout", "", "", "getUpdateProfileDelta", "()Ljava/util/Map;", "updateProfileDelta", "getNewslettersResult", "()Lcom/disney/id/android/NewslettersResult;", "getEmailVerificationErrorCode", "emailVerificationErrorCode", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class WebViewBridgeV4 implements WebViewBridge {
    private static final String TAG = WebViewBridgeV4.class.getSimpleName();
    private final WebToNativeBridgeBase baseBridge;
    private final String bundleVersion;

    @Inject
    public Logger logger;

    @Inject
    public Tracker tracker;

    public WebViewBridgeV4(LightboxWebView lightboxWebView, JavascriptExecutor javascriptExecutor) {
        Intrinsics.checkNotNullParameter(lightboxWebView, "webView");
        Intrinsics.checkNotNullParameter(javascriptExecutor, "javascriptExecutor");
        OneIDDagger.getComponent().inject(this);
        this.baseBridge = new WebToNativeBridgeBase(lightboxWebView, javascriptExecutor);
        this.bundleVersion = "v4";
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    @Override // com.disney.id.android.lightbox.WebViewBridge
    public boolean getSuccessful() {
        return this.baseBridge.getSuccessful();
    }

    @Override // com.disney.id.android.lightbox.WebViewBridge
    public boolean getAccountCreated() {
        return this.baseBridge.getAccountCreated();
    }

    @Override // com.disney.id.android.lightbox.WebViewBridge
    public boolean getAccountDeleted() {
        return this.baseBridge.getAccountDeleted();
    }

    @Override // com.disney.id.android.lightbox.WebViewBridge
    public String getBundleVersion() {
        return this.bundleVersion;
    }

    @Override // com.disney.id.android.lightbox.WebViewBridge
    public boolean getDidReauth() {
        return this.baseBridge.getDidReauth();
    }

    @Override // com.disney.id.android.lightbox.WebViewBridge
    public boolean getDidLogout() {
        return this.baseBridge.getDidLogout();
    }

    @Override // com.disney.id.android.lightbox.WebViewBridge
    public Map<String, Object> getUpdateProfileDelta() {
        return this.baseBridge.getUpdateProfileDelta();
    }

    @Override // com.disney.id.android.lightbox.WebViewBridge
    public NewslettersResult getNewslettersResult() {
        return this.baseBridge.getNewslettersResult();
    }

    @Override // com.disney.id.android.lightbox.WebViewBridge
    public String getEmailVerificationErrorCode() {
        return this.baseBridge.getEmailVerificationErrorCode();
    }

    @Override // com.disney.id.android.lightbox.WebViewBridge
    public void bridgeInjected() {
        this.baseBridge.bridgeInjected();
    }

    @Override // com.disney.id.android.lightbox.WebViewBridge
    public void showPage(LightboxWebView.LightboxPage page, OneIDTrackerEvent event) throws JSONException {
        Intrinsics.checkNotNullParameter(page, "page");
        this.baseBridge.showPage(page, event, "conversationId", "transactionId", getBundleVersion());
    }

    @Override // com.disney.id.android.lightbox.WebViewBridge
    public void clearLightboxEvents() {
        this.baseBridge.clearLighboxEvents();
    }

    @Override // com.disney.id.android.lightbox.WebViewBridge
    public void addLightboxEvent(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.baseBridge.addLightboxEvent(event);
    }

    @Override // com.disney.id.android.lightbox.WebViewBridge
    public void setNewslettersResult(NewslettersResult newslettersResult) {
        Intrinsics.checkNotNullParameter(newslettersResult, "newslettersResult");
        this.baseBridge.setNewslettersResult(newslettersResult);
    }

    @JavascriptInterface
    public final void bridgeReady() {
        this.baseBridge.bridgeReady();
    }

    @JavascriptInterface
    public final void getConfig(String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        this.baseBridge.getConfig(jsonBody);
    }

    @JavascriptInterface
    public final void showLoader(boolean show) {
        this.baseBridge.showLoader(show);
    }

    @JavascriptInterface
    public final void getData(String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        this.baseBridge.getData(jsonBody);
    }

    @JavascriptInterface
    public final void setData(String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        this.baseBridge.setData(jsonBody);
    }

    @JavascriptInterface
    public final void clearData(String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        this.baseBridge.clearData(jsonBody);
    }

    @JavascriptInterface
    public final void close() {
        this.baseBridge.close();
    }

    @JavascriptInterface
    public final void setCloseBehavior(boolean showCloseButton, boolean stopCloseEvent) {
        this.baseBridge.setCloseBehavior(showCloseButton, stopCloseEvent);
    }

    @JavascriptInterface
    public final void sendLogs(String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        this.baseBridge.sendLogs(jsonBody, "conversation_id", "transaction_id");
    }

    @JavascriptInterface
    public final void openUrl(String url, String options) {
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        Intrinsics.checkNotNullParameter(options, "options");
        this.baseBridge.openUrl(url, options);
    }

    @JavascriptInterface
    public final void logout() {
        this.baseBridge.logout();
    }

    @JavascriptInterface
    public final void biometricCheck(String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        this.baseBridge.cancelLaunchTimer();
        this.baseBridge.biometricCheck(jsonBody, "state");
    }

    @JavascriptInterface
    public final void pageReady(String data) {
        Map map;
        Unit unit;
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // pageReady // " + data, null, 4, null);
        Unit unit2 = null;
        try {
            Gson gson = this.baseBridge.getGson();
            Type type = new TypeToken<HashMap<String, Object>>() { // from class: com.disney.id.android.lightbox.WebViewBridgeV4$pageReady$logJSON$1
            }.getType();
            map = (Map) (gson == null ? gson.fromJson(data, type) : GsonInstrumentation.fromJson(gson, data, type));
        } catch (JsonSyntaxException e) {
            Logger logger$OneID_release2 = getLogger$OneID_release();
            String str2 = TAG;
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            logger$OneID_release2.wtf(str2, "Web sent invalid JSON for pageReady // " + data, e);
            map = null;
        }
        Object obj = map != null ? map.get("conversation_id") : null;
        String str3 = obj instanceof String ? (String) obj : null;
        if (str3 == null) {
            Logger logger$OneID_release3 = getLogger$OneID_release();
            String str4 = TAG;
            Intrinsics.checkNotNullExpressionValue(str4, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release3, str4, "Conversation id in pageReady json is null", null, 4, null);
        }
        TrackerEventKey eventFromConversationIdAndEventType = str3 != null ? getTracker$OneID_release().getEventFromConversationIdAndEventType(str3, "api:launch:") : null;
        if (eventFromConversationIdAndEventType != null) {
            this.baseBridge.cancelLaunchTimer();
            Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), eventFromConversationIdAndEventType, false, null, null, null, false, 62, null);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            Logger logger$OneID_release4 = getLogger$OneID_release();
            String str5 = TAG;
            Intrinsics.checkNotNullExpressionValue(str5, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release4, str5, "There was not a matching api:launch:* event for the conversation id", null, 4, null);
        }
        TrackerEventKey eventFromConversationIdAndEventType2 = str3 != null ? getTracker$OneID_release().getEventFromConversationIdAndEventType(str3, "event:launch:") : null;
        if (eventFromConversationIdAndEventType2 != null) {
            this.baseBridge.cancelLaunchTimer();
            Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), eventFromConversationIdAndEventType2, false, null, null, null, false, 62, null);
            unit2 = Unit.INSTANCE;
        }
        if (unit2 == null) {
            Logger logger$OneID_release5 = getLogger$OneID_release();
            String str6 = TAG;
            Intrinsics.checkNotNullExpressionValue(str6, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release5, str6, "There was not a matching event:launch:* event for the conversation id", null, 4, null);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @JavascriptInterface
    public final void fireEvent(String jsonBody) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // fireEvent // " + jsonBody, null, 4, null);
        Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, true, false, 5, null);
        BridgeEvent bridgeEvent = (BridgeEvent) (gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.fromJson(jsonBody, BridgeEvent.class) : GsonInstrumentation.fromJson(gsonCreateStandardGson$default, jsonBody, BridgeEvent.class));
        String name = bridgeEvent.getName();
        String str2 = "";
        String string = null;
        string = null;
        String string2 = null;
        string = null;
        switch (name.hashCode()) {
            case -1742562913:
                if (name.equals("login-success")) {
                    this.baseBridge.loginSuccess();
                    return;
                }
                break;
            case -1424724676:
                if (name.equals("marketing-opt-in-success")) {
                    Map<String, Object> data = bridgeEvent.getData();
                    if (data != null && (obj = data.get("optIn")) != null) {
                        string = obj.toString();
                    }
                    if (string == null) {
                        Logger logger$OneID_release2 = getLogger$OneID_release();
                        Intrinsics.checkNotNullExpressionValue(str, "TAG");
                        Logger.DefaultImpls.w$default(logger$OneID_release2, str, "Lightbox did not send optIn for " + bridgeEvent.getName(), null, 4, null);
                    } else {
                        str2 = string;
                    }
                    this.baseBridge.optInSuccess(str2);
                    return;
                }
                break;
            case -1045758247:
                if (name.equals("register-success")) {
                    this.baseBridge.createSuccess();
                    return;
                }
                break;
            case -973047077:
                if (name.equals("update-profile-success")) {
                    Map<String, Object> data2 = bridgeEvent.getData();
                    Object obj3 = data2 != null ? data2.get("guest") : null;
                    Map<String, Object> data3 = bridgeEvent.getData();
                    Object obj4 = data3 != null ? data3.get("deleted") : null;
                    Boolean bool = obj4 instanceof Boolean ? (Boolean) obj4 : null;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    String json = gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(obj3) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, obj3);
                    if (json == null) {
                        Logger logger$OneID_release3 = getLogger$OneID_release();
                        Intrinsics.checkNotNullExpressionValue(str, "TAG");
                        Logger.DefaultImpls.w$default(logger$OneID_release3, str, "Lightbox did not send a guest for " + bridgeEvent.getName(), null, 4, null);
                    } else {
                        str2 = json;
                    }
                    this.baseBridge.updateSuccess(str2, zBooleanValue);
                    return;
                }
                break;
            case -480435230:
                if (name.equals("email-verification-success")) {
                    Map<String, Object> data4 = bridgeEvent.getData();
                    if (data4 != null && (obj2 = data4.get("status")) != null) {
                        string2 = obj2.toString();
                    }
                    this.baseBridge.emailVerificationComplete(string2);
                    return;
                }
                break;
            case 1705587345:
                if (name.equals("reauth-success")) {
                    this.baseBridge.reauthSuccess();
                    return;
                }
                break;
        }
        Logger logger$OneID_release4 = getLogger$OneID_release();
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.i$default(logger$OneID_release4, str, "Lightbox sent an unrecognized event // " + bridgeEvent, null, 4, null);
    }
}
