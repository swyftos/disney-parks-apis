package com.disney.wdpro.dinecheckin.walkup.di;

import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivityNavigator;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivityNavigatorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListActivityModule_ProvideWalkUpListNavigatorFactory implements e<WalkUpListActivityNavigator> {
    private final j<WalkUpListActivityNavigatorImpl> implProvider;
    private final WalkUpListActivityModule module;

    private WalkUpListActivityModule_ProvideWalkUpListNavigatorFactory(WalkUpListActivityModule walkUpListActivityModule, j<WalkUpListActivityNavigatorImpl> jVar) {
        this.module = walkUpListActivityModule;
        this.implProvider = jVar;
    }

    public static WalkUpListActivityModule_ProvideWalkUpListNavigatorFactory create(WalkUpListActivityModule walkUpListActivityModule, j<WalkUpListActivityNavigatorImpl> jVar) {
        return new WalkUpListActivityModule_ProvideWalkUpListNavigatorFactory(walkUpListActivityModule, jVar);
    }

    public static WalkUpListActivityNavigator provideWalkUpListNavigator(WalkUpListActivityModule walkUpListActivityModule, WalkUpListActivityNavigatorImpl walkUpListActivityNavigatorImpl) {
        return (WalkUpListActivityNavigator) i.e(walkUpListActivityModule.provideWalkUpListNavigator(walkUpListActivityNavigatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpListActivityNavigator m179get() {
        return provideWalkUpListNavigator(this.module, (WalkUpListActivityNavigatorImpl) this.implProvider.get());
    }
}
