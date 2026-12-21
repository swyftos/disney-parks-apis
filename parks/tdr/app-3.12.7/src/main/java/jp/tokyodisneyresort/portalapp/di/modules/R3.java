package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.NewsDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.NewsDetailActivity;

/* JADX INFO: compiled from: NewsDetailScreenModule_ProvideNewsDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class R3 implements p022b7.d<NewsDetailScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P3 f37981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<NewsDetailActivity> f37982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f37983c;

    public R3(P3 p10, p139k7.b<NewsDetailActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f37981a = p10;
        this.f37982b = bVar;
        this.f37983c = bVar2;
    }

    public static R3 a(P3 p10, p139k7.b<NewsDetailActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new R3(p10, bVar, bVar2);
    }

    public static NewsDetailScreenStore c(P3 p10, NewsDetailActivity newsDetailActivity, androidx.lifecycle.K.b bVar) {
        return (NewsDetailScreenStore) p022b7.g.e(p10.b(newsDetailActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NewsDetailScreenStore get() {
        return c(this.f37981a, this.f37982b.get(), this.f37983c.get());
    }
}
