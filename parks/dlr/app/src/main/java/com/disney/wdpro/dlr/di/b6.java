package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dine.host.DineItineraryCacheManager;
import com.disney.wdpro.dine.host.DineItineraryCacheManagerImpl;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class b6 implements tk0.e<DineItineraryCacheManager> {
    private final tk0.j<DineItineraryCacheManagerImpl> dineItineraryCacheManagerProvider;
    private final y5 module;

    private b6(y5 y5Var, tk0.j<DineItineraryCacheManagerImpl> jVar) {
        this.module = y5Var;
        this.dineItineraryCacheManagerProvider = jVar;
    }

    public static b6 a(y5 y5Var, tk0.j<DineItineraryCacheManagerImpl> jVar) {
        return new b6(y5Var, jVar);
    }

    public static DineItineraryCacheManager c(y5 y5Var, DineItineraryCacheManagerImpl dineItineraryCacheManagerImpl) {
        return (DineItineraryCacheManager) tk0.i.e(y5Var.c(dineItineraryCacheManagerImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DineItineraryCacheManager get() {
        return c(this.module, (DineItineraryCacheManagerImpl) this.dineItineraryCacheManagerProvider.get());
    }
}
