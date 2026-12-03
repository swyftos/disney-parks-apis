package com.disney.id.android.lightbox;

import V3.C0717d;
import android.webkit.JavascriptInterface;
import com.disney.id.android.Guest;
import com.disney.id.android.NewslettersResult;
import com.disney.id.android.tracker.TrackerEventKey;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONException;
import za.G;

/* JADX INFO: compiled from: WebViewBridgeV4.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u00013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0019\u0010\nJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u001b\u0010\u0014J\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b \u0010\u0014J\u0017\u0010!\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b!\u0010\u0014J\u0017\u0010\"\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\"\u0010\u0014J\u000f\u0010#\u001a\u00020\bH\u0007¢\u0006\u0004\b#\u0010\nJ\u001f\u0010&\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u001cH\u0007¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b(\u0010\u0014J\u001f\u0010+\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0012H\u0007¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\bH\u0007¢\u0006\u0004\b-\u0010\nJ\u0017\u0010.\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b.\u0010\u0014J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0012H\u0007¢\u0006\u0004\b0\u0010\u0014J\u0017\u00101\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b1\u0010\u0014R\"\u00109\u001a\u0002028\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010@\u001a\u00020:8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u000f\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010H\u001a\u00020\u00128\u0016X\u0096D¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b3\u0010GR\u0014\u0010K\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010JR\u0014\u0010N\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010JR\u0014\u0010P\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010JR\u0014\u0010R\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010JR$\u0010W\u001a\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010T\u0018\u00010S8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0016\u0010Z\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010G¨\u0006["}, d2 = {"Lcom/disney/id/android/lightbox/WebViewBridgeV4;", "Lcom/disney/id/android/lightbox/B;", "Lcom/disney/id/android/lightbox/k;", "webView", "Lcom/disney/id/android/lightbox/f;", "javascriptExecutor", "<init>", "(Lcom/disney/id/android/lightbox/k;Lcom/disney/id/android/lightbox/f;)V", "Lza/G;", "i", "()V", "Lcom/disney/id/android/lightbox/k$b;", "page", "Lb4/k;", "event", "b", "(Lcom/disney/id/android/lightbox/k$b;Lb4/k;)V", "g", "", "f", "(Ljava/lang/String;)V", "Lcom/disney/id/android/NewslettersResult;", "newslettersResult", "e", "(Lcom/disney/id/android/NewslettersResult;)V", "bridgeReady", "jsonBody", "getConfig", "", "show", "showLoader", "(Z)V", "getData", "setData", "clearData", "close", "showCloseButton", "stopCloseEvent", "setCloseBehavior", "(ZZ)V", "sendLogs", "url", "options", "openUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "logout", "biometricCheck", Guest.DATA, "pageReady", "fireEvent", "LY3/a;", "a", "LY3/a;", "o", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "Lb4/n;", "Lb4/n;", "p", "()Lb4/n;", "setTracker$OneID_release", "(Lb4/n;)V", "tracker", "Lcom/disney/id/android/lightbox/WebToNativeBridgeBase;", "c", "Lcom/disney/id/android/lightbox/WebToNativeBridgeBase;", "baseBridge", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "useVersion", "m", "()Z", "successful", "n", "accountCreated", "accountDeleted", "h", "didReauth", "k", "didLogout", "", "", "l", "()Ljava/util/Map;", "updateProfileDelta", "j", "()Lcom/disney/id/android/NewslettersResult;", "emailVerificationErrorCode", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class WebViewBridgeV4 implements B {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f16401f = WebViewBridgeV4.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y3.a logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public b4.n tracker;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final WebToNativeBridgeBase baseBridge;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String useVersion;

    public WebViewBridgeV4(k kVar, f fVar) {
        kotlin.jvm.internal.t.f(kVar, "webView");
        kotlin.jvm.internal.t.f(fVar, "javascriptExecutor");
        C0717d.a().u(this);
        this.baseBridge = new WebToNativeBridgeBase(kVar, fVar);
        this.useVersion = "v4";
    }

    @Override // com.disney.id.android.lightbox.B
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getUseVersion() {
        return this.useVersion;
    }

    @Override // com.disney.id.android.lightbox.B
    public void b(k.b page, b4.k event) throws JSONException {
        kotlin.jvm.internal.t.f(page, "page");
        this.baseBridge.V(page, event, "conversationId", "transactionId", getUseVersion());
    }

    @JavascriptInterface
    public final void biometricCheck(String jsonBody) {
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        this.baseBridge.k();
        this.baseBridge.h(jsonBody, "state");
    }

    @JavascriptInterface
    public final void bridgeReady() {
        this.baseBridge.j();
    }

    @Override // com.disney.id.android.lightbox.B
    public boolean c() {
        return this.baseBridge.getAccountDeleted();
    }

    @JavascriptInterface
    public final void clearData(String jsonBody) {
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        this.baseBridge.l(jsonBody);
    }

    @JavascriptInterface
    public final void close() {
        this.baseBridge.n();
    }

    @Override // com.disney.id.android.lightbox.B
    public String d() {
        return this.baseBridge.getEmailVerificationErrorCode();
    }

    @Override // com.disney.id.android.lightbox.B
    public void e(NewslettersResult newslettersResult) {
        kotlin.jvm.internal.t.f(newslettersResult, "newslettersResult");
        this.baseBridge.S(newslettersResult);
    }

    @Override // com.disney.id.android.lightbox.B
    public void f(String event) {
        kotlin.jvm.internal.t.f(event, "event");
        this.baseBridge.g(event);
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
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        Y3.a aVarO = o();
        String str = f16401f;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarO, str, "JS <- Web // fireEvent // " + jsonBody, null, 4, null);
        String string = null;
        string = null;
        String string2 = null;
        string = null;
        q6.e eVarB = c4.b.Companion.b(c4.b.INSTANCE, false, true, 1, null);
        BridgeEvent bridgeEvent = (BridgeEvent) eVarB.h(jsonBody, BridgeEvent.class);
        String name = bridgeEvent.getName();
        String str2 = "";
        switch (name.hashCode()) {
            case -1742562913:
                if (name.equals("login-success")) {
                    this.baseBridge.I();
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
                        Y3.a aVarO2 = o();
                        kotlin.jvm.internal.t.e(str, "TAG");
                        Y3.a.C0062a.d(aVarO2, str, "Lightbox did not send optIn for " + bridgeEvent.getName(), null, 4, null);
                    } else {
                        str2 = string;
                    }
                    this.baseBridge.M(str2);
                    return;
                }
                break;
            case -1045758247:
                if (name.equals("register-success")) {
                    this.baseBridge.o();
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
                    String strQ = eVarB.q(obj3);
                    if (strQ == null) {
                        Y3.a aVarO3 = o();
                        kotlin.jvm.internal.t.e(str, "TAG");
                        Y3.a.C0062a.d(aVarO3, str, "Lightbox did not send a guest for " + bridgeEvent.getName(), null, 4, null);
                    } else {
                        str2 = strQ;
                    }
                    this.baseBridge.a0(str2, zBooleanValue);
                    return;
                }
                break;
            case -480435230:
                if (name.equals("email-verification-success")) {
                    Map<String, Object> data4 = bridgeEvent.getData();
                    if (data4 != null && (obj2 = data4.get("status")) != null) {
                        string2 = obj2.toString();
                    }
                    this.baseBridge.p(string2);
                    return;
                }
                break;
            case 1705587345:
                if (name.equals("reauth-success")) {
                    this.baseBridge.N();
                    return;
                }
                break;
        }
        Y3.a aVarO4 = o();
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.c(aVarO4, str, "Lightbox sent an unrecognized event // " + bridgeEvent, null, 4, null);
    }

    @Override // com.disney.id.android.lightbox.B
    public void g() {
        this.baseBridge.m();
    }

    @JavascriptInterface
    public final void getConfig(String jsonBody) {
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        this.baseBridge.u(jsonBody);
    }

    @JavascriptInterface
    public final void getData(String jsonBody) {
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        this.baseBridge.v(jsonBody);
    }

    @Override // com.disney.id.android.lightbox.B
    public boolean h() {
        return this.baseBridge.x();
    }

    @Override // com.disney.id.android.lightbox.B
    public void i() {
        this.baseBridge.i();
    }

    @Override // com.disney.id.android.lightbox.B
    public NewslettersResult j() {
        return this.baseBridge.getNewslettersResult();
    }

    @Override // com.disney.id.android.lightbox.B
    public boolean k() {
        return this.baseBridge.w();
    }

    @Override // com.disney.id.android.lightbox.B
    public Map<String, Object> l() {
        return this.baseBridge.H();
    }

    @JavascriptInterface
    public final void logout() {
        this.baseBridge.J();
    }

    @Override // com.disney.id.android.lightbox.B
    public boolean m() {
        return this.baseBridge.E();
    }

    @Override // com.disney.id.android.lightbox.B
    public boolean n() {
        return this.baseBridge.q();
    }

    public final Y3.a o() {
        Y3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.t.w("logger");
        return null;
    }

    @JavascriptInterface
    public final void openUrl(String url, String options) {
        kotlin.jvm.internal.t.f(url, "url");
        kotlin.jvm.internal.t.f(options, "options");
        this.baseBridge.K(url, options);
    }

    public final b4.n p() {
        b4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        kotlin.jvm.internal.t.w("tracker");
        return null;
    }

    @JavascriptInterface
    public final void pageReady(String data) {
        Map map;
        G g5;
        kotlin.jvm.internal.t.f(data, Guest.DATA);
        Y3.a aVarO = o();
        String str = f16401f;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(aVarO, str, "JS <- Web // pageReady // " + data, null, 4, null);
        G g6 = null;
        try {
            map = (Map) this.baseBridge.getGson().i(data, new TypeToken<HashMap<String, Object>>() { // from class: com.disney.id.android.lightbox.WebViewBridgeV4$pageReady$logJSON$1
            }.getType());
        } catch (JsonSyntaxException e5) {
            Y3.a aVarO2 = o();
            String str2 = f16401f;
            kotlin.jvm.internal.t.e(str2, "TAG");
            aVarO2.e(str2, "Web sent invalid JSON for pageReady // " + data, e5);
            map = null;
        }
        Object obj = map != null ? map.get("conversation_id") : null;
        String str3 = obj instanceof String ? (String) obj : null;
        if (str3 == null) {
            Y3.a aVarO3 = o();
            String str4 = f16401f;
            kotlin.jvm.internal.t.e(str4, "TAG");
            Y3.a.C0062a.a(aVarO3, str4, "Conversation id in pageReady json is null", null, 4, null);
        }
        TrackerEventKey trackerEventKeyJ = str3 != null ? p().j(str3, "api:launch:") : null;
        if (trackerEventKeyJ != null) {
            this.baseBridge.k();
            b4.n.a.a(p(), trackerEventKeyJ, false, null, null, null, false, 62, null);
            g5 = G.a;
        } else {
            g5 = null;
        }
        if (g5 == null) {
            Y3.a aVarO4 = o();
            String str5 = f16401f;
            kotlin.jvm.internal.t.e(str5, "TAG");
            Y3.a.C0062a.a(aVarO4, str5, "There was not a matching api:launch:* event for the conversation id", null, 4, null);
        }
        TrackerEventKey trackerEventKeyJ2 = str3 != null ? p().j(str3, "event:launch:") : null;
        if (trackerEventKeyJ2 != null) {
            this.baseBridge.k();
            b4.n.a.a(p(), trackerEventKeyJ2, false, null, null, null, false, 62, null);
            g6 = G.a;
        }
        if (g6 == null) {
            Y3.a aVarO5 = o();
            String str6 = f16401f;
            kotlin.jvm.internal.t.e(str6, "TAG");
            Y3.a.C0062a.a(aVarO5, str6, "There was not a matching event:launch:* event for the conversation id", null, 4, null);
        }
    }

    @JavascriptInterface
    public final void sendLogs(String jsonBody) {
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        this.baseBridge.O(jsonBody, "conversation_id", "transaction_id");
    }

    @JavascriptInterface
    public final void setCloseBehavior(boolean showCloseButton, boolean stopCloseEvent) {
        this.baseBridge.P(showCloseButton, stopCloseEvent);
    }

    @JavascriptInterface
    public final void setData(String jsonBody) {
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        this.baseBridge.R(jsonBody);
    }

    @JavascriptInterface
    public final void showLoader(boolean show) {
        this.baseBridge.T(show);
    }
}
