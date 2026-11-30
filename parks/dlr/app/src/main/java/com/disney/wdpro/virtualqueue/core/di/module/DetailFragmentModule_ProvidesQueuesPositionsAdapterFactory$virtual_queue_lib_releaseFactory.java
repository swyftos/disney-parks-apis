package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.common.QueuesPositionsAdapter;
import com.disney.wdpro.virtualqueue.ui.common.VirtualQueueSecretTapAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PositionAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class DetailFragmentModule_ProvidesQueuesPositionsAdapterFactory$virtual_queue_lib_releaseFactory implements e<QueuesPositionsAdapter.Factory> {
    private final DetailFragmentModule module;
    private final j<PositionAdapter.Factory> positionAdapterFactoryProvider;
    private final j<VirtualQueueSecretTapAdapter.Factory> secretTapFactoryProvider;

    private DetailFragmentModule_ProvidesQueuesPositionsAdapterFactory$virtual_queue_lib_releaseFactory(DetailFragmentModule detailFragmentModule, j<VirtualQueueSecretTapAdapter.Factory> jVar, j<PositionAdapter.Factory> jVar2) {
        this.module = detailFragmentModule;
        this.secretTapFactoryProvider = jVar;
        this.positionAdapterFactoryProvider = jVar2;
    }

    public static DetailFragmentModule_ProvidesQueuesPositionsAdapterFactory$virtual_queue_lib_releaseFactory create(DetailFragmentModule detailFragmentModule, j<VirtualQueueSecretTapAdapter.Factory> jVar, j<PositionAdapter.Factory> jVar2) {
        return new DetailFragmentModule_ProvidesQueuesPositionsAdapterFactory$virtual_queue_lib_releaseFactory(detailFragmentModule, jVar, jVar2);
    }

    public static QueuesPositionsAdapter.Factory providesQueuesPositionsAdapterFactory$virtual_queue_lib_release(DetailFragmentModule detailFragmentModule, VirtualQueueSecretTapAdapter.Factory factory, PositionAdapter.Factory factory2) {
        return (QueuesPositionsAdapter.Factory) i.e(detailFragmentModule.providesQueuesPositionsAdapterFactory$virtual_queue_lib_release(factory, factory2));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public QueuesPositionsAdapter.Factory m127get() {
        return providesQueuesPositionsAdapterFactory$virtual_queue_lib_release(this.module, (VirtualQueueSecretTapAdapter.Factory) this.secretTapFactoryProvider.get(), (PositionAdapter.Factory) this.positionAdapterFactoryProvider.get());
    }
}
