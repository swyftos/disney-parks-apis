package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenPremierAccessService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenPremierAccessServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3790o implements p022b7.d<CtokenPremierAccessService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38219a;

    public C3790o(p139k7.b<Retrofit> bVar) {
        this.f38219a = bVar;
    }

    public static C3790o a(p139k7.b<Retrofit> bVar) {
        return new C3790o(bVar);
    }

    public static CtokenPremierAccessService c(Retrofit retrofit) {
        return (CtokenPremierAccessService) p022b7.g.e(C3664a.f38095a.n(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenPremierAccessService get() {
        return c(this.f38219a.get());
    }
}
