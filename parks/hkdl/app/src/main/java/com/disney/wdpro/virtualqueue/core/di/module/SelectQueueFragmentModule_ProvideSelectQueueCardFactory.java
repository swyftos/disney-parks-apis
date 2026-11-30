package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueCard;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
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
    public SelectQueueCard m166get() {
        return provideSelectQueueCard(this.module);
    }
}
