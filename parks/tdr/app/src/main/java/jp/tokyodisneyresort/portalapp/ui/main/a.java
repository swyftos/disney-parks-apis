package jp.tokyodisneyresort.portalapp.ui.main;

import D8.User;
import I8.q0;
import L8.Y;
import U7.l1;
import Ua.s;
import Y8.ShowDialogEvent;
import Y8.ShowSnackbarEvent;
import Y8.n;
import Y8.o;
import Y8.u;
import Y8.v;
import Y8.w;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.ui.fcm.PushLoadingActivity;
import jp.tokyodisneyresort.portalapp.ui.main.loading.LoadingVideoFrameLayout;
import jp.tokyodisneyresort.portalapp.ui.news.BrazeRoutingActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C1274c0;
import jp.tokyodisneyresort.portalapp.utils.C1277e;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: IntentCheck.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u0005*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001e\u0010\r\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u000f\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/a;", "", "LI8/q0;", "Landroid/content/Intent;", "intent", "Lza/G;", "C0", "(LI8/q0;Landroid/content/Intent;)V", "", "r0", "()Ljava/lang/String;", "M0", "(Ljava/lang/String;)V", "tpsDeepLinkQuery", "", "isTpsShown", "()Z", "q0", "(Z)V", "Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "O0", "()Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "videoState", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IntentCheck.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0119a {
        /* JADX WARN: Multi-variable type inference failed */
        public static void a(a aVar, q0 receiver, Intent intent) {
            Bundle bundleExtra;
            UserInfoRealmObject userInfo;
            String strEn;
            C1346t.f(receiver, "$receiver");
            if (intent == null || (bundleExtra = intent.getBundleExtra("key_braze_notification_extra")) == null || (userInfo = ((User) receiver.g3().getUserStore().b()).getUserInfo()) == null || (strEn = userInfo.en()) == null) {
                return;
            }
            String string = bundleExtra.getString("ma_label");
            receiver.startActivity(BrazeRoutingActivity.INSTANCE.a(receiver, C1277e.a.j(strEn, intent.getStringExtra("key_braze_notification_title"), intent.getStringExtra("key_braze_notification_content_text"), bundleExtra.getString("process_value"), C1277e.b.INSTANCE.a(bundleExtra.getString("action_type")))));
            if (string != null) {
                receiver.X2().R(string);
            }
        }

        public static void b(a aVar, Intent intent) {
            if (intent == null || !intent.hasExtra("key_experience_share_notification_flag")) {
                return;
            }
            X8.a.a.b(new u());
        }

        public static void c(a aVar, q0 receiver, Intent intent) {
            C1346t.f(receiver, "$receiver");
            if (intent != null && intent.hasExtra("key_fastpass_upgrade_message")) {
                String stringExtra = intent.getStringExtra("key_fastpass_upgrade_message");
                if (stringExtra == null) {
                    return;
                }
                A9.a.FastPassMessageNotice fastPassMessageNotice = new A9.a.FastPassMessageNotice(null, stringExtra, null, 5, null);
                X8.a aVar2 = X8.a.a;
                aVar2.b(new ShowSnackbarEvent(fastPassMessageNotice));
                aVar2.b(new w());
                return;
            }
            if (intent == null || !intent.hasExtra("key_entitlement_ids")) {
                return;
            }
            String[] stringArrayExtra = intent.getStringArrayExtra("key_entitlement_ids");
            if (stringArrayExtra != null) {
                if (!(stringArrayExtra.length == 0)) {
                    X8.a.a.b(new n.ShowFastPass(C1314j.l0(stringArrayExtra)));
                    return;
                }
            }
            String stringExtra2 = intent.getStringExtra("key_error_message");
            if (stringExtra2 == null) {
                return;
            }
            X8.a.a.b(new ShowDialogEvent(Y.INSTANCE.d(stringExtra2), "OlcBlurDialogFragment"));
        }

        public static void d(a aVar, Intent intent) {
            String[] stringArrayExtra;
            if (intent == null || !intent.hasExtra("key_future_multi_entitlement_ids") || (stringArrayExtra = intent.getStringArrayExtra("key_future_multi_entitlement_ids")) == null) {
                return;
            }
            X8.a.a.b(new o.ShowFastPass(C1314j.l0(stringArrayExtra)));
        }

        public static void e(a aVar, Intent intent) {
            if (intent == null || !intent.hasExtra("key_future_multi_notification_flag")) {
                return;
            }
            X8.a.a.b(new v());
        }

        public static void f(a aVar, Intent intent) {
            if (intent == null || !intent.hasExtra("key_mobile_order_notification_flag")) {
                return;
            }
            String stringExtra = intent.getStringExtra("orderId");
            if (stringExtra == null) {
                stringExtra = "";
            }
            if (s.i0(stringExtra)) {
                return;
            }
            X8.a.a.b(new Y8.s.ShowMobileOrder(stringExtra));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void g(a aVar, q0 receiver, Intent intent) {
            C1346t.f(receiver, "$receiver");
            if (intent == null || !intent.hasExtra("key_push_flag")) {
                return;
            }
            String stringExtra = intent.getStringExtra("key_online_check_in_receipt_no");
            String stringExtra2 = intent.getStringExtra("key_online_check_in_hotel_code");
            if (stringExtra == null || stringExtra2 == null) {
                return;
            }
            receiver.startActivity(PushLoadingActivity.INSTANCE.a(receiver, stringExtra, stringExtra2));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void h(a aVar, q0 receiver, Intent intent) {
            Uri data;
            C1346t.f(receiver, "$receiver");
            if (intent == null || (data = intent.getData()) == null || !l1.A(data, receiver)) {
                return;
            }
            aVar.M0(l1.j(data, receiver));
            if (aVar.O0().b(LoadingVideoFrameLayout.b.FINISH_LOADING)) {
                aVar.C0(receiver, intent);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void i(a aVar, q0 receiver, Intent intent) {
            String string;
            C1346t.f(receiver, "$receiver");
            String tpsDeepLinkQuery = aVar.getTpsDeepLinkQuery();
            if (tpsDeepLinkQuery != null && (!s.i0(tpsDeepLinkQuery))) {
                aVar.q0(true);
                if (C1274c0.a.c()) {
                    receiver.startActivity(TpsWebViewActivity.INSTANCE.c(receiver, tpsDeepLinkQuery));
                } else {
                    r8.a aVarA = r8.a.b.a(intent != null ? intent.getIntExtra("key_tps_deep_link", -1) : -1);
                    int i = aVarA != null ? b.a[aVarA.ordinal()] : -1;
                    if (i != 1) {
                        string = i != 2 ? null : receiver.getString(R.string.label_web_view_tps_landing_not_supported_language);
                    } else {
                        string = receiver.getString(R.string.label_web_view_tps_share_not_supported_language);
                    }
                    if (string != null) {
                        Y.INSTANCE.d(string).N(receiver.getSupportFragmentManager(), "OlcBlurDialogFragment");
                    }
                }
            }
            aVar.M0(null);
        }
    }

    /* JADX INFO: compiled from: IntentCheck.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[r8.a.values().length];
            try {
                iArr[r8.a.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r8.a.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    void C0(q0 q0Var, Intent intent);

    void M0(String str);

    LoadingVideoFrameLayout.b O0();

    void q0(boolean z);

    /* JADX INFO: renamed from: r0 */
    String getTpsDeepLinkQuery();
}
