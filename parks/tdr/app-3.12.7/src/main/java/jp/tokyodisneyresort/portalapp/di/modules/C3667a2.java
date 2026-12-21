package jp.tokyodisneyresort.portalapp.di.modules;

import C8.FastPassNonStandardDetailScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassNonStandardDetailScreenStoreWrapper;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassNonStandardDetailModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/a2;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassNonStandardDetailScreenStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassNonStandardDetailScreenStoreWrapper;", "wrapper", "Lv8/r;", "LC8/m;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassNonStandardDetailScreenStoreWrapper;)Lv8/r;", "LR7/l;", "fastPassLogic", "Lp8/C;", "ticketLogic", "LQ7/f;", "facilityLogic", "Lw8/B0;", "b", "(LR7/l;Lp8/C;LQ7/f;)Lw8/B0;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3667a2 {
    public final p283v8.r<FastPassNonStandardDetailScreen> a(FastPassNonStandardDetailScreenStoreWrapper wrapper) {
        C4448t.f(wrapper, "wrapper");
        return new p283v8.r<>(new B8.g(), wrapper.getStore(), new p283v8.l());
    }

    public final p296w8.B0 b(R7.l fastPassLogic, p205p8.C ticketLogic, Q7.f facilityLogic) {
        C4448t.f(fastPassLogic, "fastPassLogic");
        C4448t.f(ticketLogic, "ticketLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        return new p296w8.B0(fastPassLogic, ticketLogic, facilityLogic);
    }

    public final FastPassNonStandardDetailScreenStoreWrapper c() {
        return new FastPassNonStandardDetailScreenStoreWrapper(null, 1, null);
    }
}
