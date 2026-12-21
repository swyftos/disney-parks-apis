package Z7;

import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;

/* JADX INFO: compiled from: ClusterItemCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class d implements p022b7.d<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<LocationStoreWrapper> f14135a;

    public d(p139k7.b<LocationStoreWrapper> bVar) {
        this.f14135a = bVar;
    }

    public static d a(p139k7.b<LocationStoreWrapper> bVar) {
        return new d(bVar);
    }

    public static c c(LocationStoreWrapper locationStoreWrapper) {
        return new c(locationStoreWrapper);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c(this.f14135a.get());
    }
}
