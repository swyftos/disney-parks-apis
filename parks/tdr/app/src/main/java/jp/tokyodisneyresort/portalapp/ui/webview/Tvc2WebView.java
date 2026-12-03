package jp.tokyodisneyresort.portalapp.ui.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: Tvc2WebView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0003\t\u0010\u0011B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$c;", "a", "Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$c;", "getJsListener", "()Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$c;", "setJsListener", "(Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$c;)V", "jsListener", "c", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class Tvc2WebView extends WebView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private c jsListener;

    /* JADX INFO: compiled from: Tvc2WebView.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\bJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$a;", "", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView;)V", "", "receiptNo", "Lza/G;", "showNewReservation", "(Ljava/lang/String;)V", "didCancel", "()V", "didChangeTicket", "didSignedUp", "logout", "url", "openOtherWebViewWithSession", "requestAuth", "()Lza/G;", "requestAccessToken", "type", "sendReceiptNo", "(Ljava/lang/String;Ljava/lang/String;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class a {
        public a() {
        }

        @JavascriptInterface
        public final void didCancel() {
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.Q();
            }
        }

        @JavascriptInterface
        public final void didChangeTicket(String receiptNo) {
            C1346t.f(receiptNo, "receiptNo");
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.x(receiptNo);
            }
        }

        @JavascriptInterface
        public final void didSignedUp() {
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.A();
            }
        }

        @JavascriptInterface
        public final void logout() {
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.b();
            }
        }

        @JavascriptInterface
        public final void openOtherWebViewWithSession(String url) {
            C1346t.f(url, "url");
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.i0(url);
            }
        }

        @JavascriptInterface
        public final G requestAccessToken() {
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener == null) {
                return null;
            }
            jsListener.a();
            return G.a;
        }

        @JavascriptInterface
        public final G requestAuth() {
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener == null) {
                return null;
            }
            jsListener.s();
            return G.a;
        }

        @JavascriptInterface
        public final void sendReceiptNo(String receiptNo, String type) {
            b bVar;
            c jsListener;
            C1346t.f(receiptNo, "receiptNo");
            C1346t.f(type, "type");
            b[] bVarArrValues = b.values();
            int length = bVarArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    bVar = null;
                    break;
                }
                bVar = bVarArrValues[i];
                if (C1346t.a(bVar.getValue(), type)) {
                    break;
                } else {
                    i++;
                }
            }
            if (bVar == null || (jsListener = Tvc2WebView.this.getJsListener()) == null) {
                return;
            }
            jsListener.i(receiptNo, bVar);
        }

        @JavascriptInterface
        public final void showNewReservation(String receiptNo) {
            C1346t.f(receiptNo, "receiptNo");
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.c0(receiptNo);
            }
        }

        @JavascriptInterface
        public final void didCancel(String receiptNo) {
            C1346t.f(receiptNo, "receiptNo");
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.B(receiptNo);
            }
        }
    }

    /* JADX INFO: compiled from: Tvc2WebView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$b;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public enum b {
        PURCHASE("0"),
        CHANGE("1"),
        CANCEL("2");

        private static final /* synthetic */ Ea.a f = Ea.b.a(a());

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String value;

        b(String str) {
            this.value = str;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: Tvc2WebView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\tJ\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\tJ\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$c;", "", "", "receiptNo", "Lza/G;", "c0", "(Ljava/lang/String;)V", "x", "Q", "()V", "B", "A", "b", "url", "i0", "s", "a", "Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$b;", "type", "i", "(Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$b;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public interface c {
        void A();

        void B(String receiptNo);

        void Q();

        void a();

        void b();

        void c0(String receiptNo);

        void i(String receiptNo, b type);

        void i0(String url);

        void s();

        void x(String receiptNo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tvc2WebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        addJavascriptInterface(new a(), "nativeIF");
        getSettings().setUserAgentString(getSettings().getUserAgentString() + " TDRApp");
    }

    public final c getJsListener() {
        return this.jsListener;
    }

    public final void setJsListener(c cVar) {
        this.jsListener = cVar;
    }
}
