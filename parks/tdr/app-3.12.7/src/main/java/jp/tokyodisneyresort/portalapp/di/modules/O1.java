package jp.tokyodisneyresort.portalapp.di.modules;

import C8.C0748g;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassCancelScreenStoreWrapper;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p296w8.C5528i0;

/* JADX INFO: compiled from: FastPassCancelScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/O1;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassCancelScreenStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassCancelScreenStoreWrapper;", "wrapper", "Lv8/r;", "LC8/g;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassCancelScreenStoreWrapper;)Lv8/r;", "LR7/l;", "fastPassLogic", "Lh8/h;", "priorityPassLogic", "Lw8/i0;", "b", "(LR7/l;Lh8/h;)Lw8/i0;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class O1 {
    public final p283v8.r<C0748g> a(FastPassCancelScreenStoreWrapper wrapper) {
        C4448t.f(wrapper, "wrapper");
        return new p283v8.r<>(new B8.d(), wrapper.getStore(), new p283v8.l());
    }

    public final C5528i0 b(R7.l fastPassLogic, p101h8.h priorityPassLogic) {
        C4448t.f(fastPassLogic, "fastPassLogic");
        C4448t.f(priorityPassLogic, "priorityPassLogic");
        return new C5528i0(fastPassLogic, priorityPassLogic);
    }

    public final FastPassCancelScreenStoreWrapper c() {
        return new FastPassCancelScreenStoreWrapper();
    }
}
