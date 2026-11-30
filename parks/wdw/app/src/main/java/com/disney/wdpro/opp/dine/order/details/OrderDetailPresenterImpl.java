package com.disney.wdpro.opp.dine.order.details;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.opp.dine.activity.OppDineActivity;
import com.disney.wdpro.opp.dine.analytics.OrderDetailScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.common.MvpPresenterImpl;
import com.disney.wdpro.opp.dine.common.MyOrdersActivity;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.VnPlatformInitializedEvent;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.mappers.OppVNOrderParsingValidations;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderArrivalWindow;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderEntitlementCost;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderFoodPodExtKt;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderLineItemPromotion;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderProductCategoryInfo;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderProductModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderPromotion;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.GetFacilitySettingsResponse;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.GetFacilitySettingsResponseKt;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderPickupGeolocation;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.TotalWithPayments;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.PromoDetails;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.data.services.util.ResponseExtKt;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.utils.NrMonitoringExtKt;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderArrivalWindowModel;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductPriceModel;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsExtKt;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderCallback;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderRunner;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodDebugLog;
import com.disney.wdpro.opp.dine.order.details.adapter.OrderDetailItemSummaryDA;
import com.disney.wdpro.opp.dine.order.details.di.OrderDetailModule;
import com.disney.wdpro.opp.dine.order.details.ptr.PtrOrderDetailsHeaderCopy;
import com.disney.wdpro.opp.dine.review.adapter.BaseAmountChargedToCardDA;
import com.disney.wdpro.opp.dine.review.adapter.BaseLabelAndPriceDA;
import com.disney.wdpro.opp.dine.review.adapter.BaseTotalPaymentCopyModel;
import com.disney.wdpro.opp.dine.review.adapter.BaseTotalPaymentDA;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManager;
import com.disney.wdpro.opp.dine.service.manager.OppProfileManager;
import com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer;
import com.disney.wdpro.opp.dine.service.manager.RecyclerModelMapper;
import com.disney.wdpro.opp.dine.service.manager.VnManager;
import com.disney.wdpro.opp.dine.service.manager.VnWebSocketListener;
import com.disney.wdpro.opp.dine.ui.model.CartCardRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterCopyModel;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.CartItemTitleRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ConfirmDialogModel;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCartItemFooterUtils;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCouponItem;
import com.disney.wdpro.opp.dine.ui.model.DinePlanSummaryRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ItemCountRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OrderDetailModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.OrderDetailPaymentCopyModel;
import com.disney.wdpro.opp.dine.ui.model.OrderDetailPaymentSummaryRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OrderPaymentPromoDetails;
import com.disney.wdpro.opp.dine.ui.model.OrderSummaryViewModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.PromoLineItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierComboMealRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.DinePlanCardsModelUtils;
import com.disney.wdpro.opp.dine.ui.widget.CurvedFacilityHeader;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailCollapsibleView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailCtaView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailStatusView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailsStatusCopyModel;
import com.disney.wdpro.opp.dine.ui.widget.WasabiStaticIllustration;
import com.disney.wdpro.opp.dine.util.IntervalListener;
import com.disney.wdpro.opp.dine.util.KOppTimeUtilsKt;
import com.disney.wdpro.opp.dine.util.NotificationManagerWrapper;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppCountDownTimer;
import com.disney.wdpro.opp.dine.util.OppDineArrivalWindowOrderUtils;
import com.disney.wdpro.opp.dine.util.OppDinePlanUtils;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import com.disney.wdpro.opp.dine.util.OppOrderUtils;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.PromotionsExtKt;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.google.common.collect.j2;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes15.dex */
public class OrderDetailPresenterImpl extends MvpPresenterImpl<OrderDetailView> implements OrderDetailPresenter, OrderPlatformInitializer.InitializationListener {
    private static final int FOOD_POD_AUTO_RETRY_GEO_VALIDATOR_REQUEST = 3;
    private static final int FOOD_POD_PICKUP_GEO_VALIDATOR_REQUEST = 2;
    private static final int FOOD_POD_RETURN_GEO_VALIDATOR_REQUEST = 4;
    static final long IM_HERE_TIMEOUT_MS = 30000;
    private static final String KEY_OPP_ORDER = "OppOrder";
    private static final long[] PENDING_AW_FETCH_RETRY_DELAYS_MS = {300, 700, 1500, 2500};
    private CountDownTimer arrivalWindowCountDown;
    private String arrivalWindowSelected;
    final CancelBeingPreparedFoodPodOrderRunner cancelBeingPreparedFoodPodOrderRunner;
    private String completionDeepLink;
    private final MobileOrderCopyProvider copyProvider;
    MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint;
    private final MobileOrderOrderDetailEventRecorder eventRecorder;
    private GetFacilitySettingsResponse facilitySettingsResponse;
    boolean foodPodArrivalWindowChangeLocked;
    boolean foodPodBeingPreparedColdGeofenceAttempted;
    boolean foodPodBeingPreparedShellAwaitingGeofence;
    boolean foodPodGeolocationValidatorInFlight;
    boolean foodPodMooCancelConfirmed;
    boolean foodPodPickupGeolocationConsumed;
    private final FoodPodPurpleTransitionCallback foodPodPurpleTransitionCallback;
    boolean foodPodQrScreenActive;
    boolean foodPodReturnGeofenceDeniedAwaitingExit;
    boolean foodPodReturnGeofenceOutcomePending;
    boolean foodPodReturnGeofencePending;
    boolean foodPodStandardOrderErrorActive;
    boolean imHereBumpResultHandled;
    boolean imHereRequestInFlight;
    private Handler imHereTimeoutHandler;
    private Runnable imHereTimeoutRunnable;
    private boolean isDeepLink;
    private boolean isPullToRefreshFlow;
    private final MobileOrderLiveConfigurations mobileOrderLiveConfigurations;
    private final MobileOrderManager mobileOrderManager;
    private final NotificationManagerWrapper notificationManagerWrapper;
    private boolean nowBrickSelected;
    private Function0<Void> onVnPlatformInitialized;
    private final OppAnalyticsHelper oppAnalyticsHelper;
    private final OppConfiguration oppConfiguration;
    private final OppCrashHelper oppCrashHelper;
    OppOrder oppOrder;
    private final OppProfileManager oppProfileManager;
    private final OppTimeFormatter oppTimeFormatter;
    boolean orderDetailInitialPaintCompleted;
    OrderDetailModelWrapper orderDetailModelWrapper;
    private final OrderDetailScreenAnalyticsManager orderDetailScreenAnalyticsManager;
    String orderId;
    private boolean orderListStatusSucceeded;
    private final OrderPlatformInitializer orderPlatformInitializer;
    private List<Integer> orderStatesForNotificationWarning;
    private Consumer<Boolean> pendingAutoRetryGeofenceCallback;
    int pendingAwFetchRetryCount;
    private final Handler pendingAwFetchRetryHandler;
    private Runnable pendingAwFetchRetryRunnable;
    boolean pendingFoodPodMaterialAfterConfirm;
    boolean pendingFoodPodMooCancelRefresh;
    boolean pendingFoodPodPickupNavigation;
    boolean pendingFoodPodRetryFromError;
    boolean pendingImHereRecoveryFetch;
    boolean pendingOrdersListRefresh;
    private Consumer<Boolean> pendingReturnGeofenceCallback;
    private boolean platformInitialized;
    private IntervalListener pullToRefreshIntervalListener;
    boolean showProgressBarAnimation;
    private final com.disney.wdpro.commons.x time;
    private final MobileOrderVnEventRecorder vnEventRecorder;
    private final VnManager vnManager;
    final VnWebSocketListener vnWebSocketListener;
    final WasabiFoodPodAnalyticsUseCase wasabiFoodPodAnalyticsUseCase;
    final WasabiFoodPodRecordEventUseCase wasabiFoodPodRecordEventUseCase;

    @Inject
    public OrderDetailPresenterImpl(StickyEventBus stickyEventBus, VnManager vnManager, OppConfiguration oppConfiguration, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, OppProfileManager oppProfileManager, OppAnalyticsHelper oppAnalyticsHelper, OrderPlatformInitializer orderPlatformInitializer, NotificationManagerWrapper notificationManagerWrapper, OppCrashHelper oppCrashHelper, OppTimeFormatter oppTimeFormatter, com.disney.wdpro.commons.x xVar, @Named(OrderDetailModule.ORDER_DETAIL_VN_EVENT_RECORDER) MobileOrderVnEventRecorder mobileOrderVnEventRecorder, OrderDetailScreenAnalyticsManager orderDetailScreenAnalyticsManager, MobileOrderOrderDetailEventRecorder mobileOrderOrderDetailEventRecorder, MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderManager mobileOrderManager, WasabiFoodPodRecordEventUseCase wasabiFoodPodRecordEventUseCase, WasabiFoodPodAnalyticsUseCase wasabiFoodPodAnalyticsUseCase, CancelBeingPreparedFoodPodOrderRunner cancelBeingPreparedFoodPodOrderRunner) {
        super(stickyEventBus);
        this.pendingAwFetchRetryHandler = new Handler(Looper.getMainLooper());
        this.isDeepLink = false;
        this.isPullToRefreshFlow = false;
        this.onVnPlatformInitialized = null;
        this.foodPodPurpleTransitionCallback = new FoodPodPurpleTransitionCallback() { // from class: com.disney.wdpro.opp.dine.order.details.v
            @Override // com.disney.wdpro.opp.dine.order.details.FoodPodPurpleTransitionCallback
            public final void onTransitionComplete() {
                this.a.lambda$new$0();
            }
        };
        this.vnWebSocketListener = new VnWebSocketListener() { // from class: com.disney.wdpro.opp.dine.order.details.OrderDetailPresenterImpl.1
            private boolean foodPodCancelledStatusCopyDiffers(OppOrder oppOrder, OppOrder oppOrder2) {
                return (Objects.equals(OrderDetailPresenterImpl.trimOrderStatusCopy(oppOrder.getPrimaryStatus()), OrderDetailPresenterImpl.trimOrderStatusCopy(oppOrder2.getPrimaryStatus())) && Objects.equals(OrderDetailPresenterImpl.trimOrderStatusCopy(oppOrder.getSecondaryStatus()), OrderDetailPresenterImpl.trimOrderStatusCopy(oppOrder2.getSecondaryStatus()))) ? false : true;
            }

            private boolean shouldApplyFoodPodCancelledVenueNextStatusCopyRefresh(OppOrder oppOrder) {
                OrderDetailPresenterImpl orderDetailPresenterImpl = OrderDetailPresenterImpl.this;
                OppOrder oppOrder2 = orderDetailPresenterImpl.oppOrder;
                if (oppOrder2 != null && orderDetailPresenterImpl.isFoodPodFacility(oppOrder2) && OppOrderUtils.equalsOrderState(OrderDetailPresenterImpl.this.oppOrder, 6) && OppOrderUtils.equalsOrderState(oppOrder, 6)) {
                    return foodPodCancelledStatusCopyDiffers(OrderDetailPresenterImpl.this.oppOrder, oppOrder);
                }
                return false;
            }

            @Override // com.disney.wdpro.opp.dine.service.manager.VnWebSocketListener
            public void onOrderAdded(OppOrder oppOrder) {
            }

            @Override // com.disney.wdpro.opp.dine.service.manager.VnWebSocketListener
            public void onOrderUpdated(OppOrder oppOrder) {
                boolean z = false;
                OrderDetailPresenterImpl.this.isPullToRefreshFlow = false;
                if (WasabiFoodPodDebugLog.isCancelTraceForOrder(oppOrder.getId())) {
                    WasabiFoodPodDebugLog.cancelTrace("ws.in", "incoming=" + WasabiFoodPodDebugLog.orderSnapshot(oppOrder) + " current=" + WasabiFoodPodDebugLog.orderSnapshot(OrderDetailPresenterImpl.this.oppOrder) + " mooCancelConfirmed=" + OrderDetailPresenterImpl.this.foodPodMooCancelConfirmed + " pendingMooCancelRefresh=" + OrderDetailPresenterImpl.this.pendingFoodPodMooCancelRefresh);
                }
                String strIgnoreOrderUpdateReason = OrderDetailPresenterImpl.this.ignoreOrderUpdateReason(oppOrder);
                if (strIgnoreOrderUpdateReason != null) {
                    if (WasabiFoodPodDebugLog.isCancelTraceForOrder(oppOrder.getId())) {
                        WasabiFoodPodDebugLog.cancelTrace("ws.ignored", "reason=" + strIgnoreOrderUpdateReason);
                        return;
                    }
                    return;
                }
                if (shouldApplyFoodPodCancelledVenueNextStatusCopyRefresh(oppOrder)) {
                    OrderDetailPresenterImpl.this.applyFoodPodCancelledVenueNextStatusCopyRefresh(oppOrder);
                    return;
                }
                if (OrderDetailPresenterImpl.this.isStaleVersusConfirmedArrivalWindow(oppOrder)) {
                    return;
                }
                if (OppOrderUtils.equalsOrderState(OrderDetailPresenterImpl.this.oppOrder, oppOrder.getOrderState())) {
                    boolean z2 = OrderDetailPresenterImpl.this.mobileOrderLiveConfigurations.isMobileOrderArrivalTimeWindowsEnabled() && oppOrder.getOppOrderArrivalWindow() != null && OppOrderUtils.equalsOrderState(oppOrder, 1);
                    if (!z2) {
                        if (WasabiFoodPodDebugLog.isCancelTraceForOrder(oppOrder.getId())) {
                            WasabiFoodPodDebugLog.cancelTrace("ws.ignoredSameState", "state=" + oppOrder.getOrderState() + " atwRefresh=" + z2);
                            return;
                        }
                        return;
                    }
                }
                boolean z3 = oppOrder.getOrderState() > OrderDetailPresenterImpl.this.oppOrder.getOrderState();
                if (!OrderDetailPresenterImpl.this.shouldSuppressFoodPodStatusAnimation(oppOrder) && !OrderDetailPresenterImpl.this.isUnexpectedFoodPodReadyForPickup(oppOrder)) {
                    z = z3;
                }
                int orderState = OrderDetailPresenterImpl.this.oppOrder.getOrderState();
                if (WasabiFoodPodDebugLog.isCancelTraceForOrder(oppOrder.getId())) {
                    WasabiFoodPodDebugLog.cancelTrace("ws.accepted", "prevState=" + orderState + " newState=" + oppOrder.getOrderState() + " showAnimation=" + z);
                }
                OrderDetailPresenterImpl orderDetailPresenterImpl = OrderDetailPresenterImpl.this;
                orderDetailPresenterImpl.oppOrder = oppOrder;
                orderDetailPresenterImpl.clearArrivalWindowSelectionIfApplied(oppOrder);
                OrderDetailPresenterImpl orderDetailPresenterImpl2 = OrderDetailPresenterImpl.this;
                orderDetailPresenterImpl2.trackWasabiAnalyticsOnOrderStateTransition(orderState, orderDetailPresenterImpl2.oppOrder.getOrderState());
                if (OrderDetailPresenterImpl.this.isFoodPodInlinePickupFlowActive()) {
                    if (!OrderDetailPresenterImpl.this.shouldExitFoodPodInlinePickupForOrder(oppOrder)) {
                        if (WasabiFoodPodDebugLog.isCancelTraceForOrder(oppOrder.getId())) {
                            WasabiFoodPodDebugLog.cancelTrace("ws.inlineSyncOnly", oppOrder, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
                        }
                        OrderDetailPresenterImpl.this.syncFoodPodOrderContextToView();
                        return;
                    } else {
                        if (WasabiFoodPodDebugLog.isCancelTraceForOrder(oppOrder.getId())) {
                            WasabiFoodPodDebugLog.cancelTrace("ws.terminalTeardown", oppOrder, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
                        }
                        OrderDetailPresenterImpl.this.teardownFoodPodActiveChromeForTerminalState(oppOrder);
                    }
                }
                OrderDetailPresenterImpl.this.logOrderNotificationBeginEvent();
                OrderDetailPresenterImpl orderDetailPresenterImpl3 = OrderDetailPresenterImpl.this;
                orderDetailPresenterImpl3.processOppOrderShowView(orderDetailPresenterImpl3.oppOrder, z);
            }

            @Override // com.disney.wdpro.opp.dine.service.manager.VnWebSocketListener
            public void onOrdersListStatusChanged(int i) {
                if (i == 3) {
                    OrderDetailPresenterImpl.this.isPullToRefreshFlow = false;
                    OrderDetailPresenterImpl.this.orderListStatusSucceeded = true;
                    OrderDetailPresenterImpl orderDetailPresenterImpl = OrderDetailPresenterImpl.this;
                    if (orderDetailPresenterImpl.orderDetailInitialPaintCompleted) {
                        orderDetailPresenterImpl.refreshOrderAfterListStatus();
                    } else {
                        orderDetailPresenterImpl.pendingOrdersListRefresh = true;
                    }
                }
            }
        };
        this.vnManager = vnManager;
        this.oppConfiguration = oppConfiguration;
        this.mobileOrderLiveConfigurations = mobileOrderLiveConfigurations;
        this.oppProfileManager = oppProfileManager;
        this.oppAnalyticsHelper = oppAnalyticsHelper;
        this.orderPlatformInitializer = orderPlatformInitializer;
        this.notificationManagerWrapper = notificationManagerWrapper;
        this.oppCrashHelper = oppCrashHelper;
        this.oppTimeFormatter = oppTimeFormatter;
        this.time = xVar;
        this.orderDetailScreenAnalyticsManager = orderDetailScreenAnalyticsManager;
        this.vnEventRecorder = mobileOrderVnEventRecorder;
        this.eventRecorder = mobileOrderOrderDetailEventRecorder;
        this.copyProvider = mobileOrderCopyProvider;
        this.mobileOrderManager = mobileOrderManager;
        this.wasabiFoodPodRecordEventUseCase = wasabiFoodPodRecordEventUseCase;
        this.wasabiFoodPodAnalyticsUseCase = wasabiFoodPodAnalyticsUseCase;
        this.cancelBeingPreparedFoodPodOrderRunner = cancelBeingPreparedFoodPodOrderRunner;
        initOrderStatesForNotificationWarning();
        initPullToRefreshIntervalListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyFoodPodCancelledVenueNextStatusCopyRefresh(OppOrder oppOrder) {
        this.oppOrder = oppOrder;
        if (isViewAttached()) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).updateOrderStatusViews(buildOrderDetailStatusModel(this.oppOrder, false));
            syncFoodPodOrderContextToView();
            if (WasabiFoodPodDebugLog.isCancelTraceForOrder(this.oppOrder.getId())) {
                WasabiFoodPodDebugLog.cancelTrace("ws.cancelledCopyRefresh", this.oppOrder, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
            }
        }
    }

    private void applyFoodPodInlineErrorCtaLayout(OrderDetailCtaView.Model model) {
        if (isViewAttached()) {
            if (OrderDetailCtaView.hasVisibleActions(model)) {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).setFoodPodInlineErrorBodySpacing(true);
                ((OrderDetailView) ((MvpPresenterImpl) this).view).showCtaView(model);
            } else {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).hideCtaView();
                ((OrderDetailView) ((MvpPresenterImpl) this).view).setFoodPodInlineErrorBodySpacing(false);
            }
        }
    }

