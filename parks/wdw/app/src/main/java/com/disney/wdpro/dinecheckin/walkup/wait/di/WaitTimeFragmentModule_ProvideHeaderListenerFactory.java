package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.dinecheckin.walkup.WaiTimeHeaderNavigator;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivityNavigatorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class WaitTimeFragmentModule_ProvideHeaderListenerFactory implements e<WaiTimeHeaderNavigator> {
    private final j<WalkUpListActivityNavigatorImpl> implProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideHeaderListenerFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<WalkUpListActivityNavigatorImpl> jVar) {
        this.module = waitTimeFragmentModule;
        this.implProvider = jVar;
    }

    public static WaitTimeFragmentModule_ProvideHeaderListenerFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<WalkUpListActivityNavigatorImpl> jVar) {
        return new WaitTimeFragmentModule_ProvideHeaderListenerFactory(waitTimeFragmentModule, jVar);
    }

    public static WaiTimeHeaderNavigator provideHeaderListener(WaitTimeFragmentModule waitTimeFragmentModule, WalkUpListActivityNavigatorImpl walkUpListActivityNavigatorImpl) {
        return (WaiTimeHeaderNavigator) i.e(waitTimeFragmentModule.provideHeaderListener(walkUpListActivityNavigatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WaiTimeHeaderNavigator m252get() {
        return provideHeaderListener(this.module, (WalkUpListActivityNavigatorImpl) this.implProvider.get());
    }
}
