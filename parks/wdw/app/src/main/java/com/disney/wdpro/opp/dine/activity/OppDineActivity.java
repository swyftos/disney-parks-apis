package com.disney.wdpro.opp.dine.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.e;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.commons.deeplink.q0;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.activity.di.OppDineActivitySubcomponent;
import com.disney.wdpro.opp.dine.atw.order_limit_reached.ArrivalWindowOrderLimitReachedFragment;
import com.disney.wdpro.opp.dine.atw.order_limit_reached.di.ArrivalWindowOrderLimitReachedModule;
import com.disney.wdpro.opp.dine.atw.order_limit_reached.di.ArrivalWindowOrderLimitReachedSubComponent;
import com.disney.wdpro.opp.dine.cart_loader.CartLoaderFragment;
import com.disney.wdpro.opp.dine.cart_loader.di.CartLoaderModule;
import com.disney.wdpro.opp.dine.cart_loader.di.CartLoaderSubComponent;
import com.disney.wdpro.opp.dine.common.FrozenArrivalWindow;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.OppStackActivity;
import com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.PromoDetails;
import com.disney.wdpro.opp.dine.di.OppDineComponentProvider;
import com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsFragment;
import com.disney.wdpro.opp.dine.dine_plan_options.di.DinePlanOptionsModule;
import com.disney.wdpro.opp.dine.dine_plan_options.di.DinePlanOptionsSubComponent;
import com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherFragment;
import com.disney.wdpro.opp.dine.launcher.di.BuyFlowLauncherModule;
import com.disney.wdpro.opp.dine.launcher.di.BuyFlowLauncherSubComponent;
import com.disney.wdpro.opp.dine.model.CardsProcessedResponse;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.di.MobileOrderArrivalWindowErrorModule;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.di.MobileOrderArrivalWindowErrorSubComponent;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorFragment;
import com.disney.wdpro.opp.dine.mvvm.balance.di.MobileOrderDinePlanBalanceComponent;
import com.disney.wdpro.opp.dine.mvvm.balance.di.MobileOrderDinePlanBalanceModule;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.MobileOrderDinePlanBalanceFragment;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartFragment;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.di.MobileOrderCartFragmentModule;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.di.MobileOrderCartFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.di.MobileOrderChangeArrivalWindowModule;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.di.MobileOrderChangeArrivalWindowSubcomponent;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowFragment;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartFragment;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di.MobileOrderDinePlanCartFragmentModule;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di.MobileOrderDinePlanCartFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;
import com.disney.wdpro.opp.dine.mvvm.learn_more.di.SipAndSavorLearnMoreModule;
import com.disney.wdpro.opp.dine.mvvm.learn_more.di.SipAndSavorLearnMoreSubComponent;
import com.disney.wdpro.opp.dine.mvvm.learn_more.presentation.SipAndSavorLearnMoreFragment;
import com.disney.wdpro.opp.dine.mvvm.menu.di.MobileOrderMenuModule;
import com.disney.wdpro.opp.dine.mvvm.menu.di.MobileOrderMenuSubComponent;
import com.disney.wdpro.opp.dine.mvvm.menu.di.MobileOrderSubMenuModule;
import com.disney.wdpro.opp.dine.mvvm.menu.di.MobileOrderSubMenuSubComponent;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuFragment;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderSubMenuFragment;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersFragment;
import com.disney.wdpro.opp.dine.mvvm.offers.di.MobileOrderOfferDetailsModule;
import com.disney.wdpro.opp.dine.mvvm.offers.di.MobileOrderOfferDetailsSubComponent;
import com.disney.wdpro.opp.dine.mvvm.offers.presentation.MobileOrderOfferDetailsFragment;
import com.disney.wdpro.opp.dine.mvvm.product.di.MobileOrderProductModule;
import com.disney.wdpro.opp.dine.mvvm.product.di.MobileOrderProductSubComponent;
import com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderProductFragment;
import com.disney.wdpro.opp.dine.mvvm.promo.di.MobileOrderPromotionsModule;
import com.disney.wdpro.opp.dine.mvvm.promo.di.MobileOrderPromotionsSubComponent;
import com.disney.wdpro.opp.dine.mvvm.promo.presentation.MobileOrderPromotionsFragment;
import com.disney.wdpro.opp.dine.mvvm.timeup.di.MobileOrderTimeUpFragmentModule;
import com.disney.wdpro.opp.dine.mvvm.timeup.di.MobileOrderTimeUpFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.timeup.presentation.MobileOrderTimeUpFragment;
import com.disney.wdpro.opp.dine.mvvm.warning.presentation.MobileOrderAlcoholWarningActivity;
import com.disney.wdpro.opp.dine.mvvm.wasabi.di.WasabiFoodPodOrderDetailModule;
import com.disney.wdpro.opp.dine.mvvm.wasabi.di.WasabiFoodPodOrderDetailSubComponent;
import com.disney.wdpro.opp.dine.mvvm.webpage.di.MobileOrderWebPageModule;
import com.disney.wdpro.opp.dine.mvvm.webpage.di.MobileOrderWebPageSubcomponent;
import com.disney.wdpro.opp.dine.mvvm.webpage.presentation.MobileOrderWebPageFragment;
import com.disney.wdpro.opp.dine.order.details.OrderDetailFragment;
import com.disney.wdpro.opp.dine.order.details.di.OrderDetailModule;
import com.disney.wdpro.opp.dine.order.details.di.OrderDetailSubComponent;
import com.disney.wdpro.opp.dine.review.OppDpayAnalyticsService;
import com.disney.wdpro.opp.dine.review.PaymentFragmentDataWrapper;
import com.disney.wdpro.opp.dine.review.RestaurantClosedErrorFragment;
import com.disney.wdpro.opp.dine.review.ReviewAndPurchaseFragment;
import com.disney.wdpro.opp.dine.review.di.RestaurantClosedErrorModule;
import com.disney.wdpro.opp.dine.review.di.RestaurantClosedErrorSubComponent;
import com.disney.wdpro.opp.dine.review.di.ReviewAndPurchaseModule;
import com.disney.wdpro.opp.dine.review.di.ReviewAndPurchaseSubComponent;
import com.disney.wdpro.opp.dine.ui.arrival_window.error_state.ArrivalWindowErrorStateFragment;
import com.disney.wdpro.opp.dine.ui.arrival_window.error_state.di.ArrivalWindowErrorStateModule;
import com.disney.wdpro.opp.dine.ui.arrival_window.error_state.di.ArrivalWindowErrorStateSubComponent;
import com.disney.wdpro.opp.dine.ui.model.CouponPair;
import com.disney.wdpro.opp.dine.ui.model.MenuProductWrapper;
import com.disney.wdpro.opp.dine.ui.util.OppConfirmPanelListener;
import com.disney.wdpro.opp.dine.ui.widget.HeaderCartButton;
import com.disney.wdpro.opp.dine.util.OppCountDownTimer;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import com.disney.wdpro.opp.dine.util.OppDineViewUtils;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.DpayHighTrustError;
import com.disney.wdpro.support.dialog.Banner;
import com.google.common.base.y;
import gp.x;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public class OppDineActivity extends OppStackActivity implements OppDineActivityView, MobileOrderProductFragment.Listener, MobileOrderDinePlanCartFragment.Listener, MobileOrderMenuFragment.Listener, MobileOrderSubMenuFragment.Listener, OrderDetailFragment.Listener, ReviewAndPurchaseFragment.Listener, BuyFlowBaseFragment.BuyFlowActions, MobileOrderWebPageFragment.Listener, MobileOrderDinePlanBalanceFragment.Listener, BuyFlowLauncherFragment.Listener, CartLoaderFragment.Listener, DinePlanOptionsFragment.Listener, MobileOrderOfferDetailsFragment.Listener, MobileOrderPromotionsFragment.Listener, MobileOrderChangeArrivalWindowFragment.Listener, ArrivalWindowErrorStateFragment.Listener, MobileOrderTimeUpFragment.Listener, ArrivalWindowOrderLimitReachedFragment.Listener, RestaurantClosedErrorFragment.Listener, PaymentFragment.OnPaymentReadyListener, OppCountDownTimer.Listener, SipAndSavorLearnMoreFragment.Listener, MobileOrderCartFragment.Listener, MobileOrderBaseFragment.Listener, MobileOrderArrivalWindowErrorFragment.Listener, NavigationProvider {
    private static final String EXTRA_ARGS_ARRIVAL_WINDOW_INFO = "extraArrivalWindowInfo";
    private static final String EXTRA_ARGS_ATW_OFFER_ID = "extraAtwOfferId";
    private static final String EXTRA_ARGS_AUTO_SELECT_ARRIVAL_WINDOW = "EXTRA_ARGS_AUTO_SELECT_ARRIVAL_WINDOW";
    private static final String EXTRA_ARGS_COMPLETION_DEEP_LINK = "extraCompletionDeepLink";
    private static final String EXTRA_ARGS_FACILITY_ID = "extraFacilityId";
    private static final String EXTRA_ARGS_FACILITY_INFO = "extraFacilityInfo";
    private static final String EXTRA_ARGS_IS_DEEPLINK = "IS_DEEPLINK";
    private static final String EXTRA_ARGS_IS_QR_CODE = "IS_QR_CODE";
    private static final String EXTRA_ARGS_OPP_FEATURE_GATING_PASSED = "extra_args_opp_feature_gating_passed";
    private static final String EXTRA_NOW_BRICK_SELECTED = "now_brick_selected";
    private static final Long INACTIVITY_TIME_IN_MILLIS = 1800000L;
    private static final Long ON_READY_TO_PROCESS_DELAY = 500L;
    private static final Long ON_READY_TO_PROCESS_INTERVAL = 100L;
    private static final String PARENT_CLASS = "parent_class";
    private static final String PAYMENT_FRAGMENT_HMAC_VERSION = "3";
    private String arrivalWindowSelected;
    private List<BasicCardDetails> cardDetails;
    private String cartFragmentTag;
    private j80.b confirmPanelListener;
    private HeaderCartButton headerCartButton;
    private OppCountDownTimer onReadyToProcessTimer;
    private OppCountDownTimer oppCountDownTimer;
    private OppDineActivitySubcomponent oppDineActivitySubComponent;
    private Class parentClass;
    private PaymentFragment paymentFragment;
    private OppDpayAnalyticsService paymentFragmentAnalyticsService;
    private OppDineActivityPresenter presenter;
    private boolean shouldReinitializePaymentSheet = false;
    private boolean nowBrickSelected = false;
    private boolean needToPullNowBrickSelectedFlag = false;
    private boolean paymentReady = false;

    private void addBackStackChangeListener() {
        getSupportFragmentManager().m(new FragmentManager.o() { // from class: com.disney.wdpro.opp.dine.activity.a
            public final void onBackStackChanged() {
                this.a.lambda$addBackStackChangeListener$1();
            }
        });
    }

    private void clearPaymentFragment() {
        PaymentFragment paymentFragment = this.paymentFragment;
        if (paymentFragment != null) {
            paymentFragment.clearDataAbandonOrder();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void consumeIntentOrRestoreState(Bundle bundle) {
        if (isValidBundleExtras()) {
            if (bundle == null) {
                handleLaunchType(getIntent().getExtras());
            } else {
                this.presenter.onRestore(bundle);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View createCartHeaderButton(View.OnClickListener onClickListener) {
        int asCartCount = OppDineViewUtils.getAsCartCount(getSession().getCart().getTotalItemCount());
        boolean z = asCartCount == 0;
        this.headerCartButton.setCounterText(z ? "" : Integer.toString(asCartCount));
        this.headerCartButton.setContentDescription(getString(R.string.opp_dine_accessibility_cart_button, Integer.valueOf(asCartCount)));
        this.headerCartButton.setCounterIconAppearance(z ? R.string.icon_shop_disney_parks_bag : R.string.icon_shop_disney_parks_cart_bag);
        this.headerCartButton.setOnClickListener(onClickListener);
        return this.headerCartButton;
    }

    private j80.b createCustomConfirmPanelListener() {
        return new OppConfirmPanelListener() { // from class: com.disney.wdpro.opp.dine.activity.OppDineActivity.2
            public void onNoReturn() {
                OppDineActivity.this.presenter.onDismissConfirmPanel();
            }

            public void onYesCancel() {
                OppDineActivity.this.presenter.onDismissArrivalWindowFlow();
            }
        };
    }

    private static Intent createIntent(Context context) {
        return new Intent(context, (Class<?>) OppDineActivity.class);
    }

    @Deprecated
    public static IntentNavigationEntry createIntentNavigationToMenuList(Context context, String str) {
        return createIntentNavigationToMenuList(context, str, null, null, null, false, false);
    }

    private static Intent createMenuListIntent(Context context, x xVar, FrozenArrivalWindow frozenArrivalWindow, Class cls, boolean z, boolean z2, boolean z3) {
        Intent intentCreateIntent = createIntent(context);
        if (xVar != null) {
            intentCreateIntent.putExtra(EXTRA_ARGS_FACILITY_INFO, (Serializable) xVar);
            intentCreateIntent.putExtra(EXTRA_ARGS_FACILITY_ID, xVar.getId());
        }
        if (frozenArrivalWindow != null) {
            intentCreateIntent.putExtra(EXTRA_ARGS_ARRIVAL_WINDOW_INFO, frozenArrivalWindow);
        }
        if (z2) {
            intentCreateIntent.putExtra(OppStackActivity.EXTRA_HIDE_DISMISS_ICON, true);
        }
        intentCreateIntent.putExtra(PARENT_CLASS, cls);
        intentCreateIntent.putExtra(EXTRA_ARGS_OPP_FEATURE_GATING_PASSED, z);
        intentCreateIntent.putExtra(EXTRA_NOW_BRICK_SELECTED, z3);
        return intentCreateIntent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String getCompletionDeepLink() {
        if (isValidBundleExtras()) {
            return getIntent().getExtras().getString("extraCompletionDeepLink");
        }
        return null;
    }

    private void goToOrderDetailsFragment(OppOrder oppOrder, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ((d) this).navigator.o(OrderDetailFragment.createFragmentNavigationEntry(oppOrder, getCompletionDeepLink(), z, z2, z3, z4, true, z5));
    }

    private void handleLaunchType(Bundle bundle) {
        setAffiliationsIfPresent();
        x xVar = (x) bundle.getSerializable(EXTRA_ARGS_FACILITY_INFO);
        FrozenArrivalWindow frozenArrivalWindow = (FrozenArrivalWindow) bundle.getParcelable(EXTRA_ARGS_ARRIVAL_WINDOW_INFO);
        boolean z = bundle.getBoolean(EXTRA_ARGS_OPP_FEATURE_GATING_PASSED, false);
        if (frozenArrivalWindow != null) {
            this.presenter.setFrozenArrivalWindowToSession(frozenArrivalWindow, this.nowBrickSelected);
        }
        String string = bundle.getString(EXTRA_ARGS_ATW_OFFER_ID);
        boolean z2 = bundle.getBoolean(EXTRA_ARGS_IS_QR_CODE, false);
        boolean z3 = bundle.getBoolean(EXTRA_ARGS_IS_DEEPLINK, false);
        boolean z4 = bundle.getBoolean(EXTRA_ARGS_AUTO_SELECT_ARRIVAL_WINDOW, false);
        if (xVar == null) {
            startBuyFlow(bundle.getString(EXTRA_ARGS_FACILITY_ID), z, string, z2, z3, z4);
        } else {
            startBuyFlow(xVar, z, string, z2, z3, z4);
        }
    }

    private void handleOnBackPressed() {
        Fragment fragmentO0 = getSupportFragmentManager().o0(R.id.fragment_container);
        this.presenter.handleConfirmPanelEnabled(fragmentO0);
        this.presenter.onBackPressed(fragmentO0);
    }

    private void initInactivityTimer() {
        if (this.oppCountDownTimer == null) {
            OppCountDownTimer oppCountDownTimer = new OppCountDownTimer(INACTIVITY_TIME_IN_MILLIS.longValue(), this);
            this.oppCountDownTimer = oppCountDownTimer;
            oppCountDownTimer.start();
        }
    }

    private void initOnReadyToProcessTimer() {
        if (this.onReadyToProcessTimer == null) {
            this.onReadyToProcessTimer = new OppCountDownTimer(ON_READY_TO_PROCESS_DELAY.longValue(), ON_READY_TO_PROCESS_INTERVAL.longValue(), new OppCountDownTimer.Listener() { // from class: com.disney.wdpro.opp.dine.activity.b
                public final void onTimerOver() {
                    this.a.lambda$initOnReadyToProcessTimer$0();
                }
            });
            this.presenter.displayLoader();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean isValidBundleExtras() {
        Intent intent = getIntent();
        return (intent == null || intent.getExtras() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addBackStackChangeListener$1() {
        Fragment fragmentO0 = getSupportFragmentManager().o0(R.id.fragment_container);
        this.presenter.handleBackStateChange(getSupportFragmentManager().y0(), fragmentO0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initOnReadyToProcessTimer$0() {
        this.presenter.onReadyToProcess(this.paymentReady, this.cardDetails);
    }

    private void navigate(NavigationEntry navigationEntry) {
        if (this.presenter.isShouldNavigate()) {
            ((d) this).navigator.o(navigationEntry);
        }
    }

    private void popFragmentByTag(@NotNull String str) {
        if (y.b(str)) {
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.y0() > 0) {
            supportFragmentManager.l1(str, 0);
        }
    }

    private void restartOnReadyToProcessTimer() {
        OppCountDownTimer oppCountDownTimer = this.onReadyToProcessTimer;
        if (oppCountDownTimer != null) {
            oppCountDownTimer.cancel();
            this.onReadyToProcessTimer.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setAffiliationsIfPresent() {
        com.disney.wdpro.fnb.commons.util.x xVar = com.disney.wdpro.fnb.commons.util.x.INSTANCE;
        String strD = xVar.d(this, "HomeListPreferences", "HomeListAffiliationsKey", "");
        xVar.g(this, "HomeListPreferences", "HomeListAffiliationsKey");
        this.presenter.setAffiliationsToSession(strD);
    }

    private void showArrivalWindowTimesUpScreenWithBodyMsg(String str, String str2) {
        disableConfirmPanel();
        ((d) this).navigator.d();
        ((d) this).navigator.o(MobileOrderTimeUpFragment.newInstance(str, str2));
    }

    private void startBuyFlow(String str, boolean z, String str2, boolean z2, boolean z3, boolean z4) {
        ((d) this).navigator.o(BuyFlowLauncherFragment.createNavigationEntry(str, z, this.nowBrickSelected, str2, z2, z3, this.parentClass, z4, getCompletionDeepLink()));
    }

    private void stopInactivityTimer() {
        OppCountDownTimer oppCountDownTimer = this.oppCountDownTimer;
        if (oppCountDownTimer != null) {
            oppCountDownTimer.cancel();
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public void addCartHeaderButton(View.OnClickListener onClickListener) {
        this.oppActions.addHeaderRightView(createCartHeaderButton(onClickListener));
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherFragment.Listener
    public void blockBackAction(boolean z) {
        this.presenter.blockBackPress(z);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppStackActivity, com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.BackPressBlocker
    public void blockBackPress(boolean z) {
        this.presenter.blockBackPress(z);
    }

    public void canUseNavLink(boolean z, CardTypeEnum cardTypeEnum) {
        this.presenter.onCanUseNavLink(z, cardTypeEnum);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppStackActivity, com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.ArrivalWindowSelectedSetter
    public void clearArrivalWindowSelection() {
        this.arrivalWindowSelected = null;
    }

    public ArrivalWindowErrorStateSubComponent createAndGetArrivalWindowErrorStateComponent() {
        return this.oppDineActivitySubComponent.plus(new ArrivalWindowErrorStateModule());
    }

    @Override // com.disney.wdpro.opp.dine.atw.order_limit_reached.ArrivalWindowOrderLimitReachedFragment.Listener
    public ArrivalWindowOrderLimitReachedSubComponent createArrivalWindowOrderLimitReachedComponent() {
        return this.oppDineActivitySubComponent.plus(new ArrivalWindowOrderLimitReachedModule());
    }

    public MobileOrderTimeUpFragmentSubComponent createTimeUpFragmentSubComponent() {
        return this.oppDineActivitySubComponent.plus(new MobileOrderTimeUpFragmentModule());
    }

    public WasabiFoodPodOrderDetailSubComponent createWasabiFoodPodOrderDetailSubComponent() {
        return this.oppDineActivitySubComponent.plus(new WasabiFoodPodOrderDetailModule());
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public void disableCartHeaderButton() {
        HeaderCartButton headerCartButton = this.headerCartButton;
        if (headerCartButton != null) {
            headerCartButton.setEnabled(false);
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public void dismissBuyFlow() {
        disableConfirmPanel();
        supportFinishAfterTransition();
    }

    @Override // com.disney.wdpro.opp.dine.activity.OppDineActivityView
    public void dismissFlow() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.activity.OppDineActivityView
    public void displayArrivalWindowThawWarning(String str) {
        this.oppActions.showErrorBanner(str, getString(R.string.opp_dine_arrival_window_time_is_up_banner_title), OppDineActivity.class.getSimpleName(), Banner.c.NETWORK_ERROR, false, null);
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public void displayCartHeaderButton() {
        HeaderCartButton headerCartButton = this.headerCartButton;
        if (headerCartButton != null) {
            headerCartButton.setVisibility(0);
        }
    }

    public void displayErrorMessage(String str) {
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public void enableCartHeaderButton() {
        HeaderCartButton headerCartButton = this.headerCartButton;
        if (headerCartButton != null) {
            headerCartButton.setEnabled(true);
        }
    }

    public void enableConfirmPanelForArrivalWindows() {
        enableConfirmPanel();
        attachActionListener(this.confirmPanelListener);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppStackActivity, com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.ArrivalWindowSelectedSetter
    @NotNull
    public String getArrivalWindowSelected() {
        String str = this.arrivalWindowSelected;
        return str != null ? str : "";
    }

    @Override // com.disney.wdpro.opp.dine.cart_loader.CartLoaderFragment.Listener
    public CartLoaderSubComponent getCartLoaderSubComponent() {
        return this.oppDineActivitySubComponent.plus(new CartLoaderModule());
    }

    public MobileOrderDinePlanBalanceComponent getDinePlanBalanceSubComponent() {
        return this.oppDineActivitySubComponent.plus(new MobileOrderDinePlanBalanceModule());
    }

    @NotNull
    public MobileOrderDinePlanCartFragmentSubComponent getDinePlanCartSubComponent() {
        return this.oppDineActivitySubComponent.plus(new MobileOrderDinePlanCartFragmentModule());
    }

    @Override // com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsFragment.Listener
    public DinePlanOptionsSubComponent getDinePlanOptionsSubComponent() {
        return this.oppDineActivitySubComponent.plus(new DinePlanOptionsModule());
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherFragment.Listener
    public BuyFlowLauncherSubComponent getDinePlanTutorialSubComponent() {
        return this.oppDineActivitySubComponent.plus(new BuyFlowLauncherModule());
    }

    public MobileOrderCartFragmentSubComponent getMobileOrderCartFragmentSubComponent() {
        return this.oppDineActivitySubComponent.plus(new MobileOrderCartFragmentModule());
    }

    public MobileOrderChangeArrivalWindowSubcomponent getMobileOrderChangeArrivalWindowSubComponent() {
        return this.oppDineActivitySubComponent.plus(new MobileOrderChangeArrivalWindowModule());
    }

    public MobileOrderMenuSubComponent getMobileOrderMenuSubComponent() {
        return this.oppDineActivitySubComponent.plus(new MobileOrderMenuModule());
    }

    public MobileOrderOfferDetailsSubComponent getMobileOrderOfferDetailsSubComponent() {
        return this.oppDineActivitySubComponent.plus(new MobileOrderOfferDetailsModule());
    }

    public MobileOrderProductSubComponent getMobileOrderProductSubComponent() {
        return this.oppDineActivitySubComponent.plus(new MobileOrderProductModule());
    }

    public MobileOrderPromotionsSubComponent getMobileOrderPromotionsSubComponent() {
        return this.oppDineActivitySubComponent.plus(new MobileOrderPromotionsModule());
    }

    public MobileOrderArrivalWindowErrorSubComponent getMobileOrderRecommendArrivalWindowFragmentSubComponent() {
        return this.oppDineActivitySubComponent.plus(new MobileOrderArrivalWindowErrorModule());
    }

    public SipAndSavorLearnMoreSubComponent getMobileOrderSipAndSavorSubComponent() {
        return this.oppDineActivitySubComponent.plus(new SipAndSavorLearnMoreModule());
    }

    public MobileOrderSubMenuSubComponent getMobileOrderSubMenuSubComponent() {
        return this.oppDineActivitySubComponent.plus(new MobileOrderSubMenuModule());
    }

    public MobileOrderWebPageSubcomponent getMobileOrderWebPageSubComponent() {
        return this.oppDineActivitySubComponent.plus(new MobileOrderWebPageModule());
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public c getNavigator() {
        return ((d) this).navigator;
    }

    public OrderDetailSubComponent getOrderDetailSubComponent() {
        return this.oppDineActivitySubComponent.plus(new OrderDetailModule());
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public PaymentFragment getPaymentFragment() {
        return this.paymentFragment;
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public PaymentFragment getPaymentFragmentOrUpdatePrice(PaymentFragmentDataWrapper paymentFragmentDataWrapper) {
        PaymentFragment paymentFragment = this.paymentFragment;
        if (paymentFragment == null || this.shouldReinitializePaymentSheet) {
            this.presenter.onPaymentSheetInitializing();
            this.paymentFragment = PaymentFragment.newInstance(paymentFragmentDataWrapper.getSessionId(), paymentFragmentDataWrapper.getClientId(), paymentFragmentDataWrapper.getAuthToken(), paymentFragmentDataWrapper.getHmac(), paymentFragmentDataWrapper.getUseLoader(), false, PaymentDisplayType.HYPERION, false, PAYMENT_FRAGMENT_HMAC_VERSION, this.paymentFragmentAnalyticsService, true);
            this.shouldReinitializePaymentSheet = false;
        } else {
            paymentFragment.updatePrice(((double) paymentFragmentDataWrapper.getNonDinePlanPrice()) / 100.0d);
        }
        return this.paymentFragment;
    }

    @NotNull
    public RestaurantClosedErrorSubComponent getRestaurantClosedErrorSubComponent() {
        return this.oppDineActivitySubComponent.plus(new RestaurantClosedErrorModule());
    }

    public ReviewAndPurchaseSubComponent getReviewAndPurchaseSubComponent() {
        return this.oppDineActivitySubComponent.plus(new ReviewAndPurchaseModule());
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public OppSession getSession() {
        return this.presenter.getSession();
    }

    @Override // com.disney.wdpro.opp.dine.cart_loader.CartLoaderFragment.Listener
    public void goToCart() {
        navigate(MobileOrderCartFragment.Companion.createNavigationEntry());
    }

    @Override // com.disney.wdpro.opp.dine.cart_loader.CartLoaderFragment.Listener
    public void goToCartScreenFromCartLoader(boolean z) {
        navigate(MobileOrderDinePlanCartFragment.Companion.newInstance(z, getSession()));
    }

    public void goToDinePlanBalanceScreen() {
        navigate(MobileOrderDinePlanBalanceFragment.Companion.createNavigationEntry());
    }

    public void goToDinePlanOptionsScreen(CartEntry cartEntry, HashMap<String, CouponPair> map) {
        navigate(DinePlanOptionsFragment.createFragmentNavigationEntry(cartEntry, map));
    }

    public void goToEditProductInCart(CartEntry cartEntry) {
        navigate(MobileOrderProductFragment.createNavigationEntryForEditProduct(cartEntry));
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherFragment.Listener
    public void goToFindAnotherRestaurantFromLauncher() {
        navigateToFacilitiesScreenAndCloseCurrent();
    }

    public void goToMenuScreenFromCart() {
        onViewMenuFromCart();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherFragment.Listener
    public void goToMenuScreenFromLauncher() {
        ((d) this).navigator.o(MobileOrderMenuFragment.createNavigationEntryFadeIn());
    }

    public void goToMenuScreenFromReview() {
        onViewMenuFromCart();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherFragment.Listener
    public void goToMenuScreenFromTutorial() {
        ((d) this).navigator.o(MobileOrderMenuFragment.createNavigationEntryStepRight());
    }

    public void goToMyOrdersFromReviewAndPurchaseWithErrorMessage(String str) {
        disableConfirmPanel();
        ((d) this).navigator.d();
        ((d) this).navigator.o(MobileOrderMyOrdersFragment.Companion.createNavigationEntryWithErrorMessage(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void goToNotificationSettingScreen(String str) {
        startActivity(new Intent(str));
    }

    public void goToProductScreen(MenuProductWrapper menuProductWrapper) {
        navigate(MobileOrderProductFragment.createNavigationEntry(menuProductWrapper));
    }

    public void goToReviewAndPurchaseScreen() {
        this.cartFragmentTag = MobileOrderDinePlanCartFragment.Companion.getTAG();
        navigate(ReviewAndPurchaseFragment.createNavigationEntry());
    }

    public void goToSubMenuScreen(String str, String str2) {
        navigate(MobileOrderSubMenuFragment.newInstance(str, str2));
    }

    public void goToTermsAndConditions() {
        ((d) this).navigator.o(MobileOrderWebPageFragment.Companion.createNavigationEntryForTermsAndConditions());
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public void hideCartHeaderButton() {
        HeaderCartButton headerCartButton = this.headerCartButton;
        if (headerCartButton != null) {
            headerCartButton.setVisibility(8);
        }
    }

    public void isViewCompact(boolean z) {
    }

    public void modifyProductInCart(CartEntry cartEntry, List<String> list) {
        navigate(MobileOrderProductFragment.createNavigationEntryToModifyProduct(cartEntry, list));
    }

    @Override // com.disney.wdpro.opp.dine.activity.OppDineActivityView, com.disney.wdpro.opp.dine.cart_loader.CartLoaderFragment.Listener, com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsFragment.Listener
    public void navigateOneStepBack() {
        ((d) this).navigator.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void navigateToAlcoholWarningScreen(String str) {
        ((d) this).navigator.o(MobileOrderAlcoholWarningActivity.Companion.newNavigationEntry(this, str));
    }

    public void navigateToCartFromRnP() {
        popFragmentByTag(CartLoaderFragment.TAG);
    }

    public void navigateToCartReview() {
        popFragmentByTag(this.cartFragmentTag);
    }

    public void navigateToChangeArrivalWindowFragment(OppOrder oppOrder, String str) {
        ((d) this).navigator.o(MobileOrderChangeArrivalWindowFragment.Companion.createFragmentNavigationEntry(oppOrder, str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.OppStackActivity, com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.OrderDetailActions
    public void navigateToCompletionDeeplink() {
        String completionDeepLink = getCompletionDeepLink();
        if (y.b(completionDeepLink)) {
            return;
        }
        ((d) this).navigator.o(q0.b(getApplicationContext(), completionDeepLink));
    }

    public void navigateToDiscountFaq(String str, String str2) {
        navigate(MobileOrderWebPageFragment.Companion.createNavigationEntryForUrl(str, str2));
    }

    public void navigateToFacilitiesScreenAndCloseCurrent() {
        this.presenter.navigateToFacilitiesScreenAndCloseCurrent();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherFragment.Listener
    public void navigateToOrdersLimitReachedScreenAndCleanStack() {
        disableConfirmPanel();
        ((d) this).navigator.d();
        ((d) this).navigator.o(ArrivalWindowOrderLimitReachedFragment.createNavigationEntryNoPush());
    }

    public void navigateToPromotionDetails(PromoDetails promoDetails) {
        navigate(MobileOrderOfferDetailsFragment.Companion.createNavigationEntry(promoDetails));
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherFragment.Listener
    public void navigateToRecommendArrivalWindow(ArrivalWindowErrorModel arrivalWindowErrorModel, boolean z) {
        this.presenter.onNavigateToRecommendArrivalWindow(z);
        disableAutoDismissNavigation();
        hideHeader();
        ((d) this).navigator.o(MobileOrderArrivalWindowErrorFragment.Companion.createNavigationEntry(arrivalWindowErrorModel, !z, z));
    }

    public void navigateToRestaurantClosedErrorScreenAndCleanStack() {
        disableConfirmPanel();
        ((d) this).navigator.d();
        ((d) this).navigator.o(RestaurantClosedErrorFragment.Companion.createNavigationEntry());
    }

    @Override // com.disney.wdpro.opp.dine.common.OppStackActivity, com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.NowBrickSetter
    public boolean nowBrickSelected(boolean z) {
        if (!this.needToPullNowBrickSelectedFlag) {
            return z;
        }
        this.needToPullNowBrickSelectedFlag = false;
        return this.nowBrickSelected;
    }

    public void onAppliedAmountChange(@NotNull DisplayCard displayCard) {
        this.presenter.onAppliedAmountChange(displayCard);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppStackActivity
    public void onBackPressed() {
        if (com.disney.wdpro.commons.utils.c.a(this) || this.presenter.isBackPressBlocked()) {
            return;
        }
        handleOnBackPressed();
        super.onBackPressed();
    }

    @Override // com.disney.wdpro.opp.dine.common.OppStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeCancelled() {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCancelled();
    }

    @Override // com.disney.wdpro.opp.dine.common.OppStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeCommitted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCommitted(fragment, z);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeProgressed(e eVar) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeProgressed(eVar);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeStarted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeStarted(fragment, z);
    }

    public void onCameraRequest() {
    }

    public void onCanModifyAmount(boolean z) {
        this.presenter.onCanModifyAmount(z);
    }

    public void onCardsProcessed(boolean z, ProcessedCards processedCards, Throwable th, boolean z2) {
        CardsProcessedResponse cardsProcessedResponse = new CardsProcessedResponse(z, processedCards, th, z2);
        if (this.presenter.isSuccessfulAuthorization(cardsProcessedResponse.getProcessed(), cardsProcessedResponse.getProcessedCards())) {
            this.presenter.onSuccessfulCardProcessing(cardsProcessedResponse);
        } else {
            this.presenter.onFailedCardProcessing(cardsProcessedResponse);
            this.presenter.logPaymentAuthEvent();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.OppStackActivity
    protected void onCreate(Bundle bundle) {
        OppDineActivitySubcomponent oppDineActivitySubcomponentBuild = ((OppDineComponentProvider) getApplication()).getOppDineComponent().oppDineActivitySubcomponent().navigationProvider(this).build();
        this.oppDineActivitySubComponent = oppDineActivitySubcomponentBuild;
        this.presenter = oppDineActivitySubcomponentBuild.getPresenter();
        this.paymentFragmentAnalyticsService = this.oppDineActivitySubComponent.getDpayAnalyticsService();
        dagger.android.a.a(this);
        this.presenter.setView(this);
        this.headerCartButton = new HeaderCartButton(this);
        this.confirmPanelListener = createCustomConfirmPanelListener();
        super.onCreate(bundle);
        this.parentClass = getIntent().hasExtra(PARENT_CLASS) ? (Class) getIntent().getSerializableExtra(PARENT_CLASS) : null;
        this.nowBrickSelected = getIntent().hasExtra(EXTRA_NOW_BRICK_SELECTED) && getIntent().getBooleanExtra(EXTRA_NOW_BRICK_SELECTED, false);
        Class cls = this.parentClass;
        if (cls != null && cls != FinderDetailsActivity.class) {
            useThirdLevelAnimationsOnExit();
        }
        this.presenter.checkIfAuthorizedForFlow(bundle, false, false);
        initInactivityTimer();
        addBackStackChangeListener();
    }

    @Override // com.disney.wdpro.opp.dine.common.OppStackActivity
    protected void onDestroy() {
        super.onDestroy();
        clearPaymentFragment();
        this.presenter.onDestroy();
        stopInactivityTimer();
    }

    public void onError(@NotNull String str, @NotNull String str2, Throwable th) {
    }

    public void onLoading(boolean z) {
    }

    public void onNavigateToMenuFromRecommendArrivalWindow() {
        this.presenter.onNavigateToMenuFromRecommendArrivalWindow();
        onBackPressed();
    }

    public void onNavigateToOrderSummaryFromCart() {
        this.cartFragmentTag = MobileOrderCartFragment.Companion.getTAG();
        navigate(ReviewAndPurchaseFragment.createNavigationEntry());
    }

    public void onOneClickPaymentEvent(@NotNull DisplayCard displayCard) {
    }

    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        this.presenter.onPause();
    }

    public void onPointerCaptureChanged(boolean z) {
    }

    public void onReadyToProcess(boolean z, List<BasicCardDetails> list) {
        this.paymentReady = z;
        this.cardDetails = list;
        initOnReadyToProcessTimer();
        restartOnReadyToProcessTimer();
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        this.presenter.onResume();
    }

    protected void onResumeFragments() {
        super/*androidx.fragment.app.r*/.onResumeFragments();
        this.presenter.onResumeFragments();
    }

    @Override // com.disney.wdpro.opp.dine.common.OppStackActivity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.presenter.onSaveInstanceState(bundle);
    }

    public void onSessionLoaded(boolean z, Throwable th) {
        if (z) {
            this.presenter.onPaymentSheetSuccessfulInitialization();
            return;
        }
        String message = th != null ? th.getMessage() : "";
        if ((th instanceof i0) && ((i0) th).getStatusCode() == 403) {
            this.presenter.onRetryToInitializePaymentSheet(1, message);
        } else if (th instanceof DpayHighTrustError) {
            this.presenter.onRetryToInitializePaymentSheet(2, message);
        } else {
            this.presenter.onPaymentSheetFailedInitialization(0, true, message);
        }
    }

    public void onTimerOver() {
        this.presenter.onInactivityTimerIsOver();
    }

    public void onTimerStarted(double d) {
    }

    public void onUpsellClicked(MenuProduct menuProduct) {
        navigate(MobileOrderProductFragment.createNavigationEntry(new MenuProductWrapper.Builder(menuProduct).upsellProduct(true).build()));
    }

    public void onUserEvent(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
        this.presenter.onPaymentsAnalyticsEvent(paymentsAnalyticsEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onUserInteraction() {
        super/*android.app.Activity*/.onUserInteraction();
        this.presenter.onUserInteraction();
    }

    public void onViewMenuFromCart() {
        Fragment fragmentP0 = getSupportFragmentManager().p0("MobileOrderMenuFragmentTag");
        if (fragmentP0 != null) {
            ((d) this).navigator.d();
            ((d) this).navigator.v(fragmentP0);
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public void onViewMyOrderBtnClicked() {
        showCart();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void openWebPage(String str) {
        OppDineUtils.launchBrowserForUrl(this, ((d) this).navigator, str);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.VNManagerActions
    public void pauseVNManager() {
        this.presenter.pauseVnManager();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherFragment.Listener
    public void performNavigation(NavigationEntry navigationEntry) {
        if (navigationEntry != null) {
            finish();
            ((d) this).navigator.o(navigationEntry);
        }
    }

    @Override // com.disney.wdpro.opp.dine.activity.OppDineActivityView
    public void performNavigationToFacilitiesScreenAndCloseCurrent() {
        this.presenter.onDismissArrivalWindowFlow();
        finish();
        ((d) this).navigator.w(this.presenter.getRestaurantListIntent()).navigate();
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public void processCards() {
        this.paymentFragment.processCards(new FraudParameter[0]);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppStackActivity, com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.RecommendArrivalWindowActions
    public boolean recommendedArrivalWindowSelected() {
        return this.presenter.onGetRecommendArrivalWindowSelectedFlag().booleanValue();
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public void reloadPaymentFragment(PaymentFragmentDataWrapper paymentFragmentDataWrapper) {
        PaymentFragment paymentFragment = this.paymentFragment;
        if (paymentFragment != null) {
            paymentFragment.reloadSession(paymentFragmentDataWrapper.getSessionId(), paymentFragmentDataWrapper.getClientId(), paymentFragmentDataWrapper.getAuthToken(), paymentFragmentDataWrapper.getHmac(), PAYMENT_FRAGMENT_HMAC_VERSION);
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.VNManagerActions
    public void resumeVNManager() {
        this.presenter.resumeVnManager();
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public void retryPaymentSheetInitialization(int i) {
        this.presenter.onRetryToInitializePaymentSheet(i, null);
    }

    public void sessionNeedsExtending() {
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public void setShouldReinitializePaymentSheet(boolean z) {
        this.shouldReinitializePaymentSheet = z;
    }

    public void showArrivalWindowTimesUpScreen(String str, String str2) {
        showArrivalWindowTimesUpScreenWithBodyMsg(str, str2);
    }

    @Override // com.disney.wdpro.opp.dine.activity.OppDineActivityView
    public void showArrivalWindowTimesUpScreenFromNavigation(String str, String str2) {
        showArrivalWindowTimesUpScreenWithBodyMsg(str2, str);
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public void showCart() {
        getSession().setFinishCartLoaderOnLaunch(false);
        navigate(CartLoaderFragment.newInstance());
    }

    @Override // com.disney.wdpro.opp.dine.activity.OppDineActivityView
    public void showConfirmPanelForNavigationToFacilitiesScreen() {
        attachActionListener(new OppConfirmPanelListener() { // from class: com.disney.wdpro.opp.dine.activity.OppDineActivity.1
            public void onNoReturn() {
                OppDineActivity.this.presenter.onDismissConfirmPanel();
            }

            public void onYesCancel() {
                OppDineActivity.this.performNavigationToFacilitiesScreenAndCloseCurrent();
            }
        });
        showConfirmPanel();
    }

    public void showCurrentPromotions() {
        navigate(MobileOrderPromotionsFragment.Companion.createFragmentNavigationEntry());
    }

    public void showDuplicateOrderDetails(String str) {
        disableConfirmPanel();
        goToOrderDetailsFragment(str, false, true);
    }

    public void showPlacedOrderDetails(OppOrder oppOrder, boolean z) {
        disableConfirmPanel();
        showDismissNavigation();
        goToOrderDetailsFragment(oppOrder, true, true, true, z, false);
    }

    public void showSipAndSavorLearnMore() {
        navigate(SipAndSavorLearnMoreFragment.createFragmentNavigationEntry());
    }

    @Override // com.disney.wdpro.opp.dine.activity.OppDineActivityView
    public void startModuleFlow(Bundle bundle) {
        consumeIntentOrRestoreState(bundle);
    }

    public void trackAction(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull Map<String, String> map) {
        this.presenter.onPaymentsAnalyticsEvent(paymentsAnalyticsEvent, map);
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public void updateHeaderCartCounter() {
        this.headerCartButton.animateAndSetCounterValue(getSession().getCart().getTotalItemCount());
    }

    public void updatePaymentHeader(@NotNull String str) {
    }

    public static IntentNavigationEntry createIntentNavigationToMenuList(Context context, String str, String str2, String str3, NavigationEntry.b bVar, boolean z, boolean z2) {
        return createIntentNavigationToMenuList(context, str, str2, str3, bVar, z, z2, false);
    }

    public void navigateOneStepBack(boolean z, String str) {
        this.needToPullNowBrickSelectedFlag = true;
        this.nowBrickSelected = z;
        this.arrivalWindowSelected = str;
        ((d) this).navigator.j();
    }

    public static IntentNavigationEntry createIntentNavigationToMenuList(Context context, String str, String str2, String str3, NavigationEntry.b bVar, boolean z, boolean z2, boolean z3) {
        Intent intentCreateIntent = createIntent(context);
        intentCreateIntent.putExtra(PARENT_CLASS, MobileOrderHomeActivity.class);
        intentCreateIntent.putExtra(EXTRA_ARGS_FACILITY_ID, str);
        intentCreateIntent.putExtra(EXTRA_ARGS_ATW_OFFER_ID, str2);
        intentCreateIntent.putExtra("extraCompletionDeepLink", str3);
        intentCreateIntent.putExtra(EXTRA_ARGS_IS_QR_CODE, z);
        intentCreateIntent.putExtra(EXTRA_ARGS_IS_DEEPLINK, z2);
        intentCreateIntent.putExtra(EXTRA_ARGS_AUTO_SELECT_ARRIVAL_WINDOW, z3);
        return new IntentNavigationEntry.b(intentCreateIntent).withLoginCheck().withAnimations(bVar).m();
    }

    private void goToOrderDetailsFragment(String str, boolean z, boolean z2) {
        ((d) this).navigator.o(OrderDetailFragment.createFragmentNavigationEntryForOrderId(str, z, z2));
    }

    private void startBuyFlow(x xVar, boolean z, String str, boolean z2, boolean z3, boolean z4) {
        ((d) this).navigator.o(BuyFlowLauncherFragment.createNavigationEntry(xVar, z, this.nowBrickSelected, str, z2, z3, this.parentClass, z4, getCompletionDeepLink()));
    }

    public static IntentNavigationEntry createIntentNavigationToMenuList(Context context, x xVar, NavigationEntry.b bVar, Class cls) {
        return createIntentNavigationToMenuList(context, xVar, bVar, cls, false);
    }

    public static IntentNavigationEntry createIntentNavigationToMenuList(Context context, x xVar, NavigationEntry.b bVar, Class cls, boolean z) {
        return createIntentNavigationToMenuList(context, xVar, (FrozenArrivalWindow) null, bVar, cls, z, false, false, false, "");
    }

    public static IntentNavigationEntry createIntentNavigationToMenuList(Context context, x xVar, FrozenArrivalWindow frozenArrivalWindow, NavigationEntry.b bVar, Class cls, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Intent intentCreateMenuListIntent = createMenuListIntent(context, xVar, frozenArrivalWindow, cls, z, z2, z3);
        intentCreateMenuListIntent.putExtra(EXTRA_ARGS_IS_QR_CODE, z4);
        intentCreateMenuListIntent.putExtra(EXTRA_ARGS_IS_DEEPLINK, z5);
        return new IntentNavigationEntry.b(intentCreateMenuListIntent).withLoginCheck().withAnimations(bVar).v(1101).m();
    }

    public static IntentNavigationEntry createIntentNavigationToMenuList(Context context, x xVar, FrozenArrivalWindow frozenArrivalWindow, NavigationEntry.b bVar, Class cls, boolean z, boolean z2, boolean z3, boolean z4, String str) {
        Intent intentCreateMenuListIntent = createMenuListIntent(context, xVar, frozenArrivalWindow, cls, z, false, z2);
        intentCreateMenuListIntent.putExtra(EXTRA_ARGS_IS_QR_CODE, z3);
        intentCreateMenuListIntent.putExtra(EXTRA_ARGS_IS_DEEPLINK, z4);
        intentCreateMenuListIntent.putExtra("extraCompletionDeepLink", str);
        return new IntentNavigationEntry.b(intentCreateMenuListIntent).withLoginCheck().withAnimations(bVar).v(1101).m();
    }

    public static IntentNavigationEntry createIntentNavigationToMenuList(Context context, x xVar, NavigationEntry.b bVar, Class cls, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return createIntentNavigationToMenuList(context, xVar, (FrozenArrivalWindow) null, bVar, cls, z, z2, z4, z5, z3);
    }
}
