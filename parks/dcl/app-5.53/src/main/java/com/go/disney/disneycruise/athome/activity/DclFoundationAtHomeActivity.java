package com.go.disney.disneycruise.athome.activity;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedCallback;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Affiliations;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$menu;
import com.go.disney.disneycruise.actionsheet.ActionItemListener;
import com.go.disney.disneycruise.actionsheet.model.ActionItem;
import com.go.disney.disneycruise.app.FragmentUtils;
import com.go.disney.disneycruise.app.navigation.TabValue;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardMyPlansDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.PastVoyageStateRoomDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.ReservationListFooterDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.ReservationStateRoomDelegate;
import com.go.disney.disneycruise.athome.data.AnalyticsModel;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.data.DashboardActivityModel;
import com.go.disney.disneycruise.athome.database.SecondaryCardsDatabase;
import com.go.disney.disneycruise.athome.database.SecondaryCardsDatabaseInitializer;
import com.go.disney.disneycruise.athome.fragment.AtHomeExploreHomeFragment;
import com.go.disney.disneycruise.athome.fragment.AtHomeMoreFragment;
import com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment;
import com.go.disney.disneycruise.athome.fragment.DetailStateroomFragment;
import com.go.disney.disneycruise.athome.fragment.MyPlansEmptyStateFragment;
import com.go.disney.disneycruise.athome.fragment.MyPlansFragment;
import com.go.disney.disneycruise.athome.fragment.PaymentSummaryFragment;
import com.go.disney.disneycruise.athome.fragment.PaymentSummaryTaxesFeesFragment;
import com.go.disney.disneycruise.athome.fragment.ProhibitedItemsAcknowledgeListener;
import com.go.disney.disneycruise.athome.fragment.ReservationListFragment;
import com.go.disney.disneycruise.athome.fragment.ViewAllCardsFragment;
import com.go.disney.disneycruise.athome.manager.GuestJourneyListener;
import com.go.disney.disneycruise.athome.model.UserData;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.PastVoyageItem;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.CardUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.ReservationUtils;
import com.go.disney.disneycruise.athome.utils.UserReservations;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFolioViewModel;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFolioViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationActivityViewModel;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationActivityViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel;
import com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.AtHomeFoundationViewState;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.FolioGjeError;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.FolioGjeLoading;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.FolioGjePdfViewState;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.FolioGjeSuccess;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.flutter.EngineType;
import com.go.disney.disneycruise.identity.AuthType;
import com.go.disney.disneycruise.network.ProxyConfigurations;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.AtHomeStateEngine;
import com.go.disney.disneycruise.widget.ErrorBanner;
import com.go.disney.flutter.data.model.DclFlutterExploreData;
import com.go.disney.flutter.engines.AtHomeExploreEngine;
import com.go.disney.flutter.engines.JourneyDashboardEngine;
import com.go.disney.flutter.listeners.AuthTokenListener;
import com.go.disney.flutter.view.DclFlutterBaseFragment;
import com.go.disney.flutter.view.DclFlutterJourneyDashboardFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.Subscribe;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class DclFoundationAtHomeActivity extends AtHomeFoundationBaseActivity implements ReservationStateRoomDelegate.StateRoomClickListener, ReservationListFooterDelegate.ReservationListFooterListener, Animator.AnimatorListener, DashboardMyPlansDelegate.DashboardMyPlanListener, ReservationListFragment.OnAvoidCheckHighTrustCalled, DashboardStateroomFragment.DashboardScreenListener, ActionItemListener, DclFlutterBaseFragment.DclFlutterFragmentListener, GuestJourneyListener, DclFlutterJourneyDashboardFragment.JourneyDashboardFragmentListener, PastVoyageStateRoomDelegate.PastVoyageStateRoomClickListener {
    public static final int ADD_RESERVATION = 11;
    private static final String CURRENT_TAB_CONTENT = "CURRENT_TAB";
    private static final int DASHBOARD_FOUNDATION_ANIMATION_DELAY = 500;
    private static final String DEEPLINK_FRAGMENT = "deeplink_fragment";
    private static final String DEEP_LINK_NAVIGATION_ENTRY = "DEEP_LINK_NAVIGATION_ENTRY";
    private static final long DELAY_MILLIS = 100;
    public static final boolean HIDE_NAV_BAR = false;
    private static final long INITIAL_PROGRESS = 0;
    private static final int NAV_BAR_GJE_ANIMATION_DELAY = 300;
    public static final boolean SHOW_NAV_BAR = true;
    private static final String TAB_CONST = "TAB_";
    private static final String TAG_HOME_TAB = TAB_CONST + R$id.home_menu;

    @Inject
    protected ApiHeaderProvider apiHeaderProvider;
    private AtHomeFolioViewModel atHomeFolioViewModel;
    private AtHomeFoundationActivityViewModel atHomeFoundationActivityViewModel;

    @Inject
    AtHomeGuestData atHomeGuestData;
    private AtHomeMoreFragment atHomeMoreFragment;
    private OnBackPressedCallback backCallback;
    private View backgroundForGradientView;
    private BottomNavigationView bottomNavigationView;
    private ValueAnimator colorAnimation;
    private ValueAnimator colorAnimationReverse;
    private Fragment currentTabContent;
    private DashboardStateroomFragment dashboardStateroomFragment;
    private float deviceWidth;
    private DclFlutterBaseFragment exploreHomeFragment;

    @Inject
    AtHomeExploreEngine flutterAtHomeManager;

    @Inject
    JourneyDashboardEngine flutterJourneyDashboardManager;

    @Inject
    AtHomeFolioViewModelFactory folioViewModelFactory;
    private DclFlutterJourneyDashboardFragment journeyDashboardFragment;

    @Inject
    @Named("LandingPageIntent")
    Intent landingPageIntent;
    private LottieAnimationView lottieAnimationView;
    private MyPlansEmptyStateFragment myPlansEmptyStateFragment;
    private MyPlansFragment myPlansFragment;

    @Inject
    ProxyConfigurations proxyConfigurations;
    private boolean recreated;
    private Animator reservationAnimator;
    private ReservationListFragment reservationListFragment;

    @Inject
    protected ReservationListViewModelFactory reservationListViewModelFactory;
    private ReservationListViewModel reservationViewModel;
    private View root;
    private SecondaryCardsDatabase secondaryCardDatabase;
    private CustomCardData selectedStateroomCardData;
    private Item selectedStateroomItem;
    private ArrayList<ResProfile> selectedStateroomProfiles;

    @Inject
    Settings settings;
    private Animator stateRoomAnimator;
    private Animator stateRoomSlideAnimator;
    private String userSwid;

    @Inject
    AtHomeFoundationActivityViewModelFactory viewModelFactory;

    @Inject
    VoyageShipData voyageShipData;
    private boolean isReservationModified = false;
    private int pendingViewAllAckCardType = -1;

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public void showMyPlansFavoriteAlertDialog(Function0<Unit> positiveAction, Function0<Unit> negativeAction, Function0<Unit> uiAction) {
    }

    public static Intent createIntent(Context context) {
        return new Intent(context, (Class<?>) DclFoundationAtHomeActivity.class);
    }

    public static Intent createFragmentNavigationIntent(Context context, FragmentNavigationEntry pendingNavigation) {
        Intent intent = new Intent();
        intent.putExtra(DEEP_LINK_NAVIGATION_ENTRY, (Parcelable) pendingNavigation);
        intent.setFlags(67108864);
        intent.setClass(context, DclFoundationAtHomeActivity.class);
        return intent;
    }

    public static IntentNavigationEntry getNavigationEntry(Context context, String deeplink) {
        Intent intent = new Intent(context, (Class<?>) DclFoundationAtHomeActivity.class);
        intent.putExtra(DEEPLINK_FRAGMENT, deeplink);
        return new IntentNavigationEntry.Builder(intent).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity, com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyAtHomeFoundationStatusBar();
        this.backCallback = new OnBackPressedCallback(true) { // from class: com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity.1
            public void handleOnBackPressed() {
                DclFoundationAtHomeActivity.this.handleBackPressed();
            }
        };
        getOnBackPressedDispatcher().addCallback(this, this.backCallback);
        ((AtHomeComponentProvider) getApplication()).getAtHomeComponent().inject(this);
        this.atHomeFoundationActivityViewModel = (AtHomeFoundationActivityViewModel) ViewModelProviders.of(this, this.viewModelFactory).get(AtHomeFoundationActivityViewModel.class);
        this.atHomeFolioViewModel = (AtHomeFolioViewModel) ViewModelProviders.of(this, this.folioViewModelFactory).get(AtHomeFolioViewModel.class);
        this.bottomNavigationView = getBottomBar();
        this.menu.removeItem(R$id.add_plans_menu);
        setBottomBarItemsAccessibility();
        this.bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() { // from class: com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity$$ExternalSyntheticLambda7
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return this.f$0.onItemSelected(menuItem).booleanValue();
            }
        });
        this.bottomNavigationView.setOnNavigationItemReselectedListener(new BottomNavigationView.OnNavigationItemReselectedListener() { // from class: com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity$$ExternalSyntheticLambda8
            public final void onNavigationItemReselected(MenuItem menuItem) {
                this.f$0.onItemReselected(menuItem);
            }
        });
        initViews();
        this.secondaryCardDatabase = SecondaryCardsDatabase.getDatabase(this);
        databaseInitializer();
        initReservationViewModel();
        this.profileManager.fetchAffiliations(this.authenticationManager.getUserSwid());
        boolean z = savedInstanceState != null;
        this.recreated = z;
        if (!z) {
            loadReservationListFragment();
        }
        this.atHomeAnalytics.sendSWID(this.userSwid);
        fetchProfileInfo();
        observeFolioDownload();
        this.viewModel.currentItem.observe(this, new Observer() { // from class: com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity$$ExternalSyntheticLambda9
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$0((MenuItem) obj);
            }
        });
        this.atHomeFoundationActivityViewModel.getAtHomeFoundationState().observe(this, new Observer() { // from class: com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity$$ExternalSyntheticLambda10
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$1((AtHomeFoundationViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(MenuItem menuItem) {
        Fragment currentFragment = getCurrentFragment();
        if (currentFragment == null || menuItem == null || (currentFragment instanceof ReservationListFragment)) {
            return;
        }
        onMenuItemReceived(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(AtHomeFoundationViewState atHomeFoundationViewState) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Fragment fragment = this.currentTabContent;
        if (fragment != null) {
            fragmentTransactionBeginTransaction.hide(fragment);
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(TAB_CONST + atHomeFoundationViewState.getTabId());
        if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isAdded()) {
            hideErrorBanner();
            if (fragmentFindFragmentByTag instanceof AtHomeExploreHomeFragment) {
                ((AtHomeExploreHomeFragment) fragmentFindFragmentByTag).refreshContent();
            }
            fragmentTransactionBeginTransaction.show(fragmentFindFragmentByTag);
        } else {
            if (atHomeFoundationViewState instanceof AtHomeFoundationViewState.DashboardTabState) {
                if (this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.NO_RESERVATION || this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.PAST_RESERVATION) {
                    initJourneyDashboardFragment();
                    fragmentFindFragmentByTag = this.journeyDashboardFragment;
                } else {
                    initDashboardFragment();
                    fragmentFindFragmentByTag = this.dashboardStateroomFragment;
                }
            } else if (atHomeFoundationViewState instanceof AtHomeFoundationViewState.ExploreTabState) {
                initExploreFragment();
                fragmentFindFragmentByTag = this.exploreHomeFragment;
            } else if (atHomeFoundationViewState instanceof AtHomeFoundationViewState.MyPlansTabState) {
                if (this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.NO_RESERVATION || this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.PAST_RESERVATION) {
                    initMyPlansEmptyStateFragment();
                    fragmentFindFragmentByTag = this.myPlansEmptyStateFragment;
                } else {
                    initMyPlansFragment();
                    fragmentFindFragmentByTag = this.myPlansFragment;
                }
            } else if (atHomeFoundationViewState instanceof AtHomeFoundationViewState.MoreTabState) {
                initMoreFragment();
                fragmentFindFragmentByTag = this.atHomeMoreFragment;
            }
            if (fragmentFindFragmentByTag != null) {
                fragmentTransactionBeginTransaction.add(R.id.fragment_container, fragmentFindFragmentByTag, TAB_CONST + atHomeFoundationViewState.getTabId());
                fragmentTransactionBeginTransaction.show(fragmentFindFragmentByTag);
            }
        }
        this.currentTabContent = fragmentFindFragmentByTag;
        fragmentTransactionBeginTransaction.commitNow();
        if ((fragmentFindFragmentByTag instanceof DclFlutterBaseFragment) && this.isReservationModified) {
            onItemReselected(getCurrentMenuItem());
            this.isReservationModified = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void applyAtHomeFoundationStatusBar() {
        int color = ContextCompat.getColor(this, R$color.snowball_blue_dark);
        if (Build.VERSION.SDK_INT >= 36) {
            applySystemBarBackgrounds(color, -16777216);
        } else {
            setStatusBarColor(R$color.snowball_blue_dark);
        }
        setDarkStatusBarMode();
    }

    private void initReservationViewModel() {
        this.reservationViewModel = (ReservationListViewModel) ViewModelProviders.of(this, this.reservationListViewModelFactory).get(ReservationListViewModel.class);
    }

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity, com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity
    protected int getContentViewResId() {
        return R.layout.activity_dcl_foundation_athome;
    }

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity, com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity
    protected int getMenuResId() {
        return R$menu.dcl_onboard_bottom_menu;
    }

    private void onMenuItemReceived(MenuItem menuItem) {
        if (menuItem != null && !this.recreated) {
            onTabItemTapped(menuItem.getItemId(), getNavButtonTapped());
            return;
        }
        this.recreated = false;
        if (getCurrentFragment() instanceof ReservationListFragment) {
            return;
        }
        showHideTabBarWithAnimation(true, DASHBOARD_FOUNDATION_ANIMATION_DELAY);
    }

    private void onTabItemTapped(int tabId, boolean navButtonTapped) {
        this.atHomeFoundationActivityViewModel.onTabItemTapped(tabId, navButtonTapped);
    }

    private void initDashboardFragment() {
        if (!this.reservationViewModel.isGJEEnabled()) {
            loadTransitionFoundationDashboardFragment();
        }
        if (this.dashboardStateroomFragment == null) {
            this.dashboardStateroomFragment = DashboardStateroomFragment.newInstance(this.selectedStateroomItem, this.selectedStateroomProfiles, this.selectedStateroomCardData, false);
        }
    }

    private void initJourneyDashboardFragment() {
        if (this.journeyDashboardFragment == null) {
            this.journeyDashboardFragment = DclFlutterJourneyDashboardFragment.INSTANCE.newInstance(EngineType.JOURNEYDASHBOARD, "dcl-journey-dashboard");
        }
    }

    private void initMyPlansFragment() {
        if (this.myPlansFragment == null) {
            UserData userData = this.atHomeGuestData.getUserData();
            this.myPlansFragment = MyPlansFragment.newInstance(this.selectedStateroomItem.getBookActivities().getReason(), this.selectedStateroomItem.getSailingAsset().getResShip().getName(), this.userSwid, this.selectedStateroomItem.getConfirmationNumber(), userData != null && Boolean.TRUE.equals(userData.isAdult()), this.selectedStateroomItem.isClosed());
        }
    }

    private void initMyPlansEmptyStateFragment() {
        if (this.myPlansEmptyStateFragment == null) {
            this.myPlansEmptyStateFragment = MyPlansEmptyStateFragment.INSTANCE.newInstance();
        }
    }

    private void initExploreFragment() {
        if (this.exploreHomeFragment == null) {
            DclFlutterExploreData dclFlutterExploreData = new DclFlutterExploreData("", this.settings.getEnvironmentName(), this.apiHeaderProvider.getCorrelationId(), this.apiHeaderProvider.getConversationId(), "", !this.proxyConfigurations.getProxyIP().equals("0") ? this.proxyConfigurations.getProxyIP() : "", String.valueOf(this.proxyConfigurations.getProxyPort()), "");
            Item item = this.selectedStateroomItem;
            if (item != null) {
                String lowerCase = item.getSailingAsset().getResShip().getName().split(" ")[1].toLowerCase();
                this.atHomeGuestData.saveConfirmationNumber(this.selectedStateroomItem.getConfirmationNumber());
                this.voyageShipData.setAtHomeShipName(lowerCase);
            }
            this.flutterAtHomeManager.setExploreData(dclFlutterExploreData);
            this.exploreHomeFragment = DclFlutterBaseFragment.INSTANCE.newInstance(EngineType.ATHOMEEXPLORE, "");
        }
    }

    private void initMoreFragment() {
        if (this.atHomeMoreFragment == null) {
            this.atHomeMoreFragment = AtHomeMoreFragment.newInstance(this.selectedStateroomItem);
        }
    }

    private Fragment getCurrentFragment() {
        return getSupportFragmentManager().findFragmentById(R.id.fragment_container);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void applyViewAllWebFlowAck(Intent data) {
        int intExtra;
        if (data == null || !data.hasExtra(WebConstants.CARD_TYPE_ID) || this.selectedStateroomItem == null || (intExtra = data.getIntExtra(WebConstants.CARD_TYPE_ID, -1)) == -1) {
            return;
        }
        ViewAllCardsFragment viewAllCardsFragmentFindViewAllCardsFragment = findViewAllCardsFragment();
        if (viewAllCardsFragmentFindViewAllCardsFragment != null) {
            viewAllCardsFragmentFindViewAllCardsFragment.doAcknowledgeCard(intExtra);
            CardUtils.insertSelectedCard(this, this.selectedStateroomItem.getConfirmationNumber(), intExtra);
            this.pendingViewAllAckCardType = -1;
        } else {
            this.pendingViewAllAckCardType = intExtra;
            CardUtils.insertSelectedCard(this, this.selectedStateroomItem.getConfirmationNumber(), intExtra);
        }
    }

    public void deliverPendingViewAllAck(ViewAllCardsFragment viewAll) {
        int i = this.pendingViewAllAckCardType;
        if (i != -1) {
            viewAll.doAcknowledgeCard(i);
            this.pendingViewAllAckCardType = -1;
        }
    }

    private ViewAllCardsFragment findViewAllCardsFragment() {
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.fragment_container);
        if (fragmentFindFragmentById instanceof ViewAllCardsFragment) {
            return (ViewAllCardsFragment) fragmentFindFragmentById;
        }
        Iterator it = getSupportFragmentManager().getFragments().iterator();
        while (it.hasNext()) {
            ViewAllCardsFragment viewAllCardsFragmentFindViewAllInFragmentTree = findViewAllInFragmentTree((Fragment) it.next());
            if (viewAllCardsFragmentFindViewAllInFragmentTree != null) {
                return viewAllCardsFragmentFindViewAllInFragmentTree;
            }
        }
        return null;
    }

    private ViewAllCardsFragment findViewAllInFragmentTree(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        if (fragment instanceof ViewAllCardsFragment) {
            return (ViewAllCardsFragment) fragment;
        }
        Iterator it = fragment.getChildFragmentManager().getFragments().iterator();
        while (it.hasNext()) {
            ViewAllCardsFragment viewAllCardsFragmentFindViewAllInFragmentTree = findViewAllInFragmentTree((Fragment) it.next());
            if (viewAllCardsFragmentFindViewAllInFragmentTree != null) {
                return viewAllCardsFragmentFindViewAllInFragmentTree;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean onItemSelected(MenuItem item) {
        DclFlutterBaseFragment dclFlutterBaseFragment;
        FragmentUtils fragmentUtils = FragmentUtils.INSTANCE;
        fragmentUtils.setDisableFragmentAnimations(true);
        clearFragmentBackStack();
        hideErrorBanner();
        fragmentUtils.setDisableFragmentAnimations(false);
        setCurrentMenuItem(item);
        this.viewModel.currentItem.setValue(item);
        setNavButtonTapped(true);
        if (item.getTitle().toString().equalsIgnoreCase("explore") && (dclFlutterBaseFragment = this.exploreHomeFragment) != null) {
            dclFlutterBaseFragment.setFlutterContainerVisibility(0);
        }
        this.flutterAtHomeManager.onTabBarItemTapped(item);
        this.flutterJourneyDashboardManager.onTabBarItemTapped(item);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onItemReselected(MenuItem item) {
        clearFragmentBackStack();
        hideErrorBannerIfNeeded();
        this.flutterAtHomeManager.onTabBarItemTapped(item);
        this.flutterJourneyDashboardManager.onTabBarItemTapped(item);
    }

    private void clearFragmentBackStack() {
        getSupportFragmentManager().popBackStackImmediate(TAG_HOME_TAB, 0);
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (this.reservationListFragment != null) {
            getSupportFragmentManager().putFragment(outState, ReservationListFragment.TAG, this.reservationListFragment);
        }
        DashboardStateroomFragment dashboardStateroomFragment = this.dashboardStateroomFragment;
        if (dashboardStateroomFragment != null && dashboardStateroomFragment.isAdded()) {
            getSupportFragmentManager().putFragment(outState, DashboardStateroomFragment.TAG, this.dashboardStateroomFragment);
        }
        DclFlutterJourneyDashboardFragment dclFlutterJourneyDashboardFragment = this.journeyDashboardFragment;
        if (dclFlutterJourneyDashboardFragment != null && dclFlutterJourneyDashboardFragment.isAdded()) {
            getSupportFragmentManager().putFragment(outState, "journey_dashboard_flutter_fragment", this.journeyDashboardFragment);
        }
        DclFlutterBaseFragment dclFlutterBaseFragment = this.exploreHomeFragment;
        if (dclFlutterBaseFragment != null && dclFlutterBaseFragment.isAdded()) {
            getSupportFragmentManager().putFragment(outState, AtHomeExploreHomeFragment.TAG, this.exploreHomeFragment);
        }
        MyPlansFragment myPlansFragment = this.myPlansFragment;
        if (myPlansFragment != null && myPlansFragment.isAdded()) {
            getSupportFragmentManager().putFragment(outState, MyPlansFragment.TAG, this.myPlansFragment);
        }
        MyPlansEmptyStateFragment myPlansEmptyStateFragment = this.myPlansEmptyStateFragment;
        if (myPlansEmptyStateFragment != null && myPlansEmptyStateFragment.isAdded()) {
            getSupportFragmentManager().putFragment(outState, MyPlansEmptyStateFragment.TAG, this.myPlansEmptyStateFragment);
        }
        Fragment fragment = this.currentTabContent;
        if (fragment != null && fragment.isAdded()) {
            getSupportFragmentManager().putFragment(outState, CURRENT_TAB_CONTENT, this.currentTabContent);
        }
        outState.putSerializable(Constants.SELECTED_ITEM, this.selectedStateroomItem);
        outState.putSerializable(Constants.USER_PROFILE, this.selectedStateroomProfiles);
        outState.putSerializable(Constants.CARD_MAPPING, this.selectedStateroomCardData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super/*android.app.Activity*/.onRestoreInstanceState(savedInstanceState);
        if (savedInstanceState != null) {
            this.reservationListFragment = (ReservationListFragment) getSupportFragmentManager().getFragment(savedInstanceState, ReservationListFragment.TAG);
            this.dashboardStateroomFragment = (DashboardStateroomFragment) getSupportFragmentManager().getFragment(savedInstanceState, DashboardStateroomFragment.TAG);
            this.journeyDashboardFragment = (DclFlutterJourneyDashboardFragment) getSupportFragmentManager().getFragment(savedInstanceState, "journey_dashboard_flutter_fragment");
            this.myPlansFragment = (MyPlansFragment) getSupportFragmentManager().getFragment(savedInstanceState, MyPlansFragment.TAG);
            this.myPlansEmptyStateFragment = (MyPlansEmptyStateFragment) getSupportFragmentManager().getFragment(savedInstanceState, MyPlansEmptyStateFragment.TAG);
            this.exploreHomeFragment = (DclFlutterBaseFragment) getSupportFragmentManager().getFragment(savedInstanceState, AtHomeExploreHomeFragment.TAG);
            this.currentTabContent = getSupportFragmentManager().getFragment(savedInstanceState, CURRENT_TAB_CONTENT);
            this.selectedStateroomItem = (Item) savedInstanceState.getSerializable(Constants.SELECTED_ITEM);
            this.selectedStateroomProfiles = (ArrayList) savedInstanceState.getSerializable(Constants.USER_PROFILE);
            this.selectedStateroomCardData = (CustomCardData) savedInstanceState.getSerializable(Constants.CARD_MAPPING);
            DclFlutterBaseFragment dclFlutterBaseFragment = this.exploreHomeFragment;
            if (dclFlutterBaseFragment != null) {
                dclFlutterBaseFragment.completeUI();
            }
        }
    }

    private void initViews() {
        this.root = findViewById(R.id.authenticate_root);
        this.deviceWidth = Utils.getDeviceWidth() * 2.0f;
        this.lottieAnimationView = findViewById(R.id.water_animation);
        this.backgroundForGradientView = findViewById(R.id.background_color_lottie);
        setColorGradientAnimation();
    }

    private void setColorGradientAnimation() {
        int color = getResources().getColor(R.color.baymax_reservation_list_blue_background);
        int color2 = getResources().getColor(com.disney.wdpro.R.color.transparent);
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(color), Integer.valueOf(color2));
        this.colorAnimation = valueAnimatorOfObject;
        valueAnimatorOfObject.setDuration((long) this.deviceWidth);
        this.colorAnimation.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity$$ExternalSyntheticLambda3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.lambda$setColorGradientAnimation$2(valueAnimator);
            }
        });
        ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(color2), Integer.valueOf(color));
        this.colorAnimationReverse = valueAnimatorOfObject2;
        valueAnimatorOfObject2.setDuration((long) this.deviceWidth);
        this.colorAnimationReverse.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity$$ExternalSyntheticLambda4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.lambda$setColorGradientAnimation$3(valueAnimator);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setColorGradientAnimation$2(ValueAnimator valueAnimator) {
        this.backgroundForGradientView.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setColorGradientAnimation$3(ValueAnimator valueAnimator) {
        this.backgroundForGradientView.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    private void setColorGradientGJE() {
        this.backgroundForGradientView.setBackgroundColor(getResources().getColor(com.disney.wdpro.R.color.transparent));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setColorGradientGJENoReservation() {
        int color = getResources().getColor(com.disney.wdpro.R.color.white);
        this.backgroundForGradientView.setBackgroundColor(color);
        getWindow().getDecorView().setBackgroundColor(color);
    }

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onResume() {
        DclFlutterBaseFragment dclFlutterBaseFragment;
        super.onResume();
        applyAtHomeFoundationStatusBar();
        if (!(this.currentTabContent instanceof DclFlutterJourneyDashboardFragment) || getSupportFragmentManager().getFragments().size() <= 1 || (dclFlutterBaseFragment = this.exploreHomeFragment) == null) {
            return;
        }
        dclFlutterBaseFragment.setFlutterContainerVisibility(8);
    }

    private void loadReservationListFragment() {
        ReservationListFragment reservationListFragmentNewInstance = ReservationListFragment.newInstance(this.userSwid);
        this.reservationListFragment = reservationListFragmentNewInstance;
        addFragment(reservationListFragmentNewInstance, R.id.fragment_container);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity, com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel.AuthenticationCallback
    public boolean onAuthenticationSuccess() {
        if (this.reservationListFragment != null && (getCurrentFragment() instanceof ReservationListFragment)) {
            Constants.lastVisibleValue = 2.0f;
            if (this.authenticationManager.getUserSwid() != null) {
                String userSwid = this.authenticationManager.getUserSwid();
                this.userSwid = userSwid;
                Constants.initialReservationCall = false;
                this.reservationListFragment.makeReservationListAPIRequest(userSwid);
            }
        } else {
            MyPlansEmptyStateFragment myPlansEmptyStateFragment = this.myPlansEmptyStateFragment;
            if (myPlansEmptyStateFragment != null && (this.currentTabContent instanceof MyPlansEmptyStateFragment)) {
                myPlansEmptyStateFragment.makePlansRequest();
            } else if ((this.currentTabContent instanceof DclFlutterJourneyDashboardFragment) && this.atHomeFolioViewModel.getFolioTokenRetry()) {
                this.atHomeFolioViewModel.getFolioGjePdf(this);
            }
        }
        this.reservationViewModel.updateIdentity(this.authenticationManager.getUserSwid(), AuthType.SWID);
        this.atHomeFoundationActivityViewModel.setAccessTokenReady();
        fetchProfileInfo();
        this.atHomeFoundationBaseActivityViewModel.reinitOneTrustOnReauth();
        return super.onAuthenticationSuccess();
    }

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 234 && resultCode == -3) {
            applyViewAllWebFlowAck(data);
        }
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == BaseActivity.REQUEST_SIGNIN.intValue() || (requestCode == 11 && resultCode == -1)) {
            if (this.reservationListFragment != null) {
                Constants.lastVisibleValue = 2.0f;
                if (this.authenticationManager.getUserSwid() != null) {
                    this.userSwid = this.authenticationManager.getUserSwid();
                    Constants.initialReservationCall = false;
                }
                if (!(getCurrentFragment() instanceof ReservationListFragment)) {
                    this.bottomNavigationView.setVisibility(8);
                    this.bottomNavigationView.setSelectedItemId(R$id.home_menu);
                    this.currentMenuItem = this.menu.findItem(R$id.home_menu);
                    this.reservationListFragment.setRefreshingUI(true);
                    this.dashboardStateroomFragment = null;
                    replaceFragmentWithNoAnimation(this.reservationListFragment, R.id.fragment_container);
                } else {
                    this.reservationListFragment.makeReservationListAPIRequest(this.userSwid);
                }
            }
            if (this.exploreHomeFragment != null) {
                this.isReservationModified = true;
                this.exploreHomeFragment = null;
            }
            this.atHomeMoreFragment = null;
        } else if (requestCode == 234) {
            if (this.bannerHelper.isAnyErrorBannerShowing()) {
                hideErrorBanner();
            }
            if (resultCode == -4) {
                if (this.exploreHomeFragment != null) {
                    this.isReservationModified = true;
                    this.exploreHomeFragment = null;
                }
                this.atHomeMoreFragment = null;
                navigateListReservationWithoutTransition();
            } else {
                Fragment fragment = this.currentTabContent;
                if (fragment != null) {
                    DashboardStateroomFragment dashboardStateroomFragment = this.dashboardStateroomFragment;
                    if (dashboardStateroomFragment != null && (fragment instanceof DashboardStateroomFragment)) {
                        dashboardStateroomFragment.setDashboardBundle(data);
                        if (resultCode == -3) {
                            this.dashboardStateroomFragment.refreshDashboardOnResult();
                        }
                    }
                    MyPlansFragment myPlansFragment = this.myPlansFragment;
                    if (myPlansFragment != null && (this.currentTabContent instanceof MyPlansFragment) && resultCode == -3) {
                        myPlansFragment.makeMyPlansApiCall();
                    }
                }
            }
        }
        if (resultCode != 0 || data == null) {
            return;
        }
        String stringExtra = data.getStringExtra("errorMessage");
        String stringExtra2 = data.getStringExtra("errorTitle");
        if (stringExtra == null || stringExtra2 == null) {
            return;
        }
        if (data.getStringExtra(WebConstants.SCREEN_DETAILED_NAME) != null) {
            showErrorBanner(stringExtra, stringExtra2, data.getStringExtra(WebConstants.SCREEN_DETAILED_NAME), true, data.getStringExtra(WebConstants.ENTRY_POINT_URL));
        } else {
            showErrorBanner(this.root, stringExtra, stringExtra2, true);
        }
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.ReservationStateRoomDelegate.StateRoomClickListener
    public void onStateRoomClicked(ResProfile[] profiles, Item item) {
        this.atHomeGuestData.saveAtHomeState(AtHomeStateEngine.CURRENT_RESERVATION);
        this.atHomeAnalytics.setSingleReservationId(item);
        if (Constants.backClicked) {
            return;
        }
        Constants.backClicked = true;
        if (!this.reservationViewModel.isGJEEnabled()) {
            this.colorAnimation.start();
        } else {
            this.stateRoomAnimator = null;
            this.stateRoomSlideAnimator = null;
            this.reservationAnimator = null;
            setColorGradientGJE();
            this.bottomNavigationView.setOnItemSelectedListener(new DclFoundationAtHomeActivity$$ExternalSyntheticLambda0(this));
            this.bottomNavigationView.setOnItemReselectedListener(new DclFoundationAtHomeActivity$$ExternalSyntheticLambda1(this));
        }
        UserData userData = this.atHomeGuestData.getUserData();
        if (userData != null || this.authenticationManager.isUserAuthenticated()) {
            this.selectedStateroomItem = item;
            this.reservationViewModel.setSelectedReservation(item.getId());
            if (!this.athomeConfigPreference.isLiteReservationEnabled()) {
                this.selectedStateroomCardData = CardUtils.populateSecondaryCardModel(this.selectedStateroomItem, userData != null && Boolean.TRUE.equals(userData.isAdult()));
                this.atHomeGuestData.setSelectedReservationCompletedNumber(this.selectedStateroomItem.getConfirmationNumber());
            } else {
                this.atHomeGuestData.clearSelectedReservationCompletedNumber();
            }
            if (!this.reservationViewModel.isGJEEnabled()) {
                loadTransitionStateRoomDashboardFragment();
            }
            this.selectedStateroomProfiles = ReservationUtils.getProfileData(new ArrayList(Arrays.asList(profiles)), this.selectedStateroomItem.getGuests());
            this.reservationViewModel.trackReservationCard(item);
            this.menu.findItem(R$id.explore_menu).setVisible(this.athomeConfigPreference.isAtHomeExploreFeatureEnabled(this.selectedStateroomItem.getSailingAsset().getResShip().getName().split(" ")[1].toLowerCase()));
            loadStateRoomDashboardFragment();
            return;
        }
        this.profileManager.logoutUser();
    }

    @Subscribe
    public void logOutUser(ProfileManager.LogoutDataEvent logoutDataEvent) {
        if (logoutDataEvent.isSuccess()) {
            this.flutterAtHomeManager.resetFlutterLoadExplore();
            this.flutterJourneyDashboardManager.setRefresh(true);
            IntentNavigationEntry.Builder builder = this.navigator.to(this.landingPageIntent);
            int i = com.disney.wdpro.R.anim.do_nothing;
            builder.withAnimations(new NavigationEntry.CustomAnimations(i, i)).addFlags(268468224).navigate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void handleBackPressed() {
        Fragment currentFragment = getCurrentFragment();
        if ((currentFragment instanceof DashboardStateroomFragment) || (currentFragment instanceof MyPlansFragment) || (currentFragment instanceof AtHomeMoreFragment) || (currentFragment instanceof AtHomeExploreHomeFragment) || (currentFragment instanceof DclFlutterJourneyDashboardFragment) || (currentFragment instanceof MyPlansEmptyStateFragment)) {
            if (this.currentTabContent instanceof DashboardStateroomFragment) {
                if (this.reservationViewModel.isGJEEnabled()) {
                    backGjeToReservationList();
                    return;
                } else {
                    navigateBackToReservationList();
                    return;
                }
            }
            if (currentFragment instanceof DclFlutterJourneyDashboardFragment) {
                backGjeToReservationList();
                this.atHomeGuestData.resetAtHomeStateEngine();
                return;
            } else {
                finish();
                return;
            }
        }
        if (currentFragment instanceof DetailStateroomFragment) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.STATEROOM_DETAIL_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.BACK_ACTION);
            this.backCallback.setEnabled(false);
            getOnBackPressedDispatcher().onBackPressed();
            this.backCallback.setEnabled(true);
            return;
        }
        if (currentFragment instanceof ViewAllCardsFragment) {
            this.atHomeAnalytics.createBasicAnalytics().addContextData(AnalyticsConstants.VIEW_ALL_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.BACK_ACTION);
            this.backCallback.setEnabled(false);
            getOnBackPressedDispatcher().onBackPressed();
            this.backCallback.setEnabled(true);
            return;
        }
        if (currentFragment instanceof PaymentSummaryFragment) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.PAYMENT_SUMMARY_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.BACK_ACTION);
            this.backCallback.setEnabled(false);
            getOnBackPressedDispatcher().onBackPressed();
            this.backCallback.setEnabled(true);
            return;
        }
        if (currentFragment instanceof PaymentSummaryTaxesFeesFragment) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.TAXES_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.BACK_ACTION);
            this.backCallback.setEnabled(false);
            getOnBackPressedDispatcher().onBackPressed();
            this.backCallback.setEnabled(true);
            return;
        }
        if (currentFragment instanceof DclFlutterBaseFragment) {
            DclFlutterBaseFragment dclFlutterBaseFragment = (DclFlutterBaseFragment) currentFragment;
            if (dclFlutterBaseFragment.shouldHandleBackPress()) {
                dclFlutterBaseFragment.onBackPressed();
                return;
            } else {
                finish();
                return;
            }
        }
        if (currentFragment instanceof ReservationListFragment) {
            finish();
            return;
        }
        this.backCallback.setEnabled(false);
        getOnBackPressedDispatcher().onBackPressed();
        this.backCallback.setEnabled(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.adapter.delegate.ReservationListFooterDelegate.ReservationListFooterListener
    public void addReservationClick() {
        this.atHomeAnalytics.createBasicAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext(AnalyticsConstants.RESERVATION_LIST, null, "addreservation", AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1))).trackAction("addreservation");
        Intent intent = new Intent((Context) this, (Class<?>) AddReservationActivity.class);
        intent.putExtra(AddReservationActivity.IS_FROM_RESERVATION_LIST, true);
        startSecondLevelActivityForResult(intent, 11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void startSecondLevelActivityForResult(Intent intent, int requestCode) {
        super.startSecondLevelActivityForResult(intent, requestCode);
        int i = com.disney.wdpro.R.anim.do_nothing;
        overridePendingTransition(i, i);
    }

    private void loadTransitionReservationListFragment() {
        Animator animatorObjectAnimator = Utils.objectAnimator(this.dashboardStateroomFragment.getView(), "translationX", this.deviceWidth, true);
        this.reservationAnimator = animatorObjectAnimator;
        animatorObjectAnimator.addListener(this);
        this.reservationAnimator.start();
        resetTabFragments();
    }

    private void resetTabFragments() {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        removeFragmentTransaction(fragmentTransactionBeginTransaction, this.dashboardStateroomFragment);
        this.dashboardStateroomFragment = null;
        removeFragmentTransaction(fragmentTransactionBeginTransaction, this.journeyDashboardFragment);
        this.journeyDashboardFragment = null;
        removeFragmentTransaction(fragmentTransactionBeginTransaction, this.myPlansFragment);
        this.myPlansFragment = null;
        removeFragmentTransaction(fragmentTransactionBeginTransaction, this.myPlansEmptyStateFragment);
        this.myPlansEmptyStateFragment = null;
        removeFragmentTransaction(fragmentTransactionBeginTransaction, this.atHomeMoreFragment);
        this.atHomeMoreFragment = null;
        removeFragmentTransaction(fragmentTransactionBeginTransaction, this.exploreHomeFragment);
        this.exploreHomeFragment = null;
        this.currentTabContent = null;
        fragmentTransactionBeginTransaction.commitNow();
    }

    private void removeFragmentTransaction(FragmentTransaction transaction, Fragment fragment) {
        if (fragment != null) {
            transaction.remove(fragment);
        }
    }

    private void navigateListReservationWithoutTransition() {
        getSupportFragmentManager().popBackStackImmediate(getSupportFragmentManager().getBackStackEntryAt(0).getName(), 1);
        if (this.reservationListFragment != null) {
            getSupportFragmentManager().beginTransaction().remove(this.reservationListFragment).commitNow();
        }
        loadReservationListFragment();
        this.lottieAnimationView.setProgress(0.0f);
        this.backgroundForGradientView.setBackgroundColor(getResources().getColor(R.color.baymax_reservation_list_blue_background));
        this.bottomNavigationView.setVisibility(8);
        new Handler().postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$navigateListReservationWithoutTransition$4();
            }
        }, DELAY_MILLIS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$navigateListReservationWithoutTransition$4() {
        this.reservationListFragment.makeReservationListAPIRequest(this.userSwid);
    }

    private void loadTransitionStateRoomDashboardFragment() {
        if (this.reservationListFragment != null) {
            this.lottieAnimationView.setSpeed(1.0f);
            this.lottieAnimationView.playAnimation();
            Animator animatorObjectAnimator = Utils.objectAnimator(this.reservationListFragment.getView(), "translationX", (-this.deviceWidth) / 10.0f, false);
            this.stateRoomAnimator = animatorObjectAnimator;
            animatorObjectAnimator.addListener(this);
            this.stateRoomAnimator.start();
        }
    }

    private void loadTransitionFoundationDashboardFragment() {
        ReservationListFragment reservationListFragment = this.reservationListFragment;
        if (reservationListFragment != null) {
            Animator animatorObjectAnimator = Utils.objectAnimator(reservationListFragment.getView(), "translationX", (-this.deviceWidth) / 10.0f, false);
            this.stateRoomAnimator = animatorObjectAnimator;
            animatorObjectAnimator.addListener(this);
            this.stateRoomAnimator.start();
        }
    }

    private void loadStateRoomDashboardFragment() {
        DashboardStateroomFragment dashboardStateroomFragmentNewInstance = DashboardStateroomFragment.newInstance(this.selectedStateroomItem, this.selectedStateroomProfiles, this.selectedStateroomCardData, true);
        this.dashboardStateroomFragment = dashboardStateroomFragmentNewInstance;
        this.currentTabContent = dashboardStateroomFragmentNewInstance;
        if (this.reservationViewModel.isGJEEnabled()) {
            replaceFragmentWithFade(this.dashboardStateroomFragment, R.id.fragment_container, TAG_HOME_TAB);
            this.dashboardStateroomFragment.playShipLottie();
        } else {
            replaceLottieFragment(this.dashboardStateroomFragment, R.id.fragment_container, TAG_HOME_TAB);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void navigateBackToReservationList() {
        if (getSupportFragmentManager().getBackStackEntryCount() == 1 && this.dashboardStateroomFragment != null) {
            if (!this.reservationViewModel.isGJEEnabled()) {
                this.stateRoomSlideAnimator = this.dashboardStateroomFragment.slideDownScrollView(true);
                this.dashboardStateroomFragment.slideOutRightClockShipAnimation();
                this.stateRoomSlideAnimator.addListener(this);
                this.lottieAnimationView.setSpeed(-1.0f);
                this.lottieAnimationView.resumeAnimation();
                this.colorAnimationReverse.start();
            }
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.DASHBOARD_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.BACK_ACTION);
            getSupportFragmentManager().popBackStack();
            if (!UserReservations.getInstance().hasUpdatedData()) {
                Constants.lastVisibleValue = 1.0f;
            }
            new Handler().postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$navigateBackToReservationList$5();
                }
            }, 2800L);
            return;
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$navigateBackToReservationList$5() {
        Utils.scrollEnableDisable(this.reservationListFragment.rvReservations, false);
        if (UserReservations.getInstance().hasUpdatedData()) {
            return;
        }
        this.reservationListFragment.makeReservationListAPIRequest(this.userSwid);
    }

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onPause() {
        super.onPause();
        ErrorBanner currentErrorBanner = this.bannerHelper.getErrorBanner();
        if (currentErrorBanner != null) {
            currentErrorBanner.getView().setVisibility(8);
        }
        this.bannerHelper.hideCurrentErrorBanner();
        Constants.backClicked = false;
        Animator animator = this.reservationAnimator;
        if (animator != null && animator.isRunning()) {
            this.reservationAnimator.cancel();
        }
        Animator animator2 = this.stateRoomAnimator;
        if (animator2 != null && animator2.isRunning()) {
            this.stateRoomAnimator.cancel();
        }
        Animator animator3 = this.stateRoomSlideAnimator;
        if (animator3 == null || !animator3.isRunning()) {
            return;
        }
        this.stateRoomSlideAnimator.cancel();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        Constants.backClicked = true;
        if (animator.equals(this.reservationAnimator)) {
            this.bannerHelper.hideCurrentErrorBanner();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.reservationViewModel.isGJEEnabled()) {
            return;
        }
        if (animator.equals(this.stateRoomSlideAnimator)) {
            loadTransitionReservationListFragment();
        } else if (animator.equals(this.stateRoomAnimator)) {
            onStateRoomAnimationEnd();
        } else if (animator.equals(this.reservationAnimator)) {
            Constants.backClicked = false;
        }
    }

    private void onStateRoomAnimationEnd() {
        DashboardStateroomFragment dashboardStateroomFragment = this.dashboardStateroomFragment;
        if (dashboardStateroomFragment != null) {
            dashboardStateroomFragment.playShipLottie();
        }
    }

    private void databaseInitializer() {
        this.userSwid = this.authenticationManager.getUserSwid();
        String swidId = this.athomeConfigPreference.getSwidId();
        if (!"".equals(swidId)) {
            if (swidId.equals(this.userSwid)) {
                return;
            }
            AsyncTaskInstrumentation.execute(new SecondaryCardsDatabaseInitializer(this.secondaryCardDatabase), new String[]{Constants.SECONDARY_CARD_DB_DELETE});
            this.athomeConfigPreference.saveSwidID(this.userSwid);
            return;
        }
        this.athomeConfigPreference.saveSwidID(this.userSwid);
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.DashboardMyPlansDelegate.DashboardMyPlanListener
    public void onDashboardMyPlanClicked() {
        selectTabById(TabValue.MY_PLANS, false);
    }

    @Override // com.go.disney.disneycruise.actionsheet.ActionItemListener
    public void onActionItemSelected(int position, ActionItem actionItem) {
        MyPlansFragment myPlansFragment = this.myPlansFragment;
        if (myPlansFragment == null || !myPlansFragment.isVisible()) {
            return;
        }
        this.myPlansFragment.actionSheetItemClicked(actionItem.getTitle());
    }

    @Override // com.go.disney.disneycruise.actionsheet.ActionItemListener
    public void trackActionSheetAnalytics(String actionString, Analytics analyticsData) {
        MyPlansFragment myPlansFragment = this.myPlansFragment;
        if (myPlansFragment != null) {
            myPlansFragment.trackActionSheetAnalytics(actionString);
        }
    }

    private void fetchProfileInfo() {
        this.atHomeFoundationBaseActivityViewModel.fetchProfile();
    }

    @Subscribe
    public void getAffiliationsList(ProfileManager.FetchAffiliationEvent event) {
        String level;
        if (event.isSuccess()) {
            List<Affiliations.Affiliation> affiliationsList = ((Affiliations) event.getPayload()).getAffiliationsList();
            String clubId = null;
            if (affiliationsList.isEmpty()) {
                level = null;
            } else {
                AnalyticsModel.setAffiliationList(affiliationsList);
                level = null;
                for (Affiliations.Affiliation affiliation : affiliationsList) {
                    if (Affiliations.Affiliation.AffiliationType.CASTAWAYCLUB == Affiliations.Affiliation.AffiliationType.Companion.enumValue(affiliation.getAffiliationType())) {
                        this.atHomeAnalytics.setGuestData(affiliation.getClubId(), affiliation.getLevel());
                        clubId = affiliation.getClubId();
                        level = affiliation.getLevel();
                    }
                }
            }
            DashboardActivityModel.setCastawayID(clubId);
            DashboardActivityModel.setCastawayLevel(level);
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.ReservationListFragment.OnAvoidCheckHighTrustCalled
    public void onAvoidCheckHighTrust(boolean highTrustCheck) {
        avoidCheckHighTrust(highTrustCheck);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment.DashboardScreenListener
    public void slideInComplete() {
        showHideTabBarWithAnimation(true, DASHBOARD_FOUNDATION_ANIMATION_DELAY);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment.DashboardScreenListener
    public void slideOutComplete() {
        showHideTabBarWithAnimation(false, DASHBOARD_FOUNDATION_ANIMATION_DELAY);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment.DashboardScreenListener
    public void onSelectedItemUpdated(Item updatedItem) {
        UserData userData = this.atHomeGuestData.getUserData();
        boolean z = userData != null && Boolean.TRUE.equals(userData.isAdult());
        this.selectedStateroomItem = updatedItem;
        this.selectedStateroomCardData = CardUtils.populateSecondaryCardModel(updatedItem, z);
    }

    public void showHideTabBarWithoutAnimation(boolean show) {
        this.bottomNavigationView.setVisibility(show ? 0 : 8);
    }

    public void openProhibitedItemsDetails(Fragment fragment, String tag) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        int i = com.disney.wdpro.R.anim.pull_up_from_bottom;
        int i2 = com.disney.wdpro.R.anim.do_nothing;
        fragmentTransactionBeginTransaction.setCustomAnimations(i, i2, i2, com.disney.wdpro.R.anim.pull_down_to_bottom).add(R$id.fragment_container, fragment, tag).addToBackStack(tag).commit();
    }

    public void onProhibitedItemsClosed(boolean refreshRequired) {
        getSupportFragmentManager().popBackStackImmediate();
        ProhibitedItemsAcknowledgeListener currentFragment = getCurrentFragment();
        if (refreshRequired && (currentFragment instanceof ProhibitedItemsAcknowledgeListener)) {
            currentFragment.onProhibitedItemsAcknowledged();
        }
    }

    public void showHideTabBarWithAnimation(boolean show, int duration) {
        Fade fade = new Fade();
        fade.setDuration(duration);
        fade.addTarget(R.id.tabContainer);
        TransitionManager.beginDelayedTransition((ViewGroup) this.root, fade);
        this.bottomNavigationView.setVisibility(show ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public void deeplinkWith(final Uri url) {
        String string = url.toString();
        if (string.contains("add-reservation") || string.contains("more/add_reservation")) {
            startSecondLevelActivityForResult(new Intent((Context) this, (Class<?>) AddReservationActivity.class), 11);
            return;
        }
        if (string.contains("reservation_list")) {
            backGjeToReservationList();
        } else if (string.contains("reservation/folio")) {
            performHighTrustCheck(new Function0() { // from class: com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity$$ExternalSyntheticLambda5
                public final Object invoke() {
                    return this.f$0.lambda$deeplinkWith$6(url);
                }
            });
        } else {
            this.navigator.navigateTo(((AtHomeComponentProvider) getApplication()).getAtHomeComponent().provideDclRouter().getNavigationEntry(url));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Unit lambda$deeplinkWith$6(Uri uri) {
        this.atHomeFolioViewModel.setFolioConfirmationNumber(uri.getQueryParameter("res"));
        this.atHomeFolioViewModel.getFolioGjePdf(this);
        return null;
    }

    public void trackAddReservationButton() {
        this.reservationViewModel.trackAddReservationButton();
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public void getAuthToken(AuthTokenListener authTokenListener) {
        this.atHomeFoundationActivityViewModel.getAccessToken(this.atHomeFoundationBaseActivityViewModel.isLowTrust(), authTokenListener);
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public boolean isUserAuthenticated() {
        return this.authenticationManager.isUserAuthenticated();
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public void onFlutterFragmentResume() {
        performHighTrustCheck();
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public void onFlutterFragmentHiddenChanged(boolean hidden) {
        if (hidden) {
            return;
        }
        performHighTrustCheck();
    }

    @Override // com.go.disney.disneycruise.athome.manager.GuestJourneyListener
    public void showJourneyDashboard() {
        if (getCurrentFragment() instanceof ReservationListFragment) {
            initJourneyDashboardFragment();
            setColorGradientGJENoReservation();
            this.currentTabContent = this.journeyDashboardFragment;
            onJourneyDashboardVisible();
            replaceFragmentWithFade(this.journeyDashboardFragment, R.id.fragment_container, TAG_HOME_TAB);
        }
    }

    @Override // com.go.disney.flutter.view.DclFlutterJourneyDashboardFragment.JourneyDashboardFragmentListener
    public void onJourneyDashboardVisible() {
        this.bottomNavigationView.setVisibility(0);
        if (this.flutterJourneyDashboardManager.getIsRefresh()) {
            this.flutterJourneyDashboardManager.refreshInitialPage();
        }
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public Map<String, String> getAnalyticsBaseContextData() {
        if (this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.NO_RESERVATION) {
            return this.atHomeAnalytics.getBaseContextData();
        }
        return this.atHomeAnalytics.getSingleReservationContextData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public void openInBrowser(final String url) {
        runOnUiThread(new Runnable() { // from class: com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity.2
            @Override // java.lang.Runnable
            public void run() {
                Utils.openInBrowserDialog(url, DclFoundationAtHomeActivity.this);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void backGjeToReservationList() {
        if (this.atHomeGuestData.getAtHomeStateEngine() != AtHomeStateEngine.NO_RESERVATION) {
            runOnUiThread(new Runnable() { // from class: com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$backGjeToReservationList$7();
                }
            });
            if (!UserReservations.getInstance().hasUpdatedData()) {
                Constants.lastVisibleValue = 1.0f;
            }
            new Handler().post(new Runnable() { // from class: com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$backGjeToReservationList$8();
                }
            });
            return;
        }
        super/*android.app.Activity*/.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$backGjeToReservationList$7() {
        hideErrorBanner();
        this.flutterAtHomeManager.resetFlutterLoadExplore();
        this.flutterJourneyDashboardManager.setRefresh(true);
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.gje_fade_in_fragment, R.anim.gje_fade_out_fragment).replace(R.id.fragment_container, this.reservationListFragment).addToBackStack((String) null).commit();
        resetTabFragments();
        this.bottomNavigationView.setVisibility(8);
        this.bottomNavigationView.setOnItemSelectedListener((NavigationBarView.OnItemSelectedListener) null);
        this.bottomNavigationView.setOnItemReselectedListener((NavigationBarView.OnItemReselectedListener) null);
        this.bottomNavigationView.setSelectedItemId(R$id.home_menu);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$backGjeToReservationList$8() {
        Utils.scrollEnableDisable(this.reservationListFragment.rvReservations, false);
        if (UserReservations.getInstance().hasUpdatedData()) {
            return;
        }
        this.reservationListFragment.makeReservationListAPIRequest(this.userSwid);
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.PastVoyageStateRoomDelegate.PastVoyageStateRoomClickListener
    public void onStateRoomClicked(PastVoyageItem item) {
        this.reservationViewModel.trackPastReservationCard(item);
        this.atHomeGuestData.saveAtHomeState(AtHomeStateEngine.PAST_RESERVATION);
        this.voyageShipData.setPostVoyageInfo(item.getConfirmationNumber(), item.getStartDate(), item.getEndDate(), item.getShip().getName());
        this.atHomeAnalytics.setVoyageAttributes("N/A", "N/A");
        if (getCurrentFragment() instanceof ReservationListFragment) {
            showJourneyDashboard();
            this.bottomNavigationView.setOnItemSelectedListener(new DclFoundationAtHomeActivity$$ExternalSyntheticLambda0(this));
            this.bottomNavigationView.setOnItemReselectedListener(new DclFoundationAtHomeActivity$$ExternalSyntheticLambda1(this));
        }
    }

    public void observeFolioDownload() {
        this.atHomeFolioViewModel.getPdfGjeFolioDownloadState().observe(this, new Observer() { // from class: com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.lambda$observeFolioDownload$9((FolioGjePdfViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$observeFolioDownload$9(FolioGjePdfViewState folioGjePdfViewState) {
        if (folioGjePdfViewState instanceof FolioGjeLoading) {
            showLoader();
            return;
        }
        if (folioGjePdfViewState instanceof FolioGjeSuccess) {
            hideLoader();
            this.atHomeFolioViewModel.openPdf(this, new File(getExternalFilesDir(null), AtHomeFolioViewModel.DOWNLOAD_FOLIO_PDF_NAME));
            this.atHomeFolioViewModel.clearPdfDownloadState();
        } else if (folioGjePdfViewState instanceof FolioGjeError) {
            hideLoader();
            showGeneralServiceErrorBanner(true);
            this.atHomeFolioViewModel.clearPdfDownloadState();
        }
    }
}
