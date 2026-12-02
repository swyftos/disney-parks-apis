package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenStandbyPassAttractionService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenStandbyPassAttractionServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1784q implements p015f7.d<CtokenStandbyPassAttractionService> {
    private final p042o7.b<Retrofit> a;

    public C1784q(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1784q a(p042o7.b<Retrofit> bVar) {
        return new C1784q(bVar);
    }

    public static CtokenStandbyPassAttractionService c(Retrofit retrofit) {
        return (CtokenStandbyPassAttractionService) p015f7.g.e(C1640a.a.p(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenStandbyPassAttractionService get() {
        return c(this.a.get());
    }
}
