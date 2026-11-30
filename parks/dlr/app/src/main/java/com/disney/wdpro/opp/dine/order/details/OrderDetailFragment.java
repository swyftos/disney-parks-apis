package com.disney.wdpro.opp.dine.order.details;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResult;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.analytics.FnbCommonsAnalyticsModel;
import com.disney.wdpro.fnb.commons.geolocation.LocationValidatorActivity;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.fnb.commons.geolocation.model.LocationValidatorParams;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OPPBaseFragment;
import com.disney.wdpro.opp.dine.common.view.OppErrorView;
import com.disney.wdpro.opp.dine.common.view.OppErrorViewBuilder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.MooGeolocationCoordinates;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.PromoDetails;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.wasabi.di.WasabiFoodPodOrderDetailSubComponent;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.FoodPodPickupQrData;
import com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel;
import com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection;
import com.disney.wdpro.opp.dine.order.details.adapter.BaseOrderDetailSummaryViewAdapter;
import com.disney.wdpro.opp.dine.order.details.adapter.OrderDetailSummaryRfpViewAdapter;
import com.disney.wdpro.opp.dine.order.details.adapter.OrderDetailSummaryViewAdapter;
import com.disney.wdpro.opp.dine.order.details.adapter.OrderDetailSummaryWasabiViewAdapter;
import com.disney.wdpro.opp.dine.order.details.adapter.decorator.OrderDetailFirstModifierDecorator;
import com.disney.wdpro.opp.dine.order.details.di.OrderDetailSubComponent;
import com.disney.wdpro.opp.dine.order.details.ptr.PtrOrderDetailsHeader;
import com.disney.wdpro.opp.dine.order.details.ptr.PtrOrderDetailsHeaderCopy;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.BasePromoLineItemDA;
import com.disney.wdpro.opp.dine.ui.model.ConfirmDialogModel;
import com.disney.wdpro.opp.dine.ui.model.OrderDetailModelWrapper;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.disney.wdpro.opp.dine.ui.widget.CurvedFacilityHeader;
import com.disney.wdpro.opp.dine.ui.widget.CurvedHeaderView;
import com.disney.wdpro.opp.dine.ui.widget.LockableNestedScrollView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailCollapsibleView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailCtaView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailNotificationWarningView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailStatusView;
import com.disney.wdpro.opp.dine.util.ActivityExtKt;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class OrderDetailFragment extends OPPBaseFragment implements OrderDetailView, OrderDetailCtaView.Actions, OrderDetailNotificationWarningView.Actions, BasePromoLineItemDA.ActionListener, OrderDetailCollapsibleView.Actions, OrderDetailStatusView.Actions, im.a, FoodPodVendedEventsDelegate {
    private static final String ARG_FROM_MY_ORDERS = "arg_from_my_orders";
    private static final String ARG_OPP_BOTTOM_FADE_ORIGINAL_Y_VALUE = "arg_opp_bottom_fade_original_y_value";
    private static final String ARG_OPP_BOTTOM_FADE_Y_VALUE = "arg_opp_bottom_fade_y_value";
    private static final String ARG_OPP_CLEAR_HISTORY = "arg_opp_clear_history";
    private static final String ARG_OPP_COMPLETION_DEEP_LINK = "arg_opp_completion_deep_link";
    private static final String ARG_OPP_CURVED_HEADER_Y_VALUE = "arg_opp_curved_header_y_value";
    private static final String ARG_OPP_DEEP_LINK = "arg_opp_deep_link";
    private static final String ARG_OPP_ORDER = "arg_opp_order";
    private static final String ARG_OPP_ORDER_ID = "arg_opp_order_id";
    private static final String ARG_OPP_ORDER_TRANSITION_TO_BEING_PREPARED = "arg_opp_order_transition_to_being_prepared";
    private static final String ARG_SHOW_PROGRESS_BAR_ANIM = "arg_show_progress_bar_anim";
    private static final String ERROR_BANNER_TAG = "OrderDetailFragmentErrorBannerTag";
    private static final String EXTRA_NOW_BRICK_SELECTED = "now_brick_selected";
    private static final int LOCATION_VALIDATOR_INVALID_RESULT = -1;
    private static final int NO_ANIMATION_RES_ID = 0;
    private static final String NO_MESSAGE = "";
    private AlertDialog alertDialog;
    private Guideline animGuideline;
    private String completionDeepLinkFromArgs;
    private CurvedFacilityHeader curvedFacilityHeader;
    private View disableView;
    private OppErrorView errorView;
    private WasabiFoodPodInlinePickupSection foodPodInlinePickupSection;
    private ComposeView foodPodInlineQrComposeView;
    private boolean hasToTransition;
    private int headerBlueColor;
    private int headerPurpleColor;
    private boolean isFromMyOrders;
    private Listener listener;
    private Loader loader;
    private LockableNestedScrollView nestedScrollView;
    private OrderDetailNotificationWarningView notificationWarningView;
    private boolean nowBrickSelected;
    private OrderDetailCollapsibleView orderDetailCollapsibleView;
    private LinearLayout orderDetailContainer;
    private OrderDetailCtaView orderDetailCtaView;
    private OrderDetailStatusView orderDetailStatusView;
    private RecyclerView orderDetailSummaryRecyclerView;
    private PtrDisneyContainer ptrContainer;
    private PtrOrderDetailsHeader ptrHeaderView;
    private CurvedHeaderView rfpAnimCurvedHeaderView;
    private View rfpAnimGradientFadeView;
    private OrderDetailSummaryRfpViewAdapter rfpSummaryViewAdapter;
    private ConstraintLayout root;
    private OrderDetailSummaryViewAdapter summaryViewAdapter;
    private Vibrator vibrator;
    private com.disney.wdpro.fnb.commons.k<VendedOrderDetailsViewModel> wasabiFoodPodViewModelFactory;
    private OrderDetailSummaryWasabiViewAdapter wasabiSummaryViewAdapter;
    private final g.c<Intent> foodPodGeolocationValidatorResult = registerForActivityResult(new h.i(), new g.a() { // from class: com.disney.wdpro.opp.dine.order.details.g
        public final void a(Object obj) {
            this.a.lambda$new$0((ActivityResult) obj);
        }
    });
    private boolean clearHistory = false;
    private boolean isContainerScrollYZero = true;
    private Float rfpAnimCurvedHeaderYValue = null;
    private Float rfpAnimBottomFadeYValue = null;
    private Float rfpAnimBottomFadeOriginalYValue = null;
    private boolean isReadyForPickupScrollListenerAttached = false;
    private AnalyticsPrepareOrderCategory prepareOrderCategory = AnalyticsPrepareOrderCategory.OPPOrderDetail;
    private boolean foodPodPurpleBackgroundActive = false;
    private NestedScrollView.d readyForPickupStateScrollListener = new NestedScrollView.d() { // from class: com.disney.wdpro.opp.dine.order.details.OrderDetailFragment.1
        public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
            OrderDetailFragment orderDetailFragment = OrderDetailFragment.this;
            float f = i2 - i4;
            orderDetailFragment.rfpAnimCurvedHeaderYValue = Float.valueOf(orderDetailFragment.rfpAnimCurvedHeaderYValue.floatValue() - f);
            OrderDetailFragment orderDetailFragment2 = OrderDetailFragment.this;
            orderDetailFragment2.rfpAnimBottomFadeYValue = Float.valueOf(orderDetailFragment2.rfpAnimBottomFadeYValue.floatValue() - f);
            OrderDetailFragment.this.rfpAnimCurvedHeaderView.setY(OrderDetailFragment.this.rfpAnimCurvedHeaderYValue.floatValue());
            OrderDetailFragment.this.rfpAnimGradientFadeView.setY(OrderDetailFragment.this.rfpAnimBottomFadeYValue.floatValue());
        }
    };

    private enum AnalyticsPrepareOrderCategory {
        Dashboard,
        OPPOrderDetail,
        OPPMyOrders
    }

    public interface Listener {
        WasabiFoodPodOrderDetailSubComponent createWasabiFoodPodOrderDetailSubComponent();

        OrderDetailSubComponent getOrderDetailSubComponent();

        void goToNotificationSettingScreen(String str);

        void navigateOneStepBack();

        void navigateToChangeArrivalWindowFragment(OppOrder oppOrder, String str);

        void navigateToPromotionDetails(PromoDetails promoDetails);
    }

    public static /* synthetic */ void S(FoodPodPurpleTransitionCallback foodPodPurpleTransitionCallback) {
        if (foodPodPurpleTransitionCallback != null) {
            foodPodPurpleTransitionCallback.onTransitionComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addScrollListener() {
        if (this.isReadyForPickupScrollListenerAttached) {
            return;
        }
        if (this.rfpAnimCurvedHeaderYValue == null) {
            Float fValueOf = Float.valueOf(this.rfpAnimGradientFadeView.getY());
            this.rfpAnimBottomFadeYValue = fValueOf;
            this.rfpAnimBottomFadeOriginalYValue = fValueOf;
            this.rfpAnimCurvedHeaderYValue = Float.valueOf(0.0f);
        }
        this.root.setBackgroundColor(this.headerBlueColor);
        this.nestedScrollView.setOnScrollChangeListener(this.readyForPickupStateScrollListener);
        this.rfpAnimGradientFadeView.setVisibility(0);
        this.isReadyForPickupScrollListenerAttached = true;
    }

    private void applyAnimHeaderGradient(CurvedHeaderView curvedHeaderView) {
        curvedHeaderView.setMobileOrderPurpleHeaderGradient(this.headerBlueColor, this.headerPurpleColor);
    }

    private void applyFoodPodChromeAfterPurpleBackgroundReady() {
        this.curvedFacilityHeader.setCurvedBackgroundAlpha(1.0f);
    }

    private void applyMaterialFailureCollapsibleHeaderChrome() {
        applyMaterialFailureCollapsibleHeaderChrome(this.orderDetailCollapsibleView.isExpanded());
    }

    private void applySummaryRecyclerBackground(OrderDetailSummaryChrome orderDetailSummaryChrome, boolean z) {
        if (orderDetailSummaryChrome == OrderDetailSummaryChrome.WASABI && z) {
            this.orderDetailSummaryRecyclerView.setBackgroundColor(androidx.core.content.a.getColor(requireContext(), R.color.wasabi_order_summary_background));
        } else {
            resetSummaryRecyclerBackground();
        }
    }

    public static /* synthetic */ Coordinates b0(MooGeolocationCoordinates mooGeolocationCoordinates) {
        return new Coordinates(mooGeolocationCoordinates.getLat().doubleValue(), mooGeolocationCoordinates.getLong().doubleValue());
    }

    public static FragmentNavigationEntry createFragmentNavigationEntry(OppOrder oppOrder, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        return createFragmentNavigationEntry(oppOrder, null, z, z2, z3, z4, z5, z6);
    }

    public static FragmentNavigationEntry createFragmentNavigationEntryForDeepLinkOrderId(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        return createFragmentNavigationEntryForDeepLinkOrderId(str, z, z2, z3, z4, null);
    }

    public static FragmentNavigationEntry createFragmentNavigationEntryForOrderId(String str, boolean z, boolean z2) {
        return createFragmentNavigationEntryForOrderId(str, z, z2, false);
    }

    public static FragmentNavigationEntry createFragmentNavigationWithTransitionToBeingPrepared(OppOrder oppOrder) {
        return new FragmentNavigationEntry.b(newInstanceWithTransitionToBeingPrepared(oppOrder)).withLoginCheck().withAnimations(new com.disney.wdpro.support.anim.e()).k();
    }

    private void disableScreenWithMessage(String str) {
        this.disableView.setVisibility(0);
        this.loader.setMessage(str);
        this.loader.setVisibility(0);
        ((OPPBaseFragment) this).activityActions.disableHeader();
    }

    private void getDataFromBundle() {
        Bundle arguments = getArguments();
        this.hasToTransition = arguments.getBoolean(ARG_OPP_ORDER_TRANSITION_TO_BEING_PREPARED, false);
        this.clearHistory = arguments.getBoolean(ARG_OPP_CLEAR_HISTORY, false);
        this.completionDeepLinkFromArgs = arguments.getString(ARG_OPP_COMPLETION_DEEP_LINK, null);
        this.isFromMyOrders = arguments.getBoolean(ARG_FROM_MY_ORDERS, false);
        boolean z = arguments.getBoolean(ARG_SHOW_PROGRESS_BAR_ANIM, false);
        String string = arguments.getString(ARG_OPP_ORDER_ID, null);
        OppOrder serializable = arguments.getSerializable(ARG_OPP_ORDER);
        if (arguments.containsKey(EXTRA_NOW_BRICK_SELECTED)) {
            this.nowBrickSelected = arguments.getBoolean(EXTRA_NOW_BRICK_SELECTED, false);
            arguments.remove(EXTRA_NOW_BRICK_SELECTED);
        } else {
            this.nowBrickSelected = ((OPPBaseFragment) this).activityActions.getNowBrickSelected(this.nowBrickSelected);
        }
        ((OrderDetailPresenter) getPresenter()).arrivalWindowSelected(((OPPBaseFragment) this).activityActions.getArrivalWindowSelected());
        ((OrderDetailPresenter) getPresenter()).setCompletionDeepLink(arguments.getString(ARG_OPP_COMPLETION_DEEP_LINK, null));
        if (!TextUtils.isEmpty(string)) {
            ((OrderDetailPresenter) getPresenter()).fetchAndShowOrderDetail(arguments.getBoolean(ARG_OPP_DEEP_LINK, false), string, z, getActivity().getClass());
        } else if (serializable != null) {
            ((OrderDetailPresenter) getPresenter()).showOrderDetail(serializable, z, getActivity().getClass());
        }
        if (this.hasToTransition) {
            if (this.isFromMyOrders) {
                this.prepareOrderCategory = AnalyticsPrepareOrderCategory.OPPMyOrders;
            } else {
                this.prepareOrderCategory = AnalyticsPrepareOrderCategory.Dashboard;
            }
        }
    }

    private void handleBackNavigation() {
        if (this.isFromMyOrders) {
            this.listener.navigateOneStepBack();
        } else {
            onBackPressed();
        }
    }

    private void hideOrderDetailViews() {
        this.curvedFacilityHeader.setVisibility(8);
        this.orderDetailStatusView.setVisibility(8);
        this.orderDetailCollapsibleView.setVisibility(8);
        this.orderDetailContainer.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$applyFoodPodPurpleBackgroundWithoutAnimation$9(CurvedHeaderView curvedHeaderView) {
        applyAnimHeaderGradient(curvedHeaderView);
        this.orderDetailStatusView.setTextToWhite();
        if (isFoodPodMaterialFailureActive()) {
            applyMaterialFailureCollapsibleHeaderChrome();
        } else {
            this.orderDetailCollapsibleView.setTextToWhite();
        }
        applyFoodPodChromeAfterPurpleBackgroundReady();
        syncFoodPodLinkCtaColors();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$displayConfirmationDialog$4(ConfirmDialogModel confirmDialogModel, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((OrderDetailPresenter) getPresenter()).onActionCanceled(confirmDialogModel, this.prepareOrderCategory.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$displayConfirmationDialog$5(ConfirmDialogModel confirmDialogModel, DialogInterface dialogInterface, int i) {
        ViewExtKt.f(this.orderDetailContainer);
        ((OrderDetailPresenter) getPresenter()).onActionConfirmed(confirmDialogModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$mockPullToRefreshLoading$3() {
        ((OrderDetailPresenter) getPresenter()).onPullToRefreshMockedAnimationFinished();
        hidePullToRefresh();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(ActivityResult activityResult) {
        Double dValueOf = null;
        int i = -1;
        if (activityResult.b() != -1) {
            if (activityResult.b() == 0) {
                Intent intentA = activityResult.a();
                ((OrderDetailPresenter) getPresenter()).onFoodPodGeolocationValidationResult(cq.b.Dismiss, intentA != null ? intentA.getIntExtra("LOCATION_VALIDATOR_REQUEST_CODE", -1) : -1, null, com.disney.wdpro.fnb.commons.geolocation.o.UNKNOWN);
                return;
            }
            return;
        }
        cq.b bVar = cq.b.Dismiss;
        com.disney.wdpro.fnb.commons.geolocation.o oVar = com.disney.wdpro.fnb.commons.geolocation.o.UNKNOWN;
        Intent intentA2 = activityResult.a();
        if (intentA2 != null) {
            int intExtra = intentA2.getIntExtra("LOCATION_VALIDATOR_REQUEST_CODE", -1);
            int intExtra2 = intentA2.getIntExtra("LOCATION_VALIDATION_RESULT", -1);
            if (intExtra2 != -1) {
                bVar = cq.b.values()[intExtra2];
            }
            float floatExtra = intentA2.getFloatExtra("LOCATION_VALIDATION_DISTANCE_TO_COORDINATES", -1.0f);
            dValueOf = floatExtra >= 0.0f ? Double.valueOf(floatExtra) : null;
            oVar = (com.disney.wdpro.fnb.commons.geolocation.o) com.disney.wdpro.fnb.commons.geolocation.o.getEntries().get(intentA2.getIntExtra("LOCATION_VALIDATOR_PAGE", oVar.ordinal()));
            i = intExtra;
        }
        ((OrderDetailPresenter) getPresenter()).onFoodPodGeolocationValidationResult(bVar, i, dValueOf, oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onActivityCreated$2() {
        handleBackNavigation();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onReadyForPickupWithoutTransition$8(CurvedHeaderView curvedHeaderView) {
        applyAnimHeaderGradient(curvedHeaderView);
        this.orderDetailStatusView.setTextToWhite();
        this.orderDetailCollapsibleView.setTextToWhite();
        this.curvedFacilityHeader.setCurvedBackgroundAlpha(0.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1() {
        this.isContainerScrollYZero = this.nestedScrollView.getScrollY() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$runPurpleBackgroundTransition$6(ValueAnimator valueAnimator, CurvedHeaderView curvedHeaderView) {
        applyAnimHeaderGradient(curvedHeaderView);
        setCurvatureHeight(curvedHeaderView, (1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 64.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runPurpleBackgroundTransition$7(androidx.constraintlayout.widget.c cVar, final ValueAnimator valueAnimator) {
        cVar.p(this.root);
        cVar.a0(this.animGuideline.getId(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
        cVar.i(this.root);
        ViewExtensionKt.afterMeasured(this.rfpAnimCurvedHeaderView, new Function1() { // from class: com.disney.wdpro.opp.dine.order.details.h
            public final Object invoke(Object obj) {
                return this.a.lambda$runPurpleBackgroundTransition$6(valueAnimator, (CurvedHeaderView) obj);
            }
        });
    }

    private static OrderDetailFragment newInstance(OppOrder oppOrder, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(ARG_OPP_ORDER, oppOrder);
        bundle.putString(ARG_OPP_COMPLETION_DEEP_LINK, str);
        bundle.putBoolean(ARG_SHOW_PROGRESS_BAR_ANIM, z);
        bundle.putBoolean(EXTRA_NOW_BRICK_SELECTED, z2);
        bundle.putBoolean(ARG_OPP_CLEAR_HISTORY, z3);
        bundle.putBoolean(ARG_FROM_MY_ORDERS, z4);
        OrderDetailFragment orderDetailFragment = new OrderDetailFragment();
        orderDetailFragment.setArguments(bundle);
        return orderDetailFragment;
    }

    private static OrderDetailFragment newInstanceWithDeepLinkFlag(String str, boolean z, boolean z2, boolean z3) {
        return newInstanceWithDeepLinkFlag(str, z, z2, z3, false, null);
    }

    private static OrderDetailFragment newInstanceWithOrderId(String str, boolean z, boolean z2, boolean z3) {
        Bundle bundle = new Bundle();
        bundle.putString(ARG_OPP_ORDER_ID, str);
        bundle.putBoolean(ARG_OPP_ORDER_TRANSITION_TO_BEING_PREPARED, z);
        bundle.putBoolean(ARG_SHOW_PROGRESS_BAR_ANIM, z2);
        bundle.putBoolean(ARG_OPP_CLEAR_HISTORY, z3);
        OrderDetailFragment orderDetailFragment = new OrderDetailFragment();
        orderDetailFragment.setArguments(bundle);
        return orderDetailFragment;
    }

    private static OrderDetailFragment newInstanceWithTransitionToBeingPrepared(OppOrder oppOrder) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(ARG_OPP_ORDER, oppOrder);
        bundle.putBoolean(ARG_OPP_ORDER_TRANSITION_TO_BEING_PREPARED, true);
        bundle.putBoolean(ARG_FROM_MY_ORDERS, true);
        OrderDetailFragment orderDetailFragment = new OrderDetailFragment();
        orderDetailFragment.setArguments(bundle);
        return orderDetailFragment;
    }

    private void onRestoreSavedState(Bundle bundle) {
        this.rfpAnimCurvedHeaderYValue = Float.valueOf(bundle.getFloat(ARG_OPP_CURVED_HEADER_Y_VALUE));
        this.rfpAnimBottomFadeYValue = Float.valueOf(bundle.getFloat(ARG_OPP_BOTTOM_FADE_Y_VALUE));
        this.rfpAnimBottomFadeOriginalYValue = Float.valueOf(bundle.getFloat(ARG_OPP_BOTTOM_FADE_ORIGINAL_Y_VALUE));
    }

    private void resetSummaryRecyclerBackground() {
        this.orderDetailSummaryRecyclerView.setBackgroundColor(androidx.core.content.a.getColor(requireContext(), R.color.transparent));
    }

    private void runPurpleBackgroundTransition(String str, String str2, final FoodPodPurpleTransitionCallback foodPodPurpleTransitionCallback) {
        this.rfpAnimCurvedHeaderView.setVisibility(0);
        this.nestedScrollView.setScrollingEnabled(false);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.opp.dine.order.details.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.lambda$runPurpleBackgroundTransition$7(cVar, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.opp.dine.order.details.OrderDetailFragment.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                OrderDetailFragment.this.addScrollListener();
                OrderDetailFragment.this.nestedScrollView.setScrollingEnabled(true);
                FoodPodPurpleTransitionCallback foodPodPurpleTransitionCallback2 = foodPodPurpleTransitionCallback;
                if (foodPodPurpleTransitionCallback2 != null) {
                    foodPodPurpleTransitionCallback2.onTransitionComplete();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                OrderDetailFragment.this.orderDetailStatusView.displayPickUpDetails();
            }
        });
        valueAnimatorOfFloat.setDuration(330L);
        valueAnimatorOfFloat.setStartDelay(900L);
        scrollToTop();
        valueAnimatorOfFloat.start();
        if (this.foodPodPurpleBackgroundActive) {
            this.curvedFacilityHeader.setCurvedBackgroundAlpha(1.0f);
        } else {
            this.curvedFacilityHeader.fadeOutBackground(100L, 1000L);
            this.orderDetailStatusView.fadeTextToWhite(str, str2);
        }
        this.orderDetailCollapsibleView.fadeTextToWhite();
    }

    private void setAnimGuidelinePercent(float f) {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(this.root);
        cVar.a0(this.animGuideline.getId(), f);
        cVar.i(this.root);
    }

    private void setCurvatureHeight(CurvedHeaderView curvedHeaderView, float f) {
        if (getContext() != null) {
            curvedHeaderView.setCurvatureHeight(TypedValue.applyDimension(1, f, getContext().getResources().getDisplayMetrics()));
        }
    }

    private BaseOrderDetailSummaryViewAdapter summaryAdapterForChrome(OrderDetailSummaryChrome orderDetailSummaryChrome) {
        if (orderDetailSummaryChrome == OrderDetailSummaryChrome.WASABI) {
            return this.wasabiSummaryViewAdapter;
        }
        return orderDetailSummaryChrome == OrderDetailSummaryChrome.READY_FOR_PICKUP ? this.rfpSummaryViewAdapter : this.summaryViewAdapter;
    }

    private void syncCollapsibleHeaderAfterOrderDetailPaint() {
        if (this.orderDetailCollapsibleView.getVisibility() != 0 || getPresenter() == null) {
            return;
        }
        syncCollapsibleHeaderChrome(((OrderDetailPresenter) getPresenter()).resolveSummaryChrome(), this.orderDetailCollapsibleView.isExpanded());
    }

    private void syncCollapsibleHeaderChrome(OrderDetailSummaryChrome orderDetailSummaryChrome, boolean z) {
        if (isFoodPodMaterialFailureActive()) {
            applyMaterialFailureCollapsibleHeaderChrome(z);
            return;
        }
        if (orderDetailSummaryChrome != OrderDetailSummaryChrome.WASABI) {
            if (this.foodPodPurpleBackgroundActive) {
                this.orderDetailCollapsibleView.setTextToWhite();
                return;
            } else {
                this.orderDetailCollapsibleView.resetSummaryChrome();
                return;
            }
        }
        if (z) {
            this.orderDetailCollapsibleView.setWasabiSummaryChrome();
        } else if (this.foodPodPurpleBackgroundActive || isInlineFoodPodQrVisible()) {
            this.orderDetailCollapsibleView.setTextToWhite();
        } else {
            this.orderDetailCollapsibleView.resetSummaryChrome();
        }
    }

    private void syncFoodPodLinkCtaColors() {
        if (this.foodPodPurpleBackgroundActive && this.orderDetailCtaView.getVisibility() == 0) {
            this.orderDetailCtaView.applyFoodPodGradientLinkCtaColors();
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void applyFoodPodPurpleBackgroundWithoutAnimation(final FoodPodPurpleTransitionCallback foodPodPurpleTransitionCallback) {
        this.orderDetailStatusView.clearFoodPodStaticIllustration();
        this.foodPodPurpleBackgroundActive = true;
        this.rfpAnimCurvedHeaderView.setVisibility(0);
        setAnimGuidelinePercent(1.0f);
        setCurvatureHeight(this.rfpAnimCurvedHeaderView, 0.0f);
        this.nestedScrollView.setScrollingEnabled(true);
        ViewExtensionKt.afterMeasured(this.rfpAnimCurvedHeaderView, new Function1() { // from class: com.disney.wdpro.opp.dine.order.details.m
            public final Object invoke(Object obj) {
                return this.a.lambda$applyFoodPodPurpleBackgroundWithoutAnimation$9((CurvedHeaderView) obj);
            }
        });
        this.rfpAnimCurvedHeaderView.postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.order.details.b
            @Override // java.lang.Runnable
            public final void run() {
                OrderDetailFragment.S(foodPodPurpleTransitionCallback);
            }
        }, 50L);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void autoCollapseOrderSummary() {
        this.summaryViewAdapter.removeExpandedItems();
        this.rfpSummaryViewAdapter.removeExpandedItems();
        this.wasabiSummaryViewAdapter.removeExpandedItems();
        this.orderDetailCollapsibleView.setExpanded(false);
        resetSummaryRecyclerBackground();
        if (getPresenter() != null) {
            syncCollapsibleHeaderChrome(((OrderDetailPresenter) getPresenter()).resolveSummaryChrome(), false);
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void autoExpandOrderSummary(OrderDetailSummaryChrome orderDetailSummaryChrome) {
        BaseOrderDetailSummaryViewAdapter baseOrderDetailSummaryViewAdapterSummaryAdapterForChrome = summaryAdapterForChrome(orderDetailSummaryChrome);
        this.orderDetailSummaryRecyclerView.setAdapter(baseOrderDetailSummaryViewAdapterSummaryAdapterForChrome);
        baseOrderDetailSummaryViewAdapterSummaryAdapterForChrome.addCollapsibleItems();
        this.orderDetailCollapsibleView.setExpanded(true);
        applySummaryRecyclerBackground(orderDetailSummaryChrome, true);
        syncCollapsibleHeaderChrome(orderDetailSummaryChrome, true);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void beginBeingPreparedAutoFetch(String str, String str2, String str3, String str4, String str5, int i, String str6, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, boolean z, boolean z2) {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        if (wasabiFoodPodInlinePickupSection != null) {
            wasabiFoodPodInlinePickupSection.beginBeingPreparedAutoFetch(str, str2, str3, str4, str5, Integer.valueOf(i), str6, entryPoint, z, z2);
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void clearFoodPodReturnGeofenceRequired() {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        if (wasabiFoodPodInlinePickupSection != null) {
            wasabiFoodPodInlinePickupSection.clearReturnGeofenceRequired();
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public boolean consumeFoodPodReturnGeofenceRequired() {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        return wasabiFoodPodInlinePickupSection != null && wasabiFoodPodInlinePickupSection.consumeReturnGeofenceRequired();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void dismissErrorBanner() {
        com.disney.wdpro.support.dialog.c.e();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void displayChangeArrivalWindowView(OppOrder oppOrder, String str) {
        this.listener.navigateToChangeArrivalWindowFragment(oppOrder, str);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void displayConfirmationDialog(final ConfirmDialogModel confirmDialogModel) {
        AlertDialog alertDialog = this.alertDialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(getActivity()).setTitle(confirmDialogModel.getTitle()).setMessage(confirmDialogModel.getMessage()).setNegativeButton(confirmDialogModel.getNegativeActionText(), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.opp.dine.order.details.k
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.a.lambda$displayConfirmationDialog$4(confirmDialogModel, dialogInterface, i);
                }
            }).setPositiveButton(confirmDialogModel.getPositiveActionText(), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.opp.dine.order.details.l
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.a.lambda$displayConfirmationDialog$5(confirmDialogModel, dialogInterface, i);
                }
            }).create();
            this.alertDialog = alertDialogCreate;
            alertDialogCreate.show();
        }
    }

    public void displayErrorBanner(String str, boolean z, ErrorBannerFragment.d dVar, String str2) {
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void displayFoodPodGeolocationValidator(List<MooGeolocationCoordinates> list, int i, List<ContentModel> list2, List<FnbCommonsAnalyticsModel> list3, Coordinates coordinates, String str, int i2) {
        if (getActivity() == null || list == null) {
            return;
        }
        Intent intentA = LocationValidatorActivity.Companion.a(getActivity(), new LocationValidatorParams(coordinates, (ArrayList) list.stream().map(new Function() { // from class: com.disney.wdpro.opp.dine.order.details.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return OrderDetailFragment.b0((MooGeolocationCoordinates) obj);
            }
        }).collect(Collectors.toCollection(new com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.c())), list2, i, str, true, cq.c.LOCATION_VALIDATOR, list3, i2, true, true));
        ActivityOptionsCompat activityOptionsCompatMakeCustomAnimation = ActivityOptionsCompat.makeCustomAnimation(requireContext(), 0, 0);
        disableScreenWithMessage("");
        this.foodPodGeolocationValidatorResult.b(intentA, activityOptionsCompatMakeCustomAnimation);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void displayLoader() {
        this.loader.setVisibility(0);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void displayPullToRefresh() {
        ViewExtensionKt.performOrderDetailsPullToRefreshVibration(this.ptrContainer, this.vibrator);
        this.ptrContainer.showLoadingHeader();
    }

    public void finishFlow() {
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            ActivityExtKt.setResultCloseFlow(activity, 200L);
        }
    }

    protected int getContentViewResId() {
        return R.layout.opp_dine_order_detail_fragment;
    }

    public RecyclerView getRecyclerView() {
        return this.orderDetailSummaryRecyclerView;
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void goToNotificationSettingScreen(String str) {
        this.listener.goToNotificationSettingScreen(str);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void hideCtaView() {
        this.orderDetailCtaView.setVisibility(8);
    }

    public void hideErrorView() {
        this.errorView.setVisibility(8);
        this.orderDetailContainer.setVisibility(0);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void hideInlineFoodPodQr() {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        if (wasabiFoodPodInlinePickupSection != null) {
            wasabiFoodPodInlinePickupSection.restorePreQrAfterStandardError();
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void hideLoader() {
        ((OPPBaseFragment) this).activityActions.enableHeader();
        this.loader.setVisibility(8);
        this.disableView.setVisibility(4);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void hidePullToRefresh() {
        this.ptrContainer.refreshComplete();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView, com.disney.wdpro.opp.dine.order.details.FoodPodVendedEventsDelegate
    public boolean isFoodPodMaterialFailureActive() {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        return wasabiFoodPodInlinePickupSection != null && wasabiFoodPodInlinePickupSection.isMaterialFailureActive();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public boolean isFoodPodStandardOrderErrorActive() {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        return wasabiFoodPodInlinePickupSection != null && wasabiFoodPodInlinePickupSection.isStandardOrderErrorActive();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public boolean isInlineFoodPodQrVisible() {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        return wasabiFoodPodInlinePickupSection != null && wasabiFoodPodInlinePickupSection.getVisible();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void loadFoodPodBarcode() {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        if (wasabiFoodPodInlinePickupSection != null) {
            wasabiFoodPodInlinePickupSection.loadBarcode();
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void markFoodPodReturnGeofenceRequired() {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        if (wasabiFoodPodInlinePickupSection != null) {
            wasabiFoodPodInlinePickupSection.markReturnGeofenceRequiredOnNextAppear();
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void mockPullToRefreshLoading() {
        displayPullToRefresh();
        ViewExtensionKt.postDelayed(this.ptrContainer, ((OrderDetailPresenter) getPresenter()).pullToRefreshDurationInMilliseconds(), new Function0() { // from class: com.disney.wdpro.opp.dine.order.details.c
            public final Object invoke() {
                return this.a.lambda$mockPullToRefreshLoading$3();
            }
        });
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void navigateBackPastOrderDetailsFromGeofenceDeny() {
        handleBackNavigation();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void navigateToOfferDetails(PromoDetails promoDetails) {
        this.listener.navigateToPromotionDetails(promoDetails);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void notifyFoodPodOrderDetailAppear(int i) {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        if (wasabiFoodPodInlinePickupSection != null) {
            wasabiFoodPodInlinePickupSection.onAppear(i);
        }
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ((OPPBaseFragment) this).activityActions.removeAllHeaderRightViews();
        this.orderDetailSummaryRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.orderDetailStatusView.setListener(this);
        this.orderDetailCtaView.setListener(this);
        this.orderDetailCollapsibleView.setListener(this);
        this.notificationWarningView.setListener(this);
        this.summaryViewAdapter = new OrderDetailSummaryViewAdapter(this);
        this.rfpSummaryViewAdapter = new OrderDetailSummaryRfpViewAdapter(this);
        this.wasabiSummaryViewAdapter = new OrderDetailSummaryWasabiViewAdapter(this);
        ((OPPBaseFragment) this).activityActions.showHideHeader(true);
        ((OPPBaseFragment) this).activityActions.showBackNavigation(new Function0() { // from class: com.disney.wdpro.opp.dine.order.details.i
            public final Object invoke() {
                return this.a.lambda$onActivityCreated$2();
            }
        });
        this.vibrator = (Vibrator) getActivity().getSystemService("vibrator");
        this.ptrHeaderView.setTime(((OrderDetailPresenter) getPresenter()).getTime());
        this.ptrContainer.addPtrUIHandler(this.ptrHeaderView);
        this.ptrContainer.setHeaderView(this.ptrHeaderView);
        this.ptrContainer.setEnablePtr(true);
        this.ptrContainer.setPtrHandler(new e80.b() { // from class: com.disney.wdpro.opp.dine.order.details.OrderDetailFragment.2
            public boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view, View view2) {
                return OrderDetailFragment.this.isContainerScrollYZero && ((OrderDetailPresenter) OrderDetailFragment.this.getPresenter()).isPullToRefreshEnabled();
            }

            public void onRefreshBegin(PtrBaseContainer ptrBaseContainer) {
                OrderDetailFragment.this.ptrContainer.setEnabled(false);
                ((OrderDetailPresenter) OrderDetailFragment.this.getPresenter()).onPullToRefreshAction();
            }

            public void onRefreshFinish() {
                OrderDetailFragment.this.ptrContainer.setEnabled(true);
            }
        });
        getDataFromBundle();
        ((OrderDetailPresenter) getPresenter()).nowBrickSelected(this.nowBrickSelected);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        if (!(context instanceof Listener)) {
            throw new IllegalStateException("Activity must implement OrderDetailFragment.Listener");
        }
        this.listener = (Listener) context;
    }

    public boolean onBackPressed() {
        if (!this.clearHistory && TextUtils.isEmpty(this.completionDeepLinkFromArgs)) {
            return false;
        }
        ((OPPBaseFragment) this).activityActions.navigateToCompletionDeeplink();
        finishFlow();
        return true;
    }

    public void onClickCancelOrder() {
        ((OrderDetailPresenter) getPresenter()).onCancelOrderClicked();
    }

    public void onClickChangeArrivalWindow() {
        ((OrderDetailPresenter) getPresenter()).onChangeArrivalWindowButtonClicked();
    }

    public void onClickPrepareOrder() {
        ((OrderDetailPresenter) getPresenter()).onPrepareOrderButtonClicked();
    }

    public void onCollapsibleClick(boolean z) {
        ((OrderDetailPresenter) getPresenter()).onCollapsiblePresenterClick(z);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.wasabiFoodPodViewModelFactory = this.listener.createWasabiFoodPodOrderDetailSubComponent().wasabiFoodPodViewModelFactory();
    }

    public void onDestroyView() {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        if (wasabiFoodPodInlinePickupSection != null) {
            wasabiFoodPodInlinePickupSection.onDestroyView();
            this.foodPodInlinePickupSection = null;
        }
        ((OPPBaseFragment) this).activityActions.clearNavigationIcon();
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.FoodPodVendedEventsDelegate
    public void onFoodPodAutomaticRetryLoading() {
        syncCollapsibleHeaderAfterOrderDetailPaint();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.FoodPodVendedEventsDelegate
    public void onFoodPodCancelTapped() {
        onClickCancelOrder();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.FoodPodVendedEventsDelegate
    public void onFoodPodInlineError(String str, String str2, boolean z) {
        if (getPresenter() != null) {
            ((OrderDetailPresenter) getPresenter()).onFoodPodInlineError(str, str2, z);
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.FoodPodVendedEventsDelegate
    public void onFoodPodPickupFlowTerminated(int i) {
        if (getPresenter() != null) {
            ((OrderDetailPresenter) getPresenter()).onFoodPodPickupFlowTerminated(i);
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.FoodPodVendedEventsDelegate
    public void onFoodPodQrReady() {
        if (getPresenter() != null) {
            ((OrderDetailPresenter) getPresenter()).onFoodPodQrReady();
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.FoodPodVendedEventsDelegate
    public void onFoodPodStandardOrderError(String str) {
        if (getPresenter() != null) {
            ((OrderDetailPresenter) getPresenter()).onFoodPodStandardOrderError(str);
        }
    }

    public void onNotificationSettingButtonPressed() {
        ((OrderDetailPresenter) getPresenter()).goToNotificationSettingScreen();
    }

    public void onPause() {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        if (wasabiFoodPodInlinePickupSection != null) {
            wasabiFoodPodInlinePickupSection.onPause();
        }
        super.onPause();
    }

    public void onReadyForPickupWithoutTransition() {
        setAnimGuidelinePercent(1.0f);
        setCurvatureHeight(this.rfpAnimCurvedHeaderView, 0.0f);
        ViewExtensionKt.afterMeasured(this.rfpAnimCurvedHeaderView, new Function1() { // from class: com.disney.wdpro.opp.dine.order.details.a
            public final Object invoke(Object obj) {
                return this.a.lambda$onReadyForPickupWithoutTransition$8((CurvedHeaderView) obj);
            }
        });
        this.rfpAnimCurvedHeaderView.postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.order.details.e
            @Override // java.lang.Runnable
            public final void run() {
                this.a.addScrollListener();
            }
        }, 50L);
    }

    public void onResume() {
        super.onResume();
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        if (wasabiFoodPodInlinePickupSection != null) {
            wasabiFoodPodInlinePickupSection.onResume();
        }
        if (getPresenter() != null) {
            String arrivalWindowSelected = ((OPPBaseFragment) this).activityActions.getArrivalWindowSelected();
            boolean nowBrickSelected = ((OPPBaseFragment) this).activityActions.getNowBrickSelected(this.nowBrickSelected);
            if (!TextUtils.isEmpty(arrivalWindowSelected)) {
                ((OrderDetailPresenter) getPresenter()).onReturnFromChangeArrivalWindow(nowBrickSelected, arrivalWindowSelected);
                ((OPPBaseFragment) this).activityActions.clearArrivalWindowSelection();
            }
            ((OrderDetailPresenter) getPresenter()).onFoodPodFragmentResumed();
            if (this.hasToTransition) {
                getDataFromBundle();
            }
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (this.isReadyForPickupScrollListenerAttached) {
            Float f = this.rfpAnimCurvedHeaderYValue;
            if (f != null) {
                bundle.putFloat(ARG_OPP_CURVED_HEADER_Y_VALUE, f.floatValue());
            }
            Float f2 = this.rfpAnimBottomFadeYValue;
            if (f2 != null) {
                bundle.putFloat(ARG_OPP_BOTTOM_FADE_Y_VALUE, f2.floatValue());
            }
            Float f3 = this.rfpAnimBottomFadeOriginalYValue;
            if (f3 != null) {
                bundle.putFloat(ARG_OPP_BOTTOM_FADE_ORIGINAL_Y_VALUE, f3.floatValue());
            }
        }
    }

    public void onSeeOfferDetails(String str) {
        ((OrderDetailPresenter) getPresenter()).onSeeOfferDetailsLinkClick(str);
    }

    public void onStop() {
        if (((OrderDetailPresenter) getPresenter()).shouldMarkFoodPodReturnGeofenceOnStop()) {
            ((OrderDetailPresenter) getPresenter()).markFoodPodReturnGeofenceRequired();
        }
        super.onStop();
    }

    public void onTransitionFromReadyState() {
        this.foodPodPurpleBackgroundActive = false;
        setAnimGuidelinePercent(0.0f);
        this.orderDetailCollapsibleView.resetSummaryChrome();
        resetSummaryRecyclerBackground();
        this.curvedFacilityHeader.setCurvedBackgroundAlpha(1.0f);
        this.orderDetailStatusView.setTextToDefault();
        this.orderDetailCtaView.resetLinkCtaColorsToDefault();
        this.readyForPickupStateScrollListener = null;
        this.nestedScrollView.setOnScrollChangeListener((NestedScrollView.d) null);
        this.rfpAnimGradientFadeView.setVisibility(8);
        this.rfpAnimCurvedHeaderView.setVisibility(8);
        ConstraintLayout constraintLayout = this.root;
        constraintLayout.setBackgroundColor(androidx.core.content.a.getColor(constraintLayout.getContext(), R.color.white));
    }

    public void onTransitionToReadyState(String str, String str2) {
        runPurpleBackgroundTransition(str, str2, null);
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.ptrHeaderView = new PtrOrderDetailsHeader(requireActivity());
        this.orderDetailContainer = (LinearLayout) view.findViewById(R.id.opp_dine_order_detail_container);
        this.loader = view.findViewById(R.id.opp_dine_order_detail_loader);
        this.errorView = view.findViewById(R.id.opp_dine_error_message_view);
        this.notificationWarningView = view.findViewById(R.id.opp_dine_order_detail_notification_warning);
        this.curvedFacilityHeader = view.findViewById(R.id.opp_dine_order_detail_curved_facility_header);
        this.orderDetailStatusView = view.findViewById(R.id.opp_dine_order_detail_status_view);
        this.orderDetailCtaView = view.findViewById(R.id.opp_dine_order_detail_cta_view);
        this.foodPodInlineQrComposeView = view.findViewById(R.id.wasabi_food_pod_inline_qr_compose);
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = new WasabiFoodPodInlinePickupSection(this, this.foodPodInlineQrComposeView, this.orderDetailStatusView, this.orderDetailCtaView, this.wasabiFoodPodViewModelFactory, this);
        this.foodPodInlinePickupSection = wasabiFoodPodInlinePickupSection;
        wasabiFoodPodInlinePickupSection.wireGeofenceGate((OrderDetailPresenter) getPresenter());
        this.disableView = view.findViewById(R.id.opp_dine_order_detail_disable_view);
        this.nestedScrollView = view.findViewById(R.id.opp_dine_order_detail_lockable_nested_scroll_view);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.opp_dine_order_detail_summary_recycler_view);
        this.orderDetailSummaryRecyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.addItemDecoration(new OrderDetailFirstModifierDecorator(getResources()));
        this.orderDetailCollapsibleView = view.findViewById(R.id.opp_dine_order_detail_collapsible_view);
        this.root = view.findViewById(R.id.opp_dine_order_detail_root_layout);
        this.animGuideline = view.findViewById(R.id.opp_dine_ready_for_pickup_anim_guideline);
        this.rfpAnimCurvedHeaderView = view.findViewById(R.id.opp_dine_ready_for_pickup_header_anim_view);
        this.rfpAnimGradientFadeView = view.findViewById(R.id.opp_dine_anim_gradient_fade);
        this.ptrContainer = view.findViewById(R.id.pullToRefreshContainer);
        this.nestedScrollView.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.disney.wdpro.opp.dine.order.details.j
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.a.lambda$onViewCreated$1();
            }
        });
        Context context = getContext();
        if (context != null) {
            this.headerBlueColor = androidx.core.content.a.getColor(context, R.color.opp_dine_order_header_blue);
            this.headerPurpleColor = androidx.core.content.a.getColor(context, R.color.opp_dine_order_header_purple);
        }
        if (bundle != null) {
            onRestoreSavedState(bundle);
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void pauseVnManagerActivity() {
        ((OPPBaseFragment) this).activityActions.pauseVNManagerActivity();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void refreshNotificationWarningMessage(boolean z) {
        if (z) {
            this.notificationWarningView.setVisibility(0);
        } else {
            this.notificationWarningView.setVisibility(8);
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void resetFoodPodPurpleBackgroundIfActive() {
        if (this.foodPodPurpleBackgroundActive) {
            onTransitionFromReadyState();
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void restoreFoodPodCanopyStatusForInlineQr(OrderDetailStatusView.Model model) {
        this.orderDetailStatusView.clearFoodPodStaticIllustration();
        this.orderDetailStatusView.setOrUpdateModel(model);
        this.orderDetailStatusView.setAccessibilityBasedOnState(model);
        if (this.foodPodPurpleBackgroundActive) {
            this.orderDetailStatusView.setTextToWhite();
        } else {
            this.orderDetailStatusView.setTextToDefault();
        }
        syncCollapsibleHeaderAfterOrderDetailPaint();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void resumeVnManagerActivity() {
        ((OPPBaseFragment) this).activityActions.resumeVNManagerActivity();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void scrollToTop() {
        this.nestedScrollView.scrollTo(0, 0);
        if (this.isReadyForPickupScrollListenerAttached) {
            Float fValueOf = Float.valueOf(0.0f);
            this.rfpAnimCurvedHeaderYValue = fValueOf;
            this.rfpAnimCurvedHeaderView.setY(fValueOf.floatValue());
            Float f = this.rfpAnimBottomFadeOriginalYValue;
            this.rfpAnimBottomFadeYValue = f;
            if (f != null) {
                this.rfpAnimGradientFadeView.setY(f.floatValue());
            }
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void setFoodPodInlineErrorBodySpacing(boolean z) {
        this.orderDetailStatusView.setFoodPodInlineErrorBodySpacing(z);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void setNotificationWarningContent(String str, String str2) {
        this.notificationWarningView.setNotificationWarningViewContent(str, str2);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void setPullRefreshHeader(PtrOrderDetailsHeaderCopy ptrOrderDetailsHeaderCopy) {
        this.ptrHeaderView.setCopyModel(ptrOrderDetailsHeaderCopy);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void showCancelOrderLoader() {
        disableScreenWithMessage(getString(R.string.opp_dine_loader_msg_canceling_order_detail));
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void showCtaView(OrderDetailCtaView.Model model) {
        this.orderDetailCtaView.setOrUpdateModel(model);
        this.orderDetailCtaView.setVisibility(0);
        syncFoodPodLinkCtaColors();
        if (this.hasToTransition) {
            this.orderDetailCtaView.performImHereClick(model);
            this.hasToTransition = false;
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putBoolean(ARG_OPP_ORDER_TRANSITION_TO_BEING_PREPARED, false);
            }
        }
    }

    public void showErrorView(String str, String str2) {
        hideOrderDetailViews();
        OppErrorViewBuilder.Builder builder = new OppErrorViewBuilder.Builder();
        builder.icon(OppErrorViewBuilder.AlertIcon.WARNING);
        builder.header(str);
        builder.message(str2);
        this.errorView.setVisibility(0);
        this.errorView.display(builder.build());
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void showFoodPodPickupIssueError(String str, String str2) {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        if (wasabiFoodPodInlinePickupSection != null) {
            wasabiFoodPodInlinePickupSection.hideLoadingPanelForStatusError();
        }
        this.orderDetailStatusView.setVisibility(0);
        if (this.foodPodPurpleBackgroundActive) {
            this.orderDetailStatusView.setTextToWhite(str, str2);
        } else {
            this.orderDetailStatusView.setTextToDefault(str, str2);
        }
        applyMaterialFailureCollapsibleHeaderChrome(this.orderDetailCollapsibleView.isExpanded());
        this.orderDetailStatusView.showFoodPodErrorIllustration();
        this.orderDetailStatusView.announceForAccessibility(str + " " + str2);
        scrollToTop();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void showFoodPodPickupLoadingPanel(String str, String str2, String str3, String str4, String str5, int i, String str6, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, boolean z, boolean z2) {
        this.orderDetailStatusView.clearFoodPodStaticIllustration();
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        if (wasabiFoodPodInlinePickupSection != null) {
            wasabiFoodPodInlinePickupSection.showLoadingPanel(str, str2, str3, str4, str5, Integer.valueOf(i), str6, entryPoint, z, z2);
            scrollToTop();
            syncCollapsibleHeaderAfterOrderDetailPaint();
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void showHeader(String str) {
        ((OPPBaseFragment) this).activityActions.setHeaderTitle(str, str);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void showInlineFoodPodQr(String str, String str2, String str3, String str4, String str5, FoodPodPickupQrData foodPodPickupQrData, int i, String str6, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, boolean z, boolean z2) {
        this.orderDetailStatusView.clearFoodPodStaticIllustration();
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        if (wasabiFoodPodInlinePickupSection != null) {
            wasabiFoodPodInlinePickupSection.showWithInitialData(str, str2, str3, str4, str5, foodPodPickupQrData, Integer.valueOf(i), str6, entryPoint, z, z2);
            scrollToTop();
        }
    }

    public void showMissingFieldsError() {
        OppErrorViewBuilder.Builder builderMessage = new OppErrorViewBuilder.Builder().icon(OppErrorViewBuilder.AlertIcon.DINNING).header(getString(R.string.opp_dine_order_detail_mobile_ordering_unavailable)).message(getString(R.string.opp_list_no_results_subtitle));
        this.errorView.setVisibility(0);
        this.errorView.display(builderMessage.build());
        this.orderDetailContainer.setVisibility(8);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void showOrderDetail(OrderDetailModelWrapper orderDetailModelWrapper) {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        boolean z = wasabiFoodPodInlinePickupSection != null && wasabiFoodPodInlinePickupSection.getVisible();
        this.curvedFacilityHeader.setText(orderDetailModelWrapper.getOrderDetailHeaderFacilityModel());
        this.curvedFacilityHeader.setVisibility(0);
        this.orderDetailStatusView.setOrUpdateModel(orderDetailModelWrapper.getOrderDetailStatusModel());
        this.orderDetailStatusView.setAccessibilityBasedOnState(orderDetailModelWrapper.getOrderDetailStatusModel());
        if (!z) {
            this.orderDetailStatusView.setVisibility(0);
        }
        this.orderDetailCollapsibleView.setOrUpdateModel(orderDetailModelWrapper.getCollapsibleModel());
        if (!z) {
            this.orderDetailCollapsibleView.setVisibility(0);
        }
        this.orderDetailContainer.setVisibility(0);
        this.summaryViewAdapter.setOrderDetails(orderDetailModelWrapper);
        this.rfpSummaryViewAdapter.setOrderDetails(orderDetailModelWrapper);
        this.wasabiSummaryViewAdapter.setOrderDetails(orderDetailModelWrapper);
        if (orderDetailModelWrapper.getOrderState() != 3) {
            scrollToTop();
        }
        syncCollapsibleHeaderAfterOrderDetailPaint();
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void showPrepareOrderLoader(boolean z) {
        if (z) {
            disableScreenWithMessage("");
        } else {
            disableScreenWithMessage(getString(R.string.opp_dine_loader_msg_preparing_order_details));
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void startFoodPodPurpleBackgroundTransition(String str, String str2, FoodPodPurpleTransitionCallback foodPodPurpleTransitionCallback) {
        this.orderDetailStatusView.clearFoodPodStaticIllustration();
        this.foodPodPurpleBackgroundActive = true;
        runPurpleBackgroundTransition(str, str2, foodPodPurpleTransitionCallback);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void syncOrderSummaryChrome(OrderDetailSummaryChrome orderDetailSummaryChrome) {
        syncCollapsibleHeaderChrome(orderDetailSummaryChrome, this.orderDetailCollapsibleView.isExpanded());
        if (!this.orderDetailCollapsibleView.isExpanded()) {
            resetSummaryRecyclerBackground();
            return;
        }
        this.summaryViewAdapter.removeExpandedItems();
        this.rfpSummaryViewAdapter.removeExpandedItems();
        this.wasabiSummaryViewAdapter.removeExpandedItems();
        BaseOrderDetailSummaryViewAdapter baseOrderDetailSummaryViewAdapterSummaryAdapterForChrome = summaryAdapterForChrome(orderDetailSummaryChrome);
        this.orderDetailSummaryRecyclerView.setAdapter(baseOrderDetailSummaryViewAdapterSummaryAdapterForChrome);
        baseOrderDetailSummaryViewAdapterSummaryAdapterForChrome.addCollapsibleItems();
        applySummaryRecyclerBackground(orderDetailSummaryChrome, true);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void teardownInlineFoodPodPickup() {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        if (wasabiFoodPodInlinePickupSection != null) {
            wasabiFoodPodInlinePickupSection.teardownForTerminalOrder();
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void updateCollapsibleViewState(boolean z, OrderDetailSummaryChrome orderDetailSummaryChrome) {
        if (z) {
            this.summaryViewAdapter.removeExpandedItems();
            this.rfpSummaryViewAdapter.removeExpandedItems();
            this.wasabiSummaryViewAdapter.removeExpandedItems();
            resetSummaryRecyclerBackground();
            syncCollapsibleHeaderChrome(orderDetailSummaryChrome, false);
            return;
        }
        BaseOrderDetailSummaryViewAdapter baseOrderDetailSummaryViewAdapterSummaryAdapterForChrome = summaryAdapterForChrome(orderDetailSummaryChrome);
        this.orderDetailSummaryRecyclerView.setAdapter(baseOrderDetailSummaryViewAdapterSummaryAdapterForChrome);
        baseOrderDetailSummaryViewAdapterSummaryAdapterForChrome.addCollapsibleItems();
        applySummaryRecyclerBackground(orderDetailSummaryChrome, true);
        syncCollapsibleHeaderChrome(orderDetailSummaryChrome, true);
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void updateFoodPodOrderContext(String str, String str2, int i, boolean z, boolean z2) {
        WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.foodPodInlinePickupSection;
        if (wasabiFoodPodInlinePickupSection != null) {
            wasabiFoodPodInlinePickupSection.updateOrderContext(str, str2, i, z, z2);
        }
    }

    @Override // com.disney.wdpro.opp.dine.order.details.OrderDetailView
    public void updateOrderStatusViews(OrderDetailStatusView.Model model) {
        scrollToTop();
        this.orderDetailStatusView.setOrUpdateModel(model);
        this.orderDetailStatusView.setAccessibilityBasedOnState(model);
    }

    private void applyMaterialFailureCollapsibleHeaderChrome(boolean z) {
        if (z) {
            this.orderDetailCollapsibleView.setStandardMoSummaryHeaderChrome();
        } else {
            this.orderDetailCollapsibleView.setTextToWhite();
        }
    }

    public static FragmentNavigationEntry createFragmentNavigationEntry(OppOrder oppOrder, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        FragmentNavigationEntry.b bVar = new FragmentNavigationEntry.b(newInstance(oppOrder, str, z3, z4, z5, z6));
        if (z2) {
            bVar.withAnimations(new com.disney.wdpro.support.anim.e());
        }
        if (z5) {
            bVar.l();
        }
        if (z) {
            bVar.m();
        }
        return bVar.withLoginCheck().k();
    }

    public static FragmentNavigationEntry createFragmentNavigationEntryForDeepLinkOrderId(String str, boolean z, boolean z2, boolean z3, boolean z4, String str2) {
        FragmentNavigationEntry.b bVarM = new FragmentNavigationEntry.b(newInstanceWithDeepLinkFlag(str, z, z2, z4, z3, str2)).m();
        if (z3) {
            bVarM.l();
        }
        return bVarM.k();
    }

    public static FragmentNavigationEntry createFragmentNavigationEntryForOrderId(String str, boolean z, boolean z2, boolean z3) {
        FragmentNavigationEntry.b bVarM = new FragmentNavigationEntry.b(newInstanceWithOrderId(str, z, z2, z3)).m();
        if (z3) {
            bVarM.l();
        }
        return bVarM.k();
    }

    private static OrderDetailFragment newInstanceWithDeepLinkFlag(String str, boolean z, boolean z2, boolean z3, boolean z4, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(ARG_OPP_ORDER_ID, str);
        bundle.putBoolean(ARG_OPP_ORDER_TRANSITION_TO_BEING_PREPARED, z);
        bundle.putBoolean(ARG_SHOW_PROGRESS_BAR_ANIM, z2);
        bundle.putBoolean(ARG_OPP_DEEP_LINK, z3);
        bundle.putBoolean(ARG_OPP_CLEAR_HISTORY, z4);
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString(ARG_OPP_COMPLETION_DEEP_LINK, str2);
        }
        OrderDetailFragment orderDetailFragment = new OrderDetailFragment();
        orderDetailFragment.setArguments(bundle);
        return orderDetailFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public OrderDetailPresenter createPresenter() {
        Bundle arguments = getArguments();
        if (arguments == null || !(arguments.containsKey(ARG_OPP_ORDER) || arguments.containsKey(ARG_OPP_ORDER_ID))) {
            throw new IllegalArgumentException("Fragment created without OppOrder param.");
        }
        OppOrder serializable = arguments.getSerializable(ARG_OPP_ORDER);
        String string = arguments.getString(ARG_OPP_ORDER_ID, null);
        if (serializable == null && string == null) {
            throw new IllegalArgumentException("Fragment created without valid OppOrder param.");
        }
        return this.listener.getOrderDetailSubComponent().getOrderDetailPresenter();
    }

    public void displayErrorBanner(String str, int i, boolean z, ErrorBannerFragment.d dVar, String str2) {
        ((OPPBaseFragment) this).activityActions.showErrorBanner(str, str2, ERROR_BANNER_TAG, com.disney.wdpro.support.dialog.c.c.SERVICE_ERROR, z, dVar);
    }
}
