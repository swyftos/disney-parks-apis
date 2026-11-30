package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.common.QueuesPositionsAdapter;
import com.disney.wdpro.virtualqueue.ui.common.VirtualQueueSecretTapAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PositionAdapter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class MyQueueFragmentModule_ProvidesQueuesPositionsAdapterFactory$virtual_queue_lib_releaseFactory implements e<QueuesPositionsAdapter.Factory> {
    private final MyQueueFragmentModule module;
    private final j<PositionAdapter.Factory> positionAdapterFactoryProvider;
    private final j<VirtualQueueSecretTapAdapter.Factory> secretTapFactoryProvider;

    private MyQueueFragmentModule_ProvidesQueuesPositionsAdapterFactory$virtual_queue_lib_releaseFactory(MyQueueFragmentModule myQueueFragmentModule, j<VirtualQueueSecretTapAdapter.Factory> jVar, j<PositionAdapter.Factory> jVar2) {
        this.module = myQueueFragmentModule;
        this.secretTapFactoryProvider = jVar;
        this.positionAdapterFactoryProvider = jVar2;
    }

    public static MyQueueFragmentModule_ProvidesQueuesPositionsAdapterFactory$virtual_queue_lib_releaseFactory create(MyQueueFragmentModule myQueueFragmentModule, j<VirtualQueueSecretTapAdapter.Factory> jVar, j<PositionAdapter.Factory> jVar2) {
        return new MyQueueFragmentModule_ProvidesQueuesPositionsAdapterFactory$virtual_queue_lib_releaseFactory(myQueueFragmentModule, jVar, jVar2);
    }

    public static QueuesPositionsAdapter.Factory providesQueuesPositionsAdapterFactory$virtual_queue_lib_release(MyQueueFragmentModule myQueueFragmentModule, VirtualQueueSecretTapAdapter.Factory factory, PositionAdapter.Factory factory2) {
        return (QueuesPositionsAdapter.Factory) i.e(myQueueFragmentModule.providesQueuesPositionsAdapterFactory$virtual_queue_lib_release(factory, factory2));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public QueuesPositionsAdapter.Factory m158get() {
        return providesQueuesPositionsAdapterFactory$virtual_queue_lib_release(this.module, (VirtualQueueSecretTapAdapter.Factory) this.secretTapFactoryProvider.get(), (PositionAdapter.Factory) this.positionAdapterFactoryProvider.get());
    }
}
