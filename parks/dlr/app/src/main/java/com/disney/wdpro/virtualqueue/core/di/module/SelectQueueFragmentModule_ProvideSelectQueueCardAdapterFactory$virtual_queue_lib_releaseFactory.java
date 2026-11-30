package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.interfaces.QueueStateManagement;
import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueCard;
import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueCardAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class SelectQueueFragmentModule_ProvideSelectQueueCardAdapterFactory$virtual_queue_lib_releaseFactory implements e<SelectQueueCardAdapter.Factory> {
    private final SelectQueueFragmentModule module;
    private final j<QueueStateManagement> queueStateManagementProvider;
    private final j<SelectQueueCard> selectQueueCardImplProvider;

    private SelectQueueFragmentModule_ProvideSelectQueueCardAdapterFactory$virtual_queue_lib_releaseFactory(SelectQueueFragmentModule selectQueueFragmentModule, j<SelectQueueCard> jVar, j<QueueStateManagement> jVar2) {
        this.module = selectQueueFragmentModule;
        this.selectQueueCardImplProvider = jVar;
        this.queueStateManagementProvider = jVar2;
    }

    public static SelectQueueFragmentModule_ProvideSelectQueueCardAdapterFactory$virtual_queue_lib_releaseFactory create(SelectQueueFragmentModule selectQueueFragmentModule, j<SelectQueueCard> jVar, j<QueueStateManagement> jVar2) {
        return new SelectQueueFragmentModule_ProvideSelectQueueCardAdapterFactory$virtual_queue_lib_releaseFactory(selectQueueFragmentModule, jVar, jVar2);
    }

    public static SelectQueueCardAdapter.Factory provideSelectQueueCardAdapterFactory$virtual_queue_lib_release(SelectQueueFragmentModule selectQueueFragmentModule, SelectQueueCard selectQueueCard, QueueStateManagement queueStateManagement) {
        return (SelectQueueCardAdapter.Factory) i.e(selectQueueFragmentModule.provideSelectQueueCardAdapterFactory$virtual_queue_lib_release(selectQueueCard, queueStateManagement));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelectQueueCardAdapter.Factory m148get() {
        return provideSelectQueueCardAdapterFactory$virtual_queue_lib_release(this.module, (SelectQueueCard) this.selectQueueCardImplProvider.get(), (QueueStateManagement) this.queueStateManagementProvider.get());
    }
}
