package jp.tokyodisneyresort.portalapp.ui.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TpsWebView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\tB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebView;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebView$c;", "a", "Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebView$c;", "getJsListener", "()Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebView$c;", "setJsListener", "(Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebView$c;)V", "jsListener", "b", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class TpsWebView extends WebView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private c jsListener;

    /* JADX INFO: compiled from: TpsWebView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebView$a;", "", "", "code", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "d", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public enum a {
        CANCEL("0"),
        SERVER_TIMEOUT("1"),
        SERVER_MAINTENANCE("2"),
        SERVER_STOP("3");

        private static final /* synthetic */ Ea.a g = Ea.b.a(a());

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String code;

        a(String str) {
            this.code = str;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCode() {
            return this.code;
        }
    }

    /* JADX INFO: compiled from: TpsWebView.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0006J7\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u0006J\u000f\u0010\u001b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u0006J\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\nH\u0007¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\u0004H\u0007¢\u0006\u0004\b#\u0010\u0006¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebView$b;", "", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebView;)V", "Lza/G;", "showBarcodeScanner", "()V", "", "codeType", "", "", "ids", "productNames", "showMap", "(I[Ljava/lang/String;[Ljava/lang/String;)V", "showLogin", "requestLoginStatus", "requestLocation", "showTicketSelection", "cid", "ticketNo", "payment", "settlementAmount", "settlementDate", "onResultsInfoReceived", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "requestCommonInfo", "showCreditCardEdit", "showAddressEdit", "requestRefreshToken", "message", "url", "requestShare", "(Ljava/lang/String;Ljava/lang/String;)V", "showQRCodeScanner", "requestAccessToken", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b {
        public b() {
        }

        @JavascriptInterface
        public final void onResultsInfoReceived(String cid, String ticketNo, int payment, int settlementAmount, String settlementDate) {
            C1346t.f(cid, "cid");
            C1346t.f(ticketNo, "ticketNo");
            C1346t.f(settlementDate, "settlementDate");
            c jsListener = TpsWebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.T0(cid, ticketNo, payment, settlementAmount, settlementDate);
            }
        }

        @JavascriptInterface
        public final void requestAccessToken() {
            c jsListener = TpsWebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.a();
            }
        }

        @JavascriptInterface
        public final void requestCommonInfo() {
            c jsListener = TpsWebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.C();
            }
        }

        @JavascriptInterface
        public final void requestLocation() {
            c jsListener = TpsWebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.e();
            }
        }

        @JavascriptInterface
        public final void requestLoginStatus() {
            c jsListener = TpsWebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.s0();
            }
        }

        @JavascriptInterface
        public final void requestRefreshToken() {
            c jsListener = TpsWebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.t();
            }
        }

        @JavascriptInterface
        public final void requestShare(String message, String url) {
            C1346t.f(message, "message");
            C1346t.f(url, "url");
            c jsListener = TpsWebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.p0(message, url);
            }
        }

        @JavascriptInterface
        public final void showAddressEdit() {
            c jsListener = TpsWebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.V();
            }
        }

        @JavascriptInterface
        public final void showBarcodeScanner() {
            c jsListener = TpsWebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.u0();
            }
        }

        @JavascriptInterface
        public final void showCreditCardEdit() {
            c jsListener = TpsWebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.c();
            }
        }

        @JavascriptInterface
        public final void showLogin() {
            c jsListener = TpsWebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.H();
            }
        }

        @JavascriptInterface
        public final void showMap(int codeType, String[] ids, String[] productNames) {
            C1346t.f(ids, "ids");
            C1346t.f(productNames, "productNames");
            c jsListener = TpsWebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.Z(codeType, ids, productNames);
            }
        }

        @JavascriptInterface
        public final void showQRCodeScanner() {
            c jsListener = TpsWebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.F0();
            }
        }

        @JavascriptInterface
        public final void showTicketSelection() {
            c jsListener = TpsWebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.n();
            }
        }
    }

    /* JADX INFO: compiled from: TpsWebView.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u001a\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J3\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0004J7\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\bH&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001b\u0010\u0004J\u001f\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0002H&¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0002H&¢\u0006\u0004\b!\u0010\u0004¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebView$c;", "", "Lza/G;", "u0", "()V", "", "codeType", "", "", "locationCodes", "productNames", "Z", "(I[Ljava/lang/String;[Ljava/lang/String;)V", "H", "s0", "e", "n", "cid", "ticketNo", "payment", "settlementAmount", "settlementDate", "T0", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "C", "c", "V", "t", "message", "url", "p0", "(Ljava/lang/String;Ljava/lang/String;)V", "F0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public interface c {
        void C();

        void F0();

        void H();

        void T0(String cid, String ticketNo, int payment, int settlementAmount, String settlementDate);

        void V();

        void Z(int codeType, String[] locationCodes, String[] productNames);

        void a();

        void c();

        void e();

        void n();

        void p0(String message, String url);

        void s0();

        void t();

        void u0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TpsWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        addJavascriptInterface(new b(), "nativeIF");
    }

    public final c getJsListener() {
        return this.jsListener;
    }

    public final void setJsListener(c cVar) {
        this.jsListener = cVar;
    }
}
