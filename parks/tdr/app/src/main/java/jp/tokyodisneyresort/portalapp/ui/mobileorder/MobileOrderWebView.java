package jp.tokyodisneyresort.portalapp.ui.mobileorder;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: MobileOrderWebView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002\u0010\tB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebView;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebView$a;", "a", "Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebView$a;", "getListener", "()Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebView$a;", "setListener", "(Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebView$a;)V", "listener", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class MobileOrderWebView extends WebView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private a listener;

    /* JADX INFO: compiled from: MobileOrderWebView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004J\u001f\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0005H&¢\u0006\u0004\b\u0015\u0010\bJ\u000f\u0010\u0016\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0004J/\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0005H&¢\u0006\u0004\b\u001b\u0010\bJ\u001f\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H&¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebView$a;", "", "Lza/G;", "y0", "()V", "", "facilityCode", "P", "(Ljava/lang/String;)V", "fullPathUrl", "S", "g", "c", "Q0", "e", "a", "", "canOrder", "X", "(Ljava/lang/String;Z)V", "orderId", "I0", "g0", "hourFrom", "hourTo", "f0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "u", "K0", "(Ljava/lang/String;Ljava/lang/String;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public interface a {
        void I0(String orderId);

        void K0(String facilityCode, String orderId);

        void P(String facilityCode);

        void Q0();

        void S(String fullPathUrl);

        void X(String facilityCode, boolean canOrder);

        void a();

        void c();

        void e();

        void f0(String facilityCode, String hourFrom, String hourTo, String orderId);

        void g();

        void g0();

        void u(String orderId);

        void y0();
    }

    /* JADX INFO: compiled from: MobileOrderWebView.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0006J\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0006J/\u0010\u001b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001d\u0010\nJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebView$b;", "", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebView;)V", "Lza/G;", "requestLanguage", "()V", "", "facilityCode", "showMap", "(Ljava/lang/String;)V", "fullPathUrl", "showModalWebView", "requestEntrancePark", "showCreditCardEdit", "didSelectClose", "", "canOrder", "showFacilityDetail", "(Ljava/lang/String;Z)V", "orderId", "didChangeMobileOrder", "didCancelMobileOrder", "requestLocation", "requestAccessToken", "hourFrom", "hourTo", "showConflict", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "showNewMobileOrder", "showTicketSelect", "(Ljava/lang/String;Ljava/lang/String;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b {
        public b() {
        }

        @JavascriptInterface
        public final void didCancelMobileOrder() {
            a listener = MobileOrderWebView.this.getListener();
            if (listener != null) {
                listener.g0();
            }
        }

        @JavascriptInterface
        public final void didChangeMobileOrder(String orderId) {
            C1346t.f(orderId, "orderId");
            a listener = MobileOrderWebView.this.getListener();
            if (listener != null) {
                listener.I0(orderId);
            }
        }

        @JavascriptInterface
        public final void didSelectClose() {
            a listener = MobileOrderWebView.this.getListener();
            if (listener != null) {
                listener.Q0();
            }
        }

        @JavascriptInterface
        public final void requestAccessToken() {
            a listener = MobileOrderWebView.this.getListener();
            if (listener != null) {
                listener.a();
            }
        }

        @JavascriptInterface
        public final void requestEntrancePark() {
            a listener = MobileOrderWebView.this.getListener();
            if (listener != null) {
                listener.g();
            }
        }

        @JavascriptInterface
        public final void requestLanguage() {
            a listener = MobileOrderWebView.this.getListener();
            if (listener != null) {
                listener.y0();
            }
        }

        @JavascriptInterface
        public final void requestLocation() {
            a listener = MobileOrderWebView.this.getListener();
            if (listener != null) {
                listener.e();
            }
        }

        @JavascriptInterface
        public final void showConflict(String facilityCode, String hourFrom, String hourTo, String orderId) {
            C1346t.f(facilityCode, "facilityCode");
            C1346t.f(hourFrom, "hourFrom");
            C1346t.f(hourTo, "hourTo");
            C1346t.f(orderId, "orderId");
            a listener = MobileOrderWebView.this.getListener();
            if (listener != null) {
                listener.f0(facilityCode, hourFrom, hourTo, orderId);
            }
        }

        @JavascriptInterface
        public final void showCreditCardEdit() {
            a listener = MobileOrderWebView.this.getListener();
            if (listener != null) {
                listener.c();
            }
        }

        @JavascriptInterface
        public final void showFacilityDetail(String facilityCode, boolean canOrder) {
            C1346t.f(facilityCode, "facilityCode");
            a listener = MobileOrderWebView.this.getListener();
            if (listener != null) {
                listener.X(facilityCode, canOrder);
            }
        }

        @JavascriptInterface
        public final void showMap(String facilityCode) {
            C1346t.f(facilityCode, "facilityCode");
            a listener = MobileOrderWebView.this.getListener();
            if (listener != null) {
                listener.P(facilityCode);
            }
        }

        @JavascriptInterface
        public final void showModalWebView(String fullPathUrl) {
            C1346t.f(fullPathUrl, "fullPathUrl");
            a listener = MobileOrderWebView.this.getListener();
            if (listener != null) {
                listener.S(fullPathUrl);
            }
        }

        @JavascriptInterface
        public final void showNewMobileOrder(String orderId) {
            C1346t.f(orderId, "orderId");
            a listener = MobileOrderWebView.this.getListener();
            if (listener != null) {
                listener.u(orderId);
            }
        }

        @JavascriptInterface
        public final void showTicketSelect(String facilityCode, String orderId) {
            C1346t.f(facilityCode, "facilityCode");
            C1346t.f(orderId, "orderId");
            a listener = MobileOrderWebView.this.getListener();
            if (listener != null) {
                listener.K0(facilityCode, orderId);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileOrderWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        addJavascriptInterface(new b(), "nativeIF");
    }

    public final a getListener() {
        return this.listener;
    }

    public final void setListener(a aVar) {
        this.listener = aVar;
    }
}
