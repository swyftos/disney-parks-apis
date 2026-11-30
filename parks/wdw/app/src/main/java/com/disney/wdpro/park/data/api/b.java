package com.disney.wdpro.park.data.api;

import com.disney.wdpro.commons.x;
import i40.d;
import jm0.e;
import jm0.j;
import ko.m;

/* JADX INFO: loaded from: classes22.dex */
public final class b implements e<a> {
    private final j<m> preferencesApiClientProvider;
    private final j<d> preferencesEnvironmentProvider;
    private final j<x> timeProvider;

    private b(j<d> jVar, j<m> jVar2, j<x> jVar3) {
        this.preferencesEnvironmentProvider = jVar;
        this.preferencesApiClientProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static b a(j<d> jVar, j<m> jVar2, j<x> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(d dVar, m mVar, x xVar) {
        return new a(dVar, mVar, xVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((d) this.preferencesEnvironmentProvider.get(), (m) this.preferencesApiClientProvider.get(), (x) this.timeProvider.get());
    }
}
