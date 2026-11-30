package com.disney.wdpro.eservices_ui.dine_plans.history.adapters;

import com.disney.wdpro.eservices_ui.dine_plans.data.dto.DinePlansHistoryDetails;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DineHistoryLastUpdatedViewModel;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DinePlansHistoryAdapterView;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DinePlansHistorySection;
import com.disney.wdpro.eservices_ui.dine_plans.history.factory.DinePlansHistoryFactory;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0010\u0010\r\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/DinePlansHistoryAdapterPresenter;", "", "factory", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/factory/DinePlansHistoryFactory;", "<init>", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/factory/DinePlansHistoryFactory;)V", "view", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistoryAdapterView;", "setHistoryDetails", "", "historyDetails", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansHistoryDetails;", "setView", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDinePlansHistoryAdapterPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DinePlansHistoryAdapterPresenter.kt\ncom/disney/wdpro/eservices_ui/dine_plans/history/adapters/DinePlansHistoryAdapterPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1869#2,2:39\n*S KotlinDebug\n*F\n+ 1 DinePlansHistoryAdapterPresenter.kt\ncom/disney/wdpro/eservices_ui/dine_plans/history/adapters/DinePlansHistoryAdapterPresenter\n*L\n28#1:39,2\n*E\n"})
public final class DinePlansHistoryAdapterPresenter {

    @NotNull
    private final DinePlansHistoryFactory factory;

    @Nullable
    private DinePlansHistoryAdapterView view;

    @Inject
    public DinePlansHistoryAdapterPresenter(@NotNull DinePlansHistoryFactory dinePlansHistoryFactory) {
        Intrinsics.checkNotNullParameter(dinePlansHistoryFactory, "factory");
        this.factory = dinePlansHistoryFactory;
    }

    public final void setHistoryDetails(@NotNull List<? extends DinePlansHistoryDetails> historyDetails) {
        Intrinsics.checkNotNullParameter(historyDetails, "historyDetails");
        DinePlansHistoryAdapterView dinePlansHistoryAdapterView = this.view;
        if (dinePlansHistoryAdapterView != null) {
            dinePlansHistoryAdapterView.addItem(new DineHistoryLastUpdatedViewModel(this.factory.getLastUpdatedDate()));
            Iterator<T> it = this.factory.getSectionViewModels(historyDetails).iterator();
            while (it.hasNext()) {
                dinePlansHistoryAdapterView.addSection((DinePlansHistorySection) it.next());
            }
        }
    }

    public final void setView(@Nullable DinePlansHistoryAdapterView view) {
        this.view = view;
    }
}
