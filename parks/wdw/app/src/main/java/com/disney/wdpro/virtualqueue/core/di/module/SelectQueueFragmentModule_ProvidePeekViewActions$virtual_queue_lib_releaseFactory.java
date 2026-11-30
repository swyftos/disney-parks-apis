package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActions;
import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActionsImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class SelectQueueFragmentModule_ProvidePeekViewActions$virtual_queue_lib_releaseFactory implements e<PeekViewActions> {
    private final SelectQueueFragmentModule module;
    private final j<PeekViewActionsImpl> peekViewActionsImplProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private SelectQueueFragmentModule_ProvidePeekViewActions$virtual_queue_lib_releaseFactory(SelectQueueFragmentModule selectQueueFragmentModule, j<ProxyFactory> jVar, j<PeekViewActionsImpl> jVar2) {
        this.module = selectQueueFragmentModule;
        this.proxyFactoryProvider = jVar;
        this.peekViewActionsImplProvider = jVar2;
    }

    public static SelectQueueFragmentModule_ProvidePeekViewActions$virtual_queue_lib_releaseFactory create(SelectQueueFragmentModule selectQueueFragmentModule, j<ProxyFactory> jVar, j<PeekViewActionsImpl> jVar2) {
        return new SelectQueueFragmentModule_ProvidePeekViewActions$virtual_queue_lib_releaseFactory(selectQueueFragmentModule, jVar, jVar2);
    }

    public static PeekViewActions providePeekViewActions$virtual_queue_lib_release(SelectQueueFragmentModule selectQueueFragmentModule, ProxyFactory proxyFactory, PeekViewActionsImpl peekViewActionsImpl) {
        return (PeekViewActions) i.e(selectQueueFragmentModule.providePeekViewActions$virtual_queue_lib_release(proxyFactory, peekViewActionsImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PeekViewActions m50get() {
        return providePeekViewActions$virtual_queue_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (PeekViewActionsImpl) this.peekViewActionsImplProvider.get());
    }
}
