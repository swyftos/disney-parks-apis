package com.disney.wdpro.wayfindingui.manager;

import jm0.j;
import ko.h;
import oo.e0;
import oo.m;
import oo.n;

/* JADX INFO: loaded from: classes30.dex */
public final class g implements jm0.e<f> {
    private final j<m> facilityRepositoryProvider;
    private final j<h> facilitySearchApiClientProvider;
    private final j<n> facilityStatusRepositoryProvider;
    private final j<o90.a> navigationApiClientProvider;
    private final j<e0> schedulesRepositoryProvider;
    private final j<b> wayfindingConfigProvider;

    private g(j<n> jVar, j<e0> jVar2, j<m> jVar3, j<b> jVar4, j<o90.a> jVar5, j<h> jVar6) {
        this.facilityStatusRepositoryProvider = jVar;
        this.schedulesRepositoryProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.wayfindingConfigProvider = jVar4;
        this.navigationApiClientProvider = jVar5;
        this.facilitySearchApiClientProvider = jVar6;
    }

    public static g a(j<n> jVar, j<e0> jVar2, j<m> jVar3, j<b> jVar4, j<o90.a> jVar5, j<h> jVar6) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static f c(n nVar, e0 e0Var, m mVar, b bVar, o90.a aVar, h hVar) {
        return new f(nVar, e0Var, mVar, bVar, aVar, hVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((n) this.facilityStatusRepositoryProvider.get(), (e0) this.schedulesRepositoryProvider.get(), (m) this.facilityRepositoryProvider.get(), (b) this.wayfindingConfigProvider.get(), (o90.a) this.navigationApiClientProvider.get(), (h) this.facilitySearchApiClientProvider.get());
    }
}
