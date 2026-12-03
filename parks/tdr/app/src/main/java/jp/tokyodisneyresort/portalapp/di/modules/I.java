package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.NewsService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideNewsListServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class I implements p015f7.d<NewsService> {
    private final p042o7.b<Retrofit> a;

    public I(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static I a(p042o7.b<Retrofit> bVar) {
        return new I(bVar);
    }

    public static NewsService c(Retrofit retrofit) {
        return (NewsService) p015f7.g.e(C1640a.a.H(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NewsService get() {
        return c(this.a.get());
    }
}
