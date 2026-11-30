package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActions;
import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActionsImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class DetailFragmentModule_ProvidePeekViewActionsFactory implements e<PeekViewActions> {
    private final DetailFragmentModule module;
    private final j<PeekViewActionsImpl> peekViewActionsImplProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private DetailFragmentModule_ProvidePeekViewActionsFactory(DetailFragmentModule detailFragmentModule, j<ProxyFactory> jVar, j<PeekViewActionsImpl> jVar2) {
        this.module = detailFragmentModule;
        this.proxyFactoryProvider = jVar;
        this.peekViewActionsImplProvider = jVar2;
    }

    public static DetailFragmentModule_ProvidePeekViewActionsFactory create(DetailFragmentModule detailFragmentModule, j<ProxyFactory> jVar, j<PeekViewActionsImpl> jVar2) {
        return new DetailFragmentModule_ProvidePeekViewActionsFactory(detailFragmentModule, jVar, jVar2);
    }

    public static PeekViewActions providePeekViewActions(DetailFragmentModule detailFragmentModule, ProxyFactory proxyFactory, PeekViewActionsImpl peekViewActionsImpl) {
        return (PeekViewActions) i.e(detailFragmentModule.providePeekViewActions(proxyFactory, peekViewActionsImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PeekViewActions m122get() {
        return providePeekViewActions(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (PeekViewActionsImpl) this.peekViewActionsImplProvider.get());
    }
}
