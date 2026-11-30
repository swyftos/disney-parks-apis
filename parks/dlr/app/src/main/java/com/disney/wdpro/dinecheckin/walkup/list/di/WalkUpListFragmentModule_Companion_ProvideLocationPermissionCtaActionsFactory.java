package com.disney.wdpro.dinecheckin.walkup.list.di;

import com.disney.wdpro.dinecheckin.dine.adapter.da.LocationServicesDA;
import com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragment;
import com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListFragmentModule_Companion_ProvideLocationPermissionCtaActionsFactory implements e<LocationServicesDA.ActionListener> {
    private final j<k<WalkUpListFragmentViewModel>> factoryProvider;
    private final j<WalkUpListFragment> fragmentProvider;

    private WalkUpListFragmentModule_Companion_ProvideLocationPermissionCtaActionsFactory(j<WalkUpListFragment> jVar, j<k<WalkUpListFragmentViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static WalkUpListFragmentModule_Companion_ProvideLocationPermissionCtaActionsFactory create(j<WalkUpListFragment> jVar, j<k<WalkUpListFragmentViewModel>> jVar2) {
        return new WalkUpListFragmentModule_Companion_ProvideLocationPermissionCtaActionsFactory(jVar, jVar2);
    }

    public static LocationServicesDA.ActionListener provideLocationPermissionCtaActions(WalkUpListFragment walkUpListFragment, k<WalkUpListFragmentViewModel> kVar) {
        return (LocationServicesDA.ActionListener) i.e(WalkUpListFragmentModule.INSTANCE.provideLocationPermissionCtaActions(walkUpListFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationServicesDA.ActionListener m192get() {
        return provideLocationPermissionCtaActions((WalkUpListFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
