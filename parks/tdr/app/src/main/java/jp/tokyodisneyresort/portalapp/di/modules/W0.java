package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.DetailScreenStoreWrapper;
import kotlin.Metadata;

/* JADX INFO: compiled from: DetailScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/W0;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/DetailScreenStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/DetailScreenStoreWrapper;", "wrapper", "Lw8/q;", "LD8/e;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/DetailScreenStoreWrapper;)Lw8/q;", "LT7/f;", "facilityLogic", "LJ7/c;", "applicationLogic", "Lx8/D;", "b", "(LT7/f;LJ7/c;)Lx8/D;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class W0 {
    public final w8.q<D8.e> a(DetailScreenStoreWrapper wrapper) {
        kotlin.jvm.internal.t.f(wrapper, "wrapper");
        return new w8.q<>(new C8.a(), wrapper.a(), (p048q7.a[]) null, 4, (kotlin.jvm.internal.k) null);
    }

    public final x8.D b(T7.f facilityLogic, J7.c applicationLogic) {
        kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
        kotlin.jvm.internal.t.f(applicationLogic, "applicationLogic");
        return new x8.D(facilityLogic, applicationLogic);
    }

    public final DetailScreenStoreWrapper c() {
        return new DetailScreenStoreWrapper((D8.f) null, 1, (kotlin.jvm.internal.k) null);
    }
}
