package com.disney.wdpro.opp.dine.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.q0;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.activity.OppDineActivityPresenter;
import com.disney.wdpro.opp.dine.activity.OppDineActivityView;
import com.disney.wdpro.opp.dine.activity.di.OppDineActivitySubcomponent;
import com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.PromoDetails;
import com.disney.wdpro.opp.dine.di.OppDineComponentProvider;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.di.MobileOrderChangeArrivalWindowModule;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.di.MobileOrderChangeArrivalWindowSubcomponent;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowFragment;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;
import com.disney.wdpro.opp.dine.mvvm.my_orders.di.MobileOrderMyOrdersFragmentModule;
import com.disney.wdpro.opp.dine.mvvm.my_orders.di.MobileOrderMyOrdersFragmentSubcomponent;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersFragment;
import com.disney.wdpro.opp.dine.mvvm.offers.di.MobileOrderOfferDetailsModule;
import com.disney.wdpro.opp.dine.mvvm.offers.di.MobileOrderOfferDetailsSubComponent;
import com.disney.wdpro.opp.dine.mvvm.offers.presentation.MobileOrderOfferDetailsFragment;
import com.disney.wdpro.opp.dine.mvvm.timeup.presentation.MobileOrderTimeUpFragment;
import com.disney.wdpro.opp.dine.mvvm.wasabi.di.WasabiFoodPodOrderDetailModule;
import com.disney.wdpro.opp.dine.mvvm.wasabi.di.WasabiFoodPodOrderDetailSubComponent;
import com.disney.wdpro.opp.dine.order.details.OrderDetailFragment;
import com.disney.wdpro.opp.dine.order.details.di.OrderDetailModule;
import com.disney.wdpro.opp.dine.order.details.di.OrderDetailSubComponent;
import com.disney.wdpro.support.dialog.Banner;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes14.dex */
public class MyOrdersActivity extends OppFoundationActivity implements MobileOrderMyOrdersFragment.Listener, MobileOrderBaseFragment.Listener, MobileOrderChangeArrivalWindowFragment.Listener, OrderDetailFragment.Listener, OppDineActivityView, BuyFlowBaseFragment.BuyFlowActions, MobileOrderOfferDetailsFragment.Listener, NavigationProvider, OppActionsActivityImpl.OrderDetailActions {
    public static final String EXTRA_ARGS_COMPLETION_DEEP_LINK = "extraCompletionDeepLink";
    private static final String EXTRA_ARGS_LAUNCH_TYPE = "extra_args_launch_type";
    private static final String EXTRA_ARGS_NAVIGATION_ENTRY = "extra_order_details_deep_link";
    private static final String EXTRA_ARGS_OPP_ORDER = "extra_args_opp_order";
    private static final String EXTRA_ARGS_OPP_ORDER_ID = "extra_args_opp_order_id";
    private static final String EXTRA_ARGS_TRANSITION_TO_PREPARE_ORDER = "extra_args_transition_to_prepare_order";
    private static final String PARENT_CLASS = "parent_class";
    private static final String STATE_SAVED_COMPLETION_DEEP_LINK = "state_saved_completion_deep_link";
    private String arrivalWindowSelected;
    private String completionDeepLinkForOrderFlow;
    private OppDineActivitySubcomponent oppDineActivitySubComponent;
    private OppDineActivityPresenter presenter;

    @Retention(RetentionPolicy.SOURCE)
    public @interface LaunchType {
        public static final int ORDERS_LIST = 1;
        public static final int ORDER_DETAIL = 2;
    }

    public enum MyOrdersNavigationEntry {
        DEEP_LINK
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean checkDeepLinkNavigationEntry() {
        MyOrdersNavigationEntry myOrdersNavigationEntry;
        Bundle extras = getIntent().getExtras();
        return extras != null && extras.containsKey(EXTRA_ARGS_NAVIGATION_ENTRY) && (myOrdersNavigationEntry = (MyOrdersNavigationEntry) getIntent().getSerializableExtra(EXTRA_ARGS_NAVIGATION_ENTRY)) != null && myOrdersNavigationEntry == MyOrdersNavigationEntry.DEEP_LINK;
    }

