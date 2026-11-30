package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeFragment;
import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeHeaderViewBinder;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_Companion_ProvideCheckInPartySizeStepperListenerFactory implements e<WaitTimeHeaderViewBinder.Actions> {
    private final j<k<WaitTimeViewModel>> factoryProvider;
    private final j<WaitTimeFragment> fragmentProvider;

    private WaitTimeFragmentModule_Companion_ProvideCheckInPartySizeStepperListenerFactory(j<WaitTimeFragment> jVar, j<k<WaitTimeViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static WaitTimeFragmentModule_Companion_ProvideCheckInPartySizeStepperListenerFactory create(j<WaitTimeFragment> jVar, j<k<WaitTimeViewModel>> jVar2) {
        return new WaitTimeFragmentModule_Companion_ProvideCheckInPartySizeStepperListenerFactory(jVar, jVar2);
    }

    public static WaitTimeHeaderViewBinder.Actions provideCheckInPartySizeStepperListener(WaitTimeFragment waitTimeFragment, k<WaitTimeViewModel> kVar) {
        return (WaitTimeHeaderViewBinder.Actions) i.e(WaitTimeFragmentModule.INSTANCE.provideCheckInPartySizeStepperListener(waitTimeFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WaitTimeHeaderViewBinder.Actions m238get() {
        return provideCheckInPartySizeStepperListener((WaitTimeFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
