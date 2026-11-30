package com.disney.wdpro.opp.dine.order.details;

import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderFoodPodExtKt;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/WasabiOrderSummaryChromePolicy;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "resolveSummaryChrome", "Lcom/disney/wdpro/opp/dine/order/details/OrderDetailSummaryChrome;", "order", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "isWasabiInlineActive", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isMaterialFailureActive", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WasabiOrderSummaryChromePolicy {
    public static final int $stable = 0;

    @NotNull
    public static final WasabiOrderSummaryChromePolicy INSTANCE = new WasabiOrderSummaryChromePolicy();

    private WasabiOrderSummaryChromePolicy() {
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final OrderDetailSummaryChrome resolveSummaryChrome(@Nullable OppOrder oppOrder, boolean z) {
        return resolveSummaryChrome$default(oppOrder, z, false, 4, null);
    }

    public static /* synthetic */ OrderDetailSummaryChrome resolveSummaryChrome$default(OppOrder oppOrder, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        return resolveSummaryChrome(oppOrder, z, z2);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final OrderDetailSummaryChrome resolveSummaryChrome(@Nullable OppOrder order, boolean isWasabiInlineActive, boolean isMaterialFailureActive) {
        if (order == null) {
            return OrderDetailSummaryChrome.STANDARD;
        }
        if (!isMaterialFailureActive && isWasabiInlineActive && OppOrderFoodPodExtKt.isFoodPodOrder(order) && order.getOrderState() == 2) {
            return OrderDetailSummaryChrome.WASABI;
        }
        return order.getOrderState() == 3 ? OrderDetailSummaryChrome.READY_FOR_PICKUP : OrderDetailSummaryChrome.STANDARD;
    }
}
