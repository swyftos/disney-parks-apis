package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeFragment;
import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeGenericErrorDA;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_Companion_ProvideGenericErrorActionsFactory implements e<WaitTimeGenericErrorDA.Actions> {
    private final j<k<WaitTimeViewModel>> factoryProvider;
    private final j<WaitTimeFragment> fragmentProvider;

    private WaitTimeFragmentModule_Companion_ProvideGenericErrorActionsFactory(j<WaitTimeFragment> jVar, j<k<WaitTimeViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static WaitTimeFragmentModule_Companion_ProvideGenericErrorActionsFactory create(j<WaitTimeFragment> jVar, j<k<WaitTimeViewModel>> jVar2) {
        return new WaitTimeFragmentModule_Companion_ProvideGenericErrorActionsFactory(jVar, jVar2);
    }

    public static WaitTimeGenericErrorDA.Actions provideGenericErrorActions(WaitTimeFragment waitTimeFragment, k<WaitTimeViewModel> kVar) {
        return (WaitTimeGenericErrorDA.Actions) i.e(WaitTimeFragmentModule.INSTANCE.provideGenericErrorActions(waitTimeFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WaitTimeGenericErrorDA.Actions m240get() {
        return provideGenericErrorActions((WaitTimeFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
