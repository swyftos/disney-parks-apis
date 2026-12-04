package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FastPassInfoScreenStoreWrapper;
import kotlin.Metadata;

/* JADX INFO: compiled from: FastPassInfoScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/U1;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassInfoScreenStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassInfoScreenStoreWrapper;", "wrapper", "Lw8/q;", "LD8/k;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassInfoScreenStoreWrapper;)Lw8/q;", "LU7/l;", "fastPassLogic", "Lh8/k;", "premierAccessLogic", "LT7/f;", "facilityLogic", "LW7/b;", "futureMultiAssignLogic", "Lx8/t0;", "b", "(LU7/l;Lh8/k;LT7/f;LW7/b;)Lx8/t0;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class U1 {
    public final w8.q<D8.k> a(FastPassInfoScreenStoreWrapper wrapper) {
        kotlin.jvm.internal.t.f(wrapper, "wrapper");
        return new w8.q<>(new C8.f(), wrapper.a(), new p048q7.a[]{new w8.k()});
    }

    public final x8.t0 b(U7.l fastPassLogic, h8.k premierAccessLogic, T7.f facilityLogic, W7.b futureMultiAssignLogic) {
        kotlin.jvm.internal.t.f(fastPassLogic, "fastPassLogic");
        kotlin.jvm.internal.t.f(premierAccessLogic, "premierAccessLogic");
        kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
        kotlin.jvm.internal.t.f(futureMultiAssignLogic, "futureMultiAssignLogic");
        return new x8.t0(fastPassLogic, premierAccessLogic, facilityLogic, futureMultiAssignLogic);
    }

    public final FastPassInfoScreenStoreWrapper c() {
        return new FastPassInfoScreenStoreWrapper((D8.l) null, 1, (kotlin.jvm.internal.k) null);
    }
}
