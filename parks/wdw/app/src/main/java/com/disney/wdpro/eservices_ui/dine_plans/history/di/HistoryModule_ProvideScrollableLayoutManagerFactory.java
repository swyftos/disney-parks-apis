package com.disney.wdpro.eservices_ui.dine_plans.history.di;

import com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners.ScrollableLayoutManager;
import com.disney.wdpro.eservices_ui.dine_plans.history.DinePlansHistoryDetailFragment;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class HistoryModule_ProvideScrollableLayoutManagerFactory implements e<ScrollableLayoutManager> {
    private final j<DinePlansHistoryDetailFragment> dinePlansHistoryDetailFragmentProvider;
    private final HistoryModule module;

    private HistoryModule_ProvideScrollableLayoutManagerFactory(HistoryModule historyModule, j<DinePlansHistoryDetailFragment> jVar) {
        this.module = historyModule;
        this.dinePlansHistoryDetailFragmentProvider = jVar;
    }

    public static HistoryModule_ProvideScrollableLayoutManagerFactory create(HistoryModule historyModule, j<DinePlansHistoryDetailFragment> jVar) {
        return new HistoryModule_ProvideScrollableLayoutManagerFactory(historyModule, jVar);
    }

    public static ScrollableLayoutManager provideScrollableLayoutManager(HistoryModule historyModule, DinePlansHistoryDetailFragment dinePlansHistoryDetailFragment) {
        return (ScrollableLayoutManager) i.e(historyModule.provideScrollableLayoutManager(dinePlansHistoryDetailFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScrollableLayoutManager m23get() {
        return provideScrollableLayoutManager(this.module, (DinePlansHistoryDetailFragment) this.dinePlansHistoryDetailFragmentProvider.get());
    }
}
