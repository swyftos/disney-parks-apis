package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.ETagFacilityService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideETagFacilityServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3852v implements p022b7.d<ETagFacilityService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38325a;

    public C3852v(p139k7.b<Retrofit> bVar) {
        this.f38325a = bVar;
    }

    public static C3852v a(p139k7.b<Retrofit> bVar) {
        return new C3852v(bVar);
    }

    public static ETagFacilityService c(Retrofit retrofit) {
        return (ETagFacilityService) p022b7.g.e(C3664a.f38095a.u(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ETagFacilityService get() {
        return c(this.f38325a.get());
    }
}
