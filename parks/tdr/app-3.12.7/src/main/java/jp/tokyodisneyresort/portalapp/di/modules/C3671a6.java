package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.RecommendFoodsDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.recommendfoodsdetail.RecommendFoodsDetailActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.a6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RecommendFoodsDetailScreenModule_ProvideRecommendFoodsDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3671a6 implements p022b7.d<RecommendFoodsDetailScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y5 f38104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<RecommendFoodsDetailActivity> f38105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38106c;

    public C3671a6(Y5 y10, p139k7.b<RecommendFoodsDetailActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38104a = y10;
        this.f38105b = bVar;
        this.f38106c = bVar2;
    }

    public static C3671a6 a(Y5 y10, p139k7.b<RecommendFoodsDetailActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new C3671a6(y10, bVar, bVar2);
    }

    public static RecommendFoodsDetailScreenStore c(Y5 y10, RecommendFoodsDetailActivity recommendFoodsDetailActivity, androidx.lifecycle.K.b bVar) {
        return (RecommendFoodsDetailScreenStore) p022b7.g.e(y10.b(recommendFoodsDetailActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RecommendFoodsDetailScreenStore get() {
        return c(this.f38104a, this.f38105b.get(), this.f38106c.get());
    }
}