    private OppOrder applyFoodPodMooCancelledOverlay(OppOrder oppOrder) {
        WasabiFoodPodDebugLog.cancelTrace("overlay.apply", "source=" + WasabiFoodPodDebugLog.orderSnapshot(oppOrder) + " newPri='" + this.copyProvider.getWasabiFoodPodTerminalCancelled() + "'");
        OppOrder oppOrderBuild = copyOppOrderBuilder(oppOrder).setOrderState(6).setPrimaryStatus(this.copyProvider.getWasabiFoodPodTerminalCancelled()).setSecondaryStatus(FetchHomeLocationsUseCaseImpl.EMPTY_STRING).setOrderCancellable(false).setOrderModifiable(false).setSubmittable(false).build();
        WasabiFoodPodDebugLog.cancelTrace("overlay.result", oppOrderBuild, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
        return oppOrderBuild;
    }

    private void applyFoodPodPickupCtaIfNeeded(OppOrder oppOrder) {
        if (this.orderDetailModelWrapper != null && isFoodPodFacility(oppOrder) && shouldShowFoodPodPickupCtaForOrder(oppOrder)) {
            OrderDetailStatusView.Model orderDetailStatusModel = this.orderDetailModelWrapper.getOrderDetailStatusModel();
            if (orderDetailStatusModel == null) {
                if (isViewAttached()) {
                    ((OrderDetailView) ((MvpPresenterImpl) this).view).hideCtaView();
                }
            } else {
                boolean zShouldForceFoodPodPickupPrimaryForBeingPrepared = shouldForceFoodPodPickupPrimaryForBeingPrepared(oppOrder, orderDetailStatusModel);
                if (isFoodPodPickupPrimaryEligible(orderDetailStatusModel) || zShouldForceFoodPodPickupPrimaryForBeingPrepared) {
                    this.orderDetailModelWrapper.setOrderDetailCtaModel(buildFoodPodPickupCtaModelForOrder(oppOrder, orderDetailStatusModel, zShouldForceFoodPodPickupPrimaryForBeingPrepared, null));
                }
            }
        }
    }

    private void attemptFoodPodPickupAfterGeolocationGate() {
        launchFoodPodGeolocationValidator();
    }

    private void beginFoodPodPickupFlow() {
        if (this.foodPodStandardOrderErrorActive) {
            return;
        }
        if (isViewAttached()) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).dismissErrorBanner();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideErrorView();
        }
        boolean z = false;
        this.foodPodPickupGeolocationConsumed = false;
        if (isViewAttached() && ((OrderDetailView) ((MvpPresenterImpl) this).view).isFoodPodMaterialFailureActive()) {
            z = true;
        }
        this.pendingFoodPodRetryFromError = z;
        this.pendingFoodPodPickupNavigation = true;
        this.foodPodArrivalWindowChangeLocked = true;
        trackWasabiAnalyticsOnImHereTapped();
        if (!GetFacilitySettingsResponseKt.isImHereDoubleConfirmEnabled(this.facilitySettingsResponse)) {
            attemptFoodPodPickupAfterGeolocationGate();
        } else {
            this.pendingFoodPodMaterialAfterConfirm = true;
            ((OrderDetailView) ((MvpPresenterImpl) this).view).displayConfirmationDialog(new ConfirmDialogModel(this.copyProvider.getDoubleConfirmDialogTitle(), this.copyProvider.getDoubleConfirmDialogDetail(), this.copyProvider.getDoubleConfirmDialogConfirmCta(), this.copyProvider.getDoubleConfirmDialogCancelCta()));
        }
    }

    private void beginFoodPodPickupFlowInternal() {
        startFoodPodPickupMaterialRequest();
    }

    private OrderArrivalWindowModel buildArrivalWindowModel(OppOrderArrivalWindow oppOrderArrivalWindow) {
        if (oppOrderArrivalWindow == null) {
            return null;
        }
        return OppOrderUtils.buildArrivalWindowModel(oppOrderArrivalWindow, this.oppTimeFormatter);
    }

    private OrderDetailCollapsibleView.Model buildCollapsibleModel(OppOrder oppOrder) {
        return new OrderDetailCollapsibleView.Model(false, OppOrderUtils.getOrderNumber(oppOrder), oppOrder.getTotalItemCount(), this.copyProvider.getOrderDetailSummaryOrderSummaryForOrder());
    }

    private List<ContentModel> buildFoodPodLocationValidatorContentOverride(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ContentModel(this.copyProvider.getBuildYourOrderLocationDisabledTitlePage(), this.copyProvider.getBuildYourOrderLocationDisabledHeader(), this.copyProvider.getBuildYourOrderLocationDisabledSubHeader(), this.copyProvider.getBuildYourOrderLocationDisabledButton(), FetchHomeLocationsUseCaseImpl.EMPTY_STRING, sq.a.LOCATION_DISABLED));
        arrayList.add(new ContentModel(this.copyProvider.getBuildYourOrderPreciseLocationDisabledTitlePage(), this.copyProvider.getBuildYourOrderPreciseLocationDisabledHeader(), this.copyProvider.getBuildYourOrderPreciseLocationDisabledSubHeader(), this.copyProvider.getBuildYourOrderPreciseLocationDisabledButton(), FetchHomeLocationsUseCaseImpl.EMPTY_STRING, sq.a.PRECISE_LOCATION));
        arrayList.add(new ContentModel(str, this.copyProvider.getBuildYourOrderLocationTooFarHeader(), this.copyProvider.buildYourOrderLocationTooFarSubHeader(str), this.copyProvider.getBuildYourOrderLocationTooFarButton(), FetchHomeLocationsUseCaseImpl.EMPTY_STRING, sq.a.TOO_FAR));
        return arrayList;
    }

    private OrderDetailCtaView.Model buildFoodPodPickupOnlyCtaModel(OrderDetailStatusView.Model model, boolean z, boolean z2, boolean z3, boolean z4) {
        String callToActionText = model.getCallToActionText();
        String orderDetailStatusCancelOrderCta = this.copyProvider.getOrderDetailStatusCancelOrderCta();
        String orderDetailStatusChangeArrivalWindowCta = this.copyProvider.getOrderDetailStatusChangeArrivalWindowCta();
        OrderArrivalWindowModel orderArrivalWindowModel = model.getOrderArrivalWindowModel();
        return orderArrivalWindowModel == null ? new OrderDetailCtaView.Model(z, model.isArrivalTimeWindowsEnabled(), callToActionText, (Integer) null, (String) null, (String) null, orderDetailStatusChangeArrivalWindowCta, orderDetailStatusCancelOrderCta, z3, z2, z4) : new OrderDetailCtaView.Model(z, model.isArrivalTimeWindowsEnabled(), callToActionText, Integer.valueOf(orderArrivalWindowModel.getArrivalWindowState()), orderArrivalWindowModel.getStartTime(), orderArrivalWindowModel.getEndTime(), orderDetailStatusChangeArrivalWindowCta, orderDetailStatusCancelOrderCta, z3, z2, z4);
    }

    private x4.e<String, String> buildFoodPodPurpleTransitionCopy(OppOrder oppOrder) {
        return x4.e.a(com.google.common.base.y.e(oppOrder.getPrimaryStatus()).trim(), com.google.common.base.y.e(oppOrder.getSecondaryStatus()).trim());
    }

    private OrderDetailItemSummaryDA.ItemSummary buildItemSummaryModel(OppOrder oppOrder) {
        return new OrderDetailItemSummaryDA.ItemSummary(this.copyProvider.getOrderDetailSummaryOrderItemSummary(), oppOrder.getOrderState(), oppOrder.getPackagingOption());
    }

    private ReceiptModifierRecyclerModel buildOptionalModifierRecyclerModel(boolean z, OrderProductModifier orderProductModifier, Map<String, x4.e<OppOrderLineItemPromotion, Long>> map) {
        String name;
        List subOrderProductModifierList = orderProductModifier.getSubOrderProductModifierList();
        int price = 0;
        if (com.disney.wdpro.commons.utils.d.a(subOrderProductModifierList)) {
            name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        } else {
            OrderProductModifier orderProductModifier2 = (OrderProductModifier) subOrderProductModifierList.get(0);
            name = orderProductModifier2.getName();
            price = orderProductModifier2.getPrice();
            updatePromoAmounts(map, orderProductModifier2.getPromotions());
        }
        return new ReceiptModifierRecyclerModel.Builder().setId(orderProductModifier.getId()).setModifierName(orderProductModifier.getName()).setProductName(name).setPrice(price).setType(2).setIsComboMeal(z).build();
    }

    private CurvedFacilityHeader.Model buildOrderDetailHeaderFacilityModel(OppOrder oppOrder, String str) {
        return new CurvedFacilityHeader.Model(com.google.common.base.y.e(oppOrder.getStandName()), com.google.common.base.y.e(str), isFoodPodFacility(oppOrder));
    }

    private OrderDetailStatusView.Model buildOrderDetailStatusModel(OppOrder oppOrder, boolean z) {
        int iEffectiveDisplayStateForFoodPod = effectiveDisplayStateForFoodPod(oppOrder);
        boolean zIsFoodPodFacility = isFoodPodFacility(oppOrder);
        boolean z2 = !zIsFoodPodFacility;
        boolean z3 = (zIsFoodPodFacility || !z || shouldSuppressFoodPodStatusAnimation(oppOrder)) ? false : true;
        OrderArrivalWindowModel orderArrivalWindowModelBuildArrivalWindowModel = buildArrivalWindowModel(oppOrder.getOppOrderArrivalWindow());
        String strTrim = oppOrder.getPrimaryStatus().trim();
        String strTrim2 = oppOrder.getSecondaryStatus().trim();
        if (isFoodPodFacility(oppOrder) && ((iEffectiveDisplayStateForFoodPod == 1 || iEffectiveDisplayStateForFoodPod == 2) && orderArrivalWindowModelBuildArrivalWindowModel != null && orderArrivalWindowModelBuildArrivalWindowModel.getArrivalWindowState() == 1 && !com.google.common.base.y.b(orderArrivalWindowModelBuildArrivalWindowModel.getEndTime()))) {
            strTrim2 = this.copyProvider.wasabiFoodPodReadyDeadline(orderArrivalWindowModelBuildArrivalWindowModel.getEndTime());
        }
        String id = oppOrder.getId();
        String strG = oppOrder.getMenuEndTime() != null ? com.disney.wdpro.commons.x.g(oppOrder.getMenuEndTime(), this.oppTimeFormatter.getShortTwentyFourHoursTimeFormatterForDestination(), this.oppTimeFormatter.getShortTimeFormatterBasedOnSystemSettingsDestination()) : FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        String callToActionText = oppOrder.getCallToActionText();
        String orderNumber = OppOrderUtils.getOrderNumber(oppOrder);
        String windowName = oppOrder.getWindowName();
        final MobileOrderCopyProvider mobileOrderCopyProvider = this.copyProvider;
        Objects.requireNonNull(mobileOrderCopyProvider);
        return new OrderDetailStatusView.Model(iEffectiveDisplayStateForFoodPod, strTrim, id, strTrim2, z3, strG, orderArrivalWindowModelBuildArrivalWindowModel, callToActionText, orderNumber, windowName, new OrderDetailsStatusCopyModel(new Function1() { // from class: com.disney.wdpro.opp.dine.order.details.b0
            public final Object invoke(Object obj) {
                return mobileOrderCopyProvider.orderDetailStatusArriveBefore((String) obj);
            }
        }, this.copyProvider.getOrderDetailStatusAWInactiveTitle(), this.copyProvider.getOrderDetailStatusAWInactiveSubtitle(), this.copyProvider.getOrderDetailStatusLabelOrderNumber(), this.copyProvider.getOrderDetailStatusPickupLocation(), this.copyProvider.getOrderDetailStatusChangeArrivalWindowCta(), this.copyProvider.getOrderDetailStatusCancelOrderCta(), this.copyProvider.getOrderDetailStatusAWExpiredTitle(), this.copyProvider.getOrderDetailStatusAWExpiredSubtitle()), z2, resolveWasabiStaticIllustration(oppOrder));
    }

    private OppOrderArrivalWindow buildPatchedArrivalWindowFromSelection(OppOrderArrivalWindow oppOrderArrivalWindow, String str) {
        OppOrderArrivalWindow.Builder startDateTime = new OppOrderArrivalWindow.Builder().setStartDateTime(str);
        if (oppOrderArrivalWindow != null) {
            startDateTime.setBookingId(oppOrderArrivalWindow.getBookingId()).setOfferId(oppOrderArrivalWindow.getOfferId()).setEarlyGracePeriod(oppOrderArrivalWindow.getEarlyGracePeriod()).setLateGracePeriod(oppOrderArrivalWindow.getLateGracePeriod());
            String strDeriveEndDateTimeForPatchedStart = deriveEndDateTimeForPatchedStart(oppOrderArrivalWindow, str);
            if (!com.google.common.base.y.b(strDeriveEndDateTimeForPatchedStart)) {
                startDateTime.setEndDateTime(strDeriveEndDateTimeForPatchedStart);
            }
        }
        return startDateTime.build();
    }

    private BaseAmountChargedToCardDA.AccessibilityModel buildStoredValueCardAccessibilityModel(TotalWithPayments totalWithPayments) {
        return new BaseAmountChargedToCardDA.AccessibilityModel(totalWithPayments.getPaymentType(), totalWithPayments.getTotalAmountInCents());
    }

    private String buildStoredValueCardAmountCharged(TotalWithPayments totalWithPayments) {
        ProductPriceModel priceInDollarsAndCentsFormat = OppDineUtils.getPriceInDollarsAndCentsFormat(totalWithPayments.getTotalAmountInCents());
        String paymentType = totalWithPayments.getPaymentType();
        paymentType.getClass();
        if (paymentType.equals("disney_gift_card")) {
            return String.format(Locale.US, this.copyProvider.getNegativePriceFormat(), Integer.valueOf(priceInDollarsAndCentsFormat.getDollarsAbs()), Integer.valueOf(priceInDollarsAndCentsFormat.getCentsAbs()));
        }
        return !paymentType.equals("disney_rewards_card") ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : String.format(Locale.US, this.copyProvider.getNegativeNumberFormat(), Integer.valueOf(priceInDollarsAndCentsFormat.getDollarsAbs()), Integer.valueOf(priceInDollarsAndCentsFormat.getCentsAbs()));
    }

    private BaseAmountChargedToCardDA.Model buildStoredValueCardModel(TotalWithPayments totalWithPayments) {
        if (totalWithPayments == null) {
            return null;
        }
        return new BaseAmountChargedToCardDA.Model(buildStoredValueCardTitle(totalWithPayments), buildStoredValueCardNumber(totalWithPayments), buildStoredValueCardAmountCharged(totalWithPayments), buildStoredValueCardAccessibilityModel(totalWithPayments));
    }

    private String buildStoredValueCardNumber(TotalWithPayments totalWithPayments) {
        return totalWithPayments.getPaymentCard().getLastFourDigits();
    }

    private String buildStoredValueCardTitle(TotalWithPayments totalWithPayments) {
        String paymentType = totalWithPayments.getPaymentType();
        paymentType.getClass();
        if (paymentType.equals("disney_gift_card")) {
            return this.copyProvider.getOrderDetailPaymentSummaryDisneyGiftCard();
        }
        return !paymentType.equals("disney_rewards_card") ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : this.copyProvider.getOrderDetailPaymentSummaryDisneyRewardsCard();
    }

    private void cancelArrivalWindowCountDown() {
        CountDownTimer countDownTimer = this.arrivalWindowCountDown;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.arrivalWindowCountDown = null;
        }
    }

    private void cancelFoodPodOrderViaMoo(final String str) {
        WasabiFoodPodDebugLog.beginCancelTrace(str);
        WasabiFoodPodDebugLog.cancelTrace("cancel.begin", this.oppOrder, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
        ((OrderDetailView) ((MvpPresenterImpl) this).view).showCancelOrderLoader();
        logCancelOrderBegin();
        this.oppAnalyticsHelper.trackActionCancelOrder(this.oppOrder);
        this.oppAnalyticsHelper.trackActionCancelOrderConfirm(this.oppOrder, this.nowBrickSelected);
        trackWasabiAnalyticsOnCancelOrder();
        this.cancelBeingPreparedFoodPodOrderRunner.cancel(str, new CancelBeingPreparedFoodPodOrderCallback() { // from class: com.disney.wdpro.opp.dine.order.details.q
            @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderCallback
            public final void onResult(boolean z, Throwable th) {
                this.a.lambda$cancelFoodPodOrderViaMoo$7(str, z, th);
            }
        });
    }

    private void cancelImHereTimeout() {
        if (this.imHereTimeoutRunnable != null) {
            Handler imHereTimeoutHandlerOrNull = getImHereTimeoutHandlerOrNull();
            if (imHereTimeoutHandlerOrNull != null) {
                imHereTimeoutHandlerOrNull.removeCallbacks(this.imHereTimeoutRunnable);
            }
            this.imHereTimeoutRunnable = null;
        }
    }

    private void cancelOrderViaVenueNext(String str) {
        ((OrderDetailView) ((MvpPresenterImpl) this).view).showCancelOrderLoader();
        this.vnManager.cancelOrder(str);
        logCancelOrderBegin();
        this.oppAnalyticsHelper.trackActionCancelOrder(this.oppOrder);
        this.oppAnalyticsHelper.trackActionCancelOrderConfirm(this.oppOrder, this.nowBrickSelected);
        trackWasabiAnalyticsOnCancelOrder();
    }

    private void cancelPendingArrivalWindowFetchRetry() {
        Runnable runnable = this.pendingAwFetchRetryRunnable;
        if (runnable != null) {
            this.pendingAwFetchRetryHandler.removeCallbacks(runnable);
            this.pendingAwFetchRetryRunnable = null;
        }
        this.pendingAwFetchRetryCount = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearArrivalWindowSelectionIfApplied(OppOrder oppOrder) {
        OppOrderArrivalWindow oppOrderArrivalWindow;
        if (com.google.common.base.y.b(this.arrivalWindowSelected) || (oppOrderArrivalWindow = oppOrder.getOppOrderArrivalWindow()) == null || !arrivalWindowStartDateTimesEqual(this.arrivalWindowSelected, oppOrderArrivalWindow.getStartDateTime())) {
            return;
        }
        this.arrivalWindowSelected = null;
        cancelPendingArrivalWindowFetchRetry();
    }

    private void clearFoodPodPickupInFlightFlags() {
        this.pendingFoodPodPickupNavigation = false;
        this.pendingFoodPodMaterialAfterConfirm = false;
        this.pendingFoodPodRetryFromError = false;
        this.foodPodPickupGeolocationConsumed = false;
        this.pendingAutoRetryGeofenceCallback = null;
        this.pendingReturnGeofenceCallback = null;
    }

    private void clearFoodPodReturnGeofenceFlags() {
        this.foodPodReturnGeofencePending = false;
        if (isViewAttached()) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).clearFoodPodReturnGeofenceRequired();
        }
    }

    private void clearImHereRequestState() {
        cancelImHereTimeout();
        this.imHereRequestInFlight = false;
        this.pendingImHereRecoveryFetch = false;
        this.pendingFoodPodPickupNavigation = false;
        this.pendingFoodPodMaterialAfterConfirm = false;
        this.pendingFoodPodRetryFromError = false;
        this.imHereBumpResultHandled = false;
        this.foodPodPickupGeolocationConsumed = false;
    }

    private void completeFoodPodPickupAfterTransitionIfNeeded(boolean z, OppOrder oppOrder) {
        if (z) {
            this.pendingFoodPodPickupNavigation = false;
            if (isFoodPodFacility(oppOrder)) {
                navigateToFoodPodPickupScreen(oppOrder);
            }
        }
    }

    private void completeImHereRequestSuccessfully() {
        cancelImHereTimeout();
        this.imHereRequestInFlight = false;
        this.pendingImHereRecoveryFetch = false;
    }

    private void completeImHereRequestWithFailure(int i, String str, Throwable th) {
        OppOrder oppOrder;
        cancelImHereTimeout();
        boolean z = this.pendingFoodPodPickupNavigation && (oppOrder = this.oppOrder) != null && isFoodPodFacility(oppOrder);
        if (z && shouldAttemptFoodPodImHereRecoveryFetch(th)) {
            fetchOrderAfterImHereFoodPodRecovery();
            return;
        }
        this.imHereRequestInFlight = false;
        this.pendingImHereRecoveryFetch = false;
        this.pendingFoodPodPickupNavigation = false;
        if (!com.google.common.base.y.b(str)) {
            this.oppCrashHelper.recordTransitionToImHereErrorEvent(str, this.orderId);
        }
        if (th == null) {
            th = new RuntimeException(com.google.common.base.y.e(str));
        }
        logImHereFailureEvent(th);
        if (!isViewAttached() || !z) {
            displayImHereFailure(i, str);
        } else {
            teardownFoodPodPickupForImHereFailure();
            displayWasabiStandardOrderError(getErrorMessageFor(i));
        }
    }

    private boolean consumeFoodPodReturnGeofenceForResume() {
        boolean z = this.foodPodReturnGeofencePending;
        this.foodPodReturnGeofencePending = false;
        if (isViewAttached()) {
            return z || ((OrderDetailView) ((MvpPresenterImpl) this).view).consumeFoodPodReturnGeofenceRequired();
        }
        return z;
    }

    private OppOrder.Builder copyOppOrderBuilder(OppOrder oppOrder) {
        OppOrder.Builder windowName = new OppOrder.Builder().setId(oppOrder.getId()).setUserId(oppOrder.getUserId()).setDateCreated(oppOrder.getDateCreated()).setDateUpdated(oppOrder.getDateUpdated()).setFacilityId(oppOrder.getFacilityId()).setStandName(oppOrder.getStandName()).setStandAncestorLocationParkResort(oppOrder.getStandAncestorLocationParkResort()).setStandAncestorLocationLandArea(oppOrder.getStandAncestorLocationLandArea()).setMenuStartTime(oppOrder.getMenuStartTime()).setMenuEndTime(oppOrder.getMenuEndTime()).setMenuStartTimeDateObj(oppOrder.getMenuStartTimeDateObj()).setMenuEndTimeDateObj(oppOrder.getMenuEndTimeDateObj()).setTotalPrice(oppOrder.getTotalPrice()).setTaxAmount(oppOrder.getTaxAmount()).setTotalChargedToCreditCard(oppOrder.getTotalChargedToCreditCard()).setOrderState(oppOrder.getOrderState()).setPrimaryStatus(oppOrder.getPrimaryStatus()).setSecondaryStatus(oppOrder.getSecondaryStatus()).setSubmissionResult(oppOrder.getSubmissionResult()).setProductList(oppOrder.getOrderProductList()).setOrderVisibleUntil(oppOrder.getOrderVisibleUntil()).setOrderCancellable(oppOrder.isOrderCancellable()).setOrderModifiable(oppOrder.isOrderModifiable()).setSubmittable(oppOrder.isSubmittable()).setServiceTypeName(oppOrder.getServiceTypeName()).setServiceTypeDisplayName(oppOrder.getServiceTypeDisplayName()).setOppOrderArrivalWindow(oppOrder.getOppOrderArrivalWindow()).setPromotions(oppOrder.getPromotions()).setDiscountAmountIntCents(oppOrder.getDiscountAmountIntCents()).setSpecialEventHourList(oppOrder.getSpecialEventHourList()).setCallToActionText(oppOrder.getCallToActionText()).setPackagingOption(oppOrder.getPackagingOption()).setPaymentsList(oppOrder.getPaymentsList()).setMealPeriodType(oppOrder.getMealPeriodType()).setTaxInclusive(oppOrder.isTaxInclusive()).setPickupType(oppOrder.getPickupType()).setPickupCoordinates(oppOrder.getPickupCoordinates()).setPickupDistance(oppOrder.getPickupDistance()).setWindowName(oppOrder.getWindowName());
        if (oppOrder.getEntitlementCostList() != null) {
            Iterator it = oppOrder.getEntitlementCostList().iterator();
            while (it.hasNext()) {
                windowName.addEntitlementCost((OppOrderEntitlementCost) it.next());
            }
        }
        return windowName;
    }

    private OppOrder copyOppOrderReplacingArrivalWindow(OppOrder oppOrder, OppOrderArrivalWindow oppOrderArrivalWindow) {
        return copyOppOrderBuilder(oppOrder).setOppOrderArrivalWindow(oppOrderArrivalWindow).build();
    }

    private String deriveEndDateTimeForPatchedStart(OppOrderArrivalWindow oppOrderArrivalWindow, String str) {
        Date arrivalWindowTimestampToDate = OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(oppOrderArrivalWindow.getStartDateTime(), this.oppTimeFormatter);
        Date arrivalWindowTimestampToDate2 = OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(oppOrderArrivalWindow.getEndDateTime(), this.oppTimeFormatter);
        Date arrivalWindowTimestampToDate3 = OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(str, this.oppTimeFormatter);
        if (arrivalWindowTimestampToDate == null || arrivalWindowTimestampToDate2 == null || arrivalWindowTimestampToDate3 == null) {
            return null;
        }
        long time = arrivalWindowTimestampToDate2.getTime() - arrivalWindowTimestampToDate.getTime();
        if (time <= 0) {
            return null;
        }
        return this.oppTimeFormatter.getFullDateTimeFormatterForDestination().format(new Date(arrivalWindowTimestampToDate3.getTime() + time));
    }

    private void dispatchOrderStatusToPreparingEvent(VnManager.OrderStatusToPreparingEvent orderStatusToPreparingEvent) {
        if (isViewAttached() && !this.imHereBumpResultHandled) {
            if (orderStatusToPreparingEvent == null) {
                hideImHereLoader();
                completeImHereRequestWithFailure(109, "Missing status bump response", null);
                return;
            }
            this.imHereBumpResultHandled = true;
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
            if (!orderStatusToPreparingEvent.isSuccess()) {
                int errorCode = orderStatusToPreparingEvent.getErrorCode();
                if (errorCode == 106) {
                    fetchOrderAfterImHereInvalidParameters();
                    return;
                } else {
                    completeImHereRequestWithFailure(errorCode, orderStatusToPreparingEvent.getErrorMessage(), orderStatusToPreparingEvent.getThrowable());
                    return;
                }
            }
            OppOrder oppOrder = (OppOrder) orderStatusToPreparingEvent.getPayload();
            if (oppOrder == null) {
                completeImHereRequestWithFailure(109, orderStatusToPreparingEvent.getErrorMessage(), orderStatusToPreparingEvent.getThrowable());
                return;
            }
            this.oppAnalyticsHelper.trackStateOrderDetail(oppOrder, this.nowBrickSelected);
            boolean z = this.pendingFoodPodPickupNavigation;
            if (z && isFoodPodFacility(oppOrder)) {
                int orderState = this.oppOrder.getOrderState();
                this.oppOrder = oppOrder;
                trackWasabiAnalyticsOnOrderStateTransition(orderState, oppOrder.getOrderState());
                logImHereSuccessEvent();
                completeImHereRequestSuccessfully();
                showFoodPodLoadingAndLoadBarcode();
                return;
            }
            if (this.oppOrder.getOrderState() == oppOrder.getOrderState()) {
                completeImHereRequestSuccessfully();
                completeFoodPodPickupAfterTransitionIfNeeded(z, oppOrder);
                return;
            }
            this.oppOrder = oppOrder;
            processOppOrderUpdateStatusAndView(oppOrder);
            logImHereSuccessEvent();
            completeImHereRequestSuccessfully();
            completeFoodPodPickupAfterTransitionIfNeeded(z, this.oppOrder);
        }
    }

    private void displayErrorBannerForPendingArrivalWindowRefreshRetry(int i) {
        displayRetryFetchingOrderErrorBanner(i, new Runnable() { // from class: com.disney.wdpro.opp.dine.order.details.d0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$displayErrorBannerForPendingArrivalWindowRefreshRetry$6();
            }
        });
    }

    private void displayErrorBannerForRetryFetchingOrder(int i) {
        displayRetryFetchingOrderErrorBanner(i, new Runnable() { // from class: com.disney.wdpro.opp.dine.order.details.s
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$displayErrorBannerForRetryFetchingOrder$5();
            }
        });
    }

    private void displayImHereFailure(int i, String str) {
        if (isViewAttached()) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).displayErrorBanner(getErrorMessageFor(i), i, false, (com.disney.wdpro.support.dialog.p.d) null, this.copyProvider.getOrderListErrorsBannerTitle());
        }
    }

    private void displayInitErrorView(int i) {
        if (isViewAttached()) {
            clearImHereRequestState();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
            showErrorView();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).displayErrorBanner(getErrorMessageFor(109), 109, false, (com.disney.wdpro.support.dialog.p.d) null, this.copyProvider.getOrderListErrorsBannerTitle());
            logInitializationFailureEvent(this.oppOrder, MobileOrderOrderDetailEventRecorder.ErrorType.VnInit.name(), i);
        }
    }

    private void displayRetryFetchingOrderErrorBanner(int i, final Runnable runnable) {
        ((OrderDetailView) ((MvpPresenterImpl) this).view).displayErrorBanner(getErrorMessageFor(i), i, true, new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.opp.dine.order.details.OrderDetailPresenterImpl.2
            public void onErrorBannerDismiss(String str) {
            }

            public void onErrorBannerRetry(String str) {
                runnable.run();
            }
        }, this.copyProvider.getOrderListErrorsBannerTitle());
    }

    private void displayWasabiStandardOrderError(String str) {
        this.foodPodStandardOrderErrorActive = true;
        this.pendingFoodPodPickupNavigation = false;
        this.foodPodQrScreenActive = false;
        this.foodPodBeingPreparedShellAwaitingGeofence = false;
        ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
        ((OrderDetailView) ((MvpPresenterImpl) this).view).hideInlineFoodPodQr();
        ((OrderDetailView) ((MvpPresenterImpl) this).view).resetFoodPodPurpleBackgroundIfActive();
        ((OrderDetailView) ((MvpPresenterImpl) this).view).hideCtaView();
        showErrorView();
        if (com.google.common.base.y.b(str)) {
            str = getErrorMessageFor(109);
        }
        ((OrderDetailView) ((MvpPresenterImpl) this).view).displayErrorBanner(str, 109, false, (com.disney.wdpro.support.dialog.p.d) null, this.copyProvider.getOrderListErrorsBannerTitle());
        OppOrder oppOrder = this.oppOrder;
        this.oppCrashHelper.recordOrderDetailsInitializationErrorEvent(oppOrder != null ? oppOrder.getId() : this.orderId, 109);
    }

    private int effectiveDisplayStateForFoodPod(OppOrder oppOrder) {
        if (isUnexpectedFoodPodReadyForPickup(oppOrder)) {
            return 2;
        }
        return oppOrder.getOrderState();
    }

    private void ensureOrderDetailPaintedBeforeEarlyExit() {
        OrderDetailModelWrapper orderDetailModelWrapper;
        if (this.orderDetailInitialPaintCompleted || (orderDetailModelWrapper = this.orderDetailModelWrapper) == null) {
            return;
        }
        paintOrderDetailAndMarkComplete(orderDetailModelWrapper);
        ((OrderDetailView) ((MvpPresenterImpl) this).view).refreshNotificationWarningMessage(isShowNotificationWarningMessage(this.oppOrder));
        showOrHideCtaView(this.oppOrder);
        checkToExpandOrCollapseOrderSummary(this.oppOrder);
    }

    private void fetchOrder() {
        if (this.isPullToRefreshFlow) {
            this.orderDetailScreenAnalyticsManager.trackActionOrderPullToRefresh();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).displayPullToRefresh();
        }
        this.vnManager.fetchOrder(this.orderId);
    }

    private void fetchOrderAfterImHereFoodPodRecovery() {
        OppOrder oppOrder;
        this.pendingImHereRecoveryFetch = true;
        this.imHereRequestInFlight = false;
        if (com.google.common.base.y.b(this.orderId) && (oppOrder = this.oppOrder) != null) {
            this.orderId = oppOrder.getId();
        }
        fetchOrder();
    }

    private void fetchOrderAfterImHereInvalidParameters() {
        OppOrder oppOrder;
        this.pendingImHereRecoveryFetch = true;
        if (com.google.common.base.y.b(this.orderId) && (oppOrder = this.oppOrder) != null) {
            this.orderId = oppOrder.getId();
        }
        showImHereLoader();
        startImHereTimeout();
        fetchOrder();
    }

    private void flushPendingOrdersListRefreshIfNeeded() {
        if (this.pendingOrdersListRefresh) {
            this.pendingOrdersListRefresh = false;
            refreshOrderAfterListStatus();
        }
    }

    private boolean foodPodUiStateDiffersFromWrapper(OppOrder oppOrder) {
        OrderDetailModelWrapper orderDetailModelWrapper;
        return (!shouldExitFoodPodInlinePickupForOrder(oppOrder) || (orderDetailModelWrapper = this.orderDetailModelWrapper) == null || orderDetailModelWrapper.getOrderState() == effectiveDisplayStateForFoodPod(oppOrder)) ? false : true;
    }

    private Coordinates getCoordinatesOverride() {
        String locationCoordinatesOverride = this.oppConfiguration.getLocationCoordinatesOverride();
        if (com.google.common.base.y.b(locationCoordinatesOverride)) {
            return null;
        }
        return com.disney.wdpro.fnb.commons.util.y.h(locationCoordinatesOverride);
    }

    private String getErrorMessageFor(int i) {
        if (i == 104) {
            return this.copyProvider.getOrderDetailErrorMessageInvalidParameters();
        }
        if (i != 107) {
            return i != 108 ? this.copyProvider.getOrderDetailErrorMessaGenericError() : this.copyProvider.getOrderDetailErrorMessageServiceUnavailable();
        }
        return this.copyProvider.getOrderDetailErrorMessageServiceErrorRetryable();
    }

    private MobileOrderOrderDetailEventRecorder.EntryPoint getEventEntryPoint(Class cls) {
        if (this.isDeepLink) {
            return MobileOrderOrderDetailEventRecorder.EntryPoint.Deeplink;
        }
        if (cls.getSimpleName().equals(OppDineActivity.class.getSimpleName())) {
            return MobileOrderOrderDetailEventRecorder.EntryPoint.OrderSummary;
        }
        return cls.getSimpleName().equals(MyOrdersActivity.class.getSimpleName()) ? MobileOrderOrderDetailEventRecorder.EntryPoint.MyOrders : MobileOrderOrderDetailEventRecorder.EntryPoint.Unknown;
    }

    private String getFoodPodDisplayOrderNumber(OppOrder oppOrder) {
        OppOrder.SubmissionResult submissionResult = oppOrder.getSubmissionResult();
        return (submissionResult == null || TextUtils.isEmpty(submissionResult.getOrderNumber())) ? oppOrder.getId() : submissionResult.getOrderNumber();
    }

    private Handler getImHereTimeoutHandlerOrNull() {
        if (this.imHereTimeoutHandler == null) {
            try {
                this.imHereTimeoutHandler = new Handler(Looper.getMainLooper());
            } catch (RuntimeException unused) {
                return null;
            }
        }
        return this.imHereTimeoutHandler;
    }

    private void getLocationSettings() {
        this.mobileOrderManager.getLocationSettings(this.oppOrder.getFacilityId());
    }

    private String getSubTotalLabel(OppOrder oppOrder) {
        return oppOrder.isTaxInclusive() ? this.copyProvider.getOrderDetailPaymentSummaryPreTaxSubtotal() : this.copyProvider.getOrderDetailPaymentSummarySubtotal();
    }

    private String getTaxLabel(OppOrder oppOrder) {
        return oppOrder.isTaxInclusive() ? this.copyProvider.getOrderDetailPaymentSummaryIncludedTax() : this.copyProvider.getOrderDetailPaymentSummaryTax();
    }

    private void handleAutoRetryGeofenceValidationResult(sq.b bVar, Double d, com.disney.wdpro.fnb.commons.geolocation.o oVar) {
        Consumer<Boolean> consumer = this.pendingAutoRetryGeofenceCallback;
        this.pendingAutoRetryGeofenceCallback = null;
        OppOrder oppOrder = this.oppOrder;
        if (oppOrder == null) {
            if (consumer != null) {
                consumer.accept(Boolean.FALSE);
                return;
            }
            return;
        }
        String strResolveFoodPodPickupLocationId = resolveFoodPodPickupLocationId(oppOrder);
        String id = this.oppOrder.getId();
        trackWasabiAnalyticsOnGeofenceEvaluated(bVar, oVar);
        sq.b bVar2 = sq.b.InRange;
        if (bVar == bVar2) {
            this.wasabiFoodPodRecordEventUseCase.onGeofenceValidationSucceeded(strResolveFoodPodPickupLocationId, id);
        } else {
            this.wasabiFoodPodRecordEventUseCase.onGeofenceValidationFailed(NrMonitoringExtKt.toGeofenceValidationErrorType(oVar), bVar.name(), strResolveFoodPodPickupLocationId, id, NrMonitoringExtKt.configuredRadiusMeters(this.oppOrder), d);
        }
        if (consumer != null) {
            consumer.accept(Boolean.valueOf(bVar == bVar2));
        }
        navigateBackPastOrderDetailsIfBeingPreparedGeofenceDeny(bVar);
    }

    private void handleFoodPodMooCancelRefreshFetchResult(VnManager.FetchOrderEvent fetchOrderEvent) {
        OrderDetailModelWrapper orderDetailModelWrapper;
        this.pendingFoodPodMooCancelRefresh = false;
        ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
        if (!fetchOrderEvent.isSuccess() || fetchOrderEvent.getPayload() == null) {
            if (!this.foodPodMooCancelConfirmed) {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).displayErrorBanner(getErrorMessageFor(fetchOrderEvent.getErrorCode()), fetchOrderEvent.getErrorCode(), false, (com.disney.wdpro.support.dialog.p.d) null, this.copyProvider.getOrderListErrorsBannerTitle());
                logCancelOrderFailureEvent(fetchOrderEvent.getThrowable());
                return;
            }
            WasabiFoodPodDebugLog.cancelTrace("fetchResult.vnFetchFailed", "keepingMooCancelled current=" + WasabiFoodPodDebugLog.orderSnapshot(this.oppOrder));
            this.foodPodMooCancelConfirmed = false;
            WasabiFoodPodDebugLog.endCancelTrace();
            return;
        }
        OppOrder oppOrder = (OppOrder) fetchOrderEvent.getPayload();
        if (oppOrder.getOrderState() == 6) {
            WasabiFoodPodDebugLog.cancelTrace("fetchResult.vnCancelled", oppOrder, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
            OrderDetailModelWrapper orderDetailModelWrapper2 = this.orderDetailModelWrapper;
            if (orderDetailModelWrapper2 == null || orderDetailModelWrapper2.getOrderState() != 6) {
                this.oppOrder = oppOrder;
                ((OrderDetailView) ((MvpPresenterImpl) this).view).scrollToTop();
                processOppOrderShowView(this.oppOrder, false);
            } else {
                applyFoodPodCancelledVenueNextStatusCopyRefresh(oppOrder);
            }
        } else if (this.foodPodMooCancelConfirmed) {
            WasabiFoodPodDebugLog.cancelTrace("fetchResult.vnStaleBeforeOverlay", oppOrder, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
            OppOrder oppOrderApplyFoodPodMooCancelledOverlay = applyFoodPodMooCancelledOverlay(oppOrder);
            this.oppOrder = oppOrderApplyFoodPodMooCancelledOverlay;
            WasabiFoodPodDebugLog.cancelTrace("fetchResult.vnStaleAfterOverlay", oppOrderApplyFoodPodMooCancelledOverlay, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
        } else {
            WasabiFoodPodDebugLog.cancelTrace("fetchResult.unexpectedBranch", oppOrder, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
            this.oppOrder = oppOrder;
        }
        this.foodPodMooCancelConfirmed = false;
        if (oppOrder.getOrderState() != 6 && ((orderDetailModelWrapper = this.orderDetailModelWrapper) == null || orderDetailModelWrapper.getOrderState() != 6)) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).scrollToTop();
            processOppOrderShowView(this.oppOrder, false);
        } else if (oppOrder.getOrderState() != 6) {
            syncFoodPodOrderContextToView();
        }
        WasabiFoodPodDebugLog.endCancelTrace();
    }

    private void handleImHereRecoveryFetchResult(VnManager.FetchOrderEvent fetchOrderEvent) {
        this.pendingImHereRecoveryFetch = false;
        hideImHereLoader();
        boolean z = this.pendingFoodPodPickupNavigation;
        if (fetchOrderEvent.isSuccess() && fetchOrderEvent.getPayload() != null) {
            OppOrder oppOrder = (OppOrder) fetchOrderEvent.getPayload();
            if (OppOrderUtils.equalsOrderState(oppOrder, 2)) {
                this.oppOrder = oppOrder;
                if (z && isFoodPodFacility(oppOrder)) {
                    logImHereSuccessEvent();
                    completeImHereRequestSuccessfully();
                    showFoodPodLoadingAndLoadBarcode();
                    return;
                } else {
                    processOppOrderUpdateStatusAndView(this.oppOrder);
                    logImHereSuccessEvent();
                    completeImHereRequestSuccessfully();
                    completeFoodPodPickupAfterTransitionIfNeeded(z, this.oppOrder);
                    return;
                }
            }
        }
        completeImHereRequestWithFailure(fetchOrderEvent.isSuccess() ? 109 : fetchOrderEvent.getErrorCode(), fetchOrderEvent.getErrorMessage(), fetchOrderEvent.getThrowable());
    }

    private void handleReturnGeofenceValidationResult(sq.b bVar, Double d, com.disney.wdpro.fnb.commons.geolocation.o oVar) {
        Consumer<Boolean> consumer = this.pendingReturnGeofenceCallback;
        this.pendingReturnGeofenceCallback = null;
        this.foodPodReturnGeofenceOutcomePending = false;
        OppOrder oppOrder = this.oppOrder;
        if (oppOrder == null) {
            this.foodPodBeingPreparedShellAwaitingGeofence = false;
            if (consumer != null) {
                consumer.accept(Boolean.FALSE);
                return;
            }
            return;
        }
        String strResolveFoodPodPickupLocationId = resolveFoodPodPickupLocationId(oppOrder);
        String id = this.oppOrder.getId();
        trackWasabiAnalyticsOnGeofenceEvaluated(bVar, oVar);
        sq.b bVar2 = sq.b.InRange;
        if (bVar == bVar2) {
            this.wasabiFoodPodRecordEventUseCase.onGeofenceValidationSucceeded(strResolveFoodPodPickupLocationId, id);
            if (isViewAttached()) {
                clearFoodPodReturnGeofenceFlags();
            }
        } else {
            this.wasabiFoodPodRecordEventUseCase.onGeofenceValidationFailed(NrMonitoringExtKt.toGeofenceValidationErrorType(oVar), bVar.name(), strResolveFoodPodPickupLocationId, id, NrMonitoringExtKt.configuredRadiusMeters(this.oppOrder), d);
            this.foodPodReturnGeofenceDeniedAwaitingExit = true;
            this.foodPodBeingPreparedShellAwaitingGeofence = false;
            this.foodPodQrScreenActive = false;
            if (isViewAttached()) {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).teardownInlineFoodPodPickup();
            }
        }
        if (consumer != null) {
            consumer.accept(Boolean.valueOf(bVar == bVar2));
        }
        navigateBackPastOrderDetailsIfBeingPreparedGeofenceDeny(bVar);
    }

    private void hideImHereLoader() {
        if (isViewAttached()) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
        }
    }

    private void hideLoaderUnlessFoodPodGeolocationGateActive() {
        if (!isViewAttached() || this.pendingFoodPodPickupNavigation || this.foodPodGeolocationValidatorInFlight) {
            return;
        }
        ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
    }

    private boolean ignoreOrderUpdate(OppOrder oppOrder) {
        return ignoreOrderUpdateReason(oppOrder) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String ignoreOrderUpdateReason(OppOrder oppOrder) {
        OppOrder oppOrder2;
        if (!isViewAttached() || (oppOrder2 = this.oppOrder) == null) {
            return "detachedOrNullCurrent";
        }
        if (!oppOrder2.getId().equals(oppOrder.getId())) {
            return "wrongOrderId";
        }
        if (CollectionUtils.isNullOrEmpty(oppOrder.getOrderProductList())) {
            return "emptyProducts";
        }
        List paymentsList = oppOrder.getPaymentsList();
        List paymentsList2 = this.oppOrder.getPaymentsList();
        int size = paymentsList == null ? 0 : paymentsList.size();
        int size2 = paymentsList2 != null ? paymentsList2.size() : 0;
        if (size == size2 || shouldAcceptWebSocketArrivalWindowUpdateDespitePaymentMismatch(oppOrder)) {
            return null;
        }
        return "paymentMismatch updated=" + size + " current=" + size2;
    }

    private void initOrderStatesForNotificationWarning() {
        if (this.orderStatesForNotificationWarning == null) {
            this.orderStatesForNotificationWarning = OppOrderUtils.getOrderStatesFromString(this.mobileOrderLiveConfigurations.getDineMobileOrderPushNotificationWarningStates());
        }
    }

    private void initPullToRefreshIntervalListener() {
        if (this.pullToRefreshIntervalListener == null) {
            this.pullToRefreshIntervalListener = new IntervalListener(this.mobileOrderLiveConfigurations.getMobileOrderPullToRefreshIntervalInMilliseconds());
        }
    }

    private void initializeVnSDK(Function0<Void> function0) {
        this.onVnPlatformInitialized = function0;
        this.vnEventRecorder.vnInitialization(new MobileOrderVnEventRecorder.VnInitialization.Begin());
        this.orderPlatformInitializer.initializeSDK(this);
    }

    private void initializeVnSDKAndFetchOrder() {
        initializeVnSDK(new Function0() { // from class: com.disney.wdpro.opp.dine.order.details.u
            public final Object invoke() {
                return this.a.lambda$initializeVnSDKAndFetchOrder$2();
            }
        });
    }

    private void invokeUpdateOrderStatusToPreparing() {
        OppOrder oppOrder = this.oppOrder;
        if (oppOrder == null) {
            hideImHereLoader();
            completeImHereRequestWithFailure(109, "Missing order for status bump", null);
        } else {
            this.orderDetailScreenAnalyticsManager.trackActionPrepareMyOrder(oppOrder.getStandName());
            this.vnManager.updateOrderStatusToPreparing(this.oppOrder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFoodPodFacility(OppOrder oppOrder) {
        return OppOrderFoodPodExtKt.isFoodPodOrder(oppOrder) || this.copyProvider.isFoodPodLocationDemoEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFoodPodInlinePickupFlowActive() {
        if (!isViewAttached()) {
            return false;
        }
        if (((OrderDetailView) ((MvpPresenterImpl) this).view).isInlineFoodPodQrVisible()) {
            return true;
        }
        return this.foodPodQrScreenActive && this.orderDetailInitialPaintCompleted;
    }

    private boolean isOrderCancellable(OppOrder oppOrder) {
        return oppOrder.getOrderState() == 1 && oppOrder.isOrderCancellable();
    }

    private boolean isOrderStateForNotificationWarning(OppOrder oppOrder) {
        return !this.orderStatesForNotificationWarning.isEmpty() && this.orderStatesForNotificationWarning.contains(Integer.valueOf(oppOrder.getOrderState()));
    }

    private boolean isShowNotificationWarningMessage(OppOrder oppOrder) {
        return (isFoodPodFacility(oppOrder) || this.notificationManagerWrapper.areNotificationsEnabled() || !isOrderStateForNotificationWarning(oppOrder)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isUnexpectedFoodPodReadyForPickup(OppOrder oppOrder) {
        return OppOrderFoodPodExtKt.isFoodPodOrder(oppOrder) && oppOrder.getOrderState() == 3;
    }

    public static /* synthetic */ boolean j(OppOrderLineItemPromotion oppOrderLineItemPromotion) {
        return oppOrderLineItemPromotion.getId() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$cancelFoodPodOrderViaMoo$7(String str, boolean z, Throwable th) {
        if (!isViewAttached()) {
            WasabiFoodPodDebugLog.endCancelTrace();
            return;
        }
        if (!z) {
            WasabiFoodPodDebugLog.cancelTrace("mooFailed", "error=" + th);
            WasabiFoodPodDebugLog.endCancelTrace();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).displayErrorBanner(getErrorMessageFor(109), 109, false, (com.disney.wdpro.support.dialog.p.d) null, this.copyProvider.getOrderListErrorsBannerTitle());
            logCancelOrderFailureEvent(th);
            return;
        }
        this.foodPodMooCancelConfirmed = true;
        this.pendingFoodPodMooCancelRefresh = true;
        this.foodPodQrScreenActive = false;
        this.pendingFoodPodPickupNavigation = false;
        this.pendingFoodPodMaterialAfterConfirm = false;
        this.pendingFoodPodRetryFromError = false;
        ((OrderDetailView) ((MvpPresenterImpl) this).view).teardownInlineFoodPodPickup();
        OppOrder oppOrder = this.oppOrder;
        if (oppOrder != null) {
            WasabiFoodPodDebugLog.cancelTrace("mooSuccess.beforeOverlay", oppOrder, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
            OppOrder oppOrderApplyFoodPodMooCancelledOverlay = applyFoodPodMooCancelledOverlay(this.oppOrder);
            this.oppOrder = oppOrderApplyFoodPodMooCancelledOverlay;
            WasabiFoodPodDebugLog.cancelTrace("mooSuccess.afterOverlay", oppOrderApplyFoodPodMooCancelledOverlay, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
            syncFoodPodOrderContextToView();
            WasabiFoodPodDebugLog.event("cancelFoodPodOrderViaMoo.success", WasabiFoodPodDebugLog.orderSnapshot(this.oppOrder));
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).scrollToTop();
            processOppOrderShowView(this.oppOrder, false);
            WasabiFoodPodDebugLog.cancelTrace("mooSuccess.uiPainted", this.oppOrder, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
            logCancelOrderSuccessEvent();
        }
        WasabiFoodPodDebugLog.cancelTrace("mooSuccess.fetchScheduled", "readsFmCache=true orderId=" + str.substring(Math.max(0, str.length() - 8)));
        this.vnManager.fetchOrder(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$displayErrorBannerForPendingArrivalWindowRefreshRetry$6() {
        if (isViewAttached() && isPendingArrivalWindowSelectionRefresh()) {
            cancelPendingArrivalWindowFetchRetry();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).displayLoader();
            attemptToFetchOrder(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$displayErrorBannerForRetryFetchingOrder$5() {
        if (isViewAttached()) {
            fetchAndShowOrderDetail(this.orderId, this.showProgressBarAnimation, this.oppOrder == null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$initializeVnSDKAndFetchOrder$2() {
        attemptToFetchOrder(this.isPullToRefreshFlow);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$maybeAutoFetchFoodPodPickupOnResume$10(int i, Boolean bool) {
        if (isViewAttached() && bool.booleanValue()) {
            resumeBeingPreparedPickupAfterReturnGeofence(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$performUpdateOrderStatusPrepareMyOrder$11() {
        invokeUpdateOrderStatusToPreparing();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$schedulePendingArrivalWindowFetchRetry$3() {
        this.pendingAwFetchRetryRunnable = null;
        if (isViewAttached() && isPendingArrivalWindowSelectionRefresh()) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).displayLoader();
            attemptToFetchOrder(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupArrivalWindowCountDown$4() {
        processOppOrderShowView(this.oppOrder, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$showOrderDetail$1() {
        verifyAuthenticationAndDisplay();
        return null;
    }

    private void launchFoodPodGeolocationValidator() {
        launchFoodPodGeolocationValidator(2);
    }

    private void logCancelOrderBegin() {
        this.eventRecorder.cancelOrder(new MobileOrderOrderDetailEventRecorder.CancelOrder.Begin(this.entryPoint, this.oppOrder));
    }

    private void logCancelOrderFailureEvent(Throwable th) {
        this.eventRecorder.cancelOrder(new MobileOrderOrderDetailEventRecorder.CancelOrder.Failure(this.entryPoint, MobileOrderOrderDetailEventRecorder.ErrorType.CancelOrder.name(), th, this.oppOrder));
    }

    private void logCancelOrderSuccessEvent() {
        this.eventRecorder.cancelOrder(new MobileOrderOrderDetailEventRecorder.CancelOrder.Success(this.entryPoint, this.oppOrder));
    }

    private void logImHereBeginEvent() {
        this.eventRecorder.imHere(new MobileOrderOrderDetailEventRecorder.ImHere.Begin(this.entryPoint, this.oppOrder));
    }

    private void logImHereFailureEvent(Throwable th) {
        this.eventRecorder.imHere(new MobileOrderOrderDetailEventRecorder.ImHere.Failure(this.entryPoint, MobileOrderOrderDetailEventRecorder.ErrorType.ImHereFailure.name(), th, this.oppOrder));
    }

    private void logImHereSuccessEvent() {
        this.eventRecorder.imHere(new MobileOrderOrderDetailEventRecorder.ImHere.Success(this.entryPoint, this.oppOrder));
    }

    private void logInitializationBeginEvent(OppOrder oppOrder, String str, String str2) {
        this.eventRecorder.initialization(new MobileOrderOrderDetailEventRecorder.Initialization.Begin(this.entryPoint, oppOrder, str2, str));
        this.wasabiFoodPodRecordEventUseCase.initialize(oppOrder != null ? Integer.valueOf(oppOrder.getOrderState()) : null, oppOrder != null ? oppOrder.getPickupType() : null, this.entryPoint);
    }

    private void logInitializationFailureEvent(OppOrder oppOrder, String str, int i) {
        if (oppOrder == null) {
            this.eventRecorder.initialization(new MobileOrderOrderDetailEventRecorder.Initialization.Failure(this.entryPoint, str, Integer.valueOf(i), (OppOrder) null));
        } else {
            this.eventRecorder.initialization(new MobileOrderOrderDetailEventRecorder.Initialization.Failure(this.entryPoint, str, Integer.valueOf(i), oppOrder));
        }
    }

    private void logInitializationSuccessEvent(OppOrder oppOrder) {
        this.eventRecorder.initialization(new MobileOrderOrderDetailEventRecorder.Initialization.Success(this.entryPoint, oppOrder));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logOrderNotificationBeginEvent() {
        this.eventRecorder.orderNotification(new MobileOrderOrderDetailEventRecorder.OrderNotification.Begin(this.entryPoint, this.oppOrder));
    }

    private void logParsingFailureEvent(OppOrder oppOrder) {
        this.eventRecorder.parsing(new MobileOrderOrderDetailEventRecorder.Parsing.Failure(this.entryPoint, MobileOrderOrderDetailEventRecorder.ErrorType.VnParsing.name(), OppVNOrderParsingValidations.getMissingMandatoryDataError(oppOrder), oppOrder));
    }

    private void logPullToRefreshBeginEvent() {
        this.eventRecorder.pullToRefresh(new MobileOrderOrderDetailEventRecorder.PullToRefresh.Begin(this.entryPoint, this.oppOrder));
    }

    private void logPullToRefreshFailureEvent(String str, Throwable th) {
        this.eventRecorder.pullToRefresh(new MobileOrderOrderDetailEventRecorder.PullToRefresh.Failure(xq.c.Failure, xq.e.ERROR, this.entryPoint, MobileOrderOrderDetailEventRecorder.ErrorType.PullToRefreshFailure.name(), str, this.oppOrder, com.disney.wdpro.fnb.commons.util.z.a(th)));
    }

    private void logPullToRefreshSuccessEvent() {
        this.eventRecorder.pullToRefresh(new MobileOrderOrderDetailEventRecorder.PullToRefresh.Success(this.entryPoint, this.oppOrder));
    }

    private void maybeAutoFetchFoodPodPickupOnResume() {
        if (this.foodPodReturnGeofenceDeniedAwaitingExit || this.orderDetailModelWrapper == null || this.imHereRequestInFlight || this.pendingFoodPodPickupNavigation || this.foodPodStandardOrderErrorActive) {
            return;
        }
        if (isViewAttached() && ((OrderDetailView) ((MvpPresenterImpl) this).view).isFoodPodStandardOrderErrorActive()) {
            return;
        }
        if (isViewAttached() && ((OrderDetailView) ((MvpPresenterImpl) this).view).isFoodPodMaterialFailureActive()) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).notifyFoodPodOrderDetailAppear(effectiveDisplayStateForFoodPod(this.oppOrder));
            return;
        }
        final int iEffectiveDisplayStateForFoodPod = effectiveDisplayStateForFoodPod(this.oppOrder);
        if (iEffectiveDisplayStateForFoodPod != 2) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).notifyFoodPodOrderDetailAppear(iEffectiveDisplayStateForFoodPod);
            return;
        }
        boolean z = false;
        boolean z2 = isFoodPodInlinePickupFlowActive() || this.foodPodBeingPreparedShellAwaitingGeofence;
        if (OppOrderFoodPodExtKt.shouldSkipPostBeingPreparedGeofenceRecheck(this.oppOrder, iEffectiveDisplayStateForFoodPod)) {
            if (z2) {
                consumeFoodPodReturnGeofenceForResume();
                clearFoodPodReturnGeofenceFlags();
                resumeBeingPreparedPickupAfterReturnGeofence(iEffectiveDisplayStateForFoodPod);
                return;
            } else {
                if (this.foodPodBeingPreparedColdGeofenceAttempted) {
                    return;
                }
                this.foodPodBeingPreparedColdGeofenceAttempted = true;
                clearFoodPodReturnGeofenceFlags();
                resumeBeingPreparedPickupAfterReturnGeofence(iEffectiveDisplayStateForFoodPod);
                return;
            }
        }
        boolean zRequiresFoodPodGeolocationValidation = OppOrderFoodPodExtKt.requiresFoodPodGeolocationValidation(this.oppOrder);
        boolean z3 = (z2 || this.foodPodBeingPreparedColdGeofenceAttempted) ? false : true;
        if (z2 && consumeFoodPodReturnGeofenceForResume()) {
            z = true;
        }
        if (isViewAttached() && zRequiresFoodPodGeolocationValidation && (z3 || z)) {
            if (z3) {
                this.foodPodBeingPreparedColdGeofenceAttempted = true;
                showBeingPreparedShellAwaitingGeofence();
            }
            validateGeofenceOnBeingPreparedReturn(new Consumer() { // from class: com.disney.wdpro.opp.dine.order.details.o
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.lambda$maybeAutoFetchFoodPodPickupOnResume$10(iEffectiveDisplayStateForFoodPod, (Boolean) obj);
                }
            });
            return;
        }
        if (z2) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).notifyFoodPodOrderDetailAppear(iEffectiveDisplayStateForFoodPod);
        } else if (z2 || !this.foodPodBeingPreparedColdGeofenceAttempted) {
            startBeingPreparedAutoFetchInternal();
        }
    }

    private void navigateBackPastOrderDetailsIfBeingPreparedGeofenceDeny(sq.b bVar) {
        if (bVar == sq.b.InRange || this.oppOrder == null || !isViewAttached() || effectiveDisplayStateForFoodPod(this.oppOrder) != 2) {
            return;
        }
        ((OrderDetailView) ((MvpPresenterImpl) this).view).navigateBackPastOrderDetailsFromGeofenceDeny();
    }

    private void navigateToFoodPodPickupScreen(OppOrder oppOrder) {
        this.foodPodQrScreenActive = true;
        x4.e<Boolean, Boolean> eVarResolveFoodPodViewModelContext = resolveFoodPodViewModelContext();
        ((OrderDetailView) ((MvpPresenterImpl) this).view).showInlineFoodPodQr(getFoodPodDisplayOrderNumber(oppOrder), oppOrder.getId(), resolveFoodPodPickupLocationId(oppOrder), oppOrder.getStandName(), resolveFoodPodStateDescription(oppOrder), null, effectiveDisplayStateForFoodPod(oppOrder), oppOrder.getPickupType(), this.entryPoint, ((Boolean) eVarResolveFoodPodViewModelContext.a).booleanValue(), ((Boolean) eVarResolveFoodPodViewModelContext.b).booleanValue());
    }

    private void onOrderFetchError(VnManager.FetchOrderEvent fetchOrderEvent) {
        String breadCrumbErrorCodeMessage = this.copyProvider.getBreadCrumbErrorCodeMessage(Integer.valueOf(ResponseExtKt.getErrorCodeSafely(fetchOrderEvent)), ResponseExtKt.getErrorMessageSafely(fetchOrderEvent));
        if (this.isPullToRefreshFlow) {
            logPullToRefreshFailureEvent(breadCrumbErrorCodeMessage, fetchOrderEvent.getThrowable());
        }
        if (this.oppOrder == null) {
            showErrorView();
            if (this.isDeepLink) {
                this.oppCrashHelper.recordOrderNotFoundFromDeepLinkErrorEvent();
            }
        }
        this.oppCrashHelper.recordOrderDetailsInitializationErrorEvent(this.orderId, fetchOrderEvent.getErrorCode());
        displayErrorBannerForRetryFetchingOrder(fetchOrderEvent.getErrorCode());
        logInitializationFailureEvent(this.oppOrder, breadCrumbErrorCodeMessage, fetchOrderEvent.getErrorCode(), fetchOrderEvent.getThrowable());
    }

    private void onOrderFetchSuccess(OppOrder oppOrder) {
        if (this.isPullToRefreshFlow) {
            logPullToRefreshSuccessEvent();
        }
        String strHasOppOrderMissingFields = OppVNOrderParsingValidations.hasOppOrderMissingFields(this.oppOrder);
        if (strHasOppOrderMissingFields != null) {
            this.vnEventRecorder.parseOrder(new MobileOrderVnEventRecorder.ParseOrder.Failure(this.oppOrder.getFacilityId(), this.oppOrder.getId(), strHasOppOrderMissingFields));
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).showMissingFieldsError();
            displayErrorBannerForRetryFetchingOrder(109);
            logParsingFailureEvent(oppOrder);
            return;
        }
        OppOrder oppOrder2 = this.oppOrder;
        if (oppOrder2 != null) {
            if (OppOrderUtils.equalsOrderState(oppOrder2, oppOrder.getOrderState())) {
                boolean zShouldRefreshOrderDetailAfterFetchForArrivalWindowChange = shouldRefreshOrderDetailAfterFetchForArrivalWindowChange(this.oppOrder, oppOrder);
                boolean zShouldRefreshForPendingArrivalWindowSelection = shouldRefreshForPendingArrivalWindowSelection(this.oppOrder, oppOrder);
                boolean zShouldReconcileVenueNextArrivalWindowSelection = shouldReconcileVenueNextArrivalWindowSelection(oppOrder);
                if (!zShouldRefreshOrderDetailAfterFetchForArrivalWindowChange && !zShouldRefreshForPendingArrivalWindowSelection && !zShouldReconcileVenueNextArrivalWindowSelection) {
                    if (isPendingArrivalWindowSelectionRefresh()) {
                        schedulePendingArrivalWindowFetchRetry();
                        return;
                    } else {
                        if (this.orderDetailInitialPaintCompleted) {
                            return;
                        }
                        verifyAuthenticationAndDisplay();
                        return;
                    }
                }
            } else {
                int orderState = oppOrder.getOrderState() - this.oppOrder.getOrderState();
                if (orderState < 0) {
                    if (this.orderDetailInitialPaintCompleted) {
                        return;
                    }
                    ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
                    return;
                }
                this.showProgressBarAnimation = orderState > 0;
            }
        }
        this.oppOrder = oppOrder;
        clearArrivalWindowSelectionIfApplied(oppOrder);
        verifyAuthenticationAndDisplay();
    }

    private void pauseVNManager() {
        this.orderPlatformInitializer.unregisterForBusEvent();
        this.vnManager.removeListener(this.vnWebSocketListener);
    }

    private void performPostAuthentication() {
        processOppOrderShowView(this.oppOrder, this.showProgressBarAnimation);
        if (com.google.common.base.y.b(this.arrivalWindowSelected) || this.oppOrder.getOppOrderArrivalWindow() == null || arrivalWindowStartDateTimesEqual(this.arrivalWindowSelected, this.oppOrder.getOppOrderArrivalWindow().getStartDateTime())) {
            this.oppAnalyticsHelper.trackStateOrderDetail(this.oppOrder, this.nowBrickSelected);
        } else {
            this.oppAnalyticsHelper.trackStateOrderDetail(this.oppOrder, this.nowBrickSelected, this.arrivalWindowSelected);
        }
    }

    private void performUpdateOrderStatusPrepareMyOrder() {
        if (this.imHereRequestInFlight) {
            return;
        }
        this.imHereRequestInFlight = true;
        this.imHereBumpResultHandled = false;
        logImHereBeginEvent();
        showImHereLoader();
        startImHereTimeout();
        Function0<Void> function0 = new Function0() { // from class: com.disney.wdpro.opp.dine.order.details.r
            public final Object invoke() {
                return this.a.lambda$performUpdateOrderStatusPrepareMyOrder$11();
            }
        };
        if (this.vnManager.isInitialized()) {
            function0.invoke();
        } else {
            initializeVnSDK(function0);
        }
    }

    private void processOppOrderUpdateStatusAndView(OppOrder oppOrder) {
        teardownFoodPodActiveChromeForTerminalState(oppOrder);
        OrderDetailStatusView.Model modelBuildOrderDetailStatusModel = buildOrderDetailStatusModel(oppOrder, !shouldSuppressFoodPodStatusAnimation(oppOrder));
        ((OrderDetailView) ((MvpPresenterImpl) this).view).updateOrderStatusViews(modelBuildOrderDetailStatusModel);
        ((OrderDetailView) ((MvpPresenterImpl) this).view).refreshNotificationWarningMessage(false);
        refreshFoodPodCtaAfterPartialOrderUpdate(oppOrder, modelBuildOrderDetailStatusModel);
        showOrHideCtaView(oppOrder);
        checkToExpandOrCollapseOrderSummary(oppOrder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshOrderAfterListStatus() {
        if (this.oppOrder == null) {
            if (com.google.common.base.y.b(this.orderId)) {
                return;
            }
            attemptToFetchOrder(false);
        } else {
            if (com.google.common.base.y.b(this.orderId)) {
                this.orderId = this.oppOrder.getId();
            }
            if (this.platformInitialized) {
                fetchOrder();
            } else {
                initializeVnSDKAndFetchOrder();
            }
        }
    }

    private void reportMappingWarnings(OppOrder oppOrder) {
        if (oppOrder.hasMappingWarnings()) {
            this.eventRecorder.parsing(new MobileOrderOrderDetailEventRecorder.Parsing.Failure(xq.c.Failure, xq.e.INFO, this.entryPoint, MobileOrderOrderDetailEventRecorder.ErrorType.VnParsing.name(), String.join("; ", oppOrder.getMappingWarnings()), oppOrder));
        }
    }

    private void resetOrderDetailColdOpenState() {
        this.foodPodStandardOrderErrorActive = false;
        this.foodPodQrScreenActive = false;
        this.foodPodBeingPreparedShellAwaitingGeofence = false;
        this.orderDetailInitialPaintCompleted = false;
        this.pendingOrdersListRefresh = false;
    }

    private x4.e<Boolean, Boolean> resolveFoodPodViewModelContext() {
        OrderDetailModelWrapper orderDetailModelWrapper = this.orderDetailModelWrapper;
        boolean zIsFoodPodPickupPrimaryEligible = isFoodPodPickupPrimaryEligible(orderDetailModelWrapper != null ? orderDetailModelWrapper.getOrderDetailStatusModel() : null);
        OppOrder oppOrder = this.oppOrder;
        return x4.e.a(Boolean.valueOf(zIsFoodPodPickupPrimaryEligible), Boolean.valueOf(oppOrder != null && isOrderCancellable(oppOrder)));
    }

    private WasabiStaticIllustration resolveWasabiStaticIllustration(OppOrder oppOrder) {
        return (isFoodPodFacility(oppOrder) && oppOrder.getOrderState() == 4) ? WasabiStaticIllustration.FULFILLED_SUCCESS : WasabiStaticIllustration.NONE;
    }

    private void restoreFoodPodCanopyStatusForActiveInlineQr() {
        OrderDetailModelWrapper orderDetailModelWrapper = this.orderDetailModelWrapper;
        if (orderDetailModelWrapper == null) {
            return;
        }
        ((OrderDetailView) ((MvpPresenterImpl) this).view).restoreFoodPodCanopyStatusForInlineQr(orderDetailModelWrapper.getOrderDetailStatusModel());
        ((OrderDetailView) ((MvpPresenterImpl) this).view).hideCtaView();
    }

    private void restoreFoodPodPickupCta(boolean z, boolean z2) {
        OppOrder oppOrder;
        if (this.orderDetailModelWrapper == null || (oppOrder = this.oppOrder) == null || !isFoodPodFacility(oppOrder) || !shouldShowFoodPodPickupCtaForOrder(this.oppOrder)) {
            return;
        }
        OrderDetailStatusView.Model orderDetailStatusModel = this.orderDetailModelWrapper.getOrderDetailStatusModel();
        if (orderDetailStatusModel == null) {
            if (isViewAttached()) {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).hideCtaView();
                return;
            }
            return;
        }
        if (!z2) {
            OrderDetailCtaView.Model modelBuildFoodPodPickupOnlyCtaModel = buildFoodPodPickupOnlyCtaModel(orderDetailStatusModel, false, z, false, shouldSuppressFoodPodPrimaryCta(this.oppOrder, z));
            this.orderDetailModelWrapper.setOrderDetailCtaModel(modelBuildFoodPodPickupOnlyCtaModel);
            applyFoodPodInlineErrorCtaLayout(modelBuildFoodPodPickupOnlyCtaModel);
            return;
        }
        boolean zShouldForceFoodPodPickupPrimaryForBeingPrepared = shouldForceFoodPodPickupPrimaryForBeingPrepared(this.oppOrder, orderDetailStatusModel);
        if (!isFoodPodPickupPrimaryEligible(orderDetailStatusModel) && !zShouldForceFoodPodPickupPrimaryForBeingPrepared) {
            this.orderDetailModelWrapper.setOrderDetailCtaModel(buildFoodPodPickupCtaModelForOrder(this.oppOrder, orderDetailStatusModel, false, Boolean.valueOf(z)));
            showOrHideCtaView(this.oppOrder);
            return;
        }
        if (zShouldForceFoodPodPickupPrimaryForBeingPrepared) {
            OrderDetailCtaView.Model modelBuildFoodPodPickupCtaModelForOrder = buildFoodPodPickupCtaModelForOrder(this.oppOrder, orderDetailStatusModel, true, Boolean.valueOf(z));
            this.orderDetailModelWrapper.setOrderDetailCtaModel(modelBuildFoodPodPickupCtaModelForOrder);
            if (isFoodPodInlinePickupFlowActive()) {
                return;
            }
            ((OrderDetailView) ((MvpPresenterImpl) this).view).showCtaView(modelBuildFoodPodPickupCtaModelForOrder);
            return;
        }
        OrderDetailCtaView.Model modelBuildFoodPodPickupCtaModelForOrder2 = buildFoodPodPickupCtaModelForOrder(this.oppOrder, orderDetailStatusModel, false, Boolean.valueOf(z));
        this.orderDetailModelWrapper.setOrderDetailCtaModel(modelBuildFoodPodPickupCtaModelForOrder2);
        if (isFoodPodInlinePickupFlowActive()) {
            return;
        }
        ((OrderDetailView) ((MvpPresenterImpl) this).view).showCtaView(modelBuildFoodPodPickupCtaModelForOrder2);
    }

    private void resumeBeingPreparedPickupAfterReturnGeofence(int i) {
        if (this.foodPodBeingPreparedShellAwaitingGeofence) {
            this.foodPodBeingPreparedShellAwaitingGeofence = false;
            this.foodPodArrivalWindowChangeLocked = true;
            ((OrderDetailView) ((MvpPresenterImpl) this).view).loadFoodPodBarcode();
            this.foodPodQrScreenActive = true;
            return;
        }
        if (isFoodPodInlinePickupFlowActive()) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).notifyFoodPodOrderDetailAppear(i);
        } else {
            startBeingPreparedAutoFetchInternal();
        }
    }

    private void resumeVNManager() {
        this.orderPlatformInitializer.registerForBusEvent();
        if (this.vnManager.addListener(this.vnWebSocketListener)) {
            return;
        }
        this.vnEventRecorder.webSocket(new MobileOrderVnEventRecorder.WebSocket.Failure(Boolean.valueOf(this.vnManager.isInitialized())));
    }

    private void schedulePendingArrivalWindowFetchRetry() {
        if (!isViewAttached() || !isPendingArrivalWindowSelectionRefresh()) {
            cancelPendingArrivalWindowFetchRetry();
            return;
        }
        int i = this.pendingAwFetchRetryCount;
        long[] jArr = PENDING_AW_FETCH_RETRY_DELAYS_MS;
        if (i >= jArr.length) {
            cancelPendingArrivalWindowFetchRetry();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
            displayErrorBannerForPendingArrivalWindowRefreshRetry(109);
            return;
        }
        Runnable runnable = this.pendingAwFetchRetryRunnable;
        if (runnable != null) {
            this.pendingAwFetchRetryHandler.removeCallbacks(runnable);
        }
        int i2 = this.pendingAwFetchRetryCount;
        this.pendingAwFetchRetryCount = i2 + 1;
        long j = jArr[i2];
        Runnable runnable2 = new Runnable() { // from class: com.disney.wdpro.opp.dine.order.details.n
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$schedulePendingArrivalWindowFetchRetry$3();
            }
        };
        this.pendingAwFetchRetryRunnable = runnable2;
        this.pendingAwFetchRetryHandler.postDelayed(runnable2, j);
    }

    private void setupArrivalWindowCountDown() {
        if (this.oppOrder == null || !this.mobileOrderLiveConfigurations.isMobileOrderArrivalTimeWindowsEnabled() || this.oppOrder.getOppOrderArrivalWindow() == null) {
            return;
        }
        OppOrderArrivalWindow oppOrderArrivalWindow = this.oppOrder.getOppOrderArrivalWindow();
        j2 arrivalWindowTimeRange = OppDineArrivalWindowOrderUtils.getArrivalWindowTimeRange(OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(oppOrderArrivalWindow.getStartDateTime(), this.oppTimeFormatter), OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(oppOrderArrivalWindow.getEndDateTime(), this.oppTimeFormatter), oppOrderArrivalWindow.getEarlyGracePeriod(), oppOrderArrivalWindow.getLateGracePeriod());
        if (arrivalWindowTimeRange != null) {
            long jLongValue = ((Long) arrivalWindowTimeRange.g()).longValue();
            long destinationTimeInMillis = this.oppTimeFormatter.getDestinationTimeInMillis();
            if (jLongValue > destinationTimeInMillis) {
                OppCountDownTimer oppCountDownTimer = new OppCountDownTimer(jLongValue - destinationTimeInMillis, new OppCountDownTimer.Listener() { // from class: com.disney.wdpro.opp.dine.order.details.e0
                    public final void onTimerOver() {
                        this.a.lambda$setupArrivalWindowCountDown$4();
                    }
                });
                this.arrivalWindowCountDown = oppCountDownTimer;
                oppCountDownTimer.start();
            }
        }
    }

    private boolean shouldAttemptFoodPodImHereRecoveryFetch(Throwable th) {
        return th instanceof TimeoutException;
    }

    private boolean shouldCancelFoodPodOrderViaMoo(OppOrder oppOrder) {
        return isFoodPodFacility(oppOrder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldExitFoodPodInlinePickupForOrder(OppOrder oppOrder) {
        return isFoodPodFacility(oppOrder) && !shouldShowFoodPodPickupCtaForState(oppOrder, effectiveDisplayStateForFoodPod(oppOrder));
    }

    private boolean shouldForceFoodPodPickupPrimaryForBeingPrepared(OppOrder oppOrder, OrderDetailStatusView.Model model) {
        return (oppOrder.getOrderState() != 2 || model == null || isFoodPodPickupPrimaryEligible(model)) ? false : true;
    }

    private boolean shouldHandleFoodPodPickupPrimaryTap(OppOrder oppOrder) {
        OrderDetailModelWrapper orderDetailModelWrapper;
        if (shouldShowFoodPodPickupCtaForState(oppOrder, oppOrder.getOrderState()) && (orderDetailModelWrapper = this.orderDetailModelWrapper) != null) {
            return isOrderDetailPrimaryActionVisible(orderDetailModelWrapper.getOrderDetailCtaModel());
        }
        return false;
    }

    private boolean shouldKeepLoaderAfterStaleArrivalWindowFetch(OppOrder oppOrder) {
        OppOrder oppOrder2;
        return (!isPendingArrivalWindowSelectionRefresh() || (oppOrder2 = this.oppOrder) == null || !OppOrderUtils.equalsOrderState(oppOrder2, oppOrder.getOrderState()) || shouldRefreshOrderDetailAfterFetchForArrivalWindowChange(this.oppOrder, oppOrder) || shouldRefreshForPendingArrivalWindowSelection(this.oppOrder, oppOrder)) ? false : true;
    }

    private boolean shouldShowFoodPodPickupCtaForOrder(OppOrder oppOrder) {
        return shouldShowFoodPodPickupCtaForState(oppOrder, oppOrder.getOrderState());
    }

    private boolean shouldShowFoodPodPickupCtaForState(OppOrder oppOrder, int i) {
        if (isFoodPodFacility(oppOrder)) {
            return i == 1 || i == 2;
        }
        return false;
    }

    private boolean shouldShowOrderDetailCtaForState(OppOrder oppOrder) {
        int orderState = oppOrder.getOrderState();
        if (orderState == 1) {
            return true;
        }
        return shouldShowFoodPodPickupCtaForState(oppOrder, orderState);
    }

    private boolean shouldSuppressFoodPodPrimaryCta(OppOrder oppOrder, boolean z) {
        if (oppOrder.getOrderState() == 2) {
            return true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldSuppressFoodPodStatusAnimation(OppOrder oppOrder) {
        if (!isFoodPodFacility(oppOrder)) {
            return false;
        }
        if (this.pendingFoodPodPickupNavigation || this.foodPodQrScreenActive) {
            return true;
        }
        return isViewAttached() && ((OrderDetailView) ((MvpPresenterImpl) this).view).isFoodPodMaterialFailureActive();
    }

    private void showBeingPreparedShellAwaitingGeofence() {
        if (this.oppOrder == null || !isViewAttached()) {
            return;
        }
        x4.e<Boolean, Boolean> eVarResolveFoodPodViewModelContext = resolveFoodPodViewModelContext();
        ((OrderDetailView) ((MvpPresenterImpl) this).view).applyFoodPodPurpleBackgroundWithoutAnimation(null);
        ((OrderDetailView) ((MvpPresenterImpl) this).view).showFoodPodPickupLoadingPanel(getFoodPodDisplayOrderNumber(this.oppOrder), this.oppOrder.getId(), resolveFoodPodPickupLocationId(this.oppOrder), this.oppOrder.getStandName(), resolveFoodPodStateDescription(this.oppOrder), effectiveDisplayStateForFoodPod(this.oppOrder), this.oppOrder.getPickupType(), this.entryPoint, ((Boolean) eVarResolveFoodPodViewModelContext.a).booleanValue(), ((Boolean) eVarResolveFoodPodViewModelContext.b).booleanValue());
        this.foodPodBeingPreparedShellAwaitingGeofence = true;
    }

    private void showErrorView() {
        ((OrderDetailView) ((MvpPresenterImpl) this).view).showErrorView(this.copyProvider.getOrderListErrorsBannerTitle(), this.copyProvider.getOrderListErrorsBannerMessage());
    }

    private void showFoodPodLoadingAndLoadBarcode() {
        if (this.imHereRequestInFlight || this.oppOrder == null || !isViewAttached()) {
            return;
        }
        x4.e<Boolean, Boolean> eVarResolveFoodPodViewModelContext = resolveFoodPodViewModelContext();
        ((OrderDetailView) ((MvpPresenterImpl) this).view).showFoodPodPickupLoadingPanel(getFoodPodDisplayOrderNumber(this.oppOrder), this.oppOrder.getId(), resolveFoodPodPickupLocationId(this.oppOrder), this.oppOrder.getStandName(), resolveFoodPodStateDescription(this.oppOrder), this.oppOrder.getOrderState(), this.oppOrder.getPickupType(), this.entryPoint, ((Boolean) eVarResolveFoodPodViewModelContext.a).booleanValue(), ((Boolean) eVarResolveFoodPodViewModelContext.b).booleanValue());
        ((OrderDetailView) ((MvpPresenterImpl) this).view).loadFoodPodBarcode();
        this.foodPodQrScreenActive = true;
        this.pendingFoodPodPickupNavigation = false;
    }

    private void showImHereLoader() {
        if (isViewAttached()) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).showPrepareOrderLoader(OppOrderFoodPodExtKt.isFoodPodOrder(this.oppOrder));
        }
    }

    private void showOrHideCtaView(OppOrder oppOrder) {
        if (shouldExitFoodPodInlinePickupForOrder(oppOrder)) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideCtaView();
        } else {
            if (isFoodPodInlinePickupFlowActive()) {
                return;
            }
            if (shouldShowOrderDetailCtaForState(oppOrder)) {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).showCtaView(this.orderDetailModelWrapper.getOrderDetailCtaModel());
            } else {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).hideCtaView();
            }
        }
    }

    private void startBeingPreparedAutoFetchInternal() {
        x4.e<Boolean, Boolean> eVarResolveFoodPodViewModelContext = resolveFoodPodViewModelContext();
        ((OrderDetailView) ((MvpPresenterImpl) this).view).applyFoodPodPurpleBackgroundWithoutAnimation(null);
        this.foodPodArrivalWindowChangeLocked = true;
        ((OrderDetailView) ((MvpPresenterImpl) this).view).beginBeingPreparedAutoFetch(getFoodPodDisplayOrderNumber(this.oppOrder), this.oppOrder.getId(), resolveFoodPodPickupLocationId(this.oppOrder), this.oppOrder.getStandName(), resolveFoodPodStateDescription(this.oppOrder), effectiveDisplayStateForFoodPod(this.oppOrder), this.oppOrder.getPickupType(), this.entryPoint, ((Boolean) eVarResolveFoodPodViewModelContext.a).booleanValue(), ((Boolean) eVarResolveFoodPodViewModelContext.b).booleanValue());
        this.foodPodQrScreenActive = true;
    }

    private void startFoodPodPickupMaterialRequest() {
        if (this.oppOrder == null || !isViewAttached()) {
            return;
        }
        this.pendingFoodPodRetryFromError = false;
        ((OrderDetailView) ((MvpPresenterImpl) this).view).applyFoodPodPurpleBackgroundWithoutAnimation(this.foodPodPurpleTransitionCallback);
    }

    private void startImHereTimeout() {
        cancelImHereTimeout();
        this.imHereTimeoutRunnable = new Runnable() { // from class: com.disney.wdpro.opp.dine.order.details.c0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.onImHereRequestTimedOut();
            }
        };
        Handler imHereTimeoutHandlerOrNull = getImHereTimeoutHandlerOrNull();
        if (imHereTimeoutHandlerOrNull != null) {
            imHereTimeoutHandlerOrNull.postDelayed(this.imHereTimeoutRunnable, IM_HERE_TIMEOUT_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncFoodPodOrderContextToView() {
        if (this.oppOrder == null || !isViewAttached()) {
            return;
        }
        x4.e<Boolean, Boolean> eVarResolveFoodPodViewModelContext = resolveFoodPodViewModelContext();
        ((OrderDetailView) ((MvpPresenterImpl) this).view).updateFoodPodOrderContext(this.oppOrder.getId(), resolveFoodPodPickupLocationId(this.oppOrder), effectiveDisplayStateForFoodPod(this.oppOrder), ((Boolean) eVarResolveFoodPodViewModelContext.a).booleanValue(), ((Boolean) eVarResolveFoodPodViewModelContext.b).booleanValue());
    }

    private void teardownFoodPodPickupForImHereFailure() {
        this.foodPodBeingPreparedShellAwaitingGeofence = false;
        this.foodPodQrScreenActive = false;
        if (isViewAttached()) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).teardownInlineFoodPodPickup();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).resetFoodPodPurpleBackgroundIfActive();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideCtaView();
        }
    }

    private List<PromoLineItemRecyclerModel> transformToPromoItem(Map<String, x4.e<OppOrderLineItemPromotion, Long>> map, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (x4.e<OppOrderLineItemPromotion, Long> eVar : map.values()) {
            Object obj = eVar.a;
            String displayName = obj != null ? ((OppOrderLineItemPromotion) obj).getDisplayName() : null;
            if (!com.google.common.base.y.b(displayName)) {
                String id = ((OppOrderLineItemPromotion) eVar.a).getId();
                Object obj2 = eVar.b;
                arrayList.add(new PromoLineItemRecyclerModel(id, displayName, obj2 != null ? OppDineUtils.safeCastToInt(((Long) obj2).longValue()) : 0, z));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String trimOrderStatusCopy(String str) {
        return str == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str.trim();
    }

    private void updatePromoAmounts(Map<String, x4.e<OppOrderLineItemPromotion, Long>> map, List<OppOrderLineItemPromotion> list) {
        Object obj;
        if (CollectionUtils.isNullOrEmpty(list)) {
            return;
        }
        for (OppOrderLineItemPromotion oppOrderLineItemPromotion : (List) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.opp.dine.order.details.z
            @Override // java.util.function.Predicate
            public final boolean test(Object obj2) {
                return OrderDetailPresenterImpl.j((OppOrderLineItemPromotion) obj2);
            }
        }).sorted(new Comparator() { // from class: com.disney.wdpro.opp.dine.order.details.a0
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ((OppOrderLineItemPromotion) obj2).getId().compareTo(((OppOrderLineItemPromotion) obj3).getId());
            }
        }).collect(Collectors.toList())) {
            long jLongValue = 0;
            if (oppOrderLineItemPromotion.getDiscountAmountInCents() != 0) {
                String id = oppOrderLineItemPromotion.getId();
                x4.e<OppOrderLineItemPromotion, Long> eVar = map.get(id);
                if (eVar != null && (obj = eVar.b) != null) {
                    jLongValue = ((Long) obj).longValue();
                }
                map.put(id, new x4.e<>(oppOrderLineItemPromotion, Long.valueOf(jLongValue + oppOrderLineItemPromotion.getDiscountAmountInCents())));
            }
        }
    }

    private void verifyAuthenticationAndDisplay() {
        if (this.oppOrder.getOrderState() == 1) {
            this.oppProfileManager.fetchProfile();
        } else {
            performPostAuthentication();
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void arrivalWindowSelected(String str) {
        this.arrivalWindowSelected = str;
    }

    boolean arrivalWindowStartDateTimesEqual(String str, String str2) {
        return OppDineArrivalWindowOrderUtils.arrivalWindowTimesEqual(str, str2, this.oppTimeFormatter);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void attemptToFetchOrder(boolean z) {
        this.isPullToRefreshFlow = z;
        if (this.orderListStatusSucceeded || this.vnManager.getOrderListStatus() == 3) {
            if (this.platformInitialized) {
                fetchOrder();
            } else {
                initializeVnSDKAndFetchOrder();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: beginFoodPodPickupAfterPurpleReady, reason: merged with bridge method [inline-methods] */
    public void lambda$new$0() {
        if (this.oppOrder == null || !isViewAttached() || this.imHereRequestInFlight) {
            return;
        }
        if (this.oppOrder.getOrderState() == 1) {
            performUpdateOrderStatusPrepareMyOrder();
        } else {
            showFoodPodLoadingAndLoadBarcode();
        }
    }

    x4.e<ReceiptModifierComboMealRecyclerModel, Integer> buildComboMealRecyclerModel(OrderProductModifier orderProductModifier, Map<String, x4.e<OppOrderLineItemPromotion, Long>> map) {
        OrderProductCategoryInfo orderProductCategoryInfo = orderProductModifier.getOrderProductCategoryInfo();
        if (orderProductCategoryInfo == null) {
            orderProductModifier.getName();
            return null;
        }
        ReceiptModifierComboMealRecyclerModel.Builder builder = new ReceiptModifierComboMealRecyclerModel.Builder(orderProductCategoryInfo.getCategoryId(), orderProductCategoryInfo.getName());
        ReceiptModifierRecyclerModel receiptModifierRecyclerModelBuildRequiredModifierRecyclerModel = buildRequiredModifierRecyclerModel(true, orderProductModifier);
        int price = receiptModifierRecyclerModelBuildRequiredModifierRecyclerModel.getPrice();
        builder.addModifier(receiptModifierRecyclerModelBuildRequiredModifierRecyclerModel);
        List<OrderProductModifier> subOrderProductModifierList = orderProductModifier.getSubOrderProductModifierList();
        if (!com.disney.wdpro.commons.utils.d.a(subOrderProductModifierList)) {
            for (OrderProductModifier orderProductModifier2 : subOrderProductModifierList) {
                if (orderProductModifier2.isRequired()) {
                    updatePromoAmounts(map, orderProductModifier.getPromotions());
                    ReceiptModifierRecyclerModel receiptModifierRecyclerModelBuildRequiredModifierRecyclerModel2 = buildRequiredModifierRecyclerModel(true, orderProductModifier2);
                    price += receiptModifierRecyclerModelBuildRequiredModifierRecyclerModel2.getPrice();
                    builder.addModifier(receiptModifierRecyclerModelBuildRequiredModifierRecyclerModel2);
                } else {
                    ReceiptModifierRecyclerModel receiptModifierRecyclerModelBuildOptionalModifierRecyclerModel = buildOptionalModifierRecyclerModel(true, orderProductModifier2, map);
                    price += receiptModifierRecyclerModelBuildOptionalModifierRecyclerModel.getPrice();
                    builder.addModifier(receiptModifierRecyclerModelBuildOptionalModifierRecyclerModel);
                }
            }
        }
        return new x4.e<>(builder.build(), Integer.valueOf(price));
    }

    List<DinePlanCouponItem> buildDinePlanCouponItemList(List<OrderProduct> list) {
        HashMap mapT = t1.t();
        if (com.disney.wdpro.commons.utils.d.a(list)) {
            return new ArrayList(0);
        }
        for (OrderProduct orderProduct : list) {
            int dinePlanCouponType = OppDinePlanUtils.getDinePlanCouponType(orderProduct.getCouponCode());
            if (dinePlanCouponType != -1 && !orderProduct.isIncluded()) {
                int entitlementCost = orderProduct.getEntitlementCost();
                DinePlanCouponItem dinePlanCouponItem = (DinePlanCouponItem) mapT.get(Integer.valueOf(dinePlanCouponType));
                if (dinePlanCouponItem != null) {
                    entitlementCost += dinePlanCouponItem.getCount();
                }
                mapT.put(Integer.valueOf(dinePlanCouponType), new DinePlanCouponItem(dinePlanCouponType, entitlementCost, orderProduct.getProductBasePrice() < 0));
            }
        }
        return q1.j(mapT.values());
    }

    OrderDetailCtaView.Model buildFoodPodPickupCtaModelForOrder(OppOrder oppOrder, OrderDetailStatusView.Model model, boolean z, Boolean bool) {
        return buildFoodPodPickupCtaModelForOrder(oppOrder, model, z, bool, false);
    }

    ReceiptModifierRecyclerModel buildRequiredModifierRecyclerModel(boolean z, OrderProductModifier orderProductModifier) {
        return new ReceiptModifierRecyclerModel.Builder().setId(orderProductModifier.getId()).setProductName(orderProductModifier.getName()).setPrice(orderProductModifier.getPrice()).setType(1).setIsComboMeal(z).build();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void cancelOrder(String str) {
        OppOrder oppOrder = this.oppOrder;
        if (oppOrder == null || !shouldCancelFoodPodOrderViaMoo(oppOrder)) {
            cancelOrderViaVenueNext(str);
        } else {
            cancelFoodPodOrderViaMoo(str);
        }
    }

    void checkToExpandOrCollapseOrderSummary(OppOrder oppOrder) {
        if (OppOrderUtils.shouldShowExpandedOrderSummary(oppOrder.getOrderState())) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).autoExpandOrderSummary(resolveSummaryChrome());
        } else {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).autoCollapseOrderSummary();
        }
    }

    CartItemFooterRecyclerModel createItemFooter(OrderProduct orderProduct, int i, Map<String, x4.e<OppOrderLineItemPromotion, Long>> map) {
        CartItemFooterCopyModel ddpCartItemFooterCopyModel = DinePlanCardsModelUtils.getCartCardCopyModelFromCopyProvider(this.copyProvider).getDdpCartItemFooterCopyModel();
        int dinePlanCouponType = OppDinePlanUtils.getDinePlanCouponType(orderProduct.getCouponCode());
        if (dinePlanCouponType == -1) {
            return orderProduct.getTotalPriceAfterDiscount() != 0 ? DinePlanCartItemFooterUtils.createCash(orderProduct.getId(), orderProduct.getTotalPrice(), orderProduct.getTotalPriceAfterDiscount(), false, ddpCartItemFooterCopyModel) : DinePlanCartItemFooterUtils.createCash(orderProduct.getId(), orderProduct.getTotalPrice(), false, ddpCartItemFooterCopyModel);
        }
        Iterator<x4.e<OppOrderLineItemPromotion, Long>> it = map.values().iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            Object obj = it.next().b;
            if (obj != null) {
                jLongValue += ((Long) obj).longValue();
            }
        }
        int iAbs = (int) (((long) i) + (i < 0 ? Math.abs(jLongValue) : jLongValue));
        boolean z = (iAbs == 0 && jLongValue == 0) ? false : true;
        if (orderProduct.isIncluded()) {
            return DinePlanCartItemFooterUtils.createForIncluded(orderProduct.getId(), z, iAbs, ddpCartItemFooterCopyModel);
        }
        return DinePlanCartItemFooterUtils.createWithDinePlan(orderProduct.getId(), orderProduct.getEntitlementCost(), dinePlanCouponType, false, z, iAbs, orderProduct.getProductBasePrice() < 0, true, ddpCartItemFooterCopyModel);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void fetchAndShowOrderDetail(boolean z, String str, boolean z2, Class cls) {
        this.isDeepLink = z;
        this.entryPoint = getEventEntryPoint(cls);
        OppOrder oppOrder = this.oppOrder;
        if (oppOrder != null) {
            showOrderDetail(oppOrder, z2, cls);
        } else {
            fetchAndShowOrderDetail(str, z2, true);
            logInitializationBeginEvent(null, str, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public com.disney.wdpro.commons.x getTime() {
        return this.time;
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void goToNotificationSettingScreen() {
        ((OrderDetailView) ((MvpPresenterImpl) this).view).goToNotificationSettingScreen(this.oppConfiguration.getNotificationIntentProviderSettings());
        this.orderDetailScreenAnalyticsManager.trackActionEnableNotifications(this.oppOrder.getFacilityId(), this.oppOrder.getStandName());
    }

    boolean hasArrivalWindowChanged(OppOrder oppOrder, OppOrder oppOrder2) {
        if (oppOrder != null && oppOrder2 != null) {
            OppOrderArrivalWindow oppOrderArrivalWindow = oppOrder.getOppOrderArrivalWindow();
            OppOrderArrivalWindow oppOrderArrivalWindow2 = oppOrder2.getOppOrderArrivalWindow();
            if (oppOrderArrivalWindow != null && oppOrderArrivalWindow2 != null) {
                return (arrivalWindowStartDateTimesEqual(oppOrderArrivalWindow.getStartDateTime(), oppOrderArrivalWindow2.getStartDateTime()) && arrivalWindowStartDateTimesEqual(oppOrderArrivalWindow.getEndDateTime(), oppOrderArrivalWindow2.getEndDateTime())) ? false : true;
            }
            if (oppOrderArrivalWindow != oppOrderArrivalWindow2) {
                return true;
            }
        }
        return false;
    }

    boolean isFoodPodPickupBlockedByArrivalWindow(OrderDetailStatusView.Model model, OrderDetailCtaView.Model model2) {
        boolean zIsOrderDetailPrimaryActionVisible;
        if (model != null) {
            if (!model.isArrivalTimeWindowsEnabled()) {
                return false;
            }
            zIsOrderDetailPrimaryActionVisible = isFoodPodPickupPrimaryEligible(model);
        } else {
            if (model2 == null || !model2.isArrivalWindowsEnabled()) {
                return false;
            }
            zIsOrderDetailPrimaryActionVisible = isOrderDetailPrimaryActionVisible(model2);
        }
        return !zIsOrderDetailPrimaryActionVisible;
    }

    boolean isFoodPodPickupPrimaryEligible(OrderDetailStatusView.Model model) {
        if (model == null) {
            return false;
        }
        if (!model.isArrivalTimeWindowsEnabled()) {
            return true;
        }
        OrderArrivalWindowModel orderArrivalWindowModel = model.getOrderArrivalWindowModel();
        return orderArrivalWindowModel != null && orderArrivalWindowModel.getArrivalWindowState() == 1;
    }

    protected boolean isOppOrderWithInvalidATW(OppOrder oppOrder) {
        OppOrderArrivalWindow oppOrderArrivalWindow = oppOrder.getOppOrderArrivalWindow();
        if (oppOrderArrivalWindow == null) {
            return false;
        }
        return OppOrderUtils.isArrivalWindowDataInvalid(oppOrderArrivalWindow, this.oppTimeFormatter);
    }

    boolean isOrderDetailPrimaryActionVisible(OrderDetailCtaView.Model model) {
        if (model == null || model.getSuppressPrimaryActionButton()) {
            return false;
        }
        if (model.getForceShowPrimaryActionButton() || !model.isArrivalWindowsEnabled()) {
            return true;
        }
        Integer orderArrivalWindowState = model.getOrderArrivalWindowState();
        return orderArrivalWindowState != null && orderArrivalWindowState.intValue() == 1;
    }

    boolean isPendingArrivalWindowSelectionRefresh() {
        OppOrder oppOrder;
        if (com.google.common.base.y.b(this.arrivalWindowSelected) || (oppOrder = this.oppOrder) == null) {
            return false;
        }
        OppOrderArrivalWindow oppOrderArrivalWindow = oppOrder.getOppOrderArrivalWindow();
        if (oppOrderArrivalWindow == null) {
            return true;
        }
        return !arrivalWindowStartDateTimesEqual(this.arrivalWindowSelected, oppOrderArrivalWindow.getStartDateTime());
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public boolean isPullToRefreshEnabled() {
        return this.mobileOrderLiveConfigurations.isMobileOrderPullToRefreshEnabled() && OppOrderUtils.equalsOrderState(this.oppOrder, 2);
    }

    boolean isStaleVersusConfirmedArrivalWindow(OppOrder oppOrder) {
        if (com.google.common.base.y.b(this.arrivalWindowSelected) || oppOrder == null) {
            return false;
        }
        OppOrderArrivalWindow oppOrderArrivalWindow = oppOrder.getOppOrderArrivalWindow();
        if (oppOrderArrivalWindow == null) {
            return true;
        }
        return !arrivalWindowStartDateTimesEqual(this.arrivalWindowSelected, oppOrderArrivalWindow.getStartDateTime());
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void markFoodPodReturnGeofenceRequired() {
        this.foodPodReturnGeofencePending = true;
        if (isViewAttached()) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).markFoodPodReturnGeofenceRequired();
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void nowBrickSelected(boolean z) {
        this.nowBrickSelected = z;
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onActionCanceled(ConfirmDialogModel confirmDialogModel, String str) {
        if (!confirmDialogModel.getTitle().equals(this.copyProvider.getDoubleConfirmDialogTitle())) {
            this.oppAnalyticsHelper.trackActionCancelorderCanceled(this.oppOrder);
            return;
        }
        this.pendingFoodPodPickupNavigation = false;
        this.pendingFoodPodMaterialAfterConfirm = false;
        this.pendingFoodPodRetryFromError = false;
        this.oppAnalyticsHelper.trackActionPrepareMobileOrderCancel(str);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onActionConfirmed(ConfirmDialogModel confirmDialogModel) {
        if (!confirmDialogModel.getTitle().equals(this.copyProvider.getDoubleConfirmDialogTitle())) {
            cancelOrder(this.oppOrder.getId());
        } else if (!this.pendingFoodPodMaterialAfterConfirm) {
            performUpdateOrderStatusPrepareMyOrder();
        } else {
            this.pendingFoodPodMaterialAfterConfirm = false;
            attemptFoodPodPickupAfterGeolocationGate();
        }
    }

    public void onAttachView() {
        super.onAttachView();
        ((OrderDetailView) ((MvpPresenterImpl) this).view).showHeader(this.copyProvider.getOrderDetailsHeader());
        ((OrderDetailView) ((MvpPresenterImpl) this).view).setNotificationWarningContent(this.copyProvider.getOrderDetailNotificationWarningMessage(), this.copyProvider.getOrderDetailNotificationWarningSettingsCta());
        OrderDetailView orderDetailView = (OrderDetailView) ((MvpPresenterImpl) this).view;
        String orderDetailStatusPullToRefreshMessage = this.copyProvider.getOrderDetailStatusPullToRefreshMessage();
        final MobileOrderCopyProvider mobileOrderCopyProvider = this.copyProvider;
        Objects.requireNonNull(mobileOrderCopyProvider);
        orderDetailView.setPullRefreshHeader(new PtrOrderDetailsHeaderCopy(orderDetailStatusPullToRefreshMessage, new Function1() { // from class: com.disney.wdpro.opp.dine.order.details.p
            public final Object invoke(Object obj) {
                return mobileOrderCopyProvider.orderDetailStatusPullToRefreshLastUpdate((String) obj);
            }
        }));
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onCancelOrderClicked() {
        ((OrderDetailView) ((MvpPresenterImpl) this).view).displayConfirmationDialog(new ConfirmDialogModel(this.copyProvider.getOrderDetailCancelDialogTitle(), this.copyProvider.getOrderDetailCancelDialogMessage(), this.copyProvider.getOrderDetailCancelDialogPositiveCTA(), this.copyProvider.getOrderDetailCancelDialogNegativeCTA()));
    }

    @Subscribe
    public void onCancelOrderResult(VnManager.CancelOrderEvent cancelOrderEvent) {
        if (isViewAttached()) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
            if (!cancelOrderEvent.isSuccess()) {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).displayErrorBanner(getErrorMessageFor(cancelOrderEvent.getErrorCode()), cancelOrderEvent.getErrorCode(), false, (com.disney.wdpro.support.dialog.p.d) null, this.copyProvider.getOrderListErrorsBannerTitle());
                logCancelOrderFailureEvent(cancelOrderEvent.getThrowable());
                return;
            }
            OppOrder oppOrder = (OppOrder) cancelOrderEvent.getPayload();
            this.oppAnalyticsHelper.trackStateOrderDetail(oppOrder, this.nowBrickSelected);
            String strHasOppOrderMissingFields = OppVNOrderParsingValidations.hasOppOrderMissingFields(this.oppOrder);
            if (strHasOppOrderMissingFields != null) {
                this.vnEventRecorder.parseOrder(new MobileOrderVnEventRecorder.ParseOrder.Failure(this.oppOrder.getFacilityId(), this.oppOrder.getId(), strHasOppOrderMissingFields));
                ((OrderDetailView) ((MvpPresenterImpl) this).view).showMissingFieldsError();
                ((OrderDetailView) ((MvpPresenterImpl) this).view).displayErrorBanner(getErrorMessageFor(cancelOrderEvent.getErrorCode()), cancelOrderEvent.getErrorCode(), false, (com.disney.wdpro.support.dialog.p.d) null, this.copyProvider.getOrderListErrorsBannerTitle());
                return;
            }
            boolean zEqualsOrderState = OppOrderUtils.equalsOrderState(oppOrder, 6);
            boolean zB = com.google.common.base.y.b(this.completionDeepLink);
            if (this.oppOrder.getOrderState() == oppOrder.getOrderState()) {
                if (zB || !zEqualsOrderState) {
                    return;
                }
                logCancelOrderSuccessEvent();
                return;
            }
            this.oppOrder = oppOrder;
            ((OrderDetailView) ((MvpPresenterImpl) this).view).scrollToTop();
            processOppOrderUpdateStatusAndView(this.oppOrder);
            logCancelOrderSuccessEvent();
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onChangeArrivalWindowButtonClicked() {
        ((OrderDetailView) ((MvpPresenterImpl) this).view).displayChangeArrivalWindowView(this.oppOrder, this.entryPoint.name());
        this.oppAnalyticsHelper.trackActionChangeArrivalWindow(this.oppOrder, this.nowBrickSelected);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onCollapsiblePresenterClick(boolean z) {
        ((OrderDetailView) ((MvpPresenterImpl) this).view).updateCollapsibleViewState(z, resolveSummaryChrome());
        this.oppAnalyticsHelper.trackActionExpandOrderSummary(z, this.oppOrder.getFacilityId(), this.oppOrder.getStandName());
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onFoodPodFragmentResumed() {
        OppOrder oppOrder = this.oppOrder;
        if (oppOrder != null && isFoodPodFacility(oppOrder) && isViewAttached()) {
            syncFoodPodOrderContextToView();
            maybeAutoFetchFoodPodPickupOnResume();
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onFoodPodGeolocationValidationResult(sq.b bVar, int i, Double d, com.disney.wdpro.fnb.commons.geolocation.o oVar) {
        OppOrder oppOrder;
        this.foodPodGeolocationValidatorInFlight = false;
        if (i == 3) {
            handleAutoRetryGeofenceValidationResult(bVar, d, oVar);
            return;
        }
        if (i == 4) {
            handleReturnGeofenceValidationResult(bVar, d, oVar);
            return;
        }
        if (i == 2 && (oppOrder = this.oppOrder) != null) {
            String strResolveFoodPodPickupLocationId = resolveFoodPodPickupLocationId(oppOrder);
            String id = this.oppOrder.getId();
            trackWasabiAnalyticsOnGeofenceEvaluated(bVar, oVar);
            if (bVar != sq.b.InRange) {
                hideImHereLoader();
                this.wasabiFoodPodRecordEventUseCase.onGeofenceValidationFailed(NrMonitoringExtKt.toGeofenceValidationErrorType(oVar), bVar.name(), strResolveFoodPodPickupLocationId, id, NrMonitoringExtKt.configuredRadiusMeters(this.oppOrder), d);
                clearFoodPodPickupInFlightFlags();
                navigateBackPastOrderDetailsIfBeingPreparedGeofenceDeny(bVar);
                return;
            }
            if (this.foodPodPickupGeolocationConsumed || this.imHereRequestInFlight) {
                return;
            }
            this.foodPodPickupGeolocationConsumed = true;
            this.wasabiFoodPodRecordEventUseCase.onGeofenceValidationSucceeded(strResolveFoodPodPickupLocationId, id);
            if (isViewAttached()) {
                clearFoodPodReturnGeofenceFlags();
            }
            beginFoodPodPickupFlowInternal();
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onFoodPodInlineError(String str, String str2, boolean z) {
        if (isViewAttached()) {
            this.pendingFoodPodPickupNavigation = false;
            this.foodPodQrScreenActive = false;
            ((OrderDetailView) ((MvpPresenterImpl) this).view).showFoodPodPickupIssueError(str, str2);
            restoreFoodPodPickupCta(z, false);
            if (this.oppOrder != null) {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).syncOrderSummaryChrome(resolveSummaryChrome());
            }
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onFoodPodPickupFlowTerminated(int i) {
        if (!isViewAttached() || this.oppOrder == null) {
            return;
        }
        ((OrderDetailView) ((MvpPresenterImpl) this).view).teardownInlineFoodPodPickup();
        this.foodPodQrScreenActive = false;
        this.pendingFoodPodPickupNavigation = false;
        if (shouldExitFoodPodInlinePickupForOrder(this.oppOrder)) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).resetFoodPodPurpleBackgroundIfActive();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideCtaView();
            if (foodPodUiStateDiffersFromWrapper(this.oppOrder)) {
                processOppOrderShowView(this.oppOrder, false);
            } else if (this.orderDetailModelWrapper != null) {
                processOppOrderUpdateStatusAndView(this.oppOrder);
            }
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onFoodPodQrReady() {
        if (isViewAttached()) {
            this.pendingFoodPodPickupNavigation = false;
            this.foodPodQrScreenActive = true;
            restoreFoodPodCanopyStatusForActiveInlineQr();
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onFoodPodStandardOrderError(String str) {
        if (isViewAttached()) {
            displayWasabiStandardOrderError(str);
        }
    }

    void onImHereRequestTimedOut() {
        if (this.imHereRequestInFlight || this.pendingImHereRecoveryFetch) {
            this.imHereBumpResultHandled = true;
            hideImHereLoader();
            completeImHereRequestWithFailure(109, "I'm Here request timed out", new TimeoutException("I'm Here request timed out"));
        }
    }

    @Subscribe
    public void onLocationSettingsResponse(MobileOrderManager.LocationSettingsEvent locationSettingsEvent) {
        if (locationSettingsEvent.isSuccess()) {
            this.facilitySettingsResponse = (GetFacilitySettingsResponse) locationSettingsEvent.getPayload();
        }
        resumeShowOrderDetail();
    }

    @Subscribe
    public void onLoginResult(ProfileManager.LoginDataEvent loginDataEvent) {
        if (isViewAttached()) {
            if (!loginDataEvent.isSuccess()) {
                this.oppCrashHelper.recordOrderDetailsInitializationErrorEvent(this.orderId, 0, loginDataEvent);
            }
            if (this.oppOrder != null) {
                performPostAuthentication();
            } else if (this.orderId != null) {
                initializeVnSDKAndFetchOrder();
            }
        }
    }

    @Subscribe
    public void onOrderFetched(VnManager.FetchOrderEvent fetchOrderEvent) {
        if (isViewAttached()) {
            if (this.pendingImHereRecoveryFetch) {
                handleImHereRecoveryFetchResult(fetchOrderEvent);
                return;
            }
            if (this.pendingFoodPodMooCancelRefresh) {
                handleFoodPodMooCancelRefreshFetchResult(fetchOrderEvent);
                return;
            }
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hidePullToRefresh();
            if ((!fetchOrderEvent.isSuccess() || fetchOrderEvent.getPayload() == null || !shouldKeepLoaderAfterStaleArrivalWindowFetch((OppOrder) fetchOrderEvent.getPayload())) && (this.orderDetailInitialPaintCompleted || !fetchOrderEvent.isSuccess() || fetchOrderEvent.getPayload() == null)) {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
            }
            if (!fetchOrderEvent.isSuccess() || fetchOrderEvent.getPayload() == null) {
                onOrderFetchError(fetchOrderEvent);
            } else {
                onOrderFetchSuccess((OppOrder) fetchOrderEvent.getPayload());
            }
        }
    }

    @Subscribe
    public void onOrderStatusToPreparingEvent(VnManager.OrderStatusToPreparingEvent orderStatusToPreparingEvent) {
        dispatchOrderStatusToPreparingEvent(orderStatusToPreparingEvent);
    }

    public void onPause() {
        super.onPause();
        pauseVNManager();
        cancelArrivalWindowCountDown();
        cancelPendingArrivalWindowFetchRetry();
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer.InitializationListener
    public void onPlatformInitializationFailed(int i) {
        this.vnEventRecorder.vnInitialization(new MobileOrderVnEventRecorder.VnInitialization.Failure(Integer.valueOf(i)));
        displayInitErrorView(i);
        OppOrder oppOrder = this.oppOrder;
        this.oppCrashHelper.recordOrderDetailsInitializationErrorEvent(oppOrder != null ? oppOrder.getId() : this.orderId, i);
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer.InitializationListener
    public void onPlatformInitialized() {
        if (isViewAttached()) {
            this.vnEventRecorder.vnInitialization(new MobileOrderVnEventRecorder.VnInitialization.Success());
            if (!this.foodPodStandardOrderErrorActive) {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).hideErrorView();
            }
            if (!this.imHereRequestInFlight && !this.orderDetailInitialPaintCompleted) {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).displayLoader();
            }
            ((MvpPresenterImpl) this).bus.post(new VnPlatformInitializedEvent());
            this.platformInitialized = true;
            Function0<Void> function0 = this.onVnPlatformInitialized;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onPrepareOrderButtonClicked() {
        OrderDetailModelWrapper orderDetailModelWrapper;
        if (this.foodPodStandardOrderErrorActive) {
            return;
        }
        OppOrder oppOrder = this.oppOrder;
        if (oppOrder != null && shouldHandleFoodPodPickupPrimaryTap(oppOrder)) {
            beginFoodPodPickupFlow();
            return;
        }
        OppOrder oppOrder2 = this.oppOrder;
        if (oppOrder2 == null || !isFoodPodFacility(oppOrder2) || (orderDetailModelWrapper = this.orderDetailModelWrapper) == null || !isFoodPodPickupBlockedByArrivalWindow(orderDetailModelWrapper.getOrderDetailStatusModel(), this.orderDetailModelWrapper.getOrderDetailCtaModel())) {
            if (GetFacilitySettingsResponseKt.isImHereDoubleConfirmEnabled(this.facilitySettingsResponse)) {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).displayConfirmationDialog(new ConfirmDialogModel(this.copyProvider.getDoubleConfirmDialogTitle(), this.copyProvider.getDoubleConfirmDialogDetail(), this.copyProvider.getDoubleConfirmDialogConfirmCta(), this.copyProvider.getDoubleConfirmDialogCancelCta()));
            } else {
                performUpdateOrderStatusPrepareMyOrder();
            }
        }
    }

    @Subscribe
    public void onProfileFetched(OppProfileManager.ProfileEvent profileEvent) {
        if (isViewAttached()) {
            if (profileEvent.isSuccess()) {
                performPostAuthentication();
                return;
            }
            if (isPendingArrivalWindowSelectionRefresh()) {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
                displayErrorBannerForPendingArrivalWindowRefreshRetry(109);
            } else {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
                showErrorView();
                ((OrderDetailView) ((MvpPresenterImpl) this).view).displayErrorBanner(getErrorMessageFor(109), 109, false, (com.disney.wdpro.support.dialog.p.d) null, this.copyProvider.getOrderListErrorsBannerTitle());
            }
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onPullToRefreshAction() {
        if (this.pullToRefreshIntervalListener.isValidInterval()) {
            attemptToFetchOrder(true);
        } else {
            this.orderDetailScreenAnalyticsManager.trackActionOrderPullToRefresh();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).mockPullToRefreshLoading();
        }
        logPullToRefreshBeginEvent();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onPullToRefreshMockedAnimationFinished() {
        logPullToRefreshSuccessEvent();
    }

    public void onRestore(Bundle bundle) {
        super.onRestore(bundle);
        this.oppOrder = bundle.getSerializable(KEY_OPP_ORDER);
    }

    public void onResume() {
        super.onResume();
        resumeVNManager();
        OppOrder oppOrder = this.oppOrder;
        if (oppOrder != null && this.orderDetailModelWrapper != null) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).refreshNotificationWarningMessage(isShowNotificationWarningMessage(oppOrder));
        }
        setupArrivalWindowCountDown();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onReturnFromChangeArrivalWindow(boolean z, String str) {
        if (com.google.common.base.y.b(str) || this.oppOrder == null || isFoodPodInlinePickupFlowActive()) {
            return;
        }
        this.nowBrickSelected = z;
        this.arrivalWindowSelected = str;
        OppOrderArrivalWindow oppOrderArrivalWindow = this.oppOrder.getOppOrderArrivalWindow();
        if (oppOrderArrivalWindow != null && arrivalWindowStartDateTimesEqual(str, oppOrderArrivalWindow.getStartDateTime())) {
            cancelArrivalWindowCountDown();
            clearArrivalWindowSelectionIfApplied(this.oppOrder);
            processOppOrderShowView(this.oppOrder, false);
            return;
        }
        this.oppOrder = copyOppOrderReplacingArrivalWindow(this.oppOrder, buildPatchedArrivalWindowFromSelection(oppOrderArrivalWindow, str));
        cancelArrivalWindowCountDown();
        cancelPendingArrivalWindowFetchRetry();
        if (com.google.common.base.y.b(this.orderId)) {
            this.orderId = this.oppOrder.getId();
        }
        this.isPullToRefreshFlow = false;
        processOppOrderShowView(this.oppOrder, false);
        attemptToFetchOrder(false);
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(KEY_OPP_ORDER, this.oppOrder);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void onSeeOfferDetailsLinkClick(String str) {
        for (OrderPromotion orderPromotion : this.oppOrder.getPromotions()) {
            if (orderPromotion.getId().equals(str)) {
                PromoDetails promoDetailsBuild = new OrderPaymentPromoDetails.Builder().setId(orderPromotion.getId()).setPromoCode(orderPromotion.getPromoCode()).setName(orderPromotion.getName()).setDescription(orderPromotion.getDescription()).setShortName(com.google.common.base.y.b(orderPromotion.getShortName()) ? orderPromotion.getName() : orderPromotion.getShortName()).setShortDescription(orderPromotion.getShortDescription()).setDisclaimer(orderPromotion.getDisclaimer()).build();
                this.orderDetailScreenAnalyticsManager.trackActionViewOfferDetails(PromotionsExtKt.promoCodeOrName(promoDetailsBuild));
                ((OrderDetailView) ((MvpPresenterImpl) this).view).navigateToOfferDetails(promoDetailsBuild);
                return;
            }
        }
    }

    void paintOrderDetailAndMarkComplete(OrderDetailModelWrapper orderDetailModelWrapper) {
        ((OrderDetailView) ((MvpPresenterImpl) this).view).showOrderDetail(orderDetailModelWrapper);
        this.orderDetailInitialPaintCompleted = true;
        flushPendingOrdersListRefreshIfNeeded();
    }

    void processOppOrderShowView(OppOrder oppOrder, boolean z) {
        if (oppOrder == null) {
            logInitializationFailureEvent(null, this.copyProvider.getOrderNull(), 109);
            return;
        }
        if (isPendingArrivalWindowSelectionRefresh()) {
            return;
        }
        if (isOppOrderWithInvalidATW(oppOrder)) {
            logInitializationFailureEvent(oppOrder, MobileOrderOrderDetailEventRecorder.ErrorType.InvalidATW.name(), 109);
            showErrorView();
            return;
        }
        OrderDetailStatusView.Model modelBuildOrderDetailStatusModel = buildOrderDetailStatusModel(oppOrder, z);
        String strBuildFacilityLocationFormattedString = RecyclerModelMapper.buildFacilityLocationFormattedString(oppOrder.getStandAncestorLocationParkResort(), oppOrder.getStandAncestorLocationLandArea());
        ArrayList<OrderProduct> orderProductList = oppOrder.getOrderProductList();
        ArrayList arrayList = new ArrayList(orderProductList.size());
        ArrayList arrayListI = q1.i();
        for (OrderProduct orderProduct : orderProductList) {
            CartCardRecyclerModelWrapper cartCardRecyclerModelWrapperProcessOrderProduct = processOrderProduct(orderProduct);
            if (orderProduct.isIncluded()) {
                arrayListI.add(cartCardRecyclerModelWrapperProcessOrderProduct);
            } else {
                arrayList.add(cartCardRecyclerModelWrapperProcessOrderProduct);
            }
        }
        TotalWithPayments ccPayment = oppOrder.getCcPayment();
        List listHandlePaymentsWithRefund = OppOrderUtils.handlePaymentsWithRefund(oppOrder.getSvcPayments());
        OrderDetailPaymentSummaryRecyclerModel.Builder svcPayments = new OrderDetailPaymentSummaryRecyclerModel.Builder().setOrderDate(this.oppTimeFormatter.getEnglishFullDateFormatterForDestination().format(oppOrder.getDateCreated())).setDisneyVisaComplianceArt(Boolean.valueOf(this.mobileOrderLiveConfigurations.isDisneyVisaComplianceArtUpdateEnabled())).setCcPayment(ccPayment).setSvcPayments(listHandlePaymentsWithRefund);
        String orderDetailPaymentSummaryTitle = this.copyProvider.getOrderDetailPaymentSummaryTitle();
        final MobileOrderCopyProvider mobileOrderCopyProvider = this.copyProvider;
        Objects.requireNonNull(mobileOrderCopyProvider);
        Function1 function1 = new Function1() { // from class: com.disney.wdpro.opp.dine.order.details.w
            public final Object invoke(Object obj) {
                return mobileOrderCopyProvider.orderDetailPaymentSummaryPlacedOn((String) obj);
            }
        };
        final MobileOrderCopyProvider mobileOrderCopyProvider2 = this.copyProvider;
        Objects.requireNonNull(mobileOrderCopyProvider2);
        Function1 function2 = new Function1() { // from class: com.disney.wdpro.opp.dine.order.details.x
            public final Object invoke(Object obj) {
                return mobileOrderCopyProvider2.orderDetailPaymentSummaryEndingIn((String) obj);
            }
        };
        String orderDetailPaymentSummaryDisneyGiftCard = this.copyProvider.getOrderDetailPaymentSummaryDisneyGiftCard();
        String orderDetailPaymentSummaryDisneyRewardsCard = this.copyProvider.getOrderDetailPaymentSummaryDisneyRewardsCard();
        final MobileOrderCopyProvider mobileOrderCopyProvider3 = this.copyProvider;
        Objects.requireNonNull(mobileOrderCopyProvider3);
        OrderDetailPaymentSummaryRecyclerModel orderDetailPaymentSummaryRecyclerModelBuild = svcPayments.setOrderDetailPaymentCopyModel(new OrderDetailPaymentCopyModel(orderDetailPaymentSummaryTitle, function1, function2, orderDetailPaymentSummaryDisneyGiftCard, orderDetailPaymentSummaryDisneyRewardsCard, new Function1() { // from class: com.disney.wdpro.opp.dine.order.details.y
            public final Object invoke(Object obj) {
                return mobileOrderCopyProvider3.orderDetailPaymentSummaryAmountChargedWithApplePay((String) obj);
            }
        })).build();
        List<DinePlanCouponItem> listBuildDinePlanCouponItemList = buildDinePlanCouponItemList(oppOrder.getOrderProductList());
        int totalPrice = oppOrder.getTotalPrice();
        DinePlanSummaryRecyclerModel dinePlanSummaryRecyclerModelBuild = new DinePlanSummaryRecyclerModel.Builder().setItemsTotal(oppOrder.getTotalItemCount()).setTax(oppOrder.getTaxAmount()).setTotalPayment(totalPrice).setDinePlanCouponItem(listBuildDinePlanCouponItemList).setOrderPlaced(true).setTotalDiscountAmount(oppOrder.getDiscountAmountIntCents()).build();
        OrderSummaryViewModelWrapper.Builder promotionsDivider = new OrderSummaryViewModelWrapper.Builder().setPaymentSummaryRecyclerModel(dinePlanSummaryRecyclerModelBuild).setTaxPriceModel(new BaseLabelAndPriceDA.Model(getTaxLabel(oppOrder), dinePlanSummaryRecyclerModelBuild.getTaxAmount())).setSubtotalPriceModel(new BaseLabelAndPriceDA.Model(getSubTotalLabel(oppOrder), dinePlanSummaryRecyclerModelBuild.getSubTotalAmount())).setItemCountRecyclerModel(new ItemCountRecyclerModel(this.copyProvider.buildOrderSummaryNumberOfItems(oppOrder.getTotalItemCount()))).setTotalPaymentModel(new BaseTotalPaymentDA.Model(true, oppOrder.getTotalChargedToCreditCard(), false, new BaseTotalPaymentCopyModel(this.copyProvider.getOrderDetailPaymentSummaryTotalPayment(), this.copyProvider.getOrderDetailPaymentSummaryTotalPaymentDue(), this.copyProvider.getOrderDetailDoubleEntitlementsDisclaimer()))).setPromotions(OppOrderUtils.buildPromotionsModels(oppOrder)).setPromotionsDivider(OppOrderUtils.getPromotionsSeparator(oppOrder));
        if (!CollectionUtils.isNullOrEmpty(listHandlePaymentsWithRefund)) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listHandlePaymentsWithRefund.iterator();
            while (it.hasNext()) {
                arrayList2.add(buildStoredValueCardModel((TotalWithPayments) it.next()));
            }
            promotionsDivider.setStoredValueCardModel(arrayList2);
        }
        if (dinePlanSummaryRecyclerModelBuild.hasDiscount()) {
            promotionsDivider.setOriginalPriceRecyclerModel(new BaseLabelAndPriceDA.Model(this.copyProvider.getOrderDetailPaymentSummaryOriginalPrice(), dinePlanSummaryRecyclerModelBuild.getOriginalPrice()));
        }
        this.orderDetailModelWrapper = new OrderDetailModelWrapper(modelBuildOrderDetailStatusModel, arrayList, arrayListI, orderDetailPaymentSummaryRecyclerModelBuild, promotionsDivider.build(), buildOrderDetailHeaderFacilityModel(oppOrder, strBuildFacilityLocationFormattedString), isShowNotificationWarningMessage(oppOrder), buildCollapsibleModel(oppOrder), buildItemSummaryModel(oppOrder));
        applyFoodPodPickupCtaIfNeeded(oppOrder);
        if (oppOrder.getOrderState() == 1) {
            getLocationSettings();
        } else {
            resumeShowOrderDetail();
        }
    }

    protected CartCardRecyclerModelWrapper processOrderProduct(OrderProduct orderProduct) {
        CartCardRecyclerModelWrapper.Builder builder = new CartCardRecyclerModelWrapper.Builder(orderProduct.getId(), DinePlanCardsModelUtils.getCartCardCopyModelFromCopyProvider(this.copyProvider));
        builder.setTitleRecyclerModel(new CartItemTitleRecyclerModel(orderProduct.getId(), orderProduct.getName(), orderProduct.getProductBasePrice()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        updatePromoAmounts(linkedHashMap, orderProduct.getPromotions());
        List<OrderProductModifier> orderProductModifierList = orderProduct.getOrderProductModifierList();
        boolean zIsComboMeal = orderProduct.isComboMeal();
        if (orderProductModifierList != null) {
            int iIntValue = 0;
            for (OrderProductModifier orderProductModifier : orderProductModifierList) {
                updatePromoAmounts(linkedHashMap, orderProductModifier.getPromotions());
                if (!orderProductModifier.isRequired()) {
                    ReceiptModifierRecyclerModel receiptModifierRecyclerModelBuildOptionalModifierRecyclerModel = buildOptionalModifierRecyclerModel(zIsComboMeal, orderProductModifier, linkedHashMap);
                    iIntValue += receiptModifierRecyclerModelBuildOptionalModifierRecyclerModel.getPrice();
                    builder.addModifierRecyclerModel(receiptModifierRecyclerModelBuildOptionalModifierRecyclerModel);
                } else if (zIsComboMeal) {
                    x4.e<ReceiptModifierComboMealRecyclerModel, Integer> eVarBuildComboMealRecyclerModel = buildComboMealRecyclerModel(orderProductModifier, linkedHashMap);
                    if (eVarBuildComboMealRecyclerModel != null) {
                        builder.addComboMealRecyclerModel((ReceiptModifierComboMealRecyclerModel) eVarBuildComboMealRecyclerModel.a);
                        Object obj = eVarBuildComboMealRecyclerModel.b;
                        iIntValue += obj != null ? ((Integer) obj).intValue() : 0;
                    }
                } else {
                    ReceiptModifierRecyclerModel receiptModifierRecyclerModelBuildRequiredModifierRecyclerModel = buildRequiredModifierRecyclerModel(zIsComboMeal, orderProductModifier);
                    iIntValue += receiptModifierRecyclerModelBuildRequiredModifierRecyclerModel.getPrice();
                    builder.addModifierRecyclerModel(receiptModifierRecyclerModelBuildRequiredModifierRecyclerModel);
                }
            }
            CartItemFooterRecyclerModel cartItemFooterRecyclerModelCreateItemFooter = createItemFooter(orderProduct, iIntValue, linkedHashMap);
            if (!linkedHashMap.isEmpty()) {
                builder.addAllPromoItemRecyclerModel(transformToPromoItem(linkedHashMap, orderProduct.getProductBasePrice() < 0));
            }
            builder.setFooterRecyclerModel(cartItemFooterRecyclerModelCreateItemFooter);
        }
        return builder.build();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public int pullToRefreshDurationInMilliseconds() {
        return this.mobileOrderLiveConfigurations.getMobileOrderUIPullToRefreshDurationInMilliseconds();
    }

    void refreshFoodPodCtaAfterPartialOrderUpdate(OppOrder oppOrder, OrderDetailStatusView.Model model) {
        if (this.orderDetailModelWrapper == null || !isFoodPodFacility(oppOrder) || !shouldShowFoodPodPickupCtaForOrder(oppOrder) || model == null) {
            return;
        }
        boolean zShouldForceFoodPodPickupPrimaryForBeingPrepared = shouldForceFoodPodPickupPrimaryForBeingPrepared(oppOrder, model);
        if (isFoodPodPickupPrimaryEligible(model) || zShouldForceFoodPodPickupPrimaryForBeingPrepared) {
            this.orderDetailModelWrapper.setOrderDetailCtaModel(buildFoodPodPickupCtaModelForOrder(oppOrder, model, zShouldForceFoodPodPickupPrimaryForBeingPrepared, null));
        }
    }

    String resolveFoodPodPickupLocationId(OppOrder oppOrder) {
        String strE;
        String facilityId = oppOrder.getFacilityId();
        return (com.google.common.base.y.b(facilityId) || (strE = com.disney.wdpro.fnb.commons.util.y.e(facilityId)) == null) ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : strE;
    }

    String resolveFoodPodStateDescription(OppOrder oppOrder) {
        String secondaryStatus = oppOrder.getSecondaryStatus();
        if (!com.google.common.base.y.b(secondaryStatus)) {
            return secondaryStatus.trim();
        }
        String primaryStatus = oppOrder.getPrimaryStatus();
        return primaryStatus != null ? primaryStatus.trim() : FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public OrderDetailSummaryChrome resolveSummaryChrome() {
        return (this.oppOrder == null || !isViewAttached()) ? OrderDetailSummaryChrome.STANDARD : WasabiOrderSummaryChromePolicy.resolveSummaryChrome(this.oppOrder, isFoodPodInlinePickupFlowActive(), ((OrderDetailView) ((MvpPresenterImpl) this).view).isFoodPodMaterialFailureActive());
    }

    protected void resumeShowOrderDetail() {
        OppOrder oppOrder;
        if (this.orderDetailModelWrapper == null || (oppOrder = this.oppOrder) == null) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
            showErrorView();
            logInitializationFailureEvent(this.oppOrder, this.copyProvider.getOrderNull(), 109);
            return;
        }
        if (this.foodPodStandardOrderErrorActive) {
            if (!shouldExitFoodPodInlinePickupForOrder(oppOrder)) {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
                return;
            }
            this.foodPodStandardOrderErrorActive = false;
        }
        teardownFoodPodActiveChromeForTerminalState(this.oppOrder);
        if (!this.foodPodStandardOrderErrorActive) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideErrorView();
        }
        if (foodPodUiStateDiffersFromWrapper(this.oppOrder)) {
            processOppOrderShowView(this.oppOrder, false);
            return;
        }
        if (isFoodPodInlinePickupFlowActive() && !shouldExitFoodPodInlinePickupForOrder(this.oppOrder)) {
            ensureOrderDetailPaintedBeforeEarlyExit();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
            syncFoodPodOrderContextToView();
            logInitializationSuccessEvent(this.oppOrder);
            return;
        }
        if (isViewAttached() && ((OrderDetailView) ((MvpPresenterImpl) this).view).isFoodPodMaterialFailureActive() && !shouldExitFoodPodInlinePickupForOrder(this.oppOrder)) {
            ensureOrderDetailPaintedBeforeEarlyExit();
            syncFoodPodOrderContextToView();
            ((OrderDetailView) ((MvpPresenterImpl) this).view).hideLoader();
            logInitializationSuccessEvent(this.oppOrder);
            return;
        }
        paintOrderDetailAndMarkComplete(this.orderDetailModelWrapper);
        ((OrderDetailView) ((MvpPresenterImpl) this).view).refreshNotificationWarningMessage(isShowNotificationWarningMessage(this.oppOrder));
        showOrHideCtaView(this.oppOrder);
        if (isFoodPodFacility(this.oppOrder)) {
            syncFoodPodOrderContextToView();
            maybeAutoFetchFoodPodPickupOnResume();
        }
        checkToExpandOrCollapseOrderSummary(this.oppOrder);
        hideLoaderUnlessFoodPodGeolocationGateActive();
        logInitializationSuccessEvent(this.oppOrder);
        reportMappingWarnings(this.oppOrder);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void setCompletionDeepLink(String str) {
        this.completionDeepLink = str;
    }

    boolean shouldAcceptWebSocketArrivalWindowUpdateDespitePaymentMismatch(OppOrder oppOrder) {
        OppOrder oppOrder2 = this.oppOrder;
        if (oppOrder2 == null) {
            return false;
        }
        return shouldRefreshOrderDetailAfterFetchForArrivalWindowChange(oppOrder2, oppOrder) || shouldRefreshForPendingArrivalWindowSelection(this.oppOrder, oppOrder);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public boolean shouldMarkFoodPodReturnGeofenceOnStop() {
        OppOrder oppOrder = this.oppOrder;
        return oppOrder != null && isFoodPodFacility(oppOrder) && effectiveDisplayStateForFoodPod(this.oppOrder) == 2 && isFoodPodInlinePickupFlowActive() && !this.foodPodReturnGeofenceOutcomePending;
    }

    boolean shouldReconcileVenueNextArrivalWindowSelection(OppOrder oppOrder) {
        OppOrderArrivalWindow oppOrderArrivalWindow;
        if (!com.google.common.base.y.b(this.arrivalWindowSelected) && this.mobileOrderLiveConfigurations.isMobileOrderArrivalTimeWindowsEnabled() && OppOrderUtils.equalsOrderState(oppOrder, 1) && (oppOrderArrivalWindow = oppOrder.getOppOrderArrivalWindow()) != null) {
            return arrivalWindowStartDateTimesEqual(this.arrivalWindowSelected, oppOrderArrivalWindow.getStartDateTime());
        }
        return false;
    }

    boolean shouldRefreshForPendingArrivalWindowSelection(OppOrder oppOrder, OppOrder oppOrder2) {
        OppOrderArrivalWindow oppOrderArrivalWindow;
        return !com.google.common.base.y.b(this.arrivalWindowSelected) && this.mobileOrderLiveConfigurations.isMobileOrderArrivalTimeWindowsEnabled() && OppOrderUtils.equalsOrderState(oppOrder2, 1) && (oppOrderArrivalWindow = oppOrder2.getOppOrderArrivalWindow()) != null && arrivalWindowStartDateTimesEqual(this.arrivalWindowSelected, oppOrderArrivalWindow.getStartDateTime()) && hasArrivalWindowChanged(oppOrder, oppOrder2);
    }

    boolean shouldRefreshOrderDetailAfterFetchForArrivalWindowChange(OppOrder oppOrder, OppOrder oppOrder2) {
        if (this.mobileOrderLiveConfigurations.isMobileOrderArrivalTimeWindowsEnabled() && OppOrderUtils.equalsOrderState(oppOrder2, 1) && oppOrder2.getOppOrderArrivalWindow() != null && !isStaleVersusConfirmedArrivalWindow(oppOrder2)) {
            return hasArrivalWindowChanged(oppOrder, oppOrder2);
        }
        return false;
    }

    boolean shouldShowFoodPodChangeArrivalWindow(OppOrder oppOrder, OrderDetailStatusView.Model model) {
        return !this.foodPodArrivalWindowChangeLocked && oppOrder.getOrderState() == 1 && model.isArrivalTimeWindowsEnabled() && model.getOrderArrivalWindowModel() != null;
    }

    boolean shouldSuppressPrimaryForInlineErrorRestore(OppOrder oppOrder, boolean z) {
        return shouldSuppressFoodPodPrimaryCta(oppOrder, z);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void showOrderDetail(OppOrder oppOrder, boolean z, Class cls) {
        resetOrderDetailColdOpenState();
        this.entryPoint = getEventEntryPoint(cls);
        logInitializationBeginEvent(oppOrder, null, null);
        ((OrderDetailView) ((MvpPresenterImpl) this).view).displayLoader();
        if (this.oppOrder == null) {
            this.oppOrder = oppOrder;
            if (OppOrderFoodPodExtKt.isFoodPodOrder(oppOrder)) {
                this.wasabiFoodPodAnalyticsUseCase.initialize();
            }
        }
        this.orderId = this.oppOrder.getId();
        this.showProgressBarAnimation = z;
        initializeVnSDK(new Function0() { // from class: com.disney.wdpro.opp.dine.order.details.t
            public final Object invoke() {
                return this.a.lambda$showOrderDetail$1();
            }
        });
    }

    void teardownFoodPodActiveChromeForTerminalState(OppOrder oppOrder) {
        if (shouldExitFoodPodInlinePickupForOrder(oppOrder)) {
            this.foodPodArrivalWindowChangeLocked = false;
            this.foodPodQrScreenActive = false;
            this.pendingFoodPodPickupNavigation = false;
            this.foodPodStandardOrderErrorActive = false;
            if (isViewAttached()) {
                ((OrderDetailView) ((MvpPresenterImpl) this).view).teardownInlineFoodPodPickup();
                ((OrderDetailView) ((MvpPresenterImpl) this).view).resetFoodPodPurpleBackgroundIfActive();
            }
        }
    }

    void trackWasabiAnalyticsOnCancelOrder() {
        OppOrder oppOrder = this.oppOrder;
        if (oppOrder == null || !isFoodPodFacility(oppOrder)) {
            return;
        }
        this.wasabiFoodPodAnalyticsUseCase.trackActionAvCancelInitiated(this.oppOrder.getId(), this.oppOrder.getFacilityId() != null ? this.oppOrder.getFacilityId() : FetchHomeLocationsUseCaseImpl.EMPTY_STRING, this.oppOrder.getStandName(), this.oppOrder.getOrderState(), KOppTimeUtilsKt.secondsSince(this.time, this.oppOrder.getDateCreated()));
    }

    void trackWasabiAnalyticsOnGeofenceEvaluated(sq.b bVar, com.disney.wdpro.fnb.commons.geolocation.o oVar) {
        OppOrder oppOrder = this.oppOrder;
        if (oppOrder == null || !isFoodPodFacility(oppOrder)) {
            return;
        }
        WasabiFoodPodAnalyticsUseCase.AvGeofenceResult avGeofenceResult = WasabiAnalyticsExtKt.toAvGeofenceResult(bVar, oVar);
        this.wasabiFoodPodAnalyticsUseCase.trackActionAvGeofenceEvaluated(this.oppOrder.getId(), resolveFoodPodPickupLocationId(this.oppOrder), this.oppOrder.getStandName(), avGeofenceResult, this.oppOrder.getOrderState(), avGeofenceResult == WasabiFoodPodAnalyticsUseCase.AvGeofenceResult.PASS ? null : WasabiAnalyticsExtKt.toGeofenceErrorTier(this.oppOrder.getOrderState()));
    }

    void trackWasabiAnalyticsOnImHereTapped() {
        OppOrder oppOrder = this.oppOrder;
        if (oppOrder == null || !isFoodPodFacility(oppOrder)) {
            return;
        }
        WasabiFoodPodAnalyticsUseCase wasabiFoodPodAnalyticsUseCase = this.wasabiFoodPodAnalyticsUseCase;
        String id = this.oppOrder.getId();
        String strResolveFoodPodPickupLocationId = resolveFoodPodPickupLocationId(this.oppOrder);
        String standName = this.oppOrder.getStandName();
        MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint = this.entryPoint;
        wasabiFoodPodAnalyticsUseCase.trackActionAvImHereTapped(id, strResolveFoodPodPickupLocationId, standName, entryPoint != null ? entryPoint.name() : FetchHomeLocationsUseCaseImpl.EMPTY_STRING, OppOrderFoodPodExtKt.requiresFoodPodGeolocationValidation(this.oppOrder));
    }

    void trackWasabiAnalyticsOnOrderStateTransition(int i, int i2) {
        if (i == 1 && i2 == 2 && isFoodPodFacility(this.oppOrder)) {
            this.wasabiFoodPodAnalyticsUseCase.trackActionAvBeingPreparedEntered(this.oppOrder.getId(), this.oppOrder.getFacilityId() != null ? this.oppOrder.getFacilityId() : FetchHomeLocationsUseCaseImpl.EMPTY_STRING, this.oppOrder.getStandName(), KOppTimeUtilsKt.secondsSince(this.time, this.oppOrder.getDateCreated()));
        } else if (i2 == 4 && isFoodPodFacility(this.oppOrder)) {
            this.wasabiFoodPodAnalyticsUseCase.trackActionAvPickupCompleted(this.oppOrder.getId(), resolveFoodPodPickupLocationId(this.oppOrder), this.oppOrder.getStandName());
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void validateGeofenceForAutomaticRetry(Consumer<Boolean> consumer) {
        if (consumer == null) {
            return;
        }
        if (this.oppOrder == null || !isViewAttached()) {
            consumer.accept(Boolean.FALSE);
            return;
        }
        OppOrder oppOrder = this.oppOrder;
        if (OppOrderFoodPodExtKt.shouldSkipPostBeingPreparedGeofenceRecheck(oppOrder, effectiveDisplayStateForFoodPod(oppOrder))) {
            consumer.accept(Boolean.TRUE);
        } else {
            this.pendingAutoRetryGeofenceCallback = consumer;
            launchFoodPodGeolocationValidator(3);
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter
    public void validateGeofenceOnBeingPreparedReturn(Consumer<Boolean> consumer) {
        if (consumer == null) {
            return;
        }
        if (this.oppOrder == null || !isViewAttached()) {
            consumer.accept(Boolean.FALSE);
        } else {
            if (this.foodPodGeolocationValidatorInFlight || this.pendingReturnGeofenceCallback != null) {
                return;
            }
            this.pendingReturnGeofenceCallback = consumer;
            this.foodPodReturnGeofenceOutcomePending = true;
            launchFoodPodGeolocationValidator(4);
        }
    }

    private void launchFoodPodGeolocationValidator(int i) {
        if (this.oppOrder == null || !isViewAttached()) {
            return;
        }
        OrderPickupGeolocation orderPickupGeolocationFromOppOrder = OrderPickupGeolocation.fromOppOrder(this.oppOrder);
        if (orderPickupGeolocationFromOppOrder != null && orderPickupGeolocationFromOppOrder.requiresValidation()) {
            String standName = this.oppOrder.getStandName();
            String facilityId = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            String standName2 = standName != null ? this.oppOrder.getStandName() : FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            if (this.oppOrder.getFacilityId() != null) {
                facilityId = this.oppOrder.getFacilityId();
            }
            this.wasabiFoodPodRecordEventUseCase.onGeofenceValidationStarted(resolveFoodPodPickupLocationId(this.oppOrder), this.oppOrder.getId());
            this.foodPodGeolocationValidatorInFlight = true;
            ((OrderDetailView) ((MvpPresenterImpl) this).view).displayFoodPodGeolocationValidator(orderPickupGeolocationFromOppOrder.getCoordinates(), orderPickupGeolocationFromOppOrder.getDistanceMeters(), buildFoodPodLocationValidatorContentOverride(standName2), this.oppAnalyticsHelper.buildGeolocationAnalyticsModels(standName2, facilityId), getCoordinatesOverride(), this.copyProvider.getBuildYourOrderLocationDisabledTitlePage(), i);
            return;
        }
        if (i == 3) {
            Consumer<Boolean> consumer = this.pendingAutoRetryGeofenceCallback;
            this.pendingAutoRetryGeofenceCallback = null;
            if (consumer != null) {
                consumer.accept(Boolean.TRUE);
                return;
            }
            return;
        }
        if (i != 4) {
            beginFoodPodPickupFlowInternal();
            return;
        }
        Consumer<Boolean> consumer2 = this.pendingReturnGeofenceCallback;
        this.pendingReturnGeofenceCallback = null;
        this.foodPodReturnGeofenceOutcomePending = false;
        if (consumer2 != null) {
            consumer2.accept(Boolean.TRUE);
        }
    }

    OrderDetailCtaView.Model buildFoodPodPickupCtaModelForOrder(OppOrder oppOrder, OrderDetailStatusView.Model model, boolean z, Boolean bool, boolean z2) {
        return buildFoodPodPickupOnlyCtaModel(model, !z2 && shouldShowFoodPodChangeArrivalWindow(oppOrder, model), bool != null ? bool.booleanValue() : isOrderCancellable(oppOrder), z, false);
    }

    private void fetchAndShowOrderDetail(String str, boolean z, boolean z2) {
        resetOrderDetailColdOpenState();
        this.orderId = str;
        if (z2) {
            ((OrderDetailView) ((MvpPresenterImpl) this).view).displayLoader();
        }
        this.showProgressBarAnimation = z;
        initializeVnSDKAndFetchOrder();
    }

    private void logInitializationFailureEvent(OppOrder oppOrder, String str, int i, Throwable th) {
        this.eventRecorder.initialization(new MobileOrderOrderDetailEventRecorder.Initialization.Failure(xq.c.Failure, xq.e.ERROR, this.entryPoint, str, Integer.valueOf(i), oppOrder, com.disney.wdpro.fnb.commons.util.z.a(th)));
    }
}
