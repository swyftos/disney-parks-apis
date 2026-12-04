package jp.tokyodisneyresort.portalapp.ui;

import I8.q0;
import Ka.l;
import L8.InterfaceC0380v;
import Tb.c;
import U7.l1;
import Xb.b;
import Y8.AbstractC0579e;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import java.net.URLDecoder;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.OlcApplication;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.MainScreenStore;
import jp.tokyodisneyresort.portalapp.ui.AppLinkActivity;
import jp.tokyodisneyresort.portalapp.ui.main.MainActivity;
import jp.tokyodisneyresort.portalapp.utils.C0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import v7.f;

/* JADX INFO: compiled from: AppLinkActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/AppLinkActivity;", "LI8/q0;", "<init>", "()V", "LL8/v$a;", "launchType", "", "launchInfo", "", "D4", "(LL8/v$a;Ljava/lang/Object;)Z", "LY8/e;", "event", "Lza/G;", "E4", "(LY8/e;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "F", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class AppLinkActivity extends q0 {
    /* JADX WARN: Multi-variable type inference failed */
    private final boolean D4(InterfaceC0380v.a launchType, Object launchInfo) {
        OlcApplication applicationContext = getApplicationContext();
        OlcApplication olcApplication = applicationContext instanceof OlcApplication ? applicationContext : null;
        Activity activityN = olcApplication != null ? olcApplication.n() : null;
        InterfaceC0380v interfaceC0380v = activityN instanceof InterfaceC0380v ? (InterfaceC0380v) activityN : null;
        return (interfaceC0380v == null || interfaceC0380v.J(launchType, launchInfo)) ? false : true;
    }

    private final void E4(final AbstractC0579e event) {
        c<R> cVarF = c.y(300L, TimeUnit.MILLISECONDS).f(new C0());
        final l lVar = new l() { // from class: G8.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AppLinkActivity.F4(event, (Long) obj);
            }
        };
        cVarF.v(new b() { // from class: G8.b
            @Override // Xb.b
            public final void a(Object obj) {
                AppLinkActivity.G4(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F4(AbstractC0579e abstractC0579e, Long l) {
        X8.a.a.b(abstractC0579e);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G4(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    @Override // I8.q0
    public View V2() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        MainScreenStore mainScreenStoreN6;
        LiveData<jp.tokyodisneyresort.portalapp.ui.main.c> liveDataQ0;
        super.onCreate(savedInstanceState);
        Intent intent = new Intent((Context) this, (Class<?>) MainActivity.class);
        Uri data = getIntent().getData();
        Uri uri = Uri.parse(URLDecoder.decode(data != null ? data.toString() : null, "utf-8"));
        C1346t.c(uri);
        String strF = l1.f(uri, this, R.string.deep_link_link_type_eticket);
        String strF2 = l1.f(uri, this, R.string.deep_link_link_type_group);
        String strF3 = l1.f(uri, this, R.string.deep_link_link_type_show_restaurant_detail);
        String strF4 = l1.f(uri, this, R.string.deep_link_link_type_mobile_order_detail);
        if (l1.s(uri, this)) {
            X2().W("show_loginForm");
            if (isTaskRoot()) {
                f.a.u0(true);
            } else {
                E4(AbstractC0579e.d.a);
            }
        } else if (l1.u(uri, this)) {
            X2().W("shopping_share");
            intent.setData(new Uri.Builder().scheme(getString(R.string.scheme)).authority(getString(R.string.host_name)).path(getString(R.string.tps_path_prefix)).appendEncodedPath(l1.i(uri, this)).build());
            intent.putExtra("key_tps_deep_link", r8.a.c.b());
            if (!isTaskRoot()) {
                E4(new AbstractC0579e.ShowTpsShoppingDeepLink(intent));
            }
        } else if (strF != null) {
            if (isTaskRoot()) {
                f.a.f1(strF);
            } else {
                E4(new AbstractC0579e.ShowReceivedTicketDeepLink(strF));
            }
        } else if (strF2 != null) {
            f.a.G0(strF2);
        } else if (strF3 != null) {
            if (!D4(InterfaceC0380v.a.DEEP_LINK_RESTAURANT_DETAIL, strF3)) {
                if (isTaskRoot()) {
                    X2().W("show_restaurantDetail");
                    f.a.w0(strF3);
                } else {
                    X2().W("show_restaurantDetail");
                    E4(new AbstractC0579e.ShowRestaurantDetailDeepLink(strF3));
                }
            }
        } else if (strF4 != null) {
            if (!D4(InterfaceC0380v.a.DEEP_LINK_MOBILE_ORDER_DETAIL, strF4)) {
                if (isTaskRoot()) {
                    X2().W("show_mobileOrderDetail");
                    f.a.v0(strF4);
                } else {
                    X2().W("show_mobileOrderDetail");
                    E4(new AbstractC0579e.ShowMobileOrderDetailDeepLink(strF4));
                }
            }
        } else if (l1.n(uri, this)) {
            String strD = l1.d(uri, this);
            if (strD != null && !D4(InterfaceC0380v.a.DEEP_LINK_ATTRACTION_DETAIL, strD)) {
                if (isTaskRoot()) {
                    X2().W("show_attractionDetail");
                    C1346t.c(intent.putExtra("key_attraction_facility_code", strD));
                } else {
                    X2().W("show_attractionDetail");
                    E4(new AbstractC0579e.ShowAttractionDetailDeepLink(strD));
                }
            }
        } else if (l1.w(uri, this)) {
            X2().W("show_photoKey");
            if (isTaskRoot()) {
                f.a.x0(true);
            } else {
                E4(AbstractC0579e.f.a);
            }
        } else if (l1.x(uri, this)) {
            if (isTaskRoot()) {
                f.a.y0(true);
            } else {
                E4(AbstractC0579e.g.a);
            }
        } else if (l1.y(uri, this)) {
            f fVar = f.a;
            fVar.j1(l1.h(uri, this));
            if (isTaskRoot()) {
                fVar.z0(true);
            } else {
                E4(AbstractC0579e.j.a);
            }
        } else if (l1.z(uri, this)) {
            if (isTaskRoot()) {
                f.a.A0(true);
            } else {
                E4(AbstractC0579e.k.a);
            }
        } else if (l1.o(uri, this)) {
            OlcApplication applicationContext = getApplicationContext();
            OlcApplication olcApplication = applicationContext instanceof OlcApplication ? applicationContext : null;
            Object objN = olcApplication != null ? olcApplication.n() : null;
            MainActivity mainActivity = objN instanceof MainActivity ? (MainActivity) objN : null;
            jp.tokyodisneyresort.portalapp.ui.main.c cVar = (mainActivity == null || (mainScreenStoreN6 = mainActivity.n6()) == null || (liveDataQ0 = mainScreenStoreN6.q0()) == null) ? null : (jp.tokyodisneyresort.portalapp.ui.main.c) liveDataQ0.e();
            boolean isParkSelectionReady = mainActivity != null ? mainActivity.getIsParkSelectionReady() : false;
            if (isTaskRoot() || ((cVar != null && cVar.b(jp.tokyodisneyresort.portalapp.ui.main.c.f.b)) || (C1346t.a(cVar, jp.tokyodisneyresort.portalapp.ui.main.c.f.b) && !isParkSelectionReady))) {
                f fVar2 = f.a;
                Uri data2 = getIntent().getData();
                fVar2.t0(data2 != null ? data2.toString() : null);
            } else {
                E4(new AbstractC0579e.ShowBrazeDeepLinkUri(uri));
            }
        }
        if (isTaskRoot()) {
            startActivity(intent);
        }
        finish();
    }
}
