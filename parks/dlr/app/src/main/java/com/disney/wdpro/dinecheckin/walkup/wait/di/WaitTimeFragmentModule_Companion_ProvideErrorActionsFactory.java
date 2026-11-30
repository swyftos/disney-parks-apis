package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeFragment;
import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WalkUpErrorViewBinder;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_Companion_ProvideErrorActionsFactory implements e<WalkUpErrorViewBinder.Actions> {
    private final j<k<WaitTimeViewModel>> factoryProvider;
    private final j<WaitTimeFragment> fragmentProvider;

    private WaitTimeFragmentModule_Companion_ProvideErrorActionsFactory(j<WaitTimeFragment> jVar, j<k<WaitTimeViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static WaitTimeFragmentModule_Companion_ProvideErrorActionsFactory create(j<WaitTimeFragment> jVar, j<k<WaitTimeViewModel>> jVar2) {
        return new WaitTimeFragmentModule_Companion_ProvideErrorActionsFactory(jVar, jVar2);
    }

    public static WalkUpErrorViewBinder.Actions provideErrorActions(WaitTimeFragment waitTimeFragment, k<WaitTimeViewModel> kVar) {
        return (WalkUpErrorViewBinder.Actions) i.e(WaitTimeFragmentModule.INSTANCE.provideErrorActions(waitTimeFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpErrorViewBinder.Actions m239get() {
        return provideErrorActions((WaitTimeFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
