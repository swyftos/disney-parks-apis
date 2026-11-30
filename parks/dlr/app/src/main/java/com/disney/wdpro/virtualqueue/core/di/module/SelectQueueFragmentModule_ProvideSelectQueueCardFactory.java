package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueCard;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class SelectQueueFragmentModule_ProvideSelectQueueCardFactory implements e<SelectQueueCard> {
    private final SelectQueueFragmentModule module;

    private SelectQueueFragmentModule_ProvideSelectQueueCardFactory(SelectQueueFragmentModule selectQueueFragmentModule) {
        this.module = selectQueueFragmentModule;
    }

    public static SelectQueueFragmentModule_ProvideSelectQueueCardFactory create(SelectQueueFragmentModule selectQueueFragmentModule) {
        return new SelectQueueFragmentModule_ProvideSelectQueueCardFactory(selectQueueFragmentModule);
    }

    public static SelectQueueCard provideSelectQueueCard(SelectQueueFragmentModule selectQueueFragmentModule) {
        return (SelectQueueCard) i.e(selectQueueFragmentModule.provideSelectQueueCard());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelectQueueCard m149get() {
        return provideSelectQueueCard(this.module);
    }
}
