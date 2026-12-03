package jp.tokyodisneyresort.portalapp.utils;

import U7.C1936n;
import U7.q1;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderAvailableView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J?\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/b0;", "", "Landroid/app/Activity;", "activity", "LO7/y0;", "siteIdType", "", "orderId", "facilityCode", "Lta/n;", "transitionType", "Lza/G;", "z0", "(Landroid/app/Activity;LO7/y0;Ljava/lang/String;Ljava/lang/String;Lta/n;)V", "Landroidx/fragment/app/Fragment;", "fragment", "l0", "(Landroidx/fragment/app/Fragment;LO7/y0;Ljava/lang/String;Ljava/lang/String;Lta/n;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface InterfaceC1272b0 {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.b0$a */
    /* JADX INFO: compiled from: MobileOrderAvailableView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {
        public static void a(InterfaceC1272b0 interfaceC1272b0, Activity activity, O7.y0 siteIdType, String str, String str2, p058ta.n transitionType) {
            C1346t.f(activity, "activity");
            C1346t.f(siteIdType, "siteIdType");
            C1346t.f(transitionType, "transitionType");
            Intent intentQ = C1936n.q(activity, siteIdType, str, str2, transitionType);
            if (intentQ != null) {
                activity.startActivityForResult(intentQ, 1040);
            }
        }

        public static void b(InterfaceC1272b0 interfaceC1272b0, View view, String url, p058ta.n transitionType) {
            C1346t.f(view, "view");
            C1346t.f(url, "url");
            C1346t.f(transitionType, "transitionType");
            MobileOrderWebViewActivity.Companion companion = MobileOrderWebViewActivity.INSTANCE;
            Context context = view.getContext();
            C1346t.e(context, "getContext(...)");
            q1.w(view, MobileOrderWebViewActivity.Companion.b(companion, context, url, transitionType, null, null, 24, null), 1040);
        }

        public static void c(InterfaceC1272b0 interfaceC1272b0, Fragment fragment, O7.y0 siteIdType, String str, String str2, p058ta.n transitionType) {
            androidx.fragment.app.u activity;
            C1346t.f(fragment, "fragment");
            C1346t.f(siteIdType, "siteIdType");
            C1346t.f(transitionType, "transitionType");
            Context contextRequireContext = fragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            Intent intentQ = C1936n.q(contextRequireContext, siteIdType, str, str2, transitionType);
            if (intentQ == null || (activity = fragment.getActivity()) == null) {
                return;
            }
            activity.startActivityForResult(intentQ, 1040);
        }

        public static /* synthetic */ void d(InterfaceC1272b0 interfaceC1272b0, Activity activity, O7.y0 y0Var, String str, String str2, p058ta.n nVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startMobileOrderActivity");
            }
            if ((i & 4) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            interfaceC1272b0.z0(activity, y0Var, str, str2, nVar);
        }

        public static /* synthetic */ void e(InterfaceC1272b0 interfaceC1272b0, Fragment fragment, O7.y0 y0Var, String str, String str2, p058ta.n nVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startMobileOrderActivity");
            }
            if ((i & 4) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            interfaceC1272b0.l0(fragment, y0Var, str, str2, nVar);
        }
    }

    void l0(Fragment fragment, O7.y0 siteIdType, String orderId, String facilityCode, p058ta.n transitionType);

    void z0(Activity activity, O7.y0 siteIdType, String orderId, String facilityCode, p058ta.n transitionType);
}
