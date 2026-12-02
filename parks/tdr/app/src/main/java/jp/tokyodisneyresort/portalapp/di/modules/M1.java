package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FastPassCancelScreenStoreWrapper;
import kotlin.Metadata;

/* JADX INFO: compiled from: FastPassCancelScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/M1;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassCancelScreenStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassCancelScreenStoreWrapper;", "wrapper", "Lw8/q;", "LD8/g;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassCancelScreenStoreWrapper;)Lw8/q;", "LU7/l;", "fastPassLogic", "Li8/h;", "priorityPassLogic", "Lx8/e0;", "b", "(LU7/l;Li8/h;)Lx8/e0;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class M1 {
    public final w8.q<D8.g> a(FastPassCancelScreenStoreWrapper wrapper) {
        kotlin.jvm.internal.t.f(wrapper, "wrapper");
        return new w8.q<>(new C8.d(), wrapper.a(), new p048q7.a[]{new w8.k()});
    }

    public final x8.e0 b(U7.l fastPassLogic, i8.h priorityPassLogic) {
        kotlin.jvm.internal.t.f(fastPassLogic, "fastPassLogic");
        kotlin.jvm.internal.t.f(priorityPassLogic, "priorityPassLogic");
        return new x8.e0(fastPassLogic, priorityPassLogic);
    }

    public final FastPassCancelScreenStoreWrapper c() {
        return new FastPassCancelScreenStoreWrapper();
    }
}
