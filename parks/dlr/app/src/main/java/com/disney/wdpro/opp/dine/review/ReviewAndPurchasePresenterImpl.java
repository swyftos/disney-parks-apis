package com.disney.wdpro.opp.dine.review;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.opp.dine.activity.OppDineActivityPresenter;
import com.disney.wdpro.opp.dine.analytics.ConfirmationScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.common.ArrivalWindow;
import com.disney.wdpro.opp.dine.common.MvpPresenterImpl;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.Promotions;
import com.disney.wdpro.opp.dine.common.UserPromoSelection;
import com.disney.wdpro.opp.dine.common.adapter.OppDividerDA;
import com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowPresenterImp;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.config.SipAndSavorConfigRepository;
import com.disney.wdpro.opp.dine.common.data.config.SipAndSavorConfiguration;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.common.ext.ProcessedCardsUtils;
import com.disney.wdpro.opp.dine.common.view.OppErrorViewBuilder;
import com.disney.wdpro.opp.dine.data.services.order.mappers.OppVNOrderParsingValidations;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.CartDinePlanInfo;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryDinePlanInfo;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryModifierDinePlanInfo;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderArrivalWindow;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderFoodPodExtKt;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderTotalRequestWrapper;
import com.disney.wdpro.opp.dine.data.services.order.model.PackagingOption;
import com.disney.wdpro.opp.dine.data.services.order.model.PlaceOrderGuestInfoWrapper;
import com.disney.wdpro.opp.dine.data.services.order.model.PlaceOrderInfoWrapper;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DineResponse;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppMooOrderLineItemPromotion;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderTotal;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderTotalLineItem;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.TotalWithPayments;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.OrderTotalPromoDetails;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.OrderTotalRequestPromo;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.model.CardsProcessedResponse;
import com.disney.wdpro.opp.dine.monitoring.order_summary.MobileOrderOrderSummaryEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityAsyncInvoker;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityEvent;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.entity.DinePlanApplicabilityWrapper;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.entity.InventoryCheckWrapper;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.MobileOrderInventoryCheckDialogModel;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase;
import com.disney.wdpro.opp.dine.review.adapter.BaseLabelAndPriceDA;
import com.disney.wdpro.opp.dine.review.adapter.BaseTotalPaymentCopyModel;
import com.disney.wdpro.opp.dine.review.adapter.BaseTotalPaymentDA;
import com.disney.wdpro.opp.dine.review.adapter.CurrentPromotionsLinkDA;
import com.disney.wdpro.opp.dine.review.adapter.DiscountsFaqLinkDA;
import com.disney.wdpro.opp.dine.review.adapter.PaymentHeaderDA;
import com.disney.wdpro.opp.dine.review.adapter.PromotionsLoaderDA;
import com.disney.wdpro.opp.dine.review.di.ReviewAndPurchaseDinePlanModule;
import com.disney.wdpro.opp.dine.review.di.ReviewAndPurchaseModule;
import com.disney.wdpro.opp.dine.review.model.LineItemWrapper;
import com.disney.wdpro.opp.dine.review.model.SipAndSavorRecyclerModel;
import com.disney.wdpro.opp.dine.review.util.AlertData;
import com.disney.wdpro.opp.dine.review.util.BasicCardDetailsExtKt;
import com.disney.wdpro.opp.dine.review.util.CardsProcessedResponseExtKt;
import com.disney.wdpro.opp.dine.review.util.OppArrivalWindowTimeInfo;
import com.disney.wdpro.opp.dine.review.util.OppOrderNotificationBuilder;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManager;
import com.disney.wdpro.opp.dine.service.manager.OppProfileManager;
import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager;
import com.disney.wdpro.opp.dine.service.manager.RecyclerModelMapper;
import com.disney.wdpro.opp.dine.service.util.ServiceErrorUtil;
import com.disney.wdpro.opp.dine.ui.model.AlcoholCheckRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.AlcoholCheckState;
import com.disney.wdpro.opp.dine.ui.model.CartCardCopyModel;
import com.disney.wdpro.opp.dine.ui.model.CartCardRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterIncludedWithMealsRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.DinePlanSummaryRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityDetailRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityPickUpTimeCopyModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityPickUpTimeRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ItemCountRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OrderSummaryViewModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.PackagingOptionsRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.PromoCodesRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.PromoLineItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.PromotionItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.PromotionsViewModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.ReviewAndPurchaseFooterRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReviewAndPurchaseViewModel;
import com.disney.wdpro.opp.dine.ui.model.SelectorItemModel;
import com.disney.wdpro.opp.dine.ui.model.VisaBannerModel;
import com.disney.wdpro.opp.dine.ui.model.VisaDiscountReminderModel;
import com.disney.wdpro.opp.dine.ui.model.VisaPaymentRemovalModel;
import com.disney.wdpro.opp.dine.ui.util.ArrivalWindowExtensionKt;
import com.disney.wdpro.opp.dine.ui.util.DinePlanCardsModelUtils;
import com.disney.wdpro.opp.dine.util.DeviceInfoUtils;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import com.disney.wdpro.opp.dine.util.OppPriceUtilsKt;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.OrderTotalExtKt;
import com.disney.wdpro.opp.dine.util.OrderTotalRequestUtilsKt;
import com.disney.wdpro.opp.dine.util.PromotionsExtKt;
import com.disney.wdpro.opp.dine.util.TrackTimeAction;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.google.common.base.y;
import com.google.common.collect.n1;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class ReviewAndPurchasePresenterImpl extends BuyFlowPresenterImp<ReviewAndPurchaseView> implements ReviewAndPurchasePresenter {
    private static final String ALCOHOL_CHECKED_KEY = "ALCOHOL_CHECKED_KEY";
    private static final String BREADCRUMB_ATTRIBUTE_APP_SESSION_ID = "APP SESSION ID";
    private static final String BREADCRUMB_ATTRIBUTE_PROCESSED_CARDS_DATA = "PROCESSED CARDS DATA";
    private static final String COPY = "Copy";
    private static final String DISPLAY_NAME = "Display Name";
    private static final String NAME = "Name";
    private static final String NEW_PROMO_CODE_KEY = "NEW_PROMO_CODE_KEY";
    private static final int NOT_SET_ITEM_TRACKER_ID = 0;

    @AlcoholCheckState
    int alcoholCheckState;
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;
    private List<BasicCardDetails> basicCardDetailsList;
    boolean canModifyAmount;
    private CardsProcessedResponse cardsProcessedResponse;
    private final ConfirmationScreenAnalyticsManager confirmationScreenAnalyticsManager;
    protected boolean currentIsDisneyVisaCardDiscountApplied;
    protected ReadyToProcessPaymentDataWrapper currentReadyToProcessDataWrapper;
    private final String destinationCode;
    private final DinePlanApplicabilityAsyncInvoker dinePlanApplicabilityAsyncInvoker;
    protected boolean disneyVisaDiscountReminderDisplayed;
    private boolean disneyVisaDiscountReminderOnDisplay;
    ErrorBannerFragment.d errorBannerListenerForOrderTotalFail;
    private ErrorBannerFragment.d errorBannerListenerForPlaceOrder;
    private final MobileOrderOrderSummaryEventRecorder eventRecorder;
    protected boolean guestInteractsWithPaymentSheet;
    private MobileOrderInventoryCheckDialogModel halfStackDialogModel;
    private final Handler handler;
    boolean hasVisaRemovalBeenShownOnce;
    private final InventoryCheckUseCase inventoryCheck;
    private InventoryCheckSource inventoryCheckSource;
    boolean isPaymentReady;
    private boolean isPromosEnabled;
    boolean isVisaRemovalBannerVisible;
    private final com.disney.wdpro.commons.monitor.l locationMonitor;
    private final MobileOrderCopyProvider mobileOrderCopyProvider;
    private final MobileOrderLiveConfigurations mobileOrderLiveConfigurations;
    private final MobileOrderManager mobileOrderManager;
    private boolean needsToRejectOrder;
    private String newPromoCode;
    Map<String, SelectorItemModel> oderPackagingOptionsMap;
    private final OppAnalyticsHelper oppAnalyticsHelper;
    private final OppConfiguration oppConfiguration;
    private final OppCrashHelper oppCrashHelper;
    private final OppOrderNotificationBuilder oppOrderNotificationBuilder;
    private final OppProfileManager oppProfileManager;
    private final OppTimeFormatter oppTimeFormatter;
    private final OppTrustDefenderManager oppTrustDefenderManager;
    OrderSummaryViewModelWrapper.Builder orderSummaryBuilder;
    Map<String, OrderTotalPromoDetails> orderTotalDiscountMap;
    Map<Integer, LineItemWrapper> orderTotalLineItemMap;
    OrderTotalRequestWrapper orderTotalRequestWrapper;
    private PaymentFragmentDataWrapper paymentFragmentDataWrapper;
    protected boolean paymentSheetSessionLoaded;
    private MobileOrderManager.PlaceOrderEvent pendingInventoryRecoveryPlaceOrderEvent;
    protected boolean previousIsDisneyVisaCardDiscountApplied;
    private boolean processingCards;
    PromoCodesRecyclerModel promoCodesRecyclerModel;
    private final ReviewAndPurchaseRecyclerModelBuilder recyclerModelBuilder;
    private MobileOrderOrderSummaryEventRecorder.ReloadOrderTotalReason reloadOrderTotalReason;
    ReviewAndPurchaseAnalyticsHelper reviewAndPurchaseAnalyticsHelper;
    ReviewAndPurchaseViewModel reviewAndPurchaseViewModel;
    OppSession session;
    private final SipAndSavorConfigRepository sipAndSavorConfigRepository;
    protected boolean sipAndSavorSectionAvailable;
    private List<BasicCardDetails> storedValueCardDetails;
    private final x time;
    private final MobileOrderVnEventRecorder vnParsingEventRecorder;
    private boolean walletEmpty;
    private final WasabiFoodPodAnalyticsUseCase wasabiFoodPodAnalyticsUseCase;

    private enum InventoryCheckSource {
        PRE_SUBMIT,
        POST_SUBMIT_RECOVERY
    }

    @Inject
    public ReviewAndPurchasePresenterImpl(StickyEventBus stickyEventBus, com.disney.wdpro.httpclient.authentication.f fVar, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, OppProfileManager oppProfileManager, MobileOrderManager mobileOrderManager, OppAnalyticsHelper oppAnalyticsHelper, ConfirmationScreenAnalyticsManager confirmationScreenAnalyticsManager, x xVar, com.disney.wdpro.commons.monitor.l lVar, OppTimeFormatter oppTimeFormatter, OppCrashHelper oppCrashHelper, OppConfiguration oppConfiguration, OppOrderNotificationBuilder oppOrderNotificationBuilder, OppTrustDefenderManager oppTrustDefenderManager, @Named("DESTINATION_CODE_INJECT_NAME") String str, @Named(ReviewAndPurchaseModule.REVIEW_AND_PURCHASE_VN_PARSING_EVENT_RECORDER) MobileOrderVnEventRecorder mobileOrderVnEventRecorder, MobileOrderCopyProvider mobileOrderCopyProvider, ReviewAndPurchaseRecyclerModelBuilder reviewAndPurchaseRecyclerModelBuilder, SipAndSavorConfigRepository sipAndSavorConfigRepository, MobileOrderOrderSummaryEventRecorder mobileOrderOrderSummaryEventRecorder, @Named(ReviewAndPurchaseModule.REVIEW_AND_PURCHASE_INVENTORY_CHECK_USE_CASE) InventoryCheckUseCase inventoryCheckUseCase, @Named(ReviewAndPurchaseDinePlanModule.REVIEW_AND_PURCHASE_DINE_PLAN_APPLICABILITY_ASYNC_INVOKER) DinePlanApplicabilityAsyncInvoker dinePlanApplicabilityAsyncInvoker, WasabiFoodPodAnalyticsUseCase wasabiFoodPodAnalyticsUseCase) {
        super(stickyEventBus);
        this.needsToRejectOrder = false;
        this.cardsProcessedResponse = null;
        this.isPromosEnabled = true;
        this.storedValueCardDetails = null;
        this.paymentFragmentDataWrapper = null;
        this.basicCardDetailsList = null;
        this.alcoholCheckState = 2;
        this.orderTotalRequestWrapper = null;
        this.currentIsDisneyVisaCardDiscountApplied = false;
        this.previousIsDisneyVisaCardDiscountApplied = false;
        this.disneyVisaDiscountReminderDisplayed = false;
        this.paymentSheetSessionLoaded = false;
        this.guestInteractsWithPaymentSheet = false;
        this.hasVisaRemovalBeenShownOnce = false;
        this.walletEmpty = true;
        this.currentReadyToProcessDataWrapper = null;
        this.processingCards = false;
        this.canModifyAmount = false;
        this.sipAndSavorSectionAvailable = true;
        this.halfStackDialogModel = null;
        this.inventoryCheckSource = InventoryCheckSource.PRE_SUBMIT;
        this.pendingInventoryRecoveryPlaceOrderEvent = null;
        this.reloadOrderTotalReason = MobileOrderOrderSummaryEventRecorder.ReloadOrderTotalReason.Unknown;
        this.handler = new Handler(Looper.getMainLooper());
        this.mobileOrderLiveConfigurations = mobileOrderLiveConfigurations;
        this.authenticationManager = fVar;
        this.oppProfileManager = oppProfileManager;
        this.mobileOrderManager = mobileOrderManager;
        this.oppAnalyticsHelper = oppAnalyticsHelper;
        this.wasabiFoodPodAnalyticsUseCase = wasabiFoodPodAnalyticsUseCase;
        this.confirmationScreenAnalyticsManager = confirmationScreenAnalyticsManager;
        this.reviewAndPurchaseAnalyticsHelper = new ReviewAndPurchaseAnalyticsHelper(oppAnalyticsHelper, confirmationScreenAnalyticsManager);
        this.locationMonitor = lVar;
        this.time = xVar;
        this.oppTimeFormatter = oppTimeFormatter;
        this.oppCrashHelper = oppCrashHelper;
        this.oppConfiguration = oppConfiguration;
        this.oppOrderNotificationBuilder = oppOrderNotificationBuilder;
        this.oppTrustDefenderManager = oppTrustDefenderManager;
        this.destinationCode = str;
        this.vnParsingEventRecorder = mobileOrderVnEventRecorder;
        this.mobileOrderCopyProvider = mobileOrderCopyProvider;
        this.recyclerModelBuilder = reviewAndPurchaseRecyclerModelBuilder;
        this.sipAndSavorConfigRepository = sipAndSavorConfigRepository;
        this.eventRecorder = mobileOrderOrderSummaryEventRecorder;
        this.inventoryCheck = inventoryCheckUseCase;
        this.dinePlanApplicabilityAsyncInvoker = dinePlanApplicabilityAsyncInvoker;
        this.errorBannerListenerForOrderTotalFail = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenterImpl.1
            public void onErrorBannerDismiss(String str2) {
            }

            public void onErrorBannerRetry(String str2) {
                if (ReviewAndPurchasePresenterImpl.this.isViewAttached()) {
                    ReviewAndPurchasePresenterImpl.this.retryOrderTotal();
                }
            }
        };
        this.errorBannerListenerForPlaceOrder = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenterImpl.2
            public void onErrorBannerDismiss(String str2) {
            }

            public void onErrorBannerRetry(String str2) {
                ReviewAndPurchasePresenterImpl.this.onRetryErrorBannerListenerForPlaceOrder();
            }
        };
        this.orderTotalDiscountMap = new LinkedHashMap(0);
        this.orderTotalLineItemMap = new LinkedHashMap(0);
        this.oderPackagingOptionsMap = new LinkedHashMap(0);
    }

    private void addOrUpdatePromoRecyclerModelMap(OppMooOrderLineItemPromotion oppMooOrderLineItemPromotion, Map<String, PromoLineItemRecyclerModel> map, Map<String, UserPromoSelection> map2) {
        PromoLineItemRecyclerModel promoLineItemRecyclerModel = map.get(oppMooOrderLineItemPromotion.getId());
        long discountAmountInCents = oppMooOrderLineItemPromotion.getDiscountAmountInCents();
        if (promoLineItemRecyclerModel != null) {
            discountAmountInCents += (long) promoLineItemRecyclerModel.getDiscountAmount();
        }
        OrderTotalPromoDetails promotionDetails = getPromotionDetails(oppMooOrderLineItemPromotion.getId(), map2);
        if (promotionDetails != null) {
            map.put(oppMooOrderLineItemPromotion.getId(), new PromoLineItemRecyclerModel(promotionDetails.getId(), promotionDetails.getName(), OppDineUtils.safeCastToInt(discountAmountInCents)));
        }
    }

    private Map<String, Object> buildBreadcrumbAttributes(Throwable th, boolean z) {
        Map<String, Object> mapA = ep.e.a(th);
        if (z) {
            mapA.put(BREADCRUMB_ATTRIBUTE_APP_SESSION_ID, this.session.getAppSessionId());
        }
        return mapA;
    }

    private Map<String, Object> buildBreadcrumbAttributesForAuthorizePayment(Throwable th, String str) {
        Map<String, Object> mapBuildBreadcrumbAttributes = buildBreadcrumbAttributes(th, true);
        mapBuildBreadcrumbAttributes.put(BREADCRUMB_ATTRIBUTE_PROCESSED_CARDS_DATA, str);
        return mapBuildBreadcrumbAttributes;
    }

    private void buildPaymentSheetModel(OrderTotal orderTotal) {
        if (this.session.isDinePlanOnly()) {
            populateView(this.session);
        } else if (orderTotal.getAppClientId() == null || orderTotal.getAppHash() == null) {
            showPaymentSheetError();
        } else {
            this.mobileOrderManager.getAuthToken(false);
        }
    }

    private PlaceOrderArguments buildPlaceOrderArguments() {
        return new PlaceOrderArguments.Builder().setOsVersion(DeviceInfoUtils.getOsVersion()).setDeviceMake(DeviceInfoUtils.getDeviceMake()).build();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    private PromoCodesRecyclerModel buildPromoCodesRecyclerModel() {
        int i;
        int i2;
        String str;
        String applyingPromoCode = this.session.getPromotions().getApplyingPromoCode();
        if (y.b(applyingPromoCode)) {
            applyingPromoCode = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        } else {
            this.session.getPromotions().setApplyingPromoCode((String) null);
        }
        String str2 = applyingPromoCode;
        PromoCodesRecyclerModel promoCodesRecyclerModel = new PromoCodesRecyclerModel(str2, -1, this.mobileOrderCopyProvider.getOrderSummaryPromoCodesHeader(), this.mobileOrderCopyProvider.getOrderSummaryPromoCodesInputHint(), this.mobileOrderCopyProvider.getOrderSummaryPromoCodesInvalidCodeMessage(), this.mobileOrderCopyProvider.getOrderSummaryPromoCodesErrorMessage(), this.mobileOrderCopyProvider.getOrderSummaryPromoCodesNonEligibleMessage());
        promoCodesRecyclerModel.setEnabled(this.isPromosEnabled);
        List<OrderTotalPromoDetails> promotions = this.session.getOrderTotal().getPromotions();
        if (!CollectionUtils.isNullOrEmpty(promotions)) {
            for (OrderTotalPromoDetails orderTotalPromoDetails : promotions) {
                if (!PromotionsExtKt.isDiscount(orderTotalPromoDetails) && orderTotalPromoDetails.isNewPromotion()) {
                    String errorCode = orderTotalPromoDetails.getErrorCode();
                    if (y.b(errorCode)) {
                        i = -1;
                        i2 = i;
                        str = str2;
                    } else {
                        if (isInvalidPromotion(orderTotalPromoDetails)) {
                            i = 0;
                            if (!y.b(this.newPromoCode)) {
                                str2 = this.newPromoCode;
                            }
                        } else if ("MONEYBALL-3".equals(errorCode)) {
                            str = str2;
                            i2 = 1;
                        } else if ("MONEYBALL-7".equals(errorCode) || "MONEYBALL-2".equals(errorCode)) {
                            i = 2;
                        } else {
                            i = -1;
                        }
                        i2 = i;
                        str = str2;
                    }
                    PromoCodesRecyclerModel promoCodesRecyclerModel2 = new PromoCodesRecyclerModel(str, i2, this.mobileOrderCopyProvider.getOrderSummaryPromoCodesHeader(), this.mobileOrderCopyProvider.getOrderSummaryPromoCodesInputHint(), this.mobileOrderCopyProvider.getOrderSummaryPromoCodesInvalidCodeMessage(), this.mobileOrderCopyProvider.getOrderSummaryPromoCodesErrorMessage(), this.mobileOrderCopyProvider.getOrderSummaryPromoCodesNonEligibleMessage());
                    promoCodesRecyclerModel2.setEnabled(true);
                    return promoCodesRecyclerModel2;
                }
            }
        }
        return promoCodesRecyclerModel;
    }

    private PromotionItemRecyclerModel.Builder buildPromotionItemRecyclerModel(OrderTotalPromoDetails orderTotalPromoDetails) {
        return new PromotionItemRecyclerModel.Builder().setId(orderTotalPromoDetails.getId()).setPromoCode(orderTotalPromoDetails.getPromoCode()).setDescription(orderTotalPromoDetails.getShortDescription()).setApplied(orderTotalPromoDetails.isApplicable()).setAffiliations(orderTotalPromoDetails.getAffiliations() != null ? orderTotalPromoDetails.getAffiliations() : Collections.EMPTY_LIST).setDiscountAmountInCents(orderTotalPromoDetails.getDiscountAmountInCents()).setTitle(orderTotalPromoDetails.getName()).setViewOfferDetailsText(this.mobileOrderCopyProvider.getOrderSummaryViewOfferDetails());
    }

    private List<PromotionItemRecyclerModel> buildPromotionsAndDiscountsModels(OppSession oppSession) {
        List promotions = oppSession.getOrderTotal().getPromotions();
        Collection<UserPromoSelection> collectionValues = oppSession.getPromotions().getAppliedPromotions().values();
        if (CollectionUtils.isNullOrEmpty(collectionValues) && CollectionUtils.isNullOrEmpty(promotions)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (UserPromoSelection userPromoSelection : collectionValues) {
            OrderTotalPromoDetails promoDetails = userPromoSelection.getPromoDetails();
            if (promoDetails != null) {
                PromotionItemRecyclerModel promotionItemRecyclerModelBuild = buildPromotionItemRecyclerModel(promoDetails).setUserSelected(userPromoSelection.isSelected()).build();
                promotionItemRecyclerModelBuild.setEnabled(true);
                arrayList.add(0, promotionItemRecyclerModelBuild);
            }
        }
        if (!this.orderTotalDiscountMap.isEmpty()) {
            Iterator<OrderTotalPromoDetails> it = this.orderTotalDiscountMap.values().iterator();
            while (it.hasNext()) {
                PromotionItemRecyclerModel promotionItemRecyclerModelBuild2 = buildPromotionItemRecyclerModel(it.next()).setDiscount(true).build();
                promotionItemRecyclerModelBuild2.setEnabled(true);
                arrayList.add(promotionItemRecyclerModelBuild2);
            }
        }
        return arrayList;
    }

    private BaseTotalPaymentDA.Model buildTotalPaymentModel(List<BasicCardDetails> list) {
        return (list == null || list.isEmpty()) ? new BaseTotalPaymentDA.Model(false, getNonDinePlanSubtotal(), this.session.showEntitlementWarning(), createBaseTotalPaymentCopyModel()) : buildTotalPaymentModelWithStoredValueCards(list);
    }

    private BaseTotalPaymentDA.Model buildTotalPaymentModelWithStoredValueCards(List<BasicCardDetails> list) {
        Iterator<BasicCardDetails> it = list.iterator();
        int priceInt = 0;
        while (it.hasNext()) {
            priceInt += OppPriceUtilsKt.toPriceInt(it.next().getAppliedAmount());
        }
        int nonDinePlanSubtotal = getNonDinePlanSubtotal() - priceInt;
        return buildTotalPaymentModel(nonDinePlanSubtotal >= 0 ? nonDinePlanSubtotal : 0);
    }

    public static /* synthetic */ boolean c(OppMooOrderLineItemPromotion oppMooOrderLineItemPromotion) {
        return oppMooOrderLineItemPromotion.getId() != null;
    }

    private void callOrderTotal(OrderTotalRequestWrapper orderTotalRequestWrapper) {
        this.orderTotalRequestWrapper = orderTotalRequestWrapper;
        this.mobileOrderManager.getOrderTotal(orderTotalRequestWrapper);
    }

    private void callOrderTotalApiForPromoSelection(String str) {
        OrderTotalRequestPromo.Builder builderBuildOrderTotalRequestPromoDetail = OrderTotalRequestUtilsKt.buildOrderTotalRequestPromoDetail(this.session);
        if (str != null) {
            builderBuildOrderTotalRequestPromoDetail.setNewlyAddedPromoInfo(false, str);
        }
        logReloadOrderTotalBeginEvent(MobileOrderOrderSummaryEventRecorder.ReloadOrderTotalReason.ApplyPromoCode);
        callOrderTotal(OrderTotalRequestUtilsKt.createRequestWrapper(this.session, builderBuildOrderTotalRequestPromoDetail.build(), this.time, this.authenticationManager, this.oppTrustDefenderManager, this.mobileOrderLiveConfigurations, this.isPaymentReady));
    }

    private void callOrderTotalApiForRetryPaymentSheetInitialization() {
        logReloadOrderTotalBeginEvent(MobileOrderOrderSummaryEventRecorder.ReloadOrderTotalReason.RetryPaymentSheetInitialization);
        OppSession oppSession = this.session;
        callOrderTotal(OrderTotalRequestUtilsKt.createRequestWrapper(oppSession, OrderTotalRequestUtilsKt.buildOrderTotalRequestPromoDetail(oppSession).build(), this.time, this.authenticationManager, this.oppTrustDefenderManager, this.mobileOrderLiveConfigurations, this.isPaymentReady, (String) null));
    }

    private void callOrderTotalApiWithNewPromoCode(String str) {
        OrderTotalRequestPromo orderTotalRequestPromoBuild = OrderTotalRequestUtilsKt.buildOrderTotalRequestPromoDetail(this.session).addPromoCode(str).setNewlyAddedPromoInfo(true, str).build();
        logReloadOrderTotalBeginEvent(this.reloadOrderTotalReason);
        callOrderTotal(OrderTotalRequestUtilsKt.createRequestWrapper(this.session, orderTotalRequestPromoBuild, this.time, this.authenticationManager, this.oppTrustDefenderManager, this.mobileOrderLiveConfigurations, this.isPaymentReady));
    }

    private void callRejectOrderApi() {
        String appClientId = this.session.getOrderTotal().getAppClientId();
        MobileOrderManager mobileOrderManager = this.mobileOrderManager;
        String str = this.destinationCode;
        String strA = com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager);
        String orderUuid = this.session.getOrderUuid();
        String appSessionId = this.session.getAppSessionId();
        if (appClientId == null) {
            appClientId = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        mobileOrderManager.rejectOrder(str, strA, orderUuid, appSessionId, appClientId);
        this.session.resetSession();
        this.cardsProcessedResponse = null;
        this.needsToRejectOrder = false;
        ((MvpPresenterImpl) this).view.setShouldReinitializePaymentSheet(true);
    }

    private boolean cartEntryHasAlcohol(CartEntry cartEntry) {
        if (cartEntry.getProduct().isAlcohol()) {
            return true;
        }
        Iterator it = cartEntry.getModifiersCollection().iterator();
        while (it.hasNext()) {
            if (((CartEntryModifier) it.next()).getProduct().isAlcohol()) {
                return true;
            }
        }
        return false;
    }

    private void checkAndApplyPromoCode() {
        String userSelectedPromoCodeAndReset = this.session.getPromotions().getUserSelectedPromoCodeAndReset();
        if (y.b(userSelectedPromoCodeAndReset)) {
            return;
        }
        ((MvpPresenterImpl) this).view.updatePromoCodeSection(getUpdatedPromoCodesRecyclerModel(userSelectedPromoCodeAndReset));
        applyPromoCode(userSelectedPromoCodeAndReset, MobileOrderOrderSummaryEventRecorder.ReloadOrderTotalReason.SelectedPromotion);
    }

    private void checkHighTrustStatus() {
        this.oppProfileManager.fetchProfile();
    }

    private BaseTotalPaymentCopyModel createBaseTotalPaymentCopyModel() {
        return new BaseTotalPaymentCopyModel(this.mobileOrderCopyProvider.getOrderDetailPaymentSummaryTotalPayment(), this.mobileOrderCopyProvider.getOrderDetailPaymentSummaryTotalPaymentDue(), this.mobileOrderCopyProvider.getOrderDetailDoubleEntitlementsDisclaimer());
    }

    private FacilityPickUpTimeCopyModel createFacilityPickUpTimeCopyModel() {
        String menuPickupTimeTitle = this.mobileOrderCopyProvider.getMenuPickupTimeTitle();
        final MobileOrderCopyProvider mobileOrderCopyProvider = this.mobileOrderCopyProvider;
        Objects.requireNonNull(mobileOrderCopyProvider);
        return new FacilityPickUpTimeCopyModel(menuPickupTimeTitle, new Function2() { // from class: com.disney.wdpro.opp.dine.review.l
            public final Object invoke(Object obj, Object obj2) {
                return mobileOrderCopyProvider.menuPickupTimeFormat((String) obj, (String) obj2);
            }
        }, this.mobileOrderCopyProvider.getMenuPickupTimeNow());
    }

    private void disablePromoSection() {
        PromoCodesRecyclerModel promoCodesRecyclerModel = this.promoCodesRecyclerModel;
        if (promoCodesRecyclerModel != null) {
            promoCodesRecyclerModel.setEnabled(false);
            ((MvpPresenterImpl) this).view.updatePromoCodeSection(this.promoCodesRecyclerModel);
            ((MvpPresenterImpl) this).view.updatePromoItems();
        }
        ((MvpPresenterImpl) this).view.updateDiscountFaqLabel(new DiscountsFaqLinkDA.Model(false, this.mobileOrderCopyProvider.getOrderSummaryDiscountFaqIcon(), this.mobileOrderCopyProvider.getOrderSummaryDiscountFaqText()));
        ((MvpPresenterImpl) this).view.updateCurrentPromotionsLinkLabel(new CurrentPromotionsLinkDA.Model(false, this.mobileOrderCopyProvider.getOrderSummaryCurrentPromotionsIcon(), this.mobileOrderCopyProvider.getOrderSummaryCurrentPromotionsLabel()));
    }

    private boolean displayDisneyVisaReminderPreconditions(boolean z) {
        if (!this.disneyVisaDiscountReminderDisplayed && !z) {
            OrderTotal orderTotal = this.session.getOrderTotal();
            if (orderTotal.isDisneyVisaCardAffiliation() && !orderTotal.isDisneyVisaCardDiscountApplied() && orderTotal.isDisneyVisaEligible()) {
                return true;
            }
        }
        return false;
    }

    private void displayGenericPlaceOrderFailureBanner(MobileOrderManager.PlaceOrderEvent placeOrderEvent) {
        ((MvpPresenterImpl) this).view.displayErrorBanner(getErrorMessageFor(placeOrderEvent.getErrorCode()), placeOrderEvent.getErrorCode(), true, this.errorBannerListenerForPlaceOrder, this.mobileOrderCopyProvider.getOrderSummaryErrorsBannerTitle());
        onPlaceOrderFailed();
    }

    private boolean displaySipAndSavorSection() {
        return isSipAndSavorPassFacility() && this.sipAndSavorSectionAvailable;
    }

    private boolean displayVisaRemovalPreconditions() {
        if (!this.hasVisaRemovalBeenShownOnce) {
            return this.previousIsDisneyVisaCardDiscountApplied && !this.currentIsDisneyVisaCardDiscountApplied;
        }
        this.hasVisaRemovalBeenShownOnce = false;
        this.previousIsDisneyVisaCardDiscountApplied = false;
        return false;
    }

    private void fallbackPostSubmitInventoryRecoveryToBanner() {
        MobileOrderManager.PlaceOrderEvent placeOrderEvent = this.pendingInventoryRecoveryPlaceOrderEvent;
        resetPostSubmitInventoryRecoveryState();
        ((MvpPresenterImpl) this).view.hideLoader();
        ((MvpPresenterImpl) this).view.hideWhiteBackgroundLoader();
        if (placeOrderEvent != null) {
            displayGenericPlaceOrderFailureBanner(placeOrderEvent);
        }
    }

    private List<BasicCardDetails> findStoredValueCardOrNull(List<BasicCardDetails> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (BasicCardDetails basicCardDetails : list) {
            if (basicCardDetails.getCardType() == CardTypeEnum.GIFT_CARD || basicCardDetails.getCardType() == CardTypeEnum.REWARDS_CARD) {
                arrayList.add(basicCardDetails);
            }
        }
        return arrayList;
    }

    private String getDisneyVisaDisclaimerMessage() {
        if (this.session.getOrderTotal().isDisneyVisaEligible() && this.session.getOrderTotal().isDisneyVisaCardAffiliation() && !this.session.getOrderTotal().isDisneyVisaCardDiscountApplied()) {
            return this.mobileOrderCopyProvider.checkoutVisaNoSelectedDiscountRemainder(this.session.getFacilityType());
        }
        return null;
    }

    private String getErrorMessageFor(int i) {
        if (i == 101) {
            return this.mobileOrderCopyProvider.getOrderSummaryServicesError();
        }
        if (i == 102) {
            return this.mobileOrderCopyProvider.getOrderSummaryMissingParametersError();
        }
        if (i == 104) {
            return this.mobileOrderCopyProvider.getOrderSummaryInvalidParametersError();
        }
        if (i == 201) {
            return this.mobileOrderCopyProvider.getOrderSummaryCartValErrOrdersDisabledError();
        }
        if (i == 1005) {
            return this.mobileOrderCopyProvider.getOrderSummaryMooCouponReversalFailedError();
        }
        if (i == 1006) {
            return this.mobileOrderCopyProvider.getOrderSummaryMooCouponReversalFailedDuplicateOrderError();
        }
        switch (i) {
            case 106:
                return this.mobileOrderCopyProvider.getOrderSummaryInvalidOrderParametersError();
            case 107:
                return this.mobileOrderCopyProvider.getOrderSummaryServicesErrorRetryable();
            case 108:
                return this.mobileOrderCopyProvider.getOrderSummaryServicesUnavailableError();
            default:
                return this.mobileOrderCopyProvider.getOrderSummaryGenericError();
        }
    }

    private MobileOrderOrderSummaryEventRecorder.ReloadOrderTotalReason getInventoryReloadOrderTotalReason() {
        return this.inventoryCheckSource == InventoryCheckSource.POST_SUBMIT_RECOVERY ? MobileOrderOrderSummaryEventRecorder.ReloadOrderTotalReason.PostSubmitInventoryRecovery : MobileOrderOrderSummaryEventRecorder.ReloadOrderTotalReason.InventoryCheck;
    }

    private MobileOrderOrderSummaryEventRecorder.PaymentSheetError getNrEventPaymentSheetError(int i) {
        if (i != 1) {
            return i != 2 ? MobileOrderOrderSummaryEventRecorder.PaymentSheetError.Generic : MobileOrderOrderSummaryEventRecorder.PaymentSheetError.MissingHighTrust;
        }
        return MobileOrderOrderSummaryEventRecorder.PaymentSheetError.Forbidden;
    }

    private TotalWithPayments getOrderTotalForPaymentType(OrderTotal orderTotal, String str) {
        List<TotalWithPayments> totalsWithPayments = orderTotal.getTotalsWithPayments();
        if (CollectionUtils.isNullOrEmpty(totalsWithPayments)) {
            return null;
        }
        for (TotalWithPayments totalWithPayments : totalsWithPayments) {
            if (str.equals(totalWithPayments.getPaymentType())) {
                return totalWithPayments;
            }
        }
        return null;
    }

    private OrderTotalPromoDetails getPromotionDetails(String str, Map<String, UserPromoSelection> map) {
        UserPromoSelection userPromoSelection = map.get(str);
        return userPromoSelection != null ? userPromoSelection.getPromoDetails() : this.orderTotalDiscountMap.get(str);
    }

    private PromoCodesRecyclerModel getUpdatedPromoCodesRecyclerModel(String str) {
        PromoCodesRecyclerModel promoCodesRecyclerModel = this.reviewAndPurchaseViewModel.getPromotionsViewModelWrapper().getPromoCodesRecyclerModel();
        promoCodesRecyclerModel.setPromoCode(str);
        promoCodesRecyclerModel.enableUsePromoCodeForDisplay();
        return promoCodesRecyclerModel;
    }

    private UserPromoSelection getUserAddedPromotionByPromoCode(String str) {
        Map appliedPromotions = this.session.getPromotions().getAppliedPromotions();
        if (com.disney.wdpro.commons.utils.d.b(appliedPromotions)) {
            return null;
        }
        for (UserPromoSelection userPromoSelection : appliedPromotions.values()) {
            OrderTotalPromoDetails promoDetails = userPromoSelection.getPromoDetails();
            if (promoDetails != null && str.equals(promoDetails.getPromoCode())) {
                return userPromoSelection;
            }
        }
        return null;
    }

    private void handleInventoryRelatedSubmitFailure(MobileOrderManager.PlaceOrderEvent placeOrderEvent) {
        this.pendingInventoryRecoveryPlaceOrderEvent = placeOrderEvent;
        ((MvpPresenterImpl) this).view.hideErrorView();
        ((MvpPresenterImpl) this).view.displayWhiteBackgroundLoader();
        this.inventoryCheckSource = InventoryCheckSource.POST_SUBMIT_RECOVERY;
        callRejectOrderIfNeeded();
        this.inventoryCheck.invoke(InventoryCheckUseCase.Screen.PostSubmitRecovery);
    }

    private boolean hasDinePlan(CartEntryDinePlanInfo cartEntryDinePlanInfo) {
        return cartEntryDinePlanInfo != null;
    }

    private boolean isInvalidPromotion(OrderTotalPromoDetails orderTotalPromoDetails) {
        String errorCode = orderTotalPromoDetails.getErrorCode();
        return !y.b(errorCode) && "MONEYBALL-6".equals(errorCode);
    }

    private boolean isModifierCoveredByDinePlan(CartEntryDinePlanInfo cartEntryDinePlanInfo, OrderTotalLineItem orderTotalLineItem) {
        for (CartEntryModifierDinePlanInfo cartEntryModifierDinePlanInfo : cartEntryDinePlanInfo.getCartEntryModifierDinePlanInfoMap().values()) {
            if (cartEntryModifierDinePlanInfo.getParentItemSku() != null && cartEntryModifierDinePlanInfo.getParentItemSku().contains(orderTotalLineItem.getItemVNId()) && cartEntryModifierDinePlanInfo.isDiningPlanEligible()) {
                return true;
            }
        }
        return false;
    }

    private boolean isPaymentProcessNeeded() {
        return !this.session.isDinePlanOnly() && this.cardsProcessedResponse == null;
    }

    private boolean isSipAndSavorPassFacility() {
        SipAndSavorConfiguration sipAndSavorConfiguration = this.sipAndSavorConfigRepository.getSipAndSavorConfiguration();
        if (sipAndSavorConfiguration == null) {
            return false;
        }
        List facilities = sipAndSavorConfiguration.getFacilities();
        return !com.disney.wdpro.commons.utils.d.a(facilities) && facilities.contains(this.session.getFacility().getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInventoryCheck$3(String str) {
        this.session.getCart().removeCartEntry(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInventoryCheck$4(String str) {
        this.session.getCart().removeCartEntry(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAddPromoLoadersAndMockAPICall$0() {
        if (this.session.getOrderTotal() != null) {
            if (isViewAttached()) {
                ((MvpPresenterImpl) this).view.hidePromotionsLoader();
                ((MvpPresenterImpl) this).view.enableScreenNavigationActions();
            }
            processOrderTotalResponse(this.session.getOrderTotal());
        }
    }

    private void listIteratorAndTextVerifier(List<PackagingOption> list, Facility facility) {
        for (int i = 0; i < list.size(); i++) {
            PackagingOption packagingOption = list.get(i);
            String displayName = packagingOption.getDisplayName();
            String name = packagingOption.getName();
            String copy = packagingOption.getCopy();
            if (y.b(displayName) || y.b(copy)) {
                if (y.b(displayName)) {
                    this.oppCrashHelper.recordMobilePackagingOptionErrorEvent(DISPLAY_NAME, facility.getName(), this.session.getAppSessionId());
                }
                if (y.b(copy)) {
                    this.oppCrashHelper.recordMobilePackagingOptionErrorEvent(COPY, facility.getName(), this.session.getAppSessionId());
                }
            } else if (y.b(name)) {
                this.oppCrashHelper.recordMobilePackagingOptionErrorEvent(NAME, facility.getName(), this.session.getAppSessionId());
            } else {
                String selectedPackagingOption = this.session.getSelectedPackagingOption();
                boolean z = true;
                if ((selectedPackagingOption.isEmpty() && i == 0) || displayName.equals(selectedPackagingOption)) {
                    this.session.setSelectedPackagingOption(displayName);
                } else {
                    z = false;
                }
                this.oderPackagingOptionsMap.put(displayName, new SelectorItemModel(displayName, displayName, z, copy));
            }
        }
    }

    private void logAppErrors(ReviewAndPurchasePresenter.FailedCardProcessingEvent failedCardProcessingEvent) {
        String str;
        if (failedCardProcessingEvent.isUnSuccessStatusException()) {
            str = "paymentUnsuccessStatusError";
        } else {
            str = failedCardProcessingEvent.isSocketTimeOutException() ? "paymentTimeoutError" : "paymentUnknownError";
        }
        String str2 = str;
        OppCrashHelper oppCrashHelper = this.oppCrashHelper;
        Throwable throwable = failedCardProcessingEvent.getThrowable();
        OppSession oppSession = this.session;
        oppCrashHelper.recordPaymentErrorEvent(throwable, oppSession, RecyclerModelMapper.mapDomainFacilityToRecyclerModel(oppSession.getFacility(), this.oppTimeFormatter, this.session.getArrivalWindow(), createFacilityPickUpTimeCopyModel()), mapDomainCartEntriesToRecyclerModel(this.session.getCart()), str2);
    }

    private void logReloadOrderTotalBeginEvent(MobileOrderOrderSummaryEventRecorder.ReloadOrderTotalReason reloadOrderTotalReason) {
        this.reloadOrderTotalReason = reloadOrderTotalReason;
        this.eventRecorder.reloadOrderTotal(new MobileOrderOrderSummaryEventRecorder.ReloadOrderTotal.Begin(this.session.getFacility().getId(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly()), this.reloadOrderTotalReason));
    }

    private DinePlanSummaryRecyclerModel mapTotalPaymentSummaryRecyclerModel(OppSession oppSession, OrderTotal orderTotal) {
        DinePlanSummaryRecyclerModel.Builder builder = new DinePlanSummaryRecyclerModel.Builder();
        builder.setDinePlanSummaryTitle(this.mobileOrderCopyProvider.getOrderSummaryDinePlanTitle());
        if (orderTotal == null) {
            return builder.build();
        }
        Cart cart = oppSession.getCart();
        CartDinePlanInfo cartDinePlanInfo = cart.getCartDinePlanInfo();
        if (cartDinePlanInfo != null) {
            builder.setDinePlanCouponItem(DinePlanCardsModelUtils.buildDinePlanCouponItemList(cartDinePlanInfo.getEntitlementCostDetails()));
        }
        builder.setItemsTotal(cart.getTotalItemCount());
        TotalWithPayments orderTotalForPaymentType = getOrderTotalForPaymentType(orderTotal, "disney_app");
        if (orderTotalForPaymentType != null) {
            builder.setTax(orderTotalForPaymentType.getTaxAmountInCents());
            builder.setTotalPayment(orderTotalForPaymentType.getTotalAmountInCents());
        }
        builder.setTotalDiscountAmount(orderTotal.getDiscountAmountInCents());
        return builder.build();
    }

    private void navigateToCartForCartOptimization() {
        this.session.enablePendingCartOptimization();
        ((MvpPresenterImpl) this).view.navigateBackToCart();
    }

    private void onInventoryCheckAfterItemRemoved() {
        if (this.halfStackDialogModel != null) {
            if (this.session.getDinePlanStatus().hasDinePlan() && this.inventoryCheckSource != InventoryCheckSource.POST_SUBMIT_RECOVERY) {
                this.session.enablePendingCartOptimization();
            }
            ((MvpPresenterImpl) this).view.displayInventoryCheckDialog(this.halfStackDialogModel);
            this.confirmationScreenAnalyticsManager.trackStateUnavailableItems(this.halfStackDialogModel.getNumberOfItemsUnavailable(), this.session, this.halfStackDialogModel.getHeaderText(), this.halfStackDialogModel.getFullMessage());
            this.halfStackDialogModel = null;
        }
    }

    private void onPlaceOrderFailed() {
        if (isViewAttached()) {
            checkHighTrustStatus();
            ((MvpPresenterImpl) this).view.enableScreenNavigationActions();
        }
    }

    private void onPlaceOrderFailure(MobileOrderManager.PlaceOrderEvent placeOrderEvent) {
        String bookingId = placeOrderEvent.getBookingId();
        if (!y.b(bookingId)) {
            this.session.setBookingIdToCancel(bookingId);
        }
        MobileOrderOrderSummaryEventRecorder.SubmitOrderError submitOrderError = MobileOrderOrderSummaryEventRecorder.SubmitOrderError.SubmitOrderError;
        if (placeOrderEvent.isTimeout()) {
            submitOrderError = MobileOrderOrderSummaryEventRecorder.SubmitOrderError.Timeout;
            ((MvpPresenterImpl) this).view.showMyOrdersWithErrorMessage(this.mobileOrderCopyProvider.getOrderListErrorsBannerTimeout());
            this.oppCrashHelper.recordMobileRequestErrorEvent("placeOrderServiceTimeout", placeOrderEvent.getThrowable(), this.session.getAppSessionId());
        } else if (placeOrderEvent.isServerDownError()) {
            submitOrderError = MobileOrderOrderSummaryEventRecorder.SubmitOrderError.ServerDown;
            ((MvpPresenterImpl) this).view.displayErrorBanner(getErrorMessageFor(placeOrderEvent.getErrorCode()), placeOrderEvent.getErrorCode(), true, this.errorBannerListenerForPlaceOrder, this.mobileOrderCopyProvider.getOrderSummaryErrorsBannerTitle());
            this.oppCrashHelper.recordMobileRequestErrorEvent("placeOrderServiceDown", placeOrderEvent.getThrowable(), this.session.getAppSessionId());
        } else {
            this.oppCrashHelper.recordSubmitOrderErrorEvent(placeOrderEvent.getErrorMessage(), this.session);
            if (!isViewAttached()) {
                return;
            }
            if (shouldRecoverFromInventorySubmitFailure(placeOrderEvent)) {
                submitOrderError = MobileOrderOrderSummaryEventRecorder.SubmitOrderError.InventoryRecovery;
                handleInventoryRelatedSubmitFailure(placeOrderEvent);
            } else if (placeOrderEvent.isErrorCodeMaxBooking()) {
                submitOrderError = MobileOrderOrderSummaryEventRecorder.SubmitOrderError.MaxOrdersReached;
                ((MvpPresenterImpl) this).view.navigateToOrdersLimitReachedScreen();
            } else if (placeOrderEvent.isInsufficientCouponFailure()) {
                submitOrderError = MobileOrderOrderSummaryEventRecorder.SubmitOrderError.InsufficientCoupons;
                this.session.forceFetchDinePlan();
                ((MvpPresenterImpl) this).view.showEntitlementRedemptionError();
            } else if (placeOrderEvent.isCouponReversalFailed()) {
                submitOrderError = MobileOrderOrderSummaryEventRecorder.SubmitOrderError.CouponReversal;
                ((MvpPresenterImpl) this).view.displayErrorBanner(getErrorMessageFor(placeOrderEvent.getErrorCode()), placeOrderEvent.getErrorCode(), false, (ErrorBannerFragment.d) null, this.mobileOrderCopyProvider.getOrderSummaryErrorsBannerTitle());
            } else if (placeOrderEvent.isDuplicateOrderAndCouponReversalFailed()) {
                submitOrderError = MobileOrderOrderSummaryEventRecorder.SubmitOrderError.DuplicateOrderAndCouponReversal;
                ((MvpPresenterImpl) this).view.displayErrorBanner(getErrorMessageFor(placeOrderEvent.getErrorCode()), placeOrderEvent.getErrorCode(), false, (ErrorBannerFragment.d) null, this.mobileOrderCopyProvider.getOrderSummaryErrorsBannerTitle());
                updateFooterDisablePlaceOrder();
            } else if (placeOrderEvent.isDuplicateOrder()) {
                submitOrderError = MobileOrderOrderSummaryEventRecorder.SubmitOrderError.DuplicatedOrder;
                ((MvpPresenterImpl) this).view.showDuplicateOrderDetails(this.session.getCart().getOrderUuid());
            } else if (placeOrderEvent.isRecentOrder()) {
                submitOrderError = MobileOrderOrderSummaryEventRecorder.SubmitOrderError.RecentOrder;
                ((MvpPresenterImpl) this).view.displayErrorBanner(placeOrderEvent.getErrorMessage(), true, this.errorBannerListenerForPlaceOrder, this.mobileOrderCopyProvider.getOrderSummaryErrorsBannerTitle());
                onPlaceOrderFailed();
            } else if (placeOrderEvent.isRestaurantClosedError()) {
                submitOrderError = MobileOrderOrderSummaryEventRecorder.SubmitOrderError.RestaurantClosed;
                ((MvpPresenterImpl) this).view.displayRestaurantClosedError();
            } else if (placeOrderEvent.isGetSessionWithoutPaymentAuthorizationFailure()) {
                submitOrderError = MobileOrderOrderSummaryEventRecorder.SubmitOrderError.PaymentNotAuthorized;
                ((MvpPresenterImpl) this).view.displayErrorBanner(getErrorMessageFor(placeOrderEvent.getErrorCode()), placeOrderEvent.getErrorCode(), true, this.errorBannerListenerForPlaceOrder, this.mobileOrderCopyProvider.getOrderSummaryErrorsBannerTitle());
                onPlaceOrderFailed();
            } else if (placeOrderEvent.isArrivalWindowConsumedButPlaceOrderFailed()) {
                submitOrderError = MobileOrderOrderSummaryEventRecorder.SubmitOrderError.ArrivalWindowConsumedWithError;
                this.session.setBookingIdToCancel(placeOrderEvent.getBookingId());
                ((MvpPresenterImpl) this).view.displayErrorBanner(getErrorMessageFor(placeOrderEvent.getErrorCode()), placeOrderEvent.getErrorCode(), true, this.errorBannerListenerForPlaceOrder, this.mobileOrderCopyProvider.getOrderSummaryErrorsBannerTitle());
                onPlaceOrderFailed();
            } else {
                ((MvpPresenterImpl) this).view.displayErrorBanner(getErrorMessageFor(placeOrderEvent.getErrorCode()), placeOrderEvent.getErrorCode(), true, this.errorBannerListenerForPlaceOrder, this.mobileOrderCopyProvider.getOrderSummaryErrorsBannerTitle());
                onPlaceOrderFailed();
            }
        }
        this.eventRecorder.submitOrder(new MobileOrderOrderSummaryEventRecorder.SubmitOrder.Failure(hq.c.Failure, hq.e.ERROR, this.session.getFacility().getId(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly()), submitOrderError, placeOrderEvent.getErrorMessage(), Integer.valueOf(placeOrderEvent.getErrorCode()), z.a(placeOrderEvent.getThrowable())));
    }

    private void onPlaceOrderSuccess(MobileOrderManager.PlaceOrderEvent placeOrderEvent) {
        OppOrder oppOrder = (OppOrder) placeOrderEvent.getPayload();
        boolean zIsNowBrickSelected = this.session.isNowBrickSelected();
        trackWasabiPlacedOrder(oppOrder);
        this.oppAnalyticsHelper.trackConfirmation(oppOrder.getTotalPrice(), this.locationMonitor.c(false));
        this.confirmationScreenAnalyticsManager.trackStateConfirmation(this.session, oppOrder, this.basicCardDetailsList, this.oppTimeFormatter);
        this.eventRecorder.submitOrder(new MobileOrderOrderSummaryEventRecorder.SubmitOrder.Success(this.session.getFacility().getId(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly()), oppOrder.getId()));
        if (isViewAttached()) {
            this.session.clean();
            String strHasOppOrderMissingFields = OppVNOrderParsingValidations.hasOppOrderMissingFields(oppOrder);
            if (strHasOppOrderMissingFields != null) {
                this.vnParsingEventRecorder.parseOrder(new MobileOrderVnEventRecorder.ParseOrder.Failure(oppOrder.getFacilityId(), oppOrder.getId(), strHasOppOrderMissingFields));
                ((MvpPresenterImpl) this).view.showMissingFieldsError();
                ((MvpPresenterImpl) this).view.displayErrorBanner(this.mobileOrderCopyProvider.getOrderSummaryGenericErrorMessageLoadingInformation(), false, this.errorBannerListenerForPlaceOrder, this.mobileOrderCopyProvider.getOrderSummaryErrorsBannerTitle());
            } else {
                ((MvpPresenterImpl) this).view.showOrderDetails(oppOrder, zIsNowBrickSelected);
            }
        }
        OppOrderArrivalWindow oppOrderArrivalWindow = oppOrder.getOppOrderArrivalWindow();
        if (oppOrderArrivalWindow != null) {
            new OppArrivalWindowTimeInfo(oppOrderArrivalWindow.getStartDateTime(), oppOrderArrivalWindow.getEndDateTime(), oppOrderArrivalWindow.getEarlyGracePeriod(), oppOrderArrivalWindow.getLateGracePeriod());
        }
        this.locationMonitor.b(false);
    }

    private void organizeParametersAndSendErrorEvent(MobileOrderManager.OrderTotalEvent orderTotalEvent) {
        String conversationId = orderTotalEvent.getPayload() != null ? ((DineResponse) orderTotalEvent.getPayload()).getConversationId() : FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        OppCrashHelper oppCrashHelper = this.oppCrashHelper;
        Throwable throwable = orderTotalEvent.getThrowable();
        OppSession oppSession = this.session;
        oppCrashHelper.recordOrderTotalErrorEvent(throwable, oppSession, RecyclerModelMapper.mapDomainFacilityToRecyclerModel(oppSession.getFacility(), this.oppTimeFormatter, this.session.getArrivalWindow(), createFacilityPickUpTimeCopyModel()), mapDomainCartEntriesToRecyclerModel(this.session.getCart()), conversationId);
    }

    private void populateView(OppSession oppSession) {
        PromotionsViewModelWrapper promotionsViewModelWrapperBuild;
        AlcoholCheckRecyclerModel alcoholCheckRecyclerModel;
        Cart cart = oppSession.getCart();
        Facility facility = oppSession.getFacility();
        FacilityDetailRecyclerModel facilityDetailRecyclerModelMapDomainFacilityToDetailRecyclerModel = RecyclerModelMapper.mapDomainFacilityToDetailRecyclerModel(facility);
        FacilityPickUpTimeRecyclerModel facilityPickUpTimeRecyclerModelMapDomainFacilityToRecyclerModel = RecyclerModelMapper.mapDomainFacilityToRecyclerModel(facility, this.oppTimeFormatter, oppSession.getArrivalWindow(), createFacilityPickUpTimeCopyModel());
        x4.e<List<CartCardRecyclerModelWrapper>, List<CartCardRecyclerModelWrapper>> eVarMapDomainCartEntriesToRecyclerModel = mapDomainCartEntriesToRecyclerModel(cart);
        List<PromotionItemRecyclerModel> listBuildPromotionsAndDiscountsModels = Collections.EMPTY_LIST;
        if (oppSession.shouldShowPromos()) {
            this.promoCodesRecyclerModel = buildPromoCodesRecyclerModel();
            listBuildPromotionsAndDiscountsModels = buildPromotionsAndDiscountsModels(oppSession);
            promotionsViewModelWrapperBuild = new PromotionsViewModelWrapper.Builder().setPromotionsRecyclerModel(this.promoCodesRecyclerModel).setPromotionsLoaderRecyclerModel(PromotionsLoaderDA.ITEM).setPromotionItemRecyclerModelList(listBuildPromotionsAndDiscountsModels).setPromotionsLinkRecyclerModel(new CurrentPromotionsLinkDA.Model(this.isPromosEnabled, this.mobileOrderCopyProvider.getOrderSummaryCurrentPromotionsIcon(), this.mobileOrderCopyProvider.getOrderSummaryCurrentPromotionsLabel())).setDiscountsFaqLinkRecyclerModel(new DiscountsFaqLinkDA.Model(this.isPromosEnabled, this.mobileOrderCopyProvider.getOrderSummaryDiscountFaqIcon(), this.mobileOrderCopyProvider.getOrderSummaryDiscountFaqText())).build();
        } else {
            promotionsViewModelWrapperBuild = null;
        }
        DinePlanSummaryRecyclerModel dinePlanSummaryRecyclerModelMapTotalPaymentSummaryRecyclerModel = mapTotalPaymentSummaryRecyclerModel(oppSession, oppSession.getOrderTotal());
        String orderDetailPaymentSummaryTax = this.mobileOrderCopyProvider.getOrderDetailPaymentSummaryTax();
        String orderDetailPaymentSummarySubtotal = this.mobileOrderCopyProvider.getOrderDetailPaymentSummarySubtotal();
        if (facility.getFacilityMenu() != null && facility.getFacilityMenu().getSalesTaxIncludedAplicable()) {
            orderDetailPaymentSummaryTax = this.mobileOrderCopyProvider.getOrderDetailPaymentSummaryIncludedTax();
            orderDetailPaymentSummarySubtotal = this.mobileOrderCopyProvider.getOrderDetailPaymentSummaryPreTaxSubtotal();
        }
        this.orderSummaryBuilder = new OrderSummaryViewModelWrapper.Builder().setPaymentSummaryRecyclerModel(dinePlanSummaryRecyclerModelMapTotalPaymentSummaryRecyclerModel).setItemCountRecyclerModel(new ItemCountRecyclerModel(this.mobileOrderCopyProvider.buildOrderSummaryNumberOfItems(dinePlanSummaryRecyclerModelMapTotalPaymentSummaryRecyclerModel.getTotalNoOfItems()))).setTaxPriceModel(new BaseLabelAndPriceDA.Model(orderDetailPaymentSummaryTax, dinePlanSummaryRecyclerModelMapTotalPaymentSummaryRecyclerModel.getTaxAmount())).setPromotions(this.recyclerModelBuilder.buildPromotionsList(listBuildPromotionsAndDiscountsModels)).setPromotionsDivider(OppDividerDA.WHITE_16_DP).setSubtotalPriceModel(new BaseLabelAndPriceDA.Model(orderDetailPaymentSummarySubtotal, dinePlanSummaryRecyclerModelMapTotalPaymentSummaryRecyclerModel.getSubTotalAmount()));
        if (dinePlanSummaryRecyclerModelMapTotalPaymentSummaryRecyclerModel.hasDiscount()) {
            this.orderSummaryBuilder.setOriginalPriceRecyclerModel(new BaseLabelAndPriceDA.Model(this.mobileOrderCopyProvider.getOrderDetailPaymentSummaryOriginalPrice(), dinePlanSummaryRecyclerModelMapTotalPaymentSummaryRecyclerModel.getOriginalPrice()));
        }
        this.orderSummaryBuilder.setStoredValueCardModel(this.recyclerModelBuilder.buildStoredValueCardModel(this.storedValueCardDetails));
        this.orderSummaryBuilder.setTotalPaymentModel(buildTotalPaymentModel(this.storedValueCardDetails));
        boolean zCartHasAlcohol = cartHasAlcohol(cart);
        this.alcoholCheckState = zCartHasAlcohol ? this.alcoholCheckState : 0;
        if (zCartHasAlcohol) {
            alcoholCheckRecyclerModel = new AlcoholCheckRecyclerModel(this.alcoholCheckState == 1, this.mobileOrderCopyProvider.getOrderSummaryAlcoholCheckText());
        } else {
            alcoholCheckRecyclerModel = null;
        }
        Facility.FacilityType facilityType = facility.getFacilityType();
        this.reviewAndPurchaseViewModel = new ReviewAndPurchaseViewModel((List) eVarMapDomainCartEntriesToRecyclerModel.a, (List) eVarMapDomainCartEntriesToRecyclerModel.b, this.orderSummaryBuilder.build(), facilityDetailRecyclerModelMapDomainFacilityToDetailRecyclerModel, facilityPickUpTimeRecyclerModelMapDomainFacilityToRecyclerModel, promotionsViewModelWrapperBuild, alcoholCheckRecyclerModel, buildPackagingOptionsModel(facility), this.paymentFragmentDataWrapper, new VisaDiscountReminderModel(this.mobileOrderCopyProvider.checkoutVisaNoSelectedDiscountRemainder(facilityType)), new VisaBannerModel(this.mobileOrderCopyProvider.getCheckoutDisneyVisaBanner()), new VisaPaymentRemovalModel(this.mobileOrderCopyProvider.checkoutVisaUnSelectedDiscountRemovalReminder(facilityType)), displaySipAndSavorSection() ? new SipAndSavorRecyclerModel(this.mobileOrderCopyProvider.getSipAndSavorSectionHeader(), this.mobileOrderCopyProvider.getSipAndSavorSectionBody(), this.mobileOrderCopyProvider.getSipAndSavorSectionLinkText(), this.mobileOrderCopyProvider.getSipAndSavorSectionCtaText()) : null, new PaymentHeaderDA.Model(this.mobileOrderCopyProvider.getOrderSummaryPaymentMethodsHeader()), new ReviewAndPurchaseFooterRecyclerModel(this.mobileOrderCopyProvider.getOrderSummaryPurchaseCta()));
        this.oppAnalyticsHelper.endTimeTrackingAction();
        ((MvpPresenterImpl) this).view.displayReviewAndPurchaseDetails(this.reviewAndPurchaseViewModel);
        handleDisneyVisaDisclaimers();
        updateFooterEnablePlaceOrder();
    }

    private void postPaymentFragmentDataWrapper(String str) {
        OrderTotal orderTotal = this.session.getOrderTotal();
        if (orderTotal != null) {
            this.paymentFragmentDataWrapper = new PaymentFragmentDataWrapper(orderTotal.getAppSessionId(), OrderTotalExtKt.getNonNullAppClientId(orderTotal), OrderTotalExtKt.getNonNullAppHash(orderTotal), str, true, getNonDinePlanSubtotal());
            populateView(this.session);
        }
    }

    private void resetPostSubmitInventoryRecoveryState() {
        this.inventoryCheckSource = InventoryCheckSource.PRE_SUBMIT;
        this.pendingInventoryRecoveryPlaceOrderEvent = null;
    }

    private void restoreDisneyVisaDisclaimersState() {
        if (this.disneyVisaDiscountReminderOnDisplay) {
            ((MvpPresenterImpl) this).view.displayVisaReminder();
        }
        if (this.isVisaRemovalBannerVisible) {
            ((MvpPresenterImpl) this).view.displayVisaRemovalWarning();
        }
    }

    private void resumePostSubmitInventoryRecoveryIfNeeded() {
        if (this.inventoryCheckSource == InventoryCheckSource.POST_SUBMIT_RECOVERY && this.halfStackDialogModel != null && this.orderTotalRequestWrapper != null && isViewAttached()) {
            retryOrderTotal();
        }
    }

    private boolean shouldCartEntryConsiderPromotions(Cart cart, CartEntry cartEntry) {
        LineItemWrapper lineItemWrapper = this.orderTotalLineItemMap.get(Integer.valueOf(cartEntry.getItemTrackerId()));
        CartEntryDinePlanInfo cartEntryDinePlanInfo = cart.getCartEntryDinePlanInfo(cartEntry);
        if (lineItemWrapper == null || !lineItemWrapper.hasPromotions()) {
            return false;
        }
        return cartEntryDinePlanInfo == null || DinePlanCardsModelUtils.getModifiersTotalExtraPriceNotCovered(cartEntryDinePlanInfo) != 0;
    }

    private boolean shouldRecoverFromInventorySubmitFailure(MobileOrderManager.PlaceOrderEvent placeOrderEvent) {
        if (this.session.isInventoryCheckEnabled() || this.mobileOrderLiveConfigurations.isInventoryCheckEnabled()) {
            return ServiceErrorUtil.isInventoryRelatedSubmitFailure(placeOrderEvent.getErrorCode(), placeOrderEvent.getMooErrors());
        }
        return false;
    }

    private void showAddPromoLoadersAndMockAPICall() {
        ((MvpPresenterImpl) this).view.displayPromotionsLoader();
        ((MvpPresenterImpl) this).view.disableScreenForPromos(false);
        this.handler.postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.review.i
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showAddPromoLoadersAndMockAPICall$0();
            }
        }, 1500L);
    }

    private void showErrorBannerFailToProcessCard(String str) {
        if (isViewAttached()) {
            ((MvpPresenterImpl) this).view.showErrorBannerFailToProcessCard(str);
        }
    }

    private void showPaymentSheetError() {
        showPaymentSheetError(0);
    }

    private void submitOrder() {
        this.eventRecorder.submitOrder(new MobileOrderOrderSummaryEventRecorder.SubmitOrder.Begin(this.session.getFacility().getId(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly())));
        this.mobileOrderManager.placeOrder(this.session.getCart(), this.session.getDinePlanStatus().getDinePlan(), buildPlaceOrderParams(this.session));
    }

    private void trackReviewAndPurchaseState(String str) {
        this.confirmationScreenAnalyticsManager.trackStateReviewAndPurchase(this.session, str);
    }

    private void updateFooterDisablePlaceOrder() {
        ReviewAndPurchaseFooterRecyclerModel reviewAndPurchaseFooterRecyclerModel = this.reviewAndPurchaseViewModel.getReviewAndPurchaseFooterRecyclerModel();
        reviewAndPurchaseFooterRecyclerModel.setEnabled(false);
        ((MvpPresenterImpl) this).view.updateFooterView(reviewAndPurchaseFooterRecyclerModel);
    }

    private void updateFooterEnablePlaceOrder() {
        ReviewAndPurchaseViewModel reviewAndPurchaseViewModel = this.reviewAndPurchaseViewModel;
        if (reviewAndPurchaseViewModel != null) {
            ReviewAndPurchaseFooterRecyclerModel reviewAndPurchaseFooterRecyclerModel = reviewAndPurchaseViewModel.getReviewAndPurchaseFooterRecyclerModel();
            reviewAndPurchaseFooterRecyclerModel.setEnabled(shouldEnablePlaceOrder());
            ((MvpPresenterImpl) this).view.updateFooterView(reviewAndPurchaseFooterRecyclerModel);
        }
    }

    private void updatePromotions(OrderTotal orderTotal) {
        if (this.session.getFeatureToggle().isDiscountAndPromoEnabled()) {
            this.orderTotalDiscountMap = new LinkedHashMap();
            this.orderTotalLineItemMap = new LinkedHashMap();
            List<OrderTotalPromoDetails> filteredPromotionList = OrderTotalRequestUtilsKt.getFilteredPromotionList(orderTotal.getPromotions());
            if (CollectionUtils.isNullOrEmpty(filteredPromotionList)) {
                return;
            }
            Promotions promotions = this.session.getPromotions();
            boolean zA = com.disney.wdpro.commons.utils.d.a(promotions.getDiscountIdsList());
            ArrayList arrayList = zA ? new ArrayList() : null;
            Map appliedPromotions = promotions.getAppliedPromotions();
            for (OrderTotalPromoDetails orderTotalPromoDetails : filteredPromotionList) {
                String id = orderTotalPromoDetails.getId();
                if (PromotionsExtKt.isDiscount(orderTotalPromoDetails)) {
                    this.orderTotalDiscountMap.put(id, orderTotalPromoDetails);
                    if (zA) {
                        arrayList.add(id);
                    }
                } else {
                    UserPromoSelection userPromoSelection = (UserPromoSelection) appliedPromotions.get(id);
                    if (orderTotalPromoDetails.isNewPromotion()) {
                        this.session.getPromotions().setApplyingPromoCode((String) null);
                        if (isInvalidPromotion(orderTotalPromoDetails)) {
                            this.oppAnalyticsHelper.trackActionInputInvalidPromoCode(orderTotalPromoDetails.getPromoCode());
                        } else if (userPromoSelection != null) {
                            userPromoSelection.setPromoDetails(orderTotalPromoDetails);
                            userPromoSelection.setSelected(true);
                        } else {
                            appliedPromotions.put(id, new UserPromoSelection(orderTotalPromoDetails, true));
                        }
                    } else if (userPromoSelection != null) {
                        userPromoSelection.setPromoDetails(orderTotalPromoDetails);
                    }
                }
            }
            int i = 0;
            for (OrderTotalLineItem orderTotalLineItem : orderTotal.getLineItems()) {
                int itemTrackerId = orderTotalLineItem.getItemTrackerId();
                if (itemTrackerId == 0) {
                    LineItemWrapper lineItemWrapper = this.orderTotalLineItemMap.get(Integer.valueOf(i));
                    if (lineItemWrapper != null) {
                        lineItemWrapper.getModifierLineItemList().add(orderTotalLineItem);
                    }
                } else {
                    this.orderTotalLineItemMap.put(Integer.valueOf(itemTrackerId), new LineItemWrapper(orderTotalLineItem));
                    i = itemTrackerId;
                }
            }
            if (zA) {
                promotions.setDiscountIdsList(arrayList);
            }
        }
    }

    protected void addPromotionsToCartCardWrapperBuilder(CartCardRecyclerModelWrapper.Builder builder, LineItemWrapper lineItemWrapper, Map<String, UserPromoSelection> map, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List promotions = lineItemWrapper.getParentLineItem().getPromotions();
        if (!z && !CollectionUtils.isNullOrEmpty(promotions)) {
            Iterator it = ((List) promotions.stream().filter(new Predicate() { // from class: com.disney.wdpro.opp.dine.review.m
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ReviewAndPurchasePresenterImpl.c((OppMooOrderLineItemPromotion) obj);
                }
            }).sorted(new Comparator() { // from class: com.disney.wdpro.opp.dine.review.n
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ((OppMooOrderLineItemPromotion) obj).getId().compareTo(((OppMooOrderLineItemPromotion) obj2).getId());
                }
            }).collect(Collectors.toList())).iterator();
            while (it.hasNext()) {
                addOrUpdatePromoRecyclerModelMap((OppMooOrderLineItemPromotion) it.next(), linkedHashMap, map);
            }
        }
        Iterator<OrderTotalLineItem> it2 = lineItemWrapper.getModifierLineItemList().iterator();
        while (it2.hasNext()) {
            List promotions2 = it2.next().getPromotions();
            if (!CollectionUtils.isNullOrEmpty(promotions2)) {
                Iterator it3 = promotions2.iterator();
                while (it3.hasNext()) {
                    addOrUpdatePromoRecyclerModelMap((OppMooOrderLineItemPromotion) it3.next(), linkedHashMap, map);
                }
            }
        }
        for (PromoLineItemRecyclerModel promoLineItemRecyclerModel : linkedHashMap.values()) {
            if (promoLineItemRecyclerModel.getDiscountAmount() != 0) {
                builder.addPromoItemRecyclerModel(promoLineItemRecyclerModel);
            }
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void applyPromoCode(String str, MobileOrderOrderSummaryEventRecorder.ReloadOrderTotalReason reloadOrderTotalReason) {
        this.reloadOrderTotalReason = reloadOrderTotalReason;
        if (y.b(str)) {
            return;
        }
        this.newPromoCode = str;
        UserPromoSelection userAddedPromotionByPromoCode = getUserAddedPromotionByPromoCode(str);
        if (userAddedPromotionByPromoCode != null && userAddedPromotionByPromoCode.isSelected()) {
            showAddPromoLoadersAndMockAPICall();
            return;
        }
        this.session.getPromotions().setApplyingPromoCode(str);
        ((MvpPresenterImpl) this).view.displayPromotionsLoader();
        ((MvpPresenterImpl) this).view.disableScreenForPromos(false);
        callOrderTotalApiWithNewPromoCode(str);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    PackagingOptionsRecyclerModel buildPackagingOptionsModel(Facility facility) {
        String str;
        String displayText;
        String str2;
        String copyText;
        if (facility == null || facility.getFacilityMenu() == null) {
            return null;
        }
        List<PackagingOption> packagingOptions = facility.getFacilityMenu().getPackagingOptions();
        if (CollectionUtils.isNullOrEmpty(packagingOptions)) {
            return null;
        }
        List<SelectorItemModel> listBuildSelectorItemModelFromPackagingOption = buildSelectorItemModelFromPackagingOption(packagingOptions, facility);
        if (CollectionUtils.isNullOrEmpty(listBuildSelectorItemModelFromPackagingOption)) {
            return null;
        }
        if (listBuildSelectorItemModelFromPackagingOption.size() != 1) {
            SelectorItemModel selectorItemModel = this.oderPackagingOptionsMap.get(this.session.getSelectedPackagingOption());
            if (selectorItemModel != null) {
                displayText = selectorItemModel.getDisplayText();
            } else {
                str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            if (!listBuildSelectorItemModelFromPackagingOption.isEmpty() || (copyText = listBuildSelectorItemModelFromPackagingOption.get(0).getCopyText()) == null) {
                str2 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            } else {
                str2 = copyText;
            }
            return new PackagingOptionsRecyclerModel(str2, str, this.mobileOrderLiveConfigurations.isMobileOrderPackagingOptionsExpanded(), listBuildSelectorItemModelFromPackagingOption, false);
        }
        displayText = listBuildSelectorItemModelFromPackagingOption.get(0).getDisplayText();
        this.session.setSelectedPackagingOption(displayText);
        str = displayText;
        if (listBuildSelectorItemModelFromPackagingOption.isEmpty()) {
            str2 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        } else {
            str2 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        return new PackagingOptionsRecyclerModel(str2, str, this.mobileOrderLiveConfigurations.isMobileOrderPackagingOptionsExpanded(), listBuildSelectorItemModelFromPackagingOption, false);
    }

    PlaceOrderInfoWrapper buildPlaceOrderParams(OppSession oppSession) {
        PlaceOrderInfoWrapper.Builder builder = new PlaceOrderInfoWrapper.Builder();
        Profile profile = oppSession.getProfile();
        if (profile != null) {
            PlaceOrderGuestInfoWrapper.Builder email = new PlaceOrderGuestInfoWrapper.Builder().setEmail(profile.getEmail());
            PersonName name = profile.getName();
            if (name != null) {
                email.setFirstName((String) name.getFirstName().g(FetchHomeLocationsUseCaseImpl.EMPTY_STRING)).setLastName((String) name.getLastName().g(FetchHomeLocationsUseCaseImpl.EMPTY_STRING));
            }
            builder.setGuestInfo(email.build());
        }
        builder.setOrderTotal(oppSession.getOrderTotal()).setAppSessionId(oppSession.getOrderTotal().getAppSessionId());
        String selectedPackagingOption = oppSession.getSelectedPackagingOption();
        if (!y.b(selectedPackagingOption)) {
            builder.setOrderPackagingOption(selectedPackagingOption);
        }
        if (oppSession.getFeatureToggle().isATWEnabled()) {
            ArrivalWindow arrivalWindow = oppSession.getArrivalWindow();
            builder.setArrivalWindowOfferId(arrivalWindow.getOfferId()).setArrivalWindowStartTime(arrivalWindow.getOfferStartTime(this.oppTimeFormatter));
        }
        Facility facility = oppSession.getFacility();
        if (facility != null && facility.getFacilityMenu() != null) {
            builder.setTaxInclusive(facility.getFacilityMenu().getSalesTaxIncludedAplicable());
        }
        builder.setPaymentTypes(oppSession.getPaymentTypes());
        return builder.build();
    }

    List<SelectorItemModel> buildSelectorItemModelFromPackagingOption(List<PackagingOption> list, Facility facility) {
        if (CollectionUtils.isNullOrEmpty(list)) {
            return new ArrayList(0);
        }
        this.oderPackagingOptionsMap = new LinkedHashMap(list.size());
        listIteratorAndTextVerifier(list, facility);
        return new ArrayList(this.oderPackagingOptionsMap.values());
    }

    void callRejectOrderIfNeeded() {
        if (this.needsToRejectOrder) {
            callRejectOrderApi();
        }
    }

    boolean cartHasAlcohol(Cart cart) {
        Iterator it = cart.getCartEntryList().iterator();
        while (it.hasNext()) {
            if (cartEntryHasAlcohol((CartEntry) it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void fetchOrderDetails(OppSession oppSession) {
        this.session = oppSession;
        fetchOrderDetails();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public int getNonDinePlanSubtotal() {
        TotalWithPayments orderTotalForPaymentType = getOrderTotalForPaymentType(this.session.getOrderTotal(), "disney_app");
        if (orderTotalForPaymentType != null) {
            return orderTotalForPaymentType.getTotalAmountInCents();
        }
        return 0;
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public x getTimeReference() {
        return this.time;
    }

    int getTotalAmountAfterDiscountForCartEntry(CartEntryDinePlanInfo cartEntryDinePlanInfo, LineItemWrapper lineItemWrapper) {
        if (!hasDinePlan(cartEntryDinePlanInfo)) {
            return lineItemWrapper.getParentLineItem().getTotalProductAmountAfterDiscountsInCents();
        }
        List<OrderTotalLineItem> modifierLineItemList = lineItemWrapper.getModifierLineItemList();
        int totalAmountInCents = 0;
        if (!com.disney.wdpro.commons.utils.d.a(modifierLineItemList)) {
            for (OrderTotalLineItem orderTotalLineItem : modifierLineItemList) {
                if (!isModifierCoveredByDinePlan(cartEntryDinePlanInfo, orderTotalLineItem)) {
                    totalAmountInCents += orderTotalLineItem.getTotalAmountInCents() - orderTotalLineItem.getTaxAmountInCents();
                }
            }
        }
        return totalAmountInCents;
    }

    protected void handleDisneyVisaDisclaimers() {
        if (this.paymentSheetSessionLoaded) {
            boolean zDisplayVisaRemovalPreconditions = displayVisaRemovalPreconditions();
            this.isVisaRemovalBannerVisible = zDisplayVisaRemovalPreconditions;
            if (zDisplayVisaRemovalPreconditions) {
                this.hasVisaRemovalBeenShownOnce = true;
                ((MvpPresenterImpl) this).view.displayVisaRemovalWarning();
            }
            boolean zDisplayDisneyVisaReminderPreconditions = displayDisneyVisaReminderPreconditions(this.isVisaRemovalBannerVisible);
            this.disneyVisaDiscountReminderOnDisplay = zDisplayDisneyVisaReminderPreconditions;
            if (zDisplayDisneyVisaReminderPreconditions) {
                this.disneyVisaDiscountReminderDisplayed = true;
                ((MvpPresenterImpl) this).view.displayVisaReminder();
            }
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void inventoryCheck() {
        this.inventoryCheck.invoke(InventoryCheckUseCase.Screen.OrderSummary);
    }

    x4.e<List<CartCardRecyclerModelWrapper>, List<CartCardRecyclerModelWrapper>> mapDomainCartEntriesToRecyclerModel(Cart cart) {
        int totalAmountAfterDiscountForCartEntry;
        boolean z;
        Collection<CartEntry> cartEntryList = cart.getCartEntryList();
        ArrayList arrayListI = n1.i();
        ArrayList arrayListI2 = n1.i();
        x4.e<List<CartCardRecyclerModelWrapper>, List<CartCardRecyclerModelWrapper>> eVar = new x4.e<>(arrayListI, arrayListI2);
        if (CollectionUtils.isNullOrEmpty(cartEntryList)) {
            return eVar;
        }
        CartCardCopyModel cartCardCopyModelFromCopyProvider = DinePlanCardsModelUtils.getCartCardCopyModelFromCopyProvider(this.mobileOrderCopyProvider);
        for (CartEntry cartEntry : cartEntryList) {
            CartCardRecyclerModelWrapper.Builder builderBuildCartCardRecyclerModel = DinePlanCardsModelUtils.buildCartCardRecyclerModel(cartEntry, cart, cartCardCopyModelFromCopyProvider);
            if (this.session.getFeatureToggle().isDiscountAndPromoEnabled() && shouldCartEntryConsiderPromotions(cart, cartEntry)) {
                LineItemWrapper lineItemWrapper = this.orderTotalLineItemMap.get(Integer.valueOf(cartEntry.getItemTrackerId()));
                Map<String, UserPromoSelection> appliedPromotions = this.session.getPromotions().getAppliedPromotions();
                CartEntryDinePlanInfo cartEntryDinePlanInfo = cart.getCartEntryDinePlanInfo(cartEntry);
                addPromotionsToCartCardWrapperBuilder(builderBuildCartCardRecyclerModel, lineItemWrapper, appliedPromotions, hasDinePlan(cartEntryDinePlanInfo));
                totalAmountAfterDiscountForCartEntry = getTotalAmountAfterDiscountForCartEntry(cartEntryDinePlanInfo, lineItemWrapper);
                z = true;
            } else {
                totalAmountAfterDiscountForCartEntry = -1;
                z = false;
            }
            int i = totalAmountAfterDiscountForCartEntry;
            Cart cart2 = cart;
            CartItemFooterRecyclerModel cartItemFooterRecyclerModelBuildCartItemFooterRecyclerModel = DinePlanCardsModelUtils.buildCartItemFooterRecyclerModel(cart2, cartEntry, z, i, false, cartCardCopyModelFromCopyProvider.getDdpCartItemFooterCopyModel());
            builderBuildCartCardRecyclerModel.setFooterRecyclerModel(cartItemFooterRecyclerModelBuildCartItemFooterRecyclerModel);
            if (cartItemFooterRecyclerModelBuildCartItemFooterRecyclerModel instanceof CartItemFooterIncludedWithMealsRecyclerModel) {
                arrayListI2.add(builderBuildCartCardRecyclerModel.build());
            } else {
                arrayListI.add(builderBuildCartCardRecyclerModel.build());
            }
            cart = cart2;
        }
        Collections.sort(arrayListI);
        return eVar;
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void navigateBackToCartIfNeededAfterInventoryCheck() {
        if (this.session.getDinePlanStatus().isAccepted()) {
            navigateToCartForCartOptimization();
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onAlcoholCheckChanged(boolean z) {
        if (z) {
            this.alcoholCheckState = 1;
            updateFooterEnablePlaceOrder();
        } else {
            this.alcoholCheckState = 2;
            updateFooterDisablePlaceOrder();
        }
    }

    @Subscribe
    public void onAppliedAmountChange(ReviewAndPurchasePresenter.AppliedAmountChangeEvent appliedAmountChangeEvent) {
        OrderSummaryViewModelWrapper.Builder builderUpdateStoreValueCardModel = this.recyclerModelBuilder.updateStoreValueCardModel(this.orderSummaryBuilder, this.reviewAndPurchaseViewModel.getOrderSummaryViewModelWrapper().getStoredValueCardModel(), this.currentReadyToProcessDataWrapper.getCardDetailsList(), (DisplayCard) appliedAmountChangeEvent.getPayload());
        if (builderUpdateStoreValueCardModel != null) {
            this.orderSummaryBuilder = builderUpdateStoreValueCardModel;
            this.reviewAndPurchaseViewModel.setOrderSummaryViewModelWrapper(builderUpdateStoreValueCardModel.build());
            ((MvpPresenterImpl) this).view.updateReviewAndPurchaseDetails(this.reviewAndPurchaseViewModel);
            restoreDisneyVisaDisclaimersState();
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onApplySipAndSavorCardClick() {
        this.oppAnalyticsHelper.trackActionSipAndSavorApply(this.session.getFacility());
        ((MvpPresenterImpl) this).view.launchOnAddSipAndSavorCardFlow();
    }

    @Subscribe
    public void onAuthTokenEvent(MobileOrderManager.AuthTokenEvent authTokenEvent) {
        if (!authTokenEvent.isSuccess()) {
            showPaymentSheetError();
        } else if (!authTokenEvent.isDpayHighTrustError()) {
            postPaymentFragmentDataWrapper((String) authTokenEvent.getPayload());
        } else {
            this.paymentFragmentDataWrapper.setAuthToken((String) authTokenEvent.getPayload());
            ((MvpPresenterImpl) this).view.reloadPaymentFragment(this.paymentFragmentDataWrapper);
        }
    }

    @Subscribe
    public void onBackPressedEvent(OppDineActivityPresenter.BackPressedEvent backPressedEvent) {
        callRejectOrderIfNeeded();
    }

    @Subscribe
    public void onCanUseNavLink(ReviewAndPurchasePresenter.CanUseNavLinkEvent canUseNavLinkEvent) {
        this.sipAndSavorSectionAvailable = ((CanUseNavLinkDataWrapper) canUseNavLinkEvent.getPayload()).getAvailable() && ((CanUseNavLinkDataWrapper) canUseNavLinkEvent.getPayload()).getCardTypeEnum() == CardTypeEnum.GIFT_CARD;
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onCurrentPromotionsLinkClick() {
        this.oppAnalyticsHelper.trackActionSeeCurrentPromotions(this.session.getFacility());
        ((MvpPresenterImpl) this).view.showCurrentPromotions();
    }

    public void onDestroy() {
        super/*com.disney.wdpro.opp.dine.common.MvpPresenterImpl*/.onDestroy();
        this.oppAnalyticsHelper.endTimeTrackingAction();
        this.oppTrustDefenderManager.tidyUp();
    }

    @Subscribe
    public void onDinePlanApplicabilityResult(DinePlanApplicabilityEvent dinePlanApplicabilityEvent) {
        DinePlanApplicabilityWrapper dinePlanApplicabilityWrapper = (DinePlanApplicabilityWrapper) dinePlanApplicabilityEvent.getPayload();
        if (dinePlanApplicabilityWrapper == null || dinePlanApplicabilityWrapper.getErrorModel() != null) {
            fallbackPostSubmitInventoryRecoveryToBanner();
        } else {
            callOrderTotal(OrderTotalRequestUtilsKt.createRequestWrapper(this.session, this.time, this.authenticationManager, this.oppTrustDefenderManager, this.mobileOrderLiveConfigurations, this.isPaymentReady));
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onDiscountsFaqLinkClick() {
        if (y.b(this.oppConfiguration.getPromotionsAndDiscountsFaqUrl())) {
            return;
        }
        ((MvpPresenterImpl) this).view.navigateToDiscountFaq(this.mobileOrderCopyProvider.getOrderSummaryDiscountFaqText(), this.oppConfiguration.getPromotionsAndDiscountsFaqUrl());
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onDismissInventoryCheckDialog(int i, boolean z) {
        this.confirmationScreenAnalyticsManager.trackOnDismissUnavailableItemsDialog(z, i, this.session);
        if (this.inventoryCheckSource == InventoryCheckSource.POST_SUBMIT_RECOVERY && z) {
            resetPostSubmitInventoryRecoveryState();
        }
    }

    @Subscribe
    public void onDisplayLoader(ReviewAndPurchasePresenter.DisplayLoaderEvent displayLoaderEvent) {
        if (isViewAttached()) {
            ((MvpPresenterImpl) this).view.displayWhiteBackgroundLoader();
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onExpandableSelectorButtonClicked(String str) {
        SelectorItemModel selectorItemModel = this.oderPackagingOptionsMap.get(str);
        if (selectorItemModel == null) {
            return;
        }
        this.session.setSelectedPackagingOption(selectorItemModel.getId());
        ArrayList arrayList = new ArrayList(this.oderPackagingOptionsMap.values());
        for (int i = 0; i < arrayList.size(); i++) {
            SelectorItemModel selectorItemModel2 = (SelectorItemModel) arrayList.get(i);
            selectorItemModel2.setSelected(selectorItemModel2.getId().equals(str));
        }
        PackagingOptionsRecyclerModel packagingOptionsRecyclerModel = this.reviewAndPurchaseViewModel.getPackagingOptionsRecyclerModel();
        packagingOptionsRecyclerModel.isExpanded = false;
        packagingOptionsRecyclerModel.shouldAnnounceSectionForAccessibility = true;
        packagingOptionsRecyclerModel.currentSelection = selectorItemModel.getDisplayText();
        packagingOptionsRecyclerModel.items = arrayList;
        this.oppAnalyticsHelper.trackActionSelectPackagingOption(this.session);
        ((MvpPresenterImpl) this).view.updatePackagingOptions(packagingOptionsRecyclerModel);
    }

    @Subscribe
    public void onFailedCardProcessing(ReviewAndPurchasePresenter.FailedCardProcessingEvent failedCardProcessingEvent) {
        if (isViewAttached()) {
            this.processingCards = false;
            CardsProcessedResponse cardsProcessedResponse = (CardsProcessedResponse) failedCardProcessingEvent.getPayload();
            AlertData alertMessageAndTitle = CardsProcessedResponseExtKt.getAlertMessageAndTitle(cardsProcessedResponse, this.mobileOrderCopyProvider.getOrderSummaryCardsProcessingError());
            String message = alertMessageAndTitle.getMessage();
            ((MvpPresenterImpl) this).view.hideLoader();
            ((MvpPresenterImpl) this).view.enableScreenNavigationActions();
            this.eventRecorder.authorizePayment(new MobileOrderOrderSummaryEventRecorder.AuthorizePayment.Failure(this.session.getFacility().getId(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly()), ProcessedCardsUtils.toMapBreadcrumbToJson(cardsProcessedResponse.getProcessedCards()), failedCardProcessingEvent.getThrowable(), message));
            showErrorBannerFailToProcessCard(message);
            logAppErrors(failedCardProcessingEvent);
            disablePromoSection();
            if (CardsProcessedResponseExtKt.storeValueCardFailure(cardsProcessedResponse)) {
                trackReviewAndPurchaseState(alertMessageAndTitle.getMessage(), alertMessageAndTitle.getTitle());
            }
            this.oppAnalyticsHelper.endTimeTrackingAction();
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onGoToMyOrderClick() {
        ((MvpPresenterImpl) this).view.enableBackButtonAndGoToMyOrder();
    }

    @Subscribe
    public void onInactivityTimerEvent(OppDineActivityPresenter.InactivityTimerOverEvent inactivityTimerOverEvent) {
        callRejectOrderIfNeeded();
    }

    @Subscribe
    public void onInventoryCheck(InventoryCheckUseCase.InventoryCheckEvent inventoryCheckEvent) {
        this.halfStackDialogModel = null;
        InventoryCheckWrapper inventoryCheckWrapper = (InventoryCheckWrapper) inventoryCheckEvent.getPayload();
        if (inventoryCheckWrapper.getThrowable() != null && this.inventoryCheckSource == InventoryCheckSource.POST_SUBMIT_RECOVERY) {
            fallbackPostSubmitInventoryRecoveryToBanner();
            return;
        }
        MobileOrderInventoryCheckDialogModel halfStackDialogModel = inventoryCheckWrapper.getHalfStackDialogModel();
        if (halfStackDialogModel == null) {
            if (this.inventoryCheckSource == InventoryCheckSource.POST_SUBMIT_RECOVERY) {
                fallbackPostSubmitInventoryRecoveryToBanner();
                return;
            } else {
                placeOrder(buildPlaceOrderArguments());
                return;
            }
        }
        if (inventoryCheckWrapper.getItemsUnavailable().size() == this.session.getCart().getCartEntryList().size()) {
            if (this.inventoryCheckSource != InventoryCheckSource.POST_SUBMIT_RECOVERY) {
                this.session.setInventoryCheckAllItemsUnavailable();
                ((MvpPresenterImpl) this).view.navigateBackToCart();
                return;
            }
            inventoryCheckWrapper.getItemsUnavailable().forEach(new Consumer() { // from class: com.disney.wdpro.opp.dine.review.j
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.lambda$onInventoryCheck$3((String) obj);
                }
            });
            resetPostSubmitInventoryRecoveryState();
            ((MvpPresenterImpl) this).view.hideLoader();
            ((MvpPresenterImpl) this).view.hideWhiteBackgroundLoader();
            this.session.setInventoryCheckAllItemsUnavailable();
            ((MvpPresenterImpl) this).view.navigateBackToCart();
            return;
        }
        inventoryCheckWrapper.getItemsUnavailable().forEach(new Consumer() { // from class: com.disney.wdpro.opp.dine.review.k
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.lambda$onInventoryCheck$4((String) obj);
            }
        });
        this.halfStackDialogModel = halfStackDialogModel;
        logReloadOrderTotalBeginEvent(getInventoryReloadOrderTotalReason());
        if (!this.session.getDinePlanStatus().isAccepted()) {
            callOrderTotal(OrderTotalRequestUtilsKt.createRequestWrapper(this.session, this.time, this.authenticationManager, this.oppTrustDefenderManager, this.mobileOrderLiveConfigurations, this.isPaymentReady));
        } else if (this.inventoryCheckSource == InventoryCheckSource.POST_SUBMIT_RECOVERY) {
            this.dinePlanApplicabilityAsyncInvoker.invoke();
        } else {
            onInventoryCheckAfterItemRemoved();
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onInventoryCheckGoBack() {
        resetPostSubmitInventoryRecoveryState();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onLearnMoreLinkClick() {
        this.oppAnalyticsHelper.trackActionSipAndSavorLearnMore();
        ((MvpPresenterImpl) this).view.showSipAndSavorLearnMore();
    }

    @Subscribe
    public void onLockTotalPrice(ReviewAndPurchasePresenter.LockTotalPriceEvent lockTotalPriceEvent) {
        if (isViewAttached()) {
            boolean zCanModifyAmount = lockTotalPriceEvent.canModifyAmount();
            this.canModifyAmount = zCanModifyAmount;
            if (zCanModifyAmount) {
                return;
            }
            this.needsToRejectOrder = true;
            this.isPromosEnabled = false;
            disablePromoSection();
        }
    }

    @Subscribe
    public void onLogPaymentAuthEvent(ReviewAndPurchasePresenter.LogPaymentAuthEvent logPaymentAuthEvent) {
        this.oppCrashHelper.recordPaymentAuthorizationErrorEvent(this.session);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onLoginCanceled() {
        this.eventRecorder.login(new MobileOrderOrderSummaryEventRecorder.Login.Failure(this.session.getFacilityIdIfNotNull(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly()), new Throwable("Login canceled by user during payment sheet initialization retry")));
        showPaymentSheetError();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onLoginFailure() {
        this.eventRecorder.login(new MobileOrderOrderSummaryEventRecorder.Login.Failure(this.session.getFacilityIdIfNotNull(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly()), new Throwable("Login failed during payment sheet initialization retry")));
        showPaymentSheetError();
    }

    @Subscribe
    public void onLoginResult(ProfileManager.LoginDataEvent loginDataEvent) {
        if (isViewAttached()) {
            if (loginDataEvent.isSuccess()) {
                this.eventRecorder.login(new MobileOrderOrderSummaryEventRecorder.Login.Success(this.session.getFacility().getId(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly())));
            } else {
                this.eventRecorder.login(new MobileOrderOrderSummaryEventRecorder.Login.Failure(this.session.getFacility().getId(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly()), loginDataEvent.getThrowable()));
            }
            if (this.session.getOrderTotal() == null) {
                fetchOrderDetails();
            }
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onLoginSuccess() {
        this.eventRecorder.login(new MobileOrderOrderSummaryEventRecorder.Login.Success(this.session.getFacilityIdIfNotNull(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly())));
        ((MvpPresenterImpl) this).view.displayWhiteBackgroundLoader();
        this.mobileOrderManager.getAuthToken(true);
    }

    @Subscribe
    public void onOrderPlaced(MobileOrderManager.PlaceOrderEvent placeOrderEvent) {
        if (isViewAttached() && this.reviewAndPurchaseViewModel != null) {
            ((MvpPresenterImpl) this).view.enableScreenNavigationActions();
        }
        if (placeOrderEvent.isSuccess()) {
            onPlaceOrderSuccess(placeOrderEvent);
        } else {
            onPlaceOrderFailure(placeOrderEvent);
        }
        this.oppAnalyticsHelper.endTimeTrackingAction();
    }

    @Subscribe
    public void onOrderTotal(MobileOrderManager.OrderTotalEvent orderTotalEvent) {
        if (isViewAttached()) {
            if (orderTotalEvent.isSuccess()) {
                this.orderTotalRequestWrapper = null;
                OrderTotal orderTotal = (OrderTotal) ((DineResponse) orderTotalEvent.getPayload()).getModel();
                String appSessionId = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                String appSessionId2 = orderTotal != null ? orderTotal.getAppSessionId() : FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                OrderTotal orderTotal2 = this.session.getOrderTotal();
                if (orderTotal2 != null) {
                    appSessionId = orderTotal2.getAppSessionId();
                }
                if (this.paymentFragmentDataWrapper == null || appSessionId2.equals(appSessionId)) {
                    processOrderTotalResponse(orderTotal);
                } else {
                    if (this.inventoryCheckSource != InventoryCheckSource.POST_SUBMIT_RECOVERY) {
                        this.eventRecorder.newAppSessionId(new MobileOrderOrderSummaryEventRecorder.NewAppSessionId.Begin(this.session.getFacility().getId(), appSessionId, Boolean.valueOf(this.session.isDinePlanOnly())));
                        this.paymentSheetSessionLoaded = false;
                        this.guestInteractsWithPaymentSheet = false;
                        this.currentReadyToProcessDataWrapper = null;
                        this.session.setOrderTotal((OrderTotal) null);
                        OppErrorViewBuilder.Builder builder = new OppErrorViewBuilder.Builder();
                        builder.header(this.mobileOrderCopyProvider.getNewAppSessionIdTitle());
                        builder.message(this.mobileOrderCopyProvider.getNewAppSessionIdMessage());
                        builder.retryButtonText(this.mobileOrderCopyProvider.getNewAppSessionIdCta());
                        ((MvpPresenterImpl) this).view.showAppSessionIdChangedError(builder);
                        return;
                    }
                    this.paymentSheetSessionLoaded = false;
                    this.guestInteractsWithPaymentSheet = false;
                    this.currentReadyToProcessDataWrapper = null;
                    processOrderTotalResponse(orderTotal);
                }
            } else {
                ((MvpPresenterImpl) this).view.hideLoader();
                organizeParametersAndSendErrorEvent(orderTotalEvent);
                ((MvpPresenterImpl) this).view.showOrderTotalError();
                ((MvpPresenterImpl) this).view.displayErrorBanner(getErrorMessageFor(orderTotalEvent.getErrorCode()), orderTotalEvent.getErrorCode(), true, this.errorBannerListenerForOrderTotalFail, this.mobileOrderCopyProvider.getOrderSummaryErrorsBannerTitle());
                this.eventRecorder.reloadOrderTotal(new MobileOrderOrderSummaryEventRecorder.ReloadOrderTotal.Failure(hq.c.Failure, hq.e.ERROR, this.session.getFacility().getId(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly()), this.reloadOrderTotalReason, orderTotalEvent.getErrorCode(), orderTotalEvent.getErrorMessage(), z.a(orderTotalEvent.getThrowable())));
            }
            onInventoryCheckAfterItemRemoved();
            if (this.newPromoCode != null) {
                ((MvpPresenterImpl) this).view.enableScreenNavigationActions();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Subscribe
    public void onPaymentAnalyticsEventReceived(PaymentsAnalyticsUserEvent paymentsAnalyticsUserEvent) throws NoWhenBranchMatchedException {
        Map<String, String> context = paymentsAnalyticsUserEvent.getContext();
        if (context == null) {
            this.guestInteractsWithPaymentSheet = true;
        }
        if (this.isVisaRemovalBannerVisible) {
            ((MvpPresenterImpl) this).view.hideVisaRemovalWarning();
            this.isVisaRemovalBannerVisible = false;
        }
        this.hasVisaRemovalBeenShownOnce = false;
        ReadyToProcessPaymentDataWrapper readyToProcessPaymentDataWrapper = this.currentReadyToProcessDataWrapper;
        List<BasicCardDetails> cardDetailsList = readyToProcessPaymentDataWrapper != null ? readyToProcessPaymentDataWrapper.getCardDetailsList() : Collections.EMPTY_LIST;
        ReviewAndPurchaseAnalyticsHelper reviewAndPurchaseAnalyticsHelper = this.reviewAndPurchaseAnalyticsHelper;
        PaymentsAnalyticsEvent paymentsEvent = paymentsAnalyticsUserEvent.getPaymentsEvent();
        OppSession oppSession = this.session;
        if (context == null) {
            context = Collections.EMPTY_MAP;
        }
        reviewAndPurchaseAnalyticsHelper.trackPaymentsEvent(paymentsEvent, oppSession, context, cardDetailsList);
    }

    @Subscribe
    public void onPaymentSheetFailedInitialization(ReviewAndPurchasePresenter.PaymentSheetFailedInitializationEvent paymentSheetFailedInitializationEvent) {
        this.eventRecorder.paymentSheet(new MobileOrderOrderSummaryEventRecorder.PaymentSheet.Failure(hq.c.Failure, hq.e.ERROR, this.session.getFacility().getId(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly()), getNrEventPaymentSheetError(paymentSheetFailedInitializationEvent.getErrorType()), paymentSheetFailedInitializationEvent.getErrorMessage(), z.a(paymentSheetFailedInitializationEvent.getThrowable())));
        if (isViewAttached()) {
            showPaymentSheetError(paymentSheetFailedInitializationEvent);
        }
    }

    @Subscribe
    public void onPaymentSheetInitializationRetry(ReviewAndPurchasePresenter.PaymentSheetRetryToInitializeEvent paymentSheetRetryToInitializeEvent) {
        if (isViewAttached()) {
            ((MvpPresenterImpl) this).view.displayWhiteBackgroundLoader();
            int iIntValue = paymentSheetRetryToInitializeEvent.getPayload() != null ? ((Integer) paymentSheetRetryToInitializeEvent.getPayload()).intValue() : 0;
            this.eventRecorder.paymentSheet(new MobileOrderOrderSummaryEventRecorder.PaymentSheet.Failure(hq.c.Failure, hq.e.ERROR, this.session.getFacility().getId(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly()), getNrEventPaymentSheetError(iIntValue), paymentSheetRetryToInitializeEvent.getErrorMessage(), z.a(paymentSheetRetryToInitializeEvent.getThrowable())));
            if (iIntValue == 0) {
                ((MvpPresenterImpl) this).view.setShouldReinitializePaymentSheet(true);
                processOrderTotalResponse(this.session.getOrderTotal());
            } else if (iIntValue == 1) {
                ((MvpPresenterImpl) this).view.setShouldReinitializePaymentSheet(true);
                callOrderTotalApiForRetryPaymentSheetInitialization();
            } else {
                if (iIntValue != 2) {
                    return;
                }
                ((MvpPresenterImpl) this).view.hideWhiteBackgroundLoader();
                this.eventRecorder.login(new MobileOrderOrderSummaryEventRecorder.Login.Begin(this.session.getFacilityIdIfNotNull(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly())));
                ((MvpPresenterImpl) this).view.requestLogin(this.destinationCode.toLowerCase());
            }
        }
    }

    @Subscribe
    public void onPaymentSheetInitializing(ReviewAndPurchasePresenter.PaymentSheetInitializingEvent paymentSheetInitializingEvent) {
        this.eventRecorder.paymentSheet(new MobileOrderOrderSummaryEventRecorder.PaymentSheet.Begin(this.session.getFacility().getId(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly())));
        if (isViewAttached()) {
            ((MvpPresenterImpl) this).view.displayWhiteBackgroundLoader();
        }
    }

    @Subscribe
    public void onPaymentSheetSuccessfulInitialization(ReviewAndPurchasePresenter.PaymentSheetSuccessfulInitializationEvent paymentSheetSuccessfulInitializationEvent) {
        this.paymentSheetSessionLoaded = true;
        if (this.session.getOrderTotal().isDisneyVisaEligible() && this.session.getOrderTotal().isDisneyVisaCardAffiliation() && !this.session.getOrderTotal().isDisneyVisaCardDiscountApplied()) {
            this.disneyVisaDiscountReminderOnDisplay = true;
            ((MvpPresenterImpl) this).view.displayVisaReminder();
        }
        this.eventRecorder.paymentSheet(new MobileOrderOrderSummaryEventRecorder.PaymentSheet.Success(this.session.getFacility().getId(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly()), this.session.getOrderTotal().isDisneyVisaCardDiscountApplied()));
        if (isViewAttached()) {
            ((MvpPresenterImpl) this).view.hideWhiteBackgroundLoader();
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onPlaceOrderButtonClickedFromInventoryCheck() {
        if (this.inventoryCheckSource == InventoryCheckSource.POST_SUBMIT_RECOVERY) {
            resetPostSubmitInventoryRecoveryState();
            ((MvpPresenterImpl) this).view.showPlaceOrderInProgressLoader();
            placeOrder(buildPlaceOrderArguments());
        } else if (this.session.getDinePlanStatus().isAccepted()) {
            navigateToCartForCartOptimization();
        } else {
            ((MvpPresenterImpl) this).view.onPlaceOrder();
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onPlaceOrderButtonClickedWithInventoryGate() {
        if (shouldSkipPreSubmitInventoryCheck()) {
            placeOrder(buildPlaceOrderArguments());
        } else {
            inventoryCheck();
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onPromotionSelectionChange(String str, boolean z) {
        OrderTotalPromoDetails promoDetails;
        UserPromoSelection promotion = this.session.getPromotions().getPromotion(str);
        if (promotion == null || (promoDetails = promotion.getPromoDetails()) == null) {
            return;
        }
        ((MvpPresenterImpl) this).view.disableScreenForPromos(true);
        promotion.setSelected(z);
        this.oppAnalyticsHelper.trackActionPromoCodeSelectionChange(promoDetails.getPromoCode(), z);
        callOrderTotalApiForPromoSelection(z ? promoDetails.getId() : null);
    }

    @Subscribe
    public void onReadyToProcessEvent(ReviewAndPurchasePresenter.ReadyToProcessPaymentEvent readyToProcessPaymentEvent) {
        if (isViewAttached()) {
            ReadyToProcessPaymentDataWrapper readyToProcessPaymentDataWrapper = (ReadyToProcessPaymentDataWrapper) readyToProcessPaymentEvent.getPayload();
            setIsPaymentReady(readyToProcessPaymentDataWrapper.getIsReady());
            this.storedValueCardDetails = findStoredValueCardOrNull(readyToProcessPaymentDataWrapper.getCardDetailsList());
            this.basicCardDetailsList = readyToProcessPaymentDataWrapper.getCardDetailsList();
            if (!this.paymentSheetSessionLoaded || this.processingCards) {
                ((MvpPresenterImpl) this).view.hideLoader();
                return;
            }
            ReadyToProcessPaymentDataWrapper readyToProcessPaymentDataWrapper2 = this.currentReadyToProcessDataWrapper;
            if (readyToProcessPaymentDataWrapper2 == null && !this.guestInteractsWithPaymentSheet) {
                this.currentReadyToProcessDataWrapper = readyToProcessPaymentDataWrapper;
                buildPaymentSheetModel(this.session.getOrderTotal());
                ((MvpPresenterImpl) this).view.hideLoader();
                return;
            }
            boolean z = true;
            if (!this.canModifyAmount) {
                if (readyToProcessPaymentDataWrapper2 != null && BasicCardDetailsExtKt.shouldCallOrderTotal(readyToProcessPaymentDataWrapper.getCardDetailsList(), this.currentReadyToProcessDataWrapper.getCardDetailsList())) {
                    if (!this.previousIsDisneyVisaCardDiscountApplied && !this.currentIsDisneyVisaCardDiscountApplied) {
                        z = false;
                    }
                    this.previousIsDisneyVisaCardDiscountApplied = z;
                    this.currentIsDisneyVisaCardDiscountApplied = false;
                }
                this.currentReadyToProcessDataWrapper = readyToProcessPaymentDataWrapper;
                buildPaymentSheetModel(this.session.getOrderTotal());
                ((MvpPresenterImpl) this).view.hideLoader();
                return;
            }
            if (this.walletEmpty && this.guestInteractsWithPaymentSheet) {
                this.disneyVisaDiscountReminderDisplayed = true;
            }
            this.walletEmpty = false;
            if (readyToProcessPaymentDataWrapper2 == null) {
                this.currentReadyToProcessDataWrapper = new ReadyToProcessPaymentDataWrapper(false, Collections.EMPTY_LIST);
            }
            if (BasicCardDetailsExtKt.paymentListEquals(this.currentReadyToProcessDataWrapper.getCardDetailsList(), readyToProcessPaymentDataWrapper.getCardDetailsList())) {
                ((MvpPresenterImpl) this).view.hideLoader();
                return;
            }
            this.session.setPaymentTypes(OrderTotalRequestUtilsKt.buildPaymentTypeList(readyToProcessPaymentDataWrapper.getCardDetailsList()));
            if (BasicCardDetailsExtKt.shouldCallOrderTotal(readyToProcessPaymentDataWrapper.getCardDetailsList(), this.currentReadyToProcessDataWrapper.getCardDetailsList())) {
                ((MvpPresenterImpl) this).view.displayWhiteBackgroundLoader();
                logReloadOrderTotalBeginEvent(MobileOrderOrderSummaryEventRecorder.ReloadOrderTotalReason.PaymentTypeChanged);
                callOrderTotal(OrderTotalRequestUtilsKt.createRequestWrapper(this.session, this.time, this.authenticationManager, this.oppTrustDefenderManager, this.mobileOrderLiveConfigurations, this.isPaymentReady));
            } else {
                buildPaymentSheetModel(this.session.getOrderTotal());
            }
            this.currentReadyToProcessDataWrapper = readyToProcessPaymentDataWrapper;
        }
    }

    public void onRestore(Bundle bundle) {
        super/*com.disney.wdpro.opp.dine.common.MvpPresenterImpl*/.onRestore(bundle);
        this.newPromoCode = bundle.getString(NEW_PROMO_CODE_KEY);
        this.alcoholCheckState = bundle.getInt(ALCOHOL_CHECKED_KEY);
    }

    public void onResume() {
        super.onResume();
        resumePostSubmitInventoryRecoveryIfNeeded();
        if (this.session != null) {
            trackReviewAndPurchaseState(getDisneyVisaDisclaimerMessage());
        }
        if (this.reviewAndPurchaseViewModel != null) {
            checkAndApplyPromoCode();
        }
    }

    void onRetryErrorBannerListenerForPlaceOrder() {
        if (isViewAttached()) {
            ((MvpPresenterImpl) this).view.disableScreenNavigationActions();
            if (isPaymentProcessNeeded()) {
                placeOrder(buildPlaceOrderArguments());
            } else {
                submitOrder();
            }
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        super/*com.disney.wdpro.opp.dine.common.MvpPresenterImpl*/.onSaveInstanceState(bundle);
        bundle.putString(NEW_PROMO_CODE_KEY, this.newPromoCode);
        bundle.putInt(ALCOHOL_CHECKED_KEY, this.alcoholCheckState);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onSeeOfferDetailsLinkClick(String str) {
        Map<String, OrderTotalPromoDetails> map;
        UserPromoSelection promotion = this.session.getPromotions().getPromotion(str);
        OrderTotalPromoDetails promoDetails = promotion != null ? promotion.getPromoDetails() : null;
        if (promoDetails == null && (map = this.orderTotalDiscountMap) != null) {
            promoDetails = map.get(str);
        }
        if (promoDetails != null) {
            this.confirmationScreenAnalyticsManager.trackViewOfferDetailsAction(PromotionsExtKt.promoCodeOrName(promoDetails));
            ((MvpPresenterImpl) this).view.navigateToOfferDetails(promoDetails);
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void onSelectorClicked() {
        PackagingOptionsRecyclerModel packagingOptionsRecyclerModel = this.reviewAndPurchaseViewModel.getPackagingOptionsRecyclerModel();
        packagingOptionsRecyclerModel.isExpanded = !packagingOptionsRecyclerModel.isExpanded;
        this.oppAnalyticsHelper.trackActionPackagingOption(this.session);
        ((MvpPresenterImpl) this).view.updatePackagingOptions(packagingOptionsRecyclerModel);
    }

    @Subscribe
    public void onSuccessfulCardProcessing(ReviewAndPurchasePresenter.SuccessfulCardProcessingEvent successfulCardProcessingEvent) {
        CardsProcessedResponse cardsProcessedResponse = (CardsProcessedResponse) successfulCardProcessingEvent.getPayload();
        this.eventRecorder.authorizePayment(new MobileOrderOrderSummaryEventRecorder.AuthorizePayment.Success(this.session.getFacility().getId(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly()), ProcessedCardsUtils.toMapBreadcrumbToJson(cardsProcessedResponse.getProcessedCards())));
        if (!isViewAttached()) {
            this.oppAnalyticsHelper.endTimeTrackingAction();
            return;
        }
        this.processingCards = false;
        this.needsToRejectOrder = true;
        this.cardsProcessedResponse = cardsProcessedResponse;
        submitOrder();
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void placeOrder(PlaceOrderArguments placeOrderArguments) {
        this.oppAnalyticsHelper.startTimeTrackingAction(TrackTimeAction.purchase);
        if ((this.session.getFeatureToggle().isATWEnabled() && ArrivalWindowExtensionKt.isArrivalWindowExpiredOrValidOffer(this.session.getArrivalWindow(), this.oppTimeFormatter)) || this.oppConfiguration.getTimeUpScreenFeatureEnabled()) {
            this.oppAnalyticsHelper.endTimeTrackingAction();
            ((MvpPresenterImpl) this).view.enableScreenNavigationActions();
            ((MvpPresenterImpl) this).view.showArrivalWindowTimesUpScreen(this.session.getFacility().getName(), this.mobileOrderCopyProvider.getTimeUpErrorMessage());
        } else {
            if (!isPaymentProcessNeeded()) {
                submitOrder();
                return;
            }
            this.processingCards = true;
            this.eventRecorder.authorizePayment(new MobileOrderOrderSummaryEventRecorder.AuthorizePayment.Begin(this.session.getFacility().getId(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly()), this.session.getPaymentTypes()));
            ((MvpPresenterImpl) this).view.processPayment();
        }
    }

    protected void processOrderTotalResponse(OrderTotal orderTotal) {
        if (isViewAttached()) {
            ((MvpPresenterImpl) this).view.hideLoader();
            ((MvpPresenterImpl) this).view.hideWhiteBackgroundLoader();
            if (orderTotal == null) {
                this.eventRecorder.reloadOrderTotal(new MobileOrderOrderSummaryEventRecorder.ReloadOrderTotal.Failure(this.session.getFacility().getId(), this.session.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly()), this.reloadOrderTotalReason, -1, "Order total null"));
                ((MvpPresenterImpl) this).view.displayErrorBanner((String) null, true, this.errorBannerListenerForOrderTotalFail, this.mobileOrderCopyProvider.getOrderSummaryErrorsBannerTitle());
                return;
            }
            this.eventRecorder.reloadOrderTotal(new MobileOrderOrderSummaryEventRecorder.ReloadOrderTotal.Success(this.session.getFacility().getId(), orderTotal.getAppSessionId(), Boolean.valueOf(this.session.isDinePlanOnly()), this.reloadOrderTotalReason));
            this.previousIsDisneyVisaCardDiscountApplied = this.currentIsDisneyVisaCardDiscountApplied;
            this.currentIsDisneyVisaCardDiscountApplied = orderTotal.isDisneyVisaCardDiscountApplied();
            this.session.setOrderTotal(orderTotal);
            updatePromotions(orderTotal);
            buildPaymentSheetModel(this.session.getOrderTotal());
        }
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void recordInventoryCheckHalfStackEvent(String str) {
        this.eventRecorder.inventorCheckHalfStack(str, this.session.getFacilityIdIfNotNull());
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void retryOrderTotal() {
        if (this.orderTotalRequestWrapper != null) {
            ((MvpPresenterImpl) this).view.hideErrorView();
            ((MvpPresenterImpl) this).view.displayWhiteBackgroundLoader();
            callOrderTotal(this.orderTotalRequestWrapper);
        }
    }

    String sanitizePromotionInfoString(String str) {
        return y.b(str) ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str.replace("%", FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
    }

    @Override // com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter
    public void setIsPaymentReady(boolean z) {
        this.isPaymentReady = z;
    }

    boolean shouldEnablePlaceOrder() {
        if (!this.isPaymentReady && !this.session.isDinePlanOnly()) {
            return false;
        }
        int i = this.alcoholCheckState;
        return i == 0 || i == 1;
    }

    boolean shouldSkipPreSubmitInventoryCheck() {
        return (this.session.isInventoryCheckEnabled() || this.mobileOrderLiveConfigurations.isInventoryCheckEnabled()) ? false : true;
    }

    void trackWasabiPlacedOrder(OppOrder oppOrder) {
        if (oppOrder == null || !OppOrderFoodPodExtKt.isFoodPodOrder(oppOrder)) {
            return;
        }
        String strE = com.disney.wdpro.fnb.commons.util.y.e(oppOrder.getFacilityId());
        int totalItemCount = oppOrder.getTotalItemCount();
        OppOrderArrivalWindow oppOrderArrivalWindow = oppOrder.getOppOrderArrivalWindow();
        this.wasabiFoodPodAnalyticsUseCase.trackActionAvOrderPlaced(oppOrder.getId(), strE, oppOrder.getStandName(), totalItemCount, oppOrderArrivalWindow != null ? oppOrderArrivalWindow.getStartDateTime() : null);
    }

    private void showPaymentSheetError(int i) {
        this.oppAnalyticsHelper.endTimeTrackingAction();
        ((MvpPresenterImpl) this).view.hideWhiteBackgroundLoader();
        ((MvpPresenterImpl) this).view.showPaymentSheetError(i, true);
    }

    private void trackReviewAndPurchaseState(String str, String str2) {
        this.confirmationScreenAnalyticsManager.trackStateReviewAndPurchase(this.session, str, str2);
    }

    private void fetchOrderDetails() {
        if (this.session.getOrderTotal() == null) {
            ((MvpPresenterImpl) this).view.displayWhiteBackgroundLoader();
            ((MvpPresenterImpl) this).view.setShouldReinitializePaymentSheet(true);
            callOrderTotalApiForRetryPaymentSheetInitialization();
        } else if (this.reviewAndPurchaseViewModel == null) {
            logReloadOrderTotalBeginEvent(MobileOrderOrderSummaryEventRecorder.ReloadOrderTotalReason.RestoreProcess);
            ((MvpPresenterImpl) this).view.displayLoader();
            processOrderTotalResponse(this.session.getOrderTotal());
        } else {
            ((MvpPresenterImpl) this).view.setShouldReinitializePaymentSheet(false);
            ((MvpPresenterImpl) this).view.displayReviewAndPurchaseDetails(this.reviewAndPurchaseViewModel);
            updateFooterEnablePlaceOrder();
        }
    }

    private void showPaymentSheetError(ReviewAndPurchasePresenter.PaymentSheetFailedInitializationEvent paymentSheetFailedInitializationEvent) {
        this.oppAnalyticsHelper.endTimeTrackingAction();
        ((MvpPresenterImpl) this).view.hideWhiteBackgroundLoader();
        ((MvpPresenterImpl) this).view.showPaymentSheetError(paymentSheetFailedInitializationEvent.getErrorType(), paymentSheetFailedInitializationEvent.isWithRetry());
    }

    private BaseTotalPaymentDA.Model buildTotalPaymentModel(int i) {
        return new BaseTotalPaymentDA.Model(false, i, this.session.showEntitlementWarning(), createBaseTotalPaymentCopyModel());
    }
}
