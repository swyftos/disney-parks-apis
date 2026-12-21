package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenStandbyPassAttractionService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenStandbyPassAttractionServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3808q implements p022b7.d<CtokenStandbyPassAttractionService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38241a;

    public C3808q(p139k7.b<Retrofit> bVar) {
        this.f38241a = bVar;
    }

    public static C3808q a(p139k7.b<Retrofit> bVar) {
        return new C3808q(bVar);
    }

    public static CtokenStandbyPassAttractionService c(Retrofit retrofit) {
        return (CtokenStandbyPassAttractionService) p022b7.g.e(C3664a.f38095a.p(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenStandbyPassAttractionService get() {
        return c(this.f38241a.get());
    }
}
