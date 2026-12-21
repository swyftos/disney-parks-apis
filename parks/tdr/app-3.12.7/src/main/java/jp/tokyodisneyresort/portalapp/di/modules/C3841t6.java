package jp.tokyodisneyresort.portalapp.di.modules;

import C8.ReservationScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.ReservationStoreWrapper;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.t6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReservationDetailScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/t6;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/ReservationStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ReservationStoreWrapper;", "wrapper", "Lv8/r;", "LC8/L;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ReservationStoreWrapper;)Lv8/r;", "Lm8/e;", "reservationLogic", "Ld8/n;", "onlineCheckInLogic", "Lw8/Z3;", "b", "(Lm8/e;Ld8/n;)Lw8/Z3;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3841t6 {
    public final p283v8.r<ReservationScreen> a(ReservationStoreWrapper wrapper) {
        C4448t.f(wrapper, "wrapper");
        return new p283v8.r<>(new B8.q(), wrapper.getStore(), null, 4, null);
    }

    public final p296w8.Z3 b(p167m8.e reservationLogic, p049d8.n onlineCheckInLogic) {
        C4448t.f(reservationLogic, "reservationLogic");
        C4448t.f(onlineCheckInLogic, "onlineCheckInLogic");
        return new p296w8.Z3(reservationLogic, onlineCheckInLogic);
    }

    public final ReservationStoreWrapper c() {
        return new ReservationStoreWrapper(null, 1, null);
    }
}
