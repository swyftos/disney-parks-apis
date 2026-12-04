package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.ReservationStoreWrapper;
import kotlin.Metadata;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.r6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReservationDetailScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/r6;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/ReservationStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ReservationStoreWrapper;", "wrapper", "Lw8/q;", "LD8/K;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ReservationStoreWrapper;)Lw8/q;", "Ln8/e;", "reservationLogic", "Le8/n;", "onlineCheckInLogic", "Lx8/z3;", "b", "(Ln8/e;Le8/n;)Lx8/z3;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1799r6 {
    public final w8.q<D8.K> a(ReservationStoreWrapper wrapper) {
        kotlin.jvm.internal.t.f(wrapper, "wrapper");
        return new w8.q<>(new C8.q(), wrapper.a(), (p048q7.a[]) null, 4, (kotlin.jvm.internal.k) null);
    }

    public final x8.z3 b(n8.e reservationLogic, e8.n onlineCheckInLogic) {
        kotlin.jvm.internal.t.f(reservationLogic, "reservationLogic");
        kotlin.jvm.internal.t.f(onlineCheckInLogic, "onlineCheckInLogic");
        return new x8.z3(reservationLogic, onlineCheckInLogic);
    }

    public final ReservationStoreWrapper c() {
        return new ReservationStoreWrapper((D8.L) null, 1, (kotlin.jvm.internal.k) null);
    }
}
