package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;

/* JADX INFO: compiled from: PriorityPassScreenModule_ProvideFacilityDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class K5 implements p022b7.d<FacilityDetailScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E5 f37894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<PriorityPassScreenStore> f37895b;

    public K5(E5 e10, p139k7.b<PriorityPassScreenStore> bVar) {
        this.f37894a = e10;
        this.f37895b = bVar;
    }

    public static K5 a(E5 e10, p139k7.b<PriorityPassScreenStore> bVar) {
        return new K5(e10, bVar);
    }

    public static FacilityDetailScreenStore c(E5 e10, PriorityPassScreenStore priorityPassScreenStore) {
        return (FacilityDetailScreenStore) p022b7.g.e(e10.a(priorityPassScreenStore));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FacilityDetailScreenStore get() {
        return c(this.f37894a, this.f37895b.get());
    }
}
