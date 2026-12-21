package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.NewsListScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.NewsListActivity;

/* JADX INFO: compiled from: NewsListScreenModule_ProvideNewsListScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class V3 implements p022b7.d<NewsListScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T3 f38031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<NewsListActivity> f38032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38033c;

    public V3(T3 t10, p139k7.b<NewsListActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38031a = t10;
        this.f38032b = bVar;
        this.f38033c = bVar2;
    }

    public static V3 a(T3 t10, p139k7.b<NewsListActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new V3(t10, bVar, bVar2);
    }

    public static NewsListScreenStore c(T3 t10, NewsListActivity newsListActivity, androidx.lifecycle.K.b bVar) {
        return (NewsListScreenStore) p022b7.g.e(t10.b(newsListActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NewsListScreenStore get() {
        return c(this.f38031a, this.f38032b.get(), this.f38033c.get());
    }
}
