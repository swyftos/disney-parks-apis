package p036c8;

import jp.tokyodisneyresort.portalapp.domain.apis.NewsService;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: NewsLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class j implements d<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<NewsService> f23183a;

    public j(b<NewsService> bVar) {
        this.f23183a = bVar;
    }

    public static j a(b<NewsService> bVar) {
        return new j(bVar);
    }

    public static i c(NewsService newsService) {
        return new i(newsService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c(this.f23183a.get());
    }
}
