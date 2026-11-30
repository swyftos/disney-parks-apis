package com.disney.wdpro.eservices_ui.dine_plans.history.di;

import com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners.ScrollableLayoutManager;
import com.disney.wdpro.eservices_ui.dine_plans.history.DinePlansHistoryDetailFragment;
import com.disney.wdpro.eservices_ui.dine_plans.history.factory.DinePlansHistoryFactory;
import com.disney.wdpro.eservices_ui.dine_plans.history.factory.DinePlansHistoryModelFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/di/HistoryModule;", "", "<init>", "()V", "provideScrollableLayoutManager", "Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/ScrollableLayoutManager;", "dinePlansHistoryDetailFragment", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/DinePlansHistoryDetailFragment;", "provideDinePlansHistoryFactory", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/factory/DinePlansHistoryFactory;", "dinePlansHistoryModelFactory", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/factory/DinePlansHistoryModelFactory;", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HistoryModule {
    @NotNull
    public final DinePlansHistoryFactory provideDinePlansHistoryFactory(@NotNull DinePlansHistoryModelFactory dinePlansHistoryModelFactory) {
        Intrinsics.checkNotNullParameter(dinePlansHistoryModelFactory, "dinePlansHistoryModelFactory");
        return dinePlansHistoryModelFactory;
    }

    @NotNull
    public final ScrollableLayoutManager provideScrollableLayoutManager(@NotNull DinePlansHistoryDetailFragment dinePlansHistoryDetailFragment) {
        Intrinsics.checkNotNullParameter(dinePlansHistoryDetailFragment, "dinePlansHistoryDetailFragment");
        return new ScrollableLayoutManager(dinePlansHistoryDetailFragment.getContext());
    }
}
