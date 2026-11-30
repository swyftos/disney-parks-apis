package com.disney.wdpro.virtualqueue.ui.select_queue;

import com.disney.wdpro.virtualqueue.ui.common.VirtualQueueSecretTapAdapter;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class SelectQueueMainAdapter_Factory_Factory implements dl0.e<SelectQueueMainAdapter.Factory> {
    private final j<VirtualQueueSecretTapAdapter.Factory> secretTapAdapterFactoryProvider;
    private final j<SelectQueueCardAdapter.Factory> selectQueueCardAdapterFactoryProvider;

    private SelectQueueMainAdapter_Factory_Factory(j<VirtualQueueSecretTapAdapter.Factory> jVar, j<SelectQueueCardAdapter.Factory> jVar2) {
        this.secretTapAdapterFactoryProvider = jVar;
        this.selectQueueCardAdapterFactoryProvider = jVar2;
    }

    public static SelectQueueMainAdapter_Factory_Factory create(j<VirtualQueueSecretTapAdapter.Factory> jVar, j<SelectQueueCardAdapter.Factory> jVar2) {
        return new SelectQueueMainAdapter_Factory_Factory(jVar, jVar2);
    }

    public static SelectQueueMainAdapter.Factory newInstance(VirtualQueueSecretTapAdapter.Factory factory, SelectQueueCardAdapter.Factory factory2) {
        return new SelectQueueMainAdapter.Factory(factory, factory2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelectQueueMainAdapter.Factory m291get() {
        return newInstance((VirtualQueueSecretTapAdapter.Factory) this.secretTapAdapterFactoryProvider.get(), (SelectQueueCardAdapter.Factory) this.selectQueueCardAdapterFactoryProvider.get());
    }
}
