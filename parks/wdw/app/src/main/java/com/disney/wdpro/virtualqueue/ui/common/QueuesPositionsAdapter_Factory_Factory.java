package com.disney.wdpro.virtualqueue.ui.common;

import com.disney.wdpro.virtualqueue.ui.my_queues.PositionAdapter;

/* JADX INFO: loaded from: classes30.dex */
public final class QueuesPositionsAdapter_Factory_Factory implements jm0.e<QueuesPositionsAdapter.Factory> {
    private final jm0.j<PositionAdapter.Factory> positionAdapterFactoryProvider;
    private final jm0.j<VirtualQueueSecretTapAdapter.Factory> secretTapAdapterFactoryProvider;

    private QueuesPositionsAdapter_Factory_Factory(jm0.j<VirtualQueueSecretTapAdapter.Factory> jVar, jm0.j<PositionAdapter.Factory> jVar2) {
        this.secretTapAdapterFactoryProvider = jVar;
        this.positionAdapterFactoryProvider = jVar2;
    }

    public static QueuesPositionsAdapter_Factory_Factory create(jm0.j<VirtualQueueSecretTapAdapter.Factory> jVar, jm0.j<PositionAdapter.Factory> jVar2) {
        return new QueuesPositionsAdapter_Factory_Factory(jVar, jVar2);
    }

    public static QueuesPositionsAdapter.Factory newInstance(VirtualQueueSecretTapAdapter.Factory factory, PositionAdapter.Factory factory2) {
        return new QueuesPositionsAdapter.Factory(factory, factory2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public QueuesPositionsAdapter.Factory m138get() {
        return newInstance((VirtualQueueSecretTapAdapter.Factory) this.secretTapAdapterFactoryProvider.get(), (PositionAdapter.Factory) this.positionAdapterFactoryProvider.get());
    }
}
