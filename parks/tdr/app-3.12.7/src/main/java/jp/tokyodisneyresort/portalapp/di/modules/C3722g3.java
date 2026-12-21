package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderScreenStore;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p296w8.C5482a2;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/g3;", "", "<init>", "()V", "Lv8/d;", "dispatcher", "Landroidx/lifecycle/I;", "c", "(Lv8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebViewActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderWebViewActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderScreenStore;", "La8/f;", "mobileOrderLogic", "LQ7/f;", "facilityLogic", "Lp8/C;", "ticketLogic", "Lb8/e;", "myPlanLogic", "LY7/e;", "loginLogic", "Lt8/f;", "userInformationLogic", "Lw8/a2;", "a", "(La8/f;LQ7/f;Lp8/C;Lb8/e;LY7/e;Lt8/f;)Lw8/a2;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3722g3 {
    public final C5482a2 a(p009a8.f mobileOrderLogic, Q7.f facilityLogic, p205p8.C ticketLogic, p023b8.e myPlanLogic, Y7.e loginLogic, p257t8.f userInformationLogic) {
        C4448t.f(mobileOrderLogic, "mobileOrderLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(ticketLogic, "ticketLogic");
        C4448t.f(myPlanLogic, "myPlanLogic");
        C4448t.f(loginLogic, "loginLogic");
        C4448t.f(userInformationLogic, "userInformationLogic");
        return new C5482a2(mobileOrderLogic, facilityLogic, ticketLogic, myPlanLogic, loginLogic, userInformationLogic);
    }

    public final MobileOrderScreenStore b(MobileOrderWebViewActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        C4448t.f(activity, "activity");
        C4448t.f(viewModelFactory, "viewModelFactory");
        return (MobileOrderScreenStore) new androidx.p013lifecycle.K(activity, viewModelFactory).a(MobileOrderScreenStore.class);
    }

    public final androidx.p013lifecycle.I c(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new MobileOrderScreenStore(dispatcher);
    }
}
