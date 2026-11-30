package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.common.QueuesPositionsAdapter;
import com.disney.wdpro.virtualqueue.ui.common.VirtualQueueSecretTapAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PositionAdapter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VirtualQueueConfirmationFragmentModule_ProvidesQueuesPositionsAdapterFactory$virtual_queue_lib_releaseFactory implements e<QueuesPositionsAdapter.Factory> {
    private final VirtualQueueConfirmationFragmentModule module;
    private final j<PositionAdapter.Factory> positionAdapterFactoryProvider;
    private final j<VirtualQueueSecretTapAdapter.Factory> secretTapFactoryProvider;

    private VirtualQueueConfirmationFragmentModule_ProvidesQueuesPositionsAdapterFactory$virtual_queue_lib_releaseFactory(VirtualQueueConfirmationFragmentModule virtualQueueConfirmationFragmentModule, j<VirtualQueueSecretTapAdapter.Factory> jVar, j<PositionAdapter.Factory> jVar2) {
        this.module = virtualQueueConfirmationFragmentModule;
        this.secretTapFactoryProvider = jVar;
        this.positionAdapterFactoryProvider = jVar2;
    }

    public static VirtualQueueConfirmationFragmentModule_ProvidesQueuesPositionsAdapterFactory$virtual_queue_lib_releaseFactory create(VirtualQueueConfirmationFragmentModule virtualQueueConfirmationFragmentModule, j<VirtualQueueSecretTapAdapter.Factory> jVar, j<PositionAdapter.Factory> jVar2) {
        return new VirtualQueueConfirmationFragmentModule_ProvidesQueuesPositionsAdapterFactory$virtual_queue_lib_releaseFactory(virtualQueueConfirmationFragmentModule, jVar, jVar2);
    }

    public static QueuesPositionsAdapter.Factory providesQueuesPositionsAdapterFactory$virtual_queue_lib_release(VirtualQueueConfirmationFragmentModule virtualQueueConfirmationFragmentModule, VirtualQueueSecretTapAdapter.Factory factory, PositionAdapter.Factory factory2) {
        return (QueuesPositionsAdapter.Factory) i.e(virtualQueueConfirmationFragmentModule.providesQueuesPositionsAdapterFactory$virtual_queue_lib_release(factory, factory2));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public QueuesPositionsAdapter.Factory m179get() {
        return providesQueuesPositionsAdapterFactory$virtual_queue_lib_release(this.module, (VirtualQueueSecretTapAdapter.Factory) this.secretTapFactoryProvider.get(), (PositionAdapter.Factory) this.positionAdapterFactoryProvider.get());
    }
}
