package com.disney.wdpro.opp.dine.order.details;

import com.disney.wdpro.fnb.commons.analytics.FnbCommonsAnalyticsModel;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.opp.dine.common.DisplayErrorView;
import com.disney.wdpro.opp.dine.common.MvpView;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.MooGeolocationCoordinates;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.PromoDetails;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.FoodPodPickupQrData;
import com.disney.wdpro.opp.dine.order.details.ptr.PtrOrderDetailsHeaderCopy;
import com.disney.wdpro.opp.dine.ui.model.ConfirmDialogModel;
import com.disney.wdpro.opp.dine.ui.model.OrderDetailModelWrapper;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailCtaView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailStatusView;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public interface OrderDetailView extends MvpView, DisplayErrorView {
    void applyFoodPodPurpleBackgroundWithoutAnimation(FoodPodPurpleTransitionCallback foodPodPurpleTransitionCallback);

    void autoCollapseOrderSummary();

    void autoExpandOrderSummary(OrderDetailSummaryChrome orderDetailSummaryChrome);

    void beginBeingPreparedAutoFetch(String str, String str2, String str3, String str4, String str5, int i, String str6, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, boolean z, boolean z2);

    void clearFoodPodReturnGeofenceRequired();

    boolean consumeFoodPodReturnGeofenceRequired();

    void dismissErrorBanner();

    void displayChangeArrivalWindowView(OppOrder oppOrder, String str);

    void displayConfirmationDialog(ConfirmDialogModel confirmDialogModel);

    void displayFoodPodGeolocationValidator(List<MooGeolocationCoordinates> list, int i, List<ContentModel> list2, List<FnbCommonsAnalyticsModel> list3, Coordinates coordinates, String str, int i2);

    void displayLoader();

    void displayPullToRefresh();

    void goToNotificationSettingScreen(String str);

    void hideCtaView();

    void hideInlineFoodPodQr();

    void hideLoader();

    void hidePullToRefresh();

    boolean isFoodPodMaterialFailureActive();

    boolean isFoodPodStandardOrderErrorActive();

    boolean isInlineFoodPodQrVisible();

    void loadFoodPodBarcode();

    void markFoodPodReturnGeofenceRequired();

    void mockPullToRefreshLoading();

    void navigateBackPastOrderDetailsFromGeofenceDeny();

    void navigateToOfferDetails(PromoDetails promoDetails);

    void notifyFoodPodOrderDetailAppear(int i);

    void pauseVnManagerActivity();

    void refreshNotificationWarningMessage(boolean z);

    void resetFoodPodPurpleBackgroundIfActive();

    void restoreFoodPodCanopyStatusForInlineQr(OrderDetailStatusView.Model model);

    void resumeVnManagerActivity();

    void scrollToTop();

    void setFoodPodInlineErrorBodySpacing(boolean z);

    void setNotificationWarningContent(String str, String str2);

    void setPullRefreshHeader(PtrOrderDetailsHeaderCopy ptrOrderDetailsHeaderCopy);

    void showCancelOrderLoader();

    void showCtaView(OrderDetailCtaView.Model model);

    void showFoodPodPickupIssueError(String str, String str2);

    void showFoodPodPickupLoadingPanel(String str, String str2, String str3, String str4, String str5, int i, String str6, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, boolean z, boolean z2);

    void showHeader(String str);

    void showInlineFoodPodQr(String str, String str2, String str3, String str4, String str5, FoodPodPickupQrData foodPodPickupQrData, int i, String str6, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, boolean z, boolean z2);

    void showOrderDetail(OrderDetailModelWrapper orderDetailModelWrapper);

    void showPrepareOrderLoader(boolean z);

    void startFoodPodPurpleBackgroundTransition(String str, String str2, FoodPodPurpleTransitionCallback foodPodPurpleTransitionCallback);

    void syncOrderSummaryChrome(OrderDetailSummaryChrome orderDetailSummaryChrome);

    void teardownInlineFoodPodPickup();

    void updateCollapsibleViewState(boolean z, OrderDetailSummaryChrome orderDetailSummaryChrome);

    void updateFoodPodOrderContext(String str, String str2, int i, boolean z, boolean z2);

    void updateOrderStatusViews(OrderDetailStatusView.Model model);
}
