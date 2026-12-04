package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FacilitySelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;

/* JADX INFO: compiled from: PriorityPassScreenModule_ProvideFacilitySelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class J5 implements p015f7.d<FacilitySelectScreenStore> {
    private final C5 a;
    private final p042o7.b<PriorityPassScreenStore> b;

    public J5(C5 c9, p042o7.b<PriorityPassScreenStore> bVar) {
        this.a = c9;
        this.b = bVar;
    }

    public static J5 a(C5 c9, p042o7.b<PriorityPassScreenStore> bVar) {
        return new J5(c9, bVar);
    }

    public static FacilitySelectScreenStore c(C5 c9, PriorityPassScreenStore priorityPassScreenStore) {
        return (FacilitySelectScreenStore) p015f7.g.e(c9.b(priorityPassScreenStore));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FacilitySelectScreenStore get() {
        return c(this.a, this.b.get());
    }
}
