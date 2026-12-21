package jp.tokyodisneyresort.portalapp.di.modules;

import C8.C0752k;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassInfoScreenStoreWrapper;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p296w8.C5614x0;

/* JADX INFO: compiled from: FastPassInfoScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/W1;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassInfoScreenStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassInfoScreenStoreWrapper;", "wrapper", "Lv8/r;", "LC8/k;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassInfoScreenStoreWrapper;)Lv8/r;", "LR7/l;", "fastPassLogic", "Lg8/k;", "premierAccessLogic", "LQ7/f;", "facilityLogic", "LT7/b;", "futureMultiAssignLogic", "Lw8/x0;", "b", "(LR7/l;Lg8/k;LQ7/f;LT7/b;)Lw8/x0;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class W1 {
    public final p283v8.r<C0752k> a(FastPassInfoScreenStoreWrapper wrapper) {
        C4448t.f(wrapper, "wrapper");
        return new p283v8.r<>(new B8.f(), wrapper.getStore(), new p283v8.l());
    }

    public final C5614x0 b(R7.l fastPassLogic, p088g8.k premierAccessLogic, Q7.f facilityLogic, T7.b futureMultiAssignLogic) {
        C4448t.f(fastPassLogic, "fastPassLogic");
        C4448t.f(premierAccessLogic, "premierAccessLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(futureMultiAssignLogic, "futureMultiAssignLogic");
        return new C5614x0(fastPassLogic, premierAccessLogic, facilityLogic, futureMultiAssignLogic);
    }

    public final FastPassInfoScreenStoreWrapper c() {
        return new FastPassInfoScreenStoreWrapper(null, 1, null);
    }
}
