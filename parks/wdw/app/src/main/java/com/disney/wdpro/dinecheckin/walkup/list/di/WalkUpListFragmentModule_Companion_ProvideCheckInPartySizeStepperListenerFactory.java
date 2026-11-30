package com.disney.wdpro.dinecheckin.walkup.list.di;

import com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragment;
import com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListItemDA;
import com.disney.wdpro.fnb.commons.k;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class WalkUpListFragmentModule_Companion_ProvideCheckInPartySizeStepperListenerFactory implements e<WalkUpListItemDA.Actions> {
    private final j<k<WalkUpListFragmentViewModel>> factoryProvider;
    private final j<WalkUpListFragment> fragmentProvider;

    private WalkUpListFragmentModule_Companion_ProvideCheckInPartySizeStepperListenerFactory(j<WalkUpListFragment> jVar, j<k<WalkUpListFragmentViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static WalkUpListFragmentModule_Companion_ProvideCheckInPartySizeStepperListenerFactory create(j<WalkUpListFragment> jVar, j<k<WalkUpListFragmentViewModel>> jVar2) {
        return new WalkUpListFragmentModule_Companion_ProvideCheckInPartySizeStepperListenerFactory(jVar, jVar2);
    }

    public static WalkUpListItemDA.Actions provideCheckInPartySizeStepperListener(WalkUpListFragment walkUpListFragment, k<WalkUpListFragmentViewModel> kVar) {
        return (WalkUpListItemDA.Actions) i.e(WalkUpListFragmentModule.INSTANCE.provideCheckInPartySizeStepperListener(walkUpListFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpListItemDA.Actions m191get() {
        return provideCheckInPartySizeStepperListener((WalkUpListFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
