package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActions;
import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActionsImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VirtualQueueConfirmationFragmentModule_ProvidePeekViewActions$virtual_queue_lib_releaseFactory implements e<PeekViewActions> {
    private final VirtualQueueConfirmationFragmentModule module;
    private final j<PeekViewActionsImpl> peekViewActionsImplProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private VirtualQueueConfirmationFragmentModule_ProvidePeekViewActions$virtual_queue_lib_releaseFactory(VirtualQueueConfirmationFragmentModule virtualQueueConfirmationFragmentModule, j<ProxyFactory> jVar, j<PeekViewActionsImpl> jVar2) {
        this.module = virtualQueueConfirmationFragmentModule;
        this.proxyFactoryProvider = jVar;
        this.peekViewActionsImplProvider = jVar2;
    }

    public static VirtualQueueConfirmationFragmentModule_ProvidePeekViewActions$virtual_queue_lib_releaseFactory create(VirtualQueueConfirmationFragmentModule virtualQueueConfirmationFragmentModule, j<ProxyFactory> jVar, j<PeekViewActionsImpl> jVar2) {
        return new VirtualQueueConfirmationFragmentModule_ProvidePeekViewActions$virtual_queue_lib_releaseFactory(virtualQueueConfirmationFragmentModule, jVar, jVar2);
    }

    public static PeekViewActions providePeekViewActions$virtual_queue_lib_release(VirtualQueueConfirmationFragmentModule virtualQueueConfirmationFragmentModule, ProxyFactory proxyFactory, PeekViewActionsImpl peekViewActionsImpl) {
        return (PeekViewActions) i.e(virtualQueueConfirmationFragmentModule.providePeekViewActions$virtual_queue_lib_release(proxyFactory, peekViewActionsImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PeekViewActions m157get() {
        return providePeekViewActions$virtual_queue_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (PeekViewActionsImpl) this.peekViewActionsImplProvider.get());
    }
}
