package com.disney.wdpro.dinecheckin.walkup.search.di;

import com.disney.wdpro.dinecheckin.dine.adapter.da.PreciseLocationServiceDA;
import com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchFragment;
import com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpSearchModule_Companion_ProvidePreciseLocationServicesActionFactory implements e<PreciseLocationServiceDA.ActionListener> {
    private final j<k<WalkUpSearchViewModel>> factoryProvider;
    private final j<WalkUpSearchFragment> fragmentProvider;

    private WalkUpSearchModule_Companion_ProvidePreciseLocationServicesActionFactory(j<WalkUpSearchFragment> jVar, j<k<WalkUpSearchViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static WalkUpSearchModule_Companion_ProvidePreciseLocationServicesActionFactory create(j<WalkUpSearchFragment> jVar, j<k<WalkUpSearchViewModel>> jVar2) {
        return new WalkUpSearchModule_Companion_ProvidePreciseLocationServicesActionFactory(jVar, jVar2);
    }

    public static PreciseLocationServiceDA.ActionListener providePreciseLocationServicesAction(WalkUpSearchFragment walkUpSearchFragment, k<WalkUpSearchViewModel> kVar) {
        return (PreciseLocationServiceDA.ActionListener) i.e(WalkUpSearchModule.INSTANCE.providePreciseLocationServicesAction(walkUpSearchFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreciseLocationServiceDA.ActionListener m208get() {
        return providePreciseLocationServicesAction((WalkUpSearchFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
