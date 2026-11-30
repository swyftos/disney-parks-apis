package com.disney.wdpro.opp.dine.order.details;

import com.disney.wdpro.opp.dine.common.MvpPresenter;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.ui.model.ConfirmDialogModel;
import java.util.function.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public interface OrderDetailPresenter extends MvpPresenter<OrderDetailView> {
    void arrivalWindowSelected(String str);

    void attemptToFetchOrder(boolean z);

    void cancelOrder(String str);

    void fetchAndShowOrderDetail(boolean z, String str, boolean z2, Class cls);

    com.disney.wdpro.commons.x getTime();

    void goToNotificationSettingScreen();

    boolean isPullToRefreshEnabled();

    void markFoodPodReturnGeofenceRequired();

    void nowBrickSelected(boolean z);

    void onActionCanceled(ConfirmDialogModel confirmDialogModel, String str);

    void onActionConfirmed(ConfirmDialogModel confirmDialogModel);

    void onCancelOrderClicked();

    void onChangeArrivalWindowButtonClicked();

    void onCollapsiblePresenterClick(boolean z);

    void onFoodPodFragmentResumed();

    void onFoodPodGeolocationValidationResult(cq.b bVar, int i, Double d, com.disney.wdpro.fnb.commons.geolocation.o oVar);

    void onFoodPodInlineError(String str, String str2, boolean z);

    void onFoodPodPickupFlowTerminated(int i);

    void onFoodPodQrReady();

    void onFoodPodStandardOrderError(String str);

    void onPrepareOrderButtonClicked();

    void onPullToRefreshAction();

    void onPullToRefreshMockedAnimationFinished();

    void onReturnFromChangeArrivalWindow(boolean z, String str);

    void onSeeOfferDetailsLinkClick(String str);

    int pullToRefreshDurationInMilliseconds();

    OrderDetailSummaryChrome resolveSummaryChrome();

    void setCompletionDeepLink(String str);

    boolean shouldMarkFoodPodReturnGeofenceOnStop();

    void showOrderDetail(OppOrder oppOrder, boolean z, Class cls);

    void validateGeofenceForAutomaticRetry(Consumer<Boolean> consumer);

    void validateGeofenceOnBeingPreparedReturn(Consumer<Boolean> consumer);
}
