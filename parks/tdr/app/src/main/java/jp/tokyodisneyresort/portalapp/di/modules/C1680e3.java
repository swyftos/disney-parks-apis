package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderScreenStore;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity;
import kotlin.Metadata;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/e3;", "", "<init>", "()V", "Lw8/d;", "dispatcher", "Landroidx/lifecycle/I;", "c", "(Lw8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebViewActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebViewActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderScreenStore;", "Lb8/f;", "mobileOrderLogic", "LT7/f;", "facilityLogic", "Lp8/q;", "ticketLogic", "Lc8/e;", "myPlanLogic", "LZ7/e;", "loginLogic", "Lt8/f;", "userInformationLogic", "Lx8/P1;", "a", "(Lb8/f;LT7/f;Lp8/q;Lc8/e;LZ7/e;Lt8/f;)Lx8/P1;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1680e3 {
    public final x8.P1 a(b8.f mobileOrderLogic, T7.f facilityLogic, p8.q ticketLogic, c8.e myPlanLogic, Z7.e loginLogic, t8.f userInformationLogic) {
        kotlin.jvm.internal.t.f(mobileOrderLogic, "mobileOrderLogic");
        kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
        kotlin.jvm.internal.t.f(ticketLogic, "ticketLogic");
        kotlin.jvm.internal.t.f(myPlanLogic, "myPlanLogic");
        kotlin.jvm.internal.t.f(loginLogic, "loginLogic");
        kotlin.jvm.internal.t.f(userInformationLogic, "userInformationLogic");
        return new x8.P1(mobileOrderLogic, facilityLogic, ticketLogic, myPlanLogic, loginLogic, userInformationLogic);
    }

    public final MobileOrderScreenStore b(MobileOrderWebViewActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        kotlin.jvm.internal.t.f(activity, "activity");
        kotlin.jvm.internal.t.f(viewModelFactory, "viewModelFactory");
        return new androidx.lifecycle.K(activity, viewModelFactory).a(MobileOrderScreenStore.class);
    }

    public final androidx.lifecycle.I c(w8.d dispatcher) {
        kotlin.jvm.internal.t.f(dispatcher, "dispatcher");
        return new MobileOrderScreenStore(dispatcher);
    }
}
