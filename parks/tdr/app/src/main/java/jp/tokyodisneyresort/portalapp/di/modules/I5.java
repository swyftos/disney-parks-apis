package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;

/* JADX INFO: compiled from: PriorityPassScreenModule_ProvideFacilityDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class I5 implements p015f7.d<FacilityDetailScreenStore> {
    private final C5 a;
    private final p042o7.b<PriorityPassScreenStore> b;

    public I5(C5 c9, p042o7.b<PriorityPassScreenStore> bVar) {
        this.a = c9;
        this.b = bVar;
    }

    public static I5 a(C5 c9, p042o7.b<PriorityPassScreenStore> bVar) {
        return new I5(c9, bVar);
    }

    public static FacilityDetailScreenStore c(C5 c9, PriorityPassScreenStore priorityPassScreenStore) {
        return (FacilityDetailScreenStore) p015f7.g.e(c9.a(priorityPassScreenStore));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FacilityDetailScreenStore get() {
        return c(this.a, this.b.get());
    }
}
