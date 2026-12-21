package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.NewsService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideNewsListServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class I implements p022b7.d<NewsService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f37863a;

    public I(p139k7.b<Retrofit> bVar) {
        this.f37863a = bVar;
    }

    public static I a(p139k7.b<Retrofit> bVar) {
        return new I(bVar);
    }

    public static NewsService c(Retrofit retrofit) {
        return (NewsService) p022b7.g.e(C3664a.f38095a.H(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NewsService get() {
        return c(this.f37863a.get());
    }
}
