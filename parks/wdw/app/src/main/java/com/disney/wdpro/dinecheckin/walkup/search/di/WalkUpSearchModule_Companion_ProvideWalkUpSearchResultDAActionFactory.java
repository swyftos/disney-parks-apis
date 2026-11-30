package com.disney.wdpro.dinecheckin.walkup.search.di;

import com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchFragment;
import com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchViewModel;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import com.disney.wdpro.fnb.commons.k;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class WalkUpSearchModule_Companion_ProvideWalkUpSearchResultDAActionFactory implements e<WalkUpSearchResultDA.ActionListener> {
    private final j<k<WalkUpSearchViewModel>> factoryProvider;
    private final j<WalkUpSearchFragment> fragmentProvider;

    private WalkUpSearchModule_Companion_ProvideWalkUpSearchResultDAActionFactory(j<WalkUpSearchFragment> jVar, j<k<WalkUpSearchViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static WalkUpSearchModule_Companion_ProvideWalkUpSearchResultDAActionFactory create(j<WalkUpSearchFragment> jVar, j<k<WalkUpSearchViewModel>> jVar2) {
        return new WalkUpSearchModule_Companion_ProvideWalkUpSearchResultDAActionFactory(jVar, jVar2);
    }

    public static WalkUpSearchResultDA.ActionListener provideWalkUpSearchResultDAAction(WalkUpSearchFragment walkUpSearchFragment, k<WalkUpSearchViewModel> kVar) {
        return (WalkUpSearchResultDA.ActionListener) i.e(WalkUpSearchModule.INSTANCE.provideWalkUpSearchResultDAAction(walkUpSearchFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpSearchResultDA.ActionListener m209get() {
        return provideWalkUpSearchResultDAAction((WalkUpSearchFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
