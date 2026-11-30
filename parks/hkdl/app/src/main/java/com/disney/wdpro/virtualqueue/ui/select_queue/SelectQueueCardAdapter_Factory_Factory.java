package com.disney.wdpro.virtualqueue.ui.select_queue;

import com.disney.wdpro.virtualqueue.core.interfaces.QueueStateManagement;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class SelectQueueCardAdapter_Factory_Factory implements dl0.e<SelectQueueCardAdapter.Factory> {
    private final j<QueueStateManagement> queueStateManagementProvider;
    private final j<SelectQueueCard> selectQueueCardImplProvider;

    private SelectQueueCardAdapter_Factory_Factory(j<SelectQueueCard> jVar, j<QueueStateManagement> jVar2) {
        this.selectQueueCardImplProvider = jVar;
        this.queueStateManagementProvider = jVar2;
    }

    public static SelectQueueCardAdapter_Factory_Factory create(j<SelectQueueCard> jVar, j<QueueStateManagement> jVar2) {
        return new SelectQueueCardAdapter_Factory_Factory(jVar, jVar2);
    }

    public static SelectQueueCardAdapter.Factory newInstance(SelectQueueCard selectQueueCard, QueueStateManagement queueStateManagement) {
        return new SelectQueueCardAdapter.Factory(selectQueueCard, queueStateManagement);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelectQueueCardAdapter.Factory m287get() {
        return newInstance((SelectQueueCard) this.selectQueueCardImplProvider.get(), (QueueStateManagement) this.queueStateManagementProvider.get());
    }
}
