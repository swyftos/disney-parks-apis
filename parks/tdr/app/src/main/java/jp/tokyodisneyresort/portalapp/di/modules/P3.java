package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.NewsDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.NewsDetailActivity;

/* JADX INFO: compiled from: NewsDetailScreenModule_ProvideNewsDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class P3 implements p015f7.d<NewsDetailScreenStore> {
    private final N3 a;
    private final p042o7.b<NewsDetailActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public P3(N3 n3, p042o7.b<NewsDetailActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = n3;
        this.b = bVar;
        this.c = bVar2;
    }

    public static P3 a(N3 n3, p042o7.b<NewsDetailActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new P3(n3, bVar, bVar2);
    }

    public static NewsDetailScreenStore c(N3 n3, NewsDetailActivity newsDetailActivity, androidx.lifecycle.K.b bVar) {
        return (NewsDetailScreenStore) p015f7.g.e(n3.b(newsDetailActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NewsDetailScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
