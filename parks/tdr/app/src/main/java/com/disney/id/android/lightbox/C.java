package com.disney.id.android.lightbox;

import V3.C0717d;
import android.webkit.JavascriptInterface;
import com.disney.id.android.Guest;
import com.disney.id.android.NewslettersResult;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONException;

/* JADX INFO: compiled from: WebViewBridgeV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0019\u0010\nJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u001b\u0010\u0014J\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b \u0010\u0014J\u0017\u0010!\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b!\u0010\u0014J\u0017\u0010\"\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\"\u0010\u0014J\u000f\u0010#\u001a\u00020\bH\u0007¢\u0006\u0004\b#\u0010\nJ\u001f\u0010&\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u001cH\u0007¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b(\u0010\u0014J\u001f\u0010+\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0012H\u0007¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\bH\u0007¢\u0006\u0004\b-\u0010\nJ\u000f\u0010.\u001a\u00020\bH\u0007¢\u0006\u0004\b.\u0010\nJ\u000f\u0010/\u001a\u00020\bH\u0007¢\u0006\u0004\b/\u0010\nJ\u000f\u00100\u001a\u00020\bH\u0007¢\u0006\u0004\b0\u0010\nJ\u0017\u00102\u001a\u00020\b2\u0006\u00101\u001a\u00020\u0012H\u0007¢\u0006\u0004\b2\u0010\u0014J\u0017\u00103\u001a\u00020\b2\u0006\u00101\u001a\u00020\u0012H\u0007¢\u0006\u0004\b3\u0010\u0014J\u000f\u00104\u001a\u00020\bH\u0007¢\u0006\u0004\b4\u0010\nJ\u0017\u00104\u001a\u00020\b2\u0006\u00101\u001a\u00020\u0012H\u0007¢\u0006\u0004\b4\u0010\u0014J\u0017\u00105\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0007¢\u0006\u0004\b5\u0010\u0014R\"\u0010=\u001a\u0002068\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010D\u001a\u00020>8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u000f\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010L\u001a\u00020\u00128\u0016X\u0096D¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\b7\u0010KR\u0014\u0010O\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010NR\u0014\u0010R\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010NR\u0014\u0010T\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010NR\u0014\u0010V\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010NR$\u0010[\u001a\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010X\u0018\u00010W8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0016\u0010^\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010K¨\u0006_"}, d2 = {"Lcom/disney/id/android/lightbox/C;", "Lcom/disney/id/android/lightbox/B;", "Lcom/disney/id/android/lightbox/k;", "webView", "Lcom/disney/id/android/lightbox/f;", "javascriptExecutor", "<init>", "(Lcom/disney/id/android/lightbox/k;Lcom/disney/id/android/lightbox/f;)V", "Lza/G;", "i", "()V", "Lcom/disney/id/android/lightbox/k$b;", "page", "Lb4/k;", "event", "b", "(Lcom/disney/id/android/lightbox/k$b;Lb4/k;)V", "g", "", "f", "(Ljava/lang/String;)V", "Lcom/disney/id/android/NewslettersResult;", "newslettersResult", "e", "(Lcom/disney/id/android/NewslettersResult;)V", "bridgeReady", "jsonBody", "getConfig", "", "show", "showLoader", "(Z)V", "getData", "setData", "clearData", "close", "showCloseButton", "stopCloseEvent", "showCloseShouldPreventBackButtonAction", "(ZZ)V", "sendLogs", "url", "options", "openUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "logout", "loginSuccess", "reauthSuccess", "createSuccess", Guest.DATA, "updateSuccess", "optInSuccess", "emailVerificationComplete", "fingerprint", "LY3/a;", "a", "LY3/a;", "getLogger$OneID_release", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "Lb4/n;", "Lb4/n;", "getTracker$OneID_release", "()Lb4/n;", "setTracker$OneID_release", "(Lb4/n;)V", "tracker", "Lcom/disney/id/android/lightbox/WebToNativeBridgeBase;", "c", "Lcom/disney/id/android/lightbox/WebToNativeBridgeBase;", "baseBridge", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "useVersion", "m", "()Z", "successful", "n", "accountCreated", "accountDeleted", "h", "didReauth", "k", "didLogout", "", "", "l", "()Ljava/util/Map;", "updateProfileDelta", "j", "()Lcom/disney/id/android/NewslettersResult;", "emailVerificationErrorCode", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class C implements B {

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

    public C(k kVar, f fVar) {
        kotlin.jvm.internal.t.f(kVar, "webView");
        kotlin.jvm.internal.t.f(fVar, "javascriptExecutor");
        C0717d.a().h(this);
        this.baseBridge = new WebToNativeBridgeBase(kVar, fVar);
        this.useVersion = "v2";
    }

    @Override // com.disney.id.android.lightbox.B
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getUseVersion() {
        return this.useVersion;
    }

    @Override // com.disney.id.android.lightbox.B
    public void b(k.b page, b4.k event) throws JSONException {
        kotlin.jvm.internal.t.f(page, "page");
        this.baseBridge.V(page, event, "correlationId", "conversationId", getUseVersion());
    }

    @JavascriptInterface
    public final void bridgeReady() {
        this.baseBridge.j();
    }

    @Override // com.disney.id.android.lightbox.B
    public boolean c() {
        return this.baseBridge.q();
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

    @JavascriptInterface
    public final void createSuccess() {
        this.baseBridge.o();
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

    @JavascriptInterface
    public final void emailVerificationComplete() {
        this.baseBridge.p(null);
    }

    @Override // com.disney.id.android.lightbox.B
    public void f(String event) {
        kotlin.jvm.internal.t.f(event, "event");
        this.baseBridge.g(event);
    }

    @JavascriptInterface
    public final void fingerprint(String jsonBody) {
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        this.baseBridge.h(jsonBody, "touchid_state");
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
    public final void loginSuccess() {
        this.baseBridge.I();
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

    @JavascriptInterface
    public final void openUrl(String url, String options) {
        kotlin.jvm.internal.t.f(url, "url");
        kotlin.jvm.internal.t.f(options, "options");
        this.baseBridge.K(url, options);
    }

    @JavascriptInterface
    public final void optInSuccess(String data) {
        kotlin.jvm.internal.t.f(data, Guest.DATA);
        this.baseBridge.M(data);
    }

    @JavascriptInterface
    public final void reauthSuccess() {
        this.baseBridge.N();
    }

    @JavascriptInterface
    public final void sendLogs(String jsonBody) {
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        this.baseBridge.O(jsonBody, "correlation_id", "conversation_id");
    }

    @JavascriptInterface
    public final void setData(String jsonBody) {
        kotlin.jvm.internal.t.f(jsonBody, "jsonBody");
        this.baseBridge.R(jsonBody);
    }

    @JavascriptInterface
    public final void showCloseShouldPreventBackButtonAction(boolean showCloseButton, boolean stopCloseEvent) {
        this.baseBridge.P(showCloseButton, stopCloseEvent);
    }

    @JavascriptInterface
    public final void showLoader(boolean show) {
        this.baseBridge.T(show);
    }

    @JavascriptInterface
    public final void updateSuccess(String data) {
        kotlin.jvm.internal.t.f(data, Guest.DATA);
        WebToNativeBridgeBase.b0(this.baseBridge, data, false, 2, null);
    }

    @JavascriptInterface
    public final void emailVerificationComplete(String data) {
        kotlin.jvm.internal.t.f(data, Guest.DATA);
        this.baseBridge.p(data);
    }
}
