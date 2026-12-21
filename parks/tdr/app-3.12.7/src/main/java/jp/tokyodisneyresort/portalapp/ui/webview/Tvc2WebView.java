package jp.tokyodisneyresort.portalapp.ui.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: Tvc2WebView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0003\t\u0010\u0011B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$c;", "a", "Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$c;", "getJsListener", "()Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$c;", "setJsListener", "(Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$c;)V", "jsListener", "c", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tvc2WebView extends WebView {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private c jsListener;

    /* JADX INFO: compiled from: Tvc2WebView.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\bJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$a;", "", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView;)V", "", "receiptNo", "Lza/G;", "showNewReservation", "(Ljava/lang/String;)V", "didCancel", "()V", "didChangeTicket", "didSignedUp", "logout", "url", "openOtherWebViewWithSession", "requestAuth", "()Lza/G;", "requestAccessToken", "type", "sendReceiptNo", "(Ljava/lang/String;Ljava/lang/String;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a {
        public a() {
        }

        @JavascriptInterface
        public final void didCancel() {
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.N();
            }
        }

        @JavascriptInterface
        public final void didChangeTicket(String receiptNo) {
            C4448t.f(receiptNo, "receiptNo");
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.y(receiptNo);
            }
        }

        @JavascriptInterface
        public final void didSignedUp() {
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.C();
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
            C4448t.f(url, "url");
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.l0(url);
            }
        }

        @JavascriptInterface
        public final G requestAccessToken() {
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener == null) {
                return null;
            }
            jsListener.a();
            return G.f62060a;
        }

        @JavascriptInterface
        public final G requestAuth() {
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener == null) {
                return null;
            }
            jsListener.t();
            return G.f62060a;
        }

        @JavascriptInterface
        public final void sendReceiptNo(String receiptNo, String type) {
            b bVar;
            c jsListener;
            C4448t.f(receiptNo, "receiptNo");
            C4448t.f(type, "type");
            b[] bVarArrValues = b.values();
            int length = bVarArrValues.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    bVar = null;
                    break;
                }
                bVar = bVarArrValues[i10];
                if (C4448t.a(bVar.getValue(), type)) {
                    break;
                } else {
                    i10++;
                }
            }
            if (bVar == null || (jsListener = Tvc2WebView.this.getJsListener()) == null) {
                return;
            }
            jsListener.j(receiptNo, bVar);
        }

        @JavascriptInterface
        public final void showNewReservation(String receiptNo) {
            C4448t.f(receiptNo, "receiptNo");
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.e0(receiptNo);
            }
        }

        @JavascriptInterface
        public final void didCancel(String receiptNo) {
            C4448t.f(receiptNo, "receiptNo");
            c jsListener = Tvc2WebView.this.getJsListener();
            if (jsListener != null) {
                jsListener.D(receiptNo);
            }
        }
    }

    /* JADX INFO: compiled from: Tvc2WebView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$b;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum b {
        PURCHASE("0"),
        CHANGE("1"),
        CANCEL("2");


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ Ea.a f46752f = Ea.b.a(a());

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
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
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\tJ\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\tJ\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$c;", "", "", "receiptNo", "Lza/G;", "e0", "(Ljava/lang/String;)V", "y", "N", "()V", "D", "C", "b", "url", "l0", "t", "a", "Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$b;", "type", "j", "(Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/ui/webview/Tvc2WebView$b;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface c {
        void C();

        void D(String receiptNo);

        void N();

        void a();

        void b();

        void e0(String receiptNo);

        void j(String receiptNo, b type);

        void l0(String url);

        void t();

        void y(String receiptNo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tvc2WebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4448t.f(context, "context");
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
