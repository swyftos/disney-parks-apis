package com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view;

import com.disney.wdpro.eservices_ui.dine_plans.data.dto.Coupon;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.DinePlansHistoryAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001BY\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0011\u001a\u00020\rH\u0016¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryRedeemedViewModel;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryViewModel;", "coupons", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/Coupon;", "time", "", "redeemedBy", "type", "restaurant", "contentDescription", "transactionContentDescription", "indexInSection", "", "totalItemsInSection", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getViewType", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class DineHistoryRedeemedViewModel extends DineHistoryViewModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineHistoryRedeemedViewModel(@NotNull List<? extends Coupon> list, @NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @NotNull String str5, @NotNull String str6, int i, int i2) {
        super(list, str, str2, str3, str4, str5, str6, i, i2);
        Intrinsics.checkNotNullParameter(list, "coupons");
        Intrinsics.checkNotNullParameter(str, "time");
        Intrinsics.checkNotNullParameter(str3, "type");
        Intrinsics.checkNotNullParameter(str5, "contentDescription");
        Intrinsics.checkNotNullParameter(str6, "transactionContentDescription");
    }

    @Override // com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DineHistoryViewModel
    public int getViewType() {
        return DinePlansHistoryAdapter.ENTITLEMENT_REDEEMED_VIEW_TYPE;
    }
}
