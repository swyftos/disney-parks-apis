package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.RecommendFoodsDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.recommendfoodsdetail.RecommendFoodsDetailActivity;

/* JADX INFO: compiled from: RecommendFoodsDetailScreenModule_ProvideRecommendFoodsDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Y5 implements p015f7.d<RecommendFoodsDetailScreenStore> {
    private final W5 a;
    private final p042o7.b<RecommendFoodsDetailActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public Y5(W5 w8, p042o7.b<RecommendFoodsDetailActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = w8;
        this.b = bVar;
        this.c = bVar2;
    }

    public static Y5 a(W5 w8, p042o7.b<RecommendFoodsDetailActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new Y5(w8, bVar, bVar2);
    }

    public static RecommendFoodsDetailScreenStore c(W5 w8, RecommendFoodsDetailActivity recommendFoodsDetailActivity, androidx.lifecycle.K.b bVar) {
        return (RecommendFoodsDetailScreenStore) p015f7.g.e(w8.b(recommendFoodsDetailActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RecommendFoodsDetailScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
