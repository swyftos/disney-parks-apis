package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.ParkInfoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.ParkInformationActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.w4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ParkInfoScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/w4;", "", "<init>", "()V", "Lv8/d;", "dispatcher", "Landroidx/lifecycle/I;", "c", "(Lv8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/parkInformation/ParkInformationActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/ParkInfoScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/parkInformation/ParkInformationActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/ParkInfoScreenStore;", "Lp8/C;", "ticketLogic", "Lm8/e;", "reservationLogic", "Lf8/f;", "parkLogic", "LQ7/f;", "facilityLogic", "LG7/d;", "applicationLogic", "Lw8/E3;", "a", "(Lp8/C;Lm8/e;Lf8/f;LQ7/f;LG7/d;)Lw8/E3;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3866w4 {
    public final p296w8.E3 a(p205p8.C ticketLogic, p167m8.e reservationLogic, p075f8.f parkLogic, Q7.f facilityLogic, G7.d applicationLogic) {
        C4448t.f(ticketLogic, "ticketLogic");
        C4448t.f(reservationLogic, "reservationLogic");
        C4448t.f(parkLogic, "parkLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(applicationLogic, "applicationLogic");
        return new p296w8.E3(ticketLogic, reservationLogic, parkLogic, facilityLogic, applicationLogic);
    }

    public final ParkInfoScreenStore b(ParkInformationActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        C4448t.f(activity, "activity");
        C4448t.f(viewModelFactory, "viewModelFactory");
        return (ParkInfoScreenStore) new androidx.p013lifecycle.K(activity, viewModelFactory).a(ParkInfoScreenStore.class);
    }

    public final androidx.p013lifecycle.I c(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new ParkInfoScreenStore(dispatcher);
    }
}
