package com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistoryAdapterView;", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection;", "section", "", "addSection", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection;)V", "Lcom/disney/wdpro/commons/adapter/g;", "item", "addItem", "(Lcom/disney/wdpro/commons/adapter/g;)V", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DinePlansHistoryAdapterView {
    void addItem(@NotNull g item);

    void addSection(@NotNull DinePlansHistorySection section);
}
