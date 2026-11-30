package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.common.VirtualQueueSecretTapAdapter;
import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueCardAdapter;
import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueMainAdapter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class SelectQueueFragmentModule_ProvideSelectQueueMainAdapterFactory$virtual_queue_lib_releaseFactory implements e<SelectQueueMainAdapter.Factory> {
    private final SelectQueueFragmentModule module;
    private final j<VirtualQueueSecretTapAdapter.Factory> secretTapAdapterFactoryProvider;
    private final j<SelectQueueCardAdapter.Factory> selectQueueCardAdapterFactoryProvider;

    private SelectQueueFragmentModule_ProvideSelectQueueMainAdapterFactory$virtual_queue_lib_releaseFactory(SelectQueueFragmentModule selectQueueFragmentModule, j<VirtualQueueSecretTapAdapter.Factory> jVar, j<SelectQueueCardAdapter.Factory> jVar2) {
        this.module = selectQueueFragmentModule;
        this.secretTapAdapterFactoryProvider = jVar;
        this.selectQueueCardAdapterFactoryProvider = jVar2;
    }

    public static SelectQueueFragmentModule_ProvideSelectQueueMainAdapterFactory$virtual_queue_lib_releaseFactory create(SelectQueueFragmentModule selectQueueFragmentModule, j<VirtualQueueSecretTapAdapter.Factory> jVar, j<SelectQueueCardAdapter.Factory> jVar2) {
        return new SelectQueueFragmentModule_ProvideSelectQueueMainAdapterFactory$virtual_queue_lib_releaseFactory(selectQueueFragmentModule, jVar, jVar2);
    }

    public static SelectQueueMainAdapter.Factory provideSelectQueueMainAdapterFactory$virtual_queue_lib_release(SelectQueueFragmentModule selectQueueFragmentModule, VirtualQueueSecretTapAdapter.Factory factory, SelectQueueCardAdapter.Factory factory2) {
        return (SelectQueueMainAdapter.Factory) i.e(selectQueueFragmentModule.provideSelectQueueMainAdapterFactory$virtual_queue_lib_release(factory, factory2));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelectQueueMainAdapter.Factory m167get() {
        return provideSelectQueueMainAdapterFactory$virtual_queue_lib_release(this.module, (VirtualQueueSecretTapAdapter.Factory) this.secretTapAdapterFactoryProvider.get(), (SelectQueueCardAdapter.Factory) this.selectQueueCardAdapterFactoryProvider.get());
    }
}
