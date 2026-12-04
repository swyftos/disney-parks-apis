package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.NewsListScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.NewsListActivity;

/* JADX INFO: compiled from: NewsListScreenModule_ProvideNewsListScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class T3 implements p015f7.d<NewsListScreenStore> {
    private final R3 a;
    private final p042o7.b<NewsListActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public T3(R3 r3, p042o7.b<NewsListActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = r3;
        this.b = bVar;
        this.c = bVar2;
    }

    public static T3 a(R3 r3, p042o7.b<NewsListActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new T3(r3, bVar, bVar2);
    }

    public static NewsListScreenStore c(R3 r3, NewsListActivity newsListActivity, androidx.lifecycle.K.b bVar) {
        return (NewsListScreenStore) p015f7.g.e(r3.b(newsListActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NewsListScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
