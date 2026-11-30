package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.dinecheckin.dine.adapter.da.LocationServicesDA;
import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeFragment;
import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_Companion_ProvideLocationServicesActionFactory implements e<LocationServicesDA.ActionListener> {
    private final j<k<WaitTimeViewModel>> factoryProvider;
    private final j<WaitTimeFragment> fragmentProvider;

    private WaitTimeFragmentModule_Companion_ProvideLocationServicesActionFactory(j<WaitTimeFragment> jVar, j<k<WaitTimeViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static WaitTimeFragmentModule_Companion_ProvideLocationServicesActionFactory create(j<WaitTimeFragment> jVar, j<k<WaitTimeViewModel>> jVar2) {
        return new WaitTimeFragmentModule_Companion_ProvideLocationServicesActionFactory(jVar, jVar2);
    }

    public static LocationServicesDA.ActionListener provideLocationServicesAction(WaitTimeFragment waitTimeFragment, k<WaitTimeViewModel> kVar) {
        return (LocationServicesDA.ActionListener) i.e(WaitTimeFragmentModule.INSTANCE.provideLocationServicesAction(waitTimeFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationServicesDA.ActionListener m241get() {
        return provideLocationServicesAction((WaitTimeFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
