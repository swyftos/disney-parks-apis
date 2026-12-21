package jp.tokyodisneyresort.portalapp.di.modules;

import C8.WinningEntryRequestDetail;
import jp.tokyodisneyresort.portalapp.flux.stores.WinningEntryRequestDetailStoreWrapper;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: WinningEntryRequestDetailModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/X7;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/WinningEntryRequestDetailStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/WinningEntryRequestDetailStoreWrapper;", "wrapper", "Lv8/r;", "LC8/S;", "b", "(Ljp/tokyodisneyresort/portalapp/flux/stores/WinningEntryRequestDetailStoreWrapper;)Lv8/r;", "Lp8/C;", "ticketLogic", "Lw8/T4;", "a", "(Lp8/C;)Lw8/T4;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class X7 {
    public final p296w8.T4 a(p205p8.C ticketLogic) {
        C4448t.f(ticketLogic, "ticketLogic");
        return new p296w8.T4(ticketLogic);
    }

    public final p283v8.r<WinningEntryRequestDetail> b(WinningEntryRequestDetailStoreWrapper wrapper) {
        C4448t.f(wrapper, "wrapper");
        return new p283v8.r<>(new B8.s(), wrapper.getStore(), null, 4, null);
    }

    public final WinningEntryRequestDetailStoreWrapper c() {
        return new WinningEntryRequestDetailStoreWrapper(null, 1, null);
    }
}
