package com.disney.wdpro.virtualqueue.ui.common;

import com.disney.wdpro.virtualqueue.ui.my_queues.PositionAdapter;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class QueuesPositionsAdapter_Factory_Factory implements tk0.e<QueuesPositionsAdapter.Factory> {
    private final tk0.j<PositionAdapter.Factory> positionAdapterFactoryProvider;
    private final tk0.j<VirtualQueueSecretTapAdapter.Factory> secretTapAdapterFactoryProvider;

    private QueuesPositionsAdapter_Factory_Factory(tk0.j<VirtualQueueSecretTapAdapter.Factory> jVar, tk0.j<PositionAdapter.Factory> jVar2) {
        this.secretTapAdapterFactoryProvider = jVar;
        this.positionAdapterFactoryProvider = jVar2;
    }

    public static QueuesPositionsAdapter_Factory_Factory create(tk0.j<VirtualQueueSecretTapAdapter.Factory> jVar, tk0.j<PositionAdapter.Factory> jVar2) {
        return new QueuesPositionsAdapter_Factory_Factory(jVar, jVar2);
    }

    public static QueuesPositionsAdapter.Factory newInstance(VirtualQueueSecretTapAdapter.Factory factory, PositionAdapter.Factory factory2) {
        return new QueuesPositionsAdapter.Factory(factory, factory2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public QueuesPositionsAdapter.Factory m235get() {
        return newInstance((VirtualQueueSecretTapAdapter.Factory) this.secretTapAdapterFactoryProvider.get(), (PositionAdapter.Factory) this.positionAdapterFactoryProvider.get());
    }
}