    private static Intent createIntentLaunchType(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) MyOrdersActivity.class);
        intent.putExtra(EXTRA_ARGS_LAUNCH_TYPE, i);
        return intent;
    }

    public static IntentNavigationEntry createIntentNavigationToMyOrders(Context context) {
        return createIntentNavigationToMyOrders(context, null, null);
    }

    public static IntentNavigationEntry createIntentNavigationToOrderDetail(Context context, OppOrder oppOrder) {
        Intent intentCreateIntentLaunchType = createIntentLaunchType(context, 2);
        intentCreateIntentLaunchType.putExtra(EXTRA_ARGS_OPP_ORDER, oppOrder);
        return new IntentNavigationEntry.b(intentCreateIntentLaunchType).withLoginCheck().m();
    }

    public static IntentNavigationEntry createIntentNavigationToOrderDetailTransitionPrepareOrder(Context context, String str) {
        return createIntentNavigationToOrderDetailTransitionPrepareOrder(context, str, null, null);
    }

    public static Intent createIntentToMyOrders(Context context, Class cls) {
        Intent intentCreateIntentLaunchType = createIntentLaunchType(context, 1);
        intentCreateIntentLaunchType.putExtra(PARENT_CLASS, cls);
        return intentCreateIntentLaunchType;
    }

    public static Intent createIntentToOrderDetailTransitionPrepareOrder(Context context, String str) {
        return createIntentToOrderDetailTransitionPrepareOrder(context, str, null);
    }

    private void goToOrderDetailsFragment(OppOrder oppOrder, boolean z, boolean z2, boolean z3) {
        goToOrderDetailsFragment(oppOrder, z, z2, false, z3);
    }

    private void handleLaunchType(Bundle bundle) {
        int i = bundle.getInt(EXTRA_ARGS_LAUNCH_TYPE);
        if (i == 1) {
            goToMyOrdersLandingFragment();
            return;
        }
        if (i != 2) {
            finish();
            return;
        }
        OppOrder oppOrder = (OppOrder) bundle.getSerializable(EXTRA_ARGS_OPP_ORDER);
        String string = bundle.getString(EXTRA_ARGS_OPP_ORDER_ID, null);
        if (oppOrder != null) {
            goToOrderDetailsFragment(oppOrder, true, false, false);
        } else if (TextUtils.isEmpty(string)) {
            finish();
        } else {
            goToOrderDetailsFragment(string, bundle.getBoolean(EXTRA_ARGS_TRANSITION_TO_PREPARE_ORDER, false), false, false, true, bundle);
        }
    }

    private void handleNewIntentLaunchType(Bundle bundle) {
        int i = bundle.getInt(EXTRA_ARGS_LAUNCH_TYPE);
        if (i == 1) {
            goToMyOrdersLandingFragmentWithClearHistory();
            return;
        }
        if (i != 2) {
            finish();
            return;
        }
        String string = bundle.getString(EXTRA_ARGS_OPP_ORDER_ID, null);
        if (TextUtils.isEmpty(string)) {
            finish();
        } else {
            goToOrderDetailsFragment(string, bundle.getBoolean(EXTRA_ARGS_TRANSITION_TO_PREPARE_ORDER, false), false, true, checkDeepLinkNavigationEntry(), bundle);
        }
    }

    private static void putCompletionDeepLinkIfPresent(Intent intent, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        intent.putExtra(EXTRA_ARGS_COMPLETION_DEEP_LINK, str);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.BackPressBlocker
    public void blockBackPress(boolean z) {
        this.presenter.blockBackPress(z);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppFoundationActivity, com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.ArrivalWindowSelectedSetter
    public void clearArrivalWindowSelection() {
        this.arrivalWindowSelected = null;
    }

    public WasabiFoodPodOrderDetailSubComponent createWasabiFoodPodOrderDetailSubComponent() {
        return this.oppDineActivitySubComponent.plus(new WasabiFoodPodOrderDetailModule());
    }

    @Override // com.disney.wdpro.opp.dine.activity.OppDineActivityView
    public void dismissFlow() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.activity.OppDineActivityView
    public void displayArrivalWindowThawWarning(String str) {
        this.oppActions.showErrorBanner(str, getString(R.string.opp_dine_arrival_window_time_is_up_banner_title), MyOrdersActivity.class.getSimpleName(), Banner.c.NETWORK_ERROR, false, null);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.ActivityPanelBehavior
    public void focusCloseButtonInAccessibilityMode() {
    }

    @Override // com.disney.wdpro.opp.dine.common.OppFoundationActivity, com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.ArrivalWindowSelectedSetter
    public String getArrivalWindowSelected() {
        String str = this.arrivalWindowSelected;
        return str != null ? str : "";
    }

    public MobileOrderChangeArrivalWindowSubcomponent getMobileOrderChangeArrivalWindowSubComponent() {
        return this.oppDineActivitySubComponent.plus(new MobileOrderChangeArrivalWindowModule());
    }

    public MobileOrderMyOrdersFragmentSubcomponent getMobileOrderMyOrdersFragmentSubcomponent() {
        return this.oppDineActivitySubComponent.plus(new MobileOrderMyOrdersFragmentModule());
    }

    public MobileOrderOfferDetailsSubComponent getMobileOrderOfferDetailsSubComponent() {
        return this.oppDineActivitySubComponent.plus(new MobileOrderOfferDetailsModule());
    }

    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment.BuyFlowActions
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    public OrderDetailSubComponent getOrderDetailSubComponent() {
        return this.oppDineActivitySubComponent.plus(new OrderDetailModule());
    }

    public void goToMyOrdersLandingFragment() {
        ((com.disney.wdpro.commons.d) this).navigator.o(MobileOrderMyOrdersFragment.Companion.createNavigationEntry(false));
    }

    public void goToMyOrdersLandingFragmentWithClearHistory() {
        ((com.disney.wdpro.commons.d) this).navigator.o(MobileOrderMyOrdersFragment.Companion.createNavigationEntry(true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void goToNotificationSettingScreen(String str) {
        startActivity(new Intent(str));
    }

    @Override // com.disney.wdpro.opp.dine.activity.OppDineActivityView
    public boolean isConfirmPanelEnabled() {
        return false;
    }

    @Override // com.disney.wdpro.opp.dine.activity.OppDineActivityView, com.disney.wdpro.opp.dine.cart_loader.CartLoaderFragment.Listener, com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsFragment.Listener
    public void navigateOneStepBack() {
        ((com.disney.wdpro.commons.d) this).navigator.j();
    }

    public void navigateToChangeArrivalWindowFragment(OppOrder oppOrder, String str) {
        ((com.disney.wdpro.commons.d) this).navigator.o(MobileOrderChangeArrivalWindowFragment.Companion.createFragmentNavigationEntry(oppOrder, str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.OrderDetailActions
    public void navigateToCompletionDeeplink() {
        String str = this.completionDeepLinkForOrderFlow;
        this.completionDeepLinkForOrderFlow = null;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ((com.disney.wdpro.commons.d) this).navigator.o(q0.b(getApplicationContext(), str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void navigateToFacilitiesScreenFromOrdersListScreen() {
        Intent intent = new Intent((Context) this, (Class<?>) MobileOrderHomeActivity.class);
        intent.addFlags(603979776);
        ((com.disney.wdpro.commons.d) this).navigator.w(intent).withAnimations(new com.disney.wdpro.support.anim.f()).navigate();
    }

    public void navigateToOrderDetailFragment(OppOrder oppOrder) {
        goToOrderDetailsFragment(oppOrder, false, true, true);
    }

    public void navigateToOrderDetailFragmentAndTransitionToBeingPrepared(OppOrder oppOrder) {
        ((com.disney.wdpro.commons.d) this).navigator.o(OrderDetailFragment.createFragmentNavigationWithTransitionToBeingPrepared(oppOrder));
    }

    public void navigateToPromotionDetails(PromoDetails promoDetails) {
        ((com.disney.wdpro.commons.d) this).navigator.o(MobileOrderOfferDetailsFragment.Companion.createNavigationEntry(promoDetails));
    }

    public void onBackPressed() {
        if (com.disney.wdpro.commons.utils.c.a(this) || this.presenter.isBackPressBlocked()) {
            return;
        }
        super/*com.disney.wdpro.support.activities.r*/.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.OppFoundationActivity
    protected void onCreate(Bundle bundle) {
        this.oppDineActivitySubComponent = ((OppDineComponentProvider) getApplication()).getOppDineComponent().oppDineActivitySubcomponent().navigationProvider(this).build();
        super.onCreate(bundle);
        if (bundle == null || !bundle.containsKey(STATE_SAVED_COMPLETION_DEEP_LINK)) {
            this.completionDeepLinkForOrderFlow = getIntent().getStringExtra(EXTRA_ARGS_COMPLETION_DEEP_LINK);
        } else {
            this.completionDeepLinkForOrderFlow = bundle.getString(STATE_SAVED_COMPLETION_DEEP_LINK);
        }
        OppDineActivityPresenter presenter = this.oppDineActivitySubComponent.getPresenter();
        this.presenter = presenter;
        presenter.setView(this);
        this.presenter.checkIfAuthorizedForFlow(bundle, getIntent().getBooleanExtra(EXTRA_ARGS_TRANSITION_TO_PREPARE_ORDER, false), checkDeepLinkNavigationEntry());
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        this.presenter.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        setIntent(intent);
        if (intent != null) {
            this.completionDeepLinkForOrderFlow = intent.getStringExtra(EXTRA_ARGS_COMPLETION_DEEP_LINK);
        }
        if (intent == null || intent.getExtras() == null) {
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras.containsKey(EXTRA_ARGS_LAUNCH_TYPE)) {
            handleNewIntentLaunchType(extras);
        }
    }

    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        this.presenter.onPause();
    }

    protected void onResume() {
        super/*com.disney.wdpro.support.activities.p*/.onResume();
        this.presenter.onResume();
    }

    public void onSaveInstanceState(Bundle bundle) {
        super/*com.disney.wdpro.support.activities.r*/.onSaveInstanceState(bundle);
        if (!TextUtils.isEmpty(this.completionDeepLinkForOrderFlow)) {
            bundle.putString(STATE_SAVED_COMPLETION_DEEP_LINK, this.completionDeepLinkForOrderFlow);
        }
        this.presenter.onSaveInstanceState(bundle);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppFoundationActivity
    protected OppActionsActivityImpl.OrderDetailActions orderDetailActionsForOppActions() {
        return this;
    }

    @Override // com.disney.wdpro.opp.dine.activity.OppDineActivityView
    public void performNavigationToFacilitiesScreenAndCloseCurrent() {
    }

    @Override // com.disney.wdpro.opp.dine.activity.OppDineActivityView
    public void showArrivalWindowTimesUpScreenFromNavigation(String str, String str2) {
        disableConfirmPanel();
        ((com.disney.wdpro.commons.d) this).navigator.d();
        ((com.disney.wdpro.commons.d) this).navigator.o(MobileOrderTimeUpFragment.newInstance(str2, str));
    }

    @Override // com.disney.wdpro.opp.dine.activity.OppDineActivityView
    public void showConfirmPanelForNavigationToFacilitiesScreen() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.activity.OppDineActivityView
    public void startModuleFlow(Bundle bundle) {
        Intent intent = getIntent();
        if (intent == null || intent.getExtras() == null) {
            return;
        }
        Bundle extras = intent.getExtras();
        if (bundle != null) {
            this.presenter.onRestore(bundle);
        } else if (extras.containsKey(EXTRA_ARGS_LAUNCH_TYPE)) {
            handleLaunchType(extras);
        }
    }

    public static IntentNavigationEntry createIntentNavigationToMyOrders(Context context, MyOrdersNavigationEntry myOrdersNavigationEntry) {
        return new IntentNavigationEntry.b(createIntentToMyOrders(context, null, myOrdersNavigationEntry)).withLoginCheck().withAnimations((NavigationEntry.b) null).m();
    }

    public static IntentNavigationEntry createIntentNavigationToOrderDetailTransitionPrepareOrder(Context context, String str, MyOrdersNavigationEntry myOrdersNavigationEntry) {
        return createIntentNavigationToOrderDetailTransitionPrepareOrder(context, str, myOrdersNavigationEntry, null);
    }

    public static Intent createIntentToOrderDetailTransitionPrepareOrder(Context context, String str, String str2) {
        Intent intentCreateIntentLaunchType = createIntentLaunchType(context, 2);
        intentCreateIntentLaunchType.putExtra(EXTRA_ARGS_OPP_ORDER_ID, str);
        intentCreateIntentLaunchType.putExtra(EXTRA_ARGS_TRANSITION_TO_PREPARE_ORDER, true);
        putCompletionDeepLinkIfPresent(intentCreateIntentLaunchType, str2);
        return intentCreateIntentLaunchType;
    }

    private void goToOrderDetailsFragment(OppOrder oppOrder, boolean z, boolean z2, boolean z3, boolean z4) {
        ((com.disney.wdpro.commons.d) this).navigator.o(OrderDetailFragment.createFragmentNavigationEntry(oppOrder, z, z2, z3, false, false, z4));
    }

    public void navigateOneStepBack(boolean z, String str) {
        this.arrivalWindowSelected = str;
        ((com.disney.wdpro.commons.d) this).navigator.j();
    }

    public static IntentNavigationEntry createIntentNavigationToOrderDetailTransitionPrepareOrder(Context context, String str, MyOrdersNavigationEntry myOrdersNavigationEntry, String str2) {
        Intent intentCreateIntentToOrderDetailTransitionPrepareOrder = createIntentToOrderDetailTransitionPrepareOrder(context, str, str2);
        if (myOrdersNavigationEntry != null) {
            intentCreateIntentToOrderDetailTransitionPrepareOrder.putExtra(EXTRA_ARGS_NAVIGATION_ENTRY, myOrdersNavigationEntry);
        }
        return new IntentNavigationEntry.b(intentCreateIntentToOrderDetailTransitionPrepareOrder).withLoginCheck().m();
    }

    public static Intent createIntentToMyOrders(Context context, Class cls, MyOrdersNavigationEntry myOrdersNavigationEntry) {
        Intent intentCreateIntentToMyOrders = createIntentToMyOrders(context, cls);
        intentCreateIntentToMyOrders.putExtra(EXTRA_ARGS_NAVIGATION_ENTRY, myOrdersNavigationEntry);
        return intentCreateIntentToMyOrders;
    }

    private void goToOrderDetailsFragment(String str, boolean z, boolean z2, boolean z3) {
        ((com.disney.wdpro.commons.d) this).navigator.o(OrderDetailFragment.createFragmentNavigationEntryForOrderId(str, z, z2, z3));
    }

    public static IntentNavigationEntry createIntentNavigationToOrderDetail(Context context, String str) {
        return createIntentNavigationToOrderDetail(context, str, null);
    }

    private void goToOrderDetailsFragment(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        goToOrderDetailsFragment(str, z, z2, z3, z4, null);
    }

    public static IntentNavigationEntry createIntentNavigationToOrderDetail(Context context, String str, MyOrdersNavigationEntry myOrdersNavigationEntry) {
        return createIntentNavigationToOrderDetail(context, str, null, myOrdersNavigationEntry, null);
    }

    private void goToOrderDetailsFragment(String str, boolean z, boolean z2, boolean z3, boolean z4, Bundle bundle) {
        String string = bundle != null ? bundle.getString(EXTRA_ARGS_COMPLETION_DEEP_LINK) : null;
        if (TextUtils.isEmpty(string)) {
            string = this.completionDeepLinkForOrderFlow;
        }
        ((com.disney.wdpro.commons.d) this).navigator.o(OrderDetailFragment.createFragmentNavigationEntryForDeepLinkOrderId(str, z, z2, z3 || !TextUtils.isEmpty(string), z4, string));
    }

    public static IntentNavigationEntry createIntentNavigationToMyOrders(Context context, NavigationEntry.b bVar, Class cls) {
        return new IntentNavigationEntry.b(createIntentToMyOrders(context, cls)).withLoginCheck().withAnimations(bVar).m();
    }

    public static IntentNavigationEntry createIntentNavigationToOrderDetail(Context context, String str, MyOrdersNavigationEntry myOrdersNavigationEntry, String str2) {
        return createIntentNavigationToOrderDetail(context, str, null, myOrdersNavigationEntry, str2);
    }

    public static IntentNavigationEntry createIntentNavigationToOrderDetail(Context context, String str, NavigationEntry.b bVar, MyOrdersNavigationEntry myOrdersNavigationEntry) {
        return createIntentNavigationToOrderDetail(context, str, bVar, myOrdersNavigationEntry, null);
    }

    public static IntentNavigationEntry createIntentNavigationToOrderDetail(Context context, String str, NavigationEntry.b bVar, MyOrdersNavigationEntry myOrdersNavigationEntry, String str2) {
        Intent intentCreateIntentLaunchType = createIntentLaunchType(context, 2);
        intentCreateIntentLaunchType.putExtra(EXTRA_ARGS_OPP_ORDER_ID, str);
        intentCreateIntentLaunchType.putExtra(EXTRA_ARGS_NAVIGATION_ENTRY, myOrdersNavigationEntry);
        putCompletionDeepLinkIfPresent(intentCreateIntentLaunchType, str2);
        return new IntentNavigationEntry.b(intentCreateIntentLaunchType).withLoginCheck().withAnimations(bVar).m();
    }
}
