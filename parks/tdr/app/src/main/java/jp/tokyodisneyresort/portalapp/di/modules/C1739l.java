package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenFastPassService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenFastPassServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1739l implements p015f7.d<CtokenFastPassService> {
    private final p042o7.b<Retrofit> a;

    public C1739l(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1739l a(p042o7.b<Retrofit> bVar) {
        return new C1739l(bVar);
    }

    public static CtokenFastPassService c(Retrofit retrofit) {
        return (CtokenFastPassService) p015f7.g.e(C1640a.a.k(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenFastPassService get() {
        return c(this.a.get());
    }
}
