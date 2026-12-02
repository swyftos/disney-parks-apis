package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenPremierAccessService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenPremierAccessServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1766o implements p015f7.d<CtokenPremierAccessService> {
    private final p042o7.b<Retrofit> a;

    public C1766o(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1766o a(p042o7.b<Retrofit> bVar) {
        return new C1766o(bVar);
    }

    public static CtokenPremierAccessService c(Retrofit retrofit) {
        return (CtokenPremierAccessService) p015f7.g.e(C1640a.a.n(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenPremierAccessService get() {
        return c(this.a.get());
    }
}
