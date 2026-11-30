package com.disney.wdpro.eservices_ui.dine_plans.history.factory;

import com.disney.wdpro.eservices_ui.dine_plans.data.dto.DinePlansHistoryDetails;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DinePlansHistorySection;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/factory/DinePlansHistoryFactory;", "", "getSectionViewModels", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection;", "historyDetails", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansHistoryDetails;", "getLastUpdatedDate", "", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DinePlansHistoryFactory {
    @NotNull
    String getLastUpdatedDate();

    @NotNull
    List<DinePlansHistorySection> getSectionViewModels(@NotNull List<? extends DinePlansHistoryDetails> historyDetails);
}
