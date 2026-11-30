package com.disney.wdpro.opp.dine.order.details;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\nH&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/FoodPodVendedEventsDelegate;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onFoodPodStandardOrderError", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "message", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onFoodPodInlineError", "title", "body", "showCancelButton", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onFoodPodAutomaticRetryLoading", "onFoodPodQrReady", "isFoodPodMaterialFailureActive", "onFoodPodCancelTapped", "onFoodPodPickupFlowTerminated", WasabiAnalyticsHelper.KEY_ORDER_STATE, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FoodPodVendedEventsDelegate {
    boolean isFoodPodMaterialFailureActive();

    void onFoodPodAutomaticRetryLoading();

    void onFoodPodCancelTapped();

    void onFoodPodInlineError(@NotNull String title, @NotNull String body, boolean showCancelButton);

    void onFoodPodPickupFlowTerminated(int orderState);

    void onFoodPodQrReady();

    void onFoodPodStandardOrderError(@NotNull String message);
}
