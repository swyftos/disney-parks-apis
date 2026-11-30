package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.dinecheckin.checkin.view.WaitTimeStepperNumberPicker;
import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeFragment;
import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_Companion_ProvideCheckInHeaderListenerFactory implements e<WaitTimeStepperNumberPicker.Listener> {
    private final j<k<WaitTimeViewModel>> factoryProvider;
    private final j<WaitTimeFragment> fragmentProvider;

    private WaitTimeFragmentModule_Companion_ProvideCheckInHeaderListenerFactory(j<WaitTimeFragment> jVar, j<k<WaitTimeViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static WaitTimeFragmentModule_Companion_ProvideCheckInHeaderListenerFactory create(j<WaitTimeFragment> jVar, j<k<WaitTimeViewModel>> jVar2) {
        return new WaitTimeFragmentModule_Companion_ProvideCheckInHeaderListenerFactory(jVar, jVar2);
    }

    public static WaitTimeStepperNumberPicker.Listener provideCheckInHeaderListener(WaitTimeFragment waitTimeFragment, k<WaitTimeViewModel> kVar) {
        return (WaitTimeStepperNumberPicker.Listener) i.e(WaitTimeFragmentModule.INSTANCE.provideCheckInHeaderListener(waitTimeFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WaitTimeStepperNumberPicker.Listener m237get() {
        return provideCheckInHeaderListener((WaitTimeFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
