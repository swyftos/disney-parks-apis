package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.WinningEntryRequestDetailStoreWrapper;
import kotlin.Metadata;

/* JADX INFO: compiled from: WinningEntryRequestDetailModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/V7;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/WinningEntryRequestDetailStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/WinningEntryRequestDetailStoreWrapper;", "wrapper", "Lw8/q;", "LD8/Q;", "b", "(Ljp/tokyodisneyresort/portalapp/flux/stores/WinningEntryRequestDetailStoreWrapper;)Lw8/q;", "Lp8/q;", "ticketLogic", "Lx8/r4;", "a", "(Lp8/q;)Lx8/r4;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class V7 {
    public final x8.r4 a(p8.q ticketLogic) {
        kotlin.jvm.internal.t.f(ticketLogic, "ticketLogic");
        return new x8.r4(ticketLogic);
    }

    public final w8.q<D8.Q> b(WinningEntryRequestDetailStoreWrapper wrapper) {
        kotlin.jvm.internal.t.f(wrapper, "wrapper");
        return new w8.q<>(new C8.s(), wrapper.a(), (p048q7.a[]) null, 4, (kotlin.jvm.internal.k) null);
    }

    public final WinningEntryRequestDetailStoreWrapper c() {
        return new WinningEntryRequestDetailStoreWrapper((D8.S) null, 1, (kotlin.jvm.internal.k) null);
    }
}
