package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.UrlService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideUrlServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1641a0 implements p015f7.d<UrlService> {
    private final p042o7.b<Retrofit> a;

    public C1641a0(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1641a0 a(p042o7.b<Retrofit> bVar) {
        return new C1641a0(bVar);
    }

    public static UrlService c(Retrofit retrofit) {
        return (UrlService) p015f7.g.e(C1640a.a.Y(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UrlService get() {
        return c(this.a.get());
    }
}
