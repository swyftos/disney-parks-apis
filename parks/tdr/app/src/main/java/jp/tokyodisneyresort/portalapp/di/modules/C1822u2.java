package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.ListModeStoreWrapper;
import kotlin.Metadata;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListModeModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/u2;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/ListModeStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ListModeStoreWrapper;", "wrapper", "Lw8/q;", "LD8/q;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ListModeStoreWrapper;)Lw8/q;", "LT7/f;", "facilityLogic", "Lx8/R0;", "b", "(LT7/f;)Lx8/R0;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1822u2 {
    public final w8.q<D8.q> a(ListModeStoreWrapper wrapper) {
        kotlin.jvm.internal.t.f(wrapper, "wrapper");
        return new w8.q<>(new C8.i(), wrapper.a(), new p048q7.a[]{new p057t7.a()});
    }

    public final x8.R0 b(T7.f facilityLogic) {
        kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
        return new x8.R0(facilityLogic);
    }

    public final ListModeStoreWrapper c() {
        return new ListModeStoreWrapper((D8.r) null, 1, (kotlin.jvm.internal.k) null);
    }
}
