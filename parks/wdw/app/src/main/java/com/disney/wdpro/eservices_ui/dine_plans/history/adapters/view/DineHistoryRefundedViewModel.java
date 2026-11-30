package com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view;

import com.disney.wdpro.eservices_ui.dine_plans.data.dto.Coupon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\nH\u0016¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryRefundedViewModel;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryViewModel;", "coupons", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/Coupon;", "time", "", "contentDescription", "transactionContentDescription", "indexInSection", "", "totalItemsInSection", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getViewType", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class DineHistoryRefundedViewModel extends DineHistoryViewModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineHistoryRefundedViewModel(@NotNull List<? extends Coupon> list, @NotNull String str, @NotNull String str2, @NotNull String str3, int i, int i2) {
        super(list, str, str2, str3, i, i2);
        Intrinsics.checkNotNullParameter(list, "coupons");
        Intrinsics.checkNotNullParameter(str, "time");
        Intrinsics.checkNotNullParameter(str2, "contentDescription");
        Intrinsics.checkNotNullParameter(str3, "transactionContentDescription");
    }

    @Override // com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DineHistoryViewModel
    public int getViewType() {
        return 3000;
    }
}
