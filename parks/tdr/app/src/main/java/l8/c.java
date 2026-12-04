package l8;

import jp.tokyodisneyresort.portalapp.domain.recommendfoods.RecommendFoodsService;
import p015f7.d;

/* JADX INFO: compiled from: RecommendFoodsLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class c implements d<b> {
    private final p042o7.b<RecommendFoodsService> a;

    public c(p042o7.b<RecommendFoodsService> bVar) {
        this.a = bVar;
    }

    public static c a(p042o7.b<RecommendFoodsService> bVar) {
        return new c(bVar);
    }

    public static b c(RecommendFoodsService recommendFoodsService) {
        return new b(recommendFoodsService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.a.get());
    }
}
