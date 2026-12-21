package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenEntryRequestFacilitiesService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideEntryRequestsServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3870x implements p022b7.d<CtokenEntryRequestFacilitiesService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38351a;

    public C3870x(p139k7.b<Retrofit> bVar) {
        this.f38351a = bVar;
    }

    public static C3870x a(p139k7.b<Retrofit> bVar) {
        return new C3870x(bVar);
    }

    public static CtokenEntryRequestFacilitiesService c(Retrofit retrofit) {
        return (CtokenEntryRequestFacilitiesService) p022b7.g.e(C3664a.f38095a.w(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenEntryRequestFacilitiesService get() {
        return c(this.f38351a.get());
    }
}
