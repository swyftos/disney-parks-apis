package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FacilitySelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;

/* JADX INFO: compiled from: PriorityPassScreenModule_ProvideFacilitySelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class L5 implements p022b7.d<FacilitySelectScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E5 f37907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<PriorityPassScreenStore> f37908b;

    public L5(E5 e10, p139k7.b<PriorityPassScreenStore> bVar) {
        this.f37907a = e10;
        this.f37908b = bVar;
    }

    public static L5 a(E5 e10, p139k7.b<PriorityPassScreenStore> bVar) {
        return new L5(e10, bVar);
    }

    public static FacilitySelectScreenStore c(E5 e10, PriorityPassScreenStore priorityPassScreenStore) {
        return (FacilitySelectScreenStore) p022b7.g.e(e10.b(priorityPassScreenStore));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FacilitySelectScreenStore get() {
        return c(this.f37907a, this.f37908b.get());
    }
}
