package p140k8;

import jp.tokyodisneyresort.portalapp.domain.recommendfoods.RecommendFoodsService;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: RecommendFoodsLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c implements d<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<RecommendFoodsService> f47165a;

    public c(b<RecommendFoodsService> bVar) {
        this.f47165a = bVar;
    }

    public static c a(b<RecommendFoodsService> bVar) {
        return new c(bVar);
    }

    public static b c(RecommendFoodsService recommendFoodsService) {
        return new b(recommendFoodsService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.f47165a.get());
    }
}
