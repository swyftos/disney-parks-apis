package com.go.disney.disneycruise.athome.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import android.widget.Button;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.app.navigation.TabValue;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.activity.DclWebViewActivity;
import com.go.disney.disneycruise.athome.adapter.DashboardStateroomAdapter;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardActivitiesDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardKeepUpToDateDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardSectionHeaderDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardStateroomDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardAcknowledgmentDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardMakePaymentDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardOLCIDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.SingleCardDelegate;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardsManager;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.StackedCardsManager;
import com.go.disney.disneycruise.athome.data.AnalyticsModel;
import com.go.disney.disneycruise.athome.data.CountdownClockData;
import com.go.disney.disneycruise.athome.database.SecondaryCardDbListener;
import com.go.disney.disneycruise.athome.database.SecondaryCardsDatabase;
import com.go.disney.disneycruise.athome.database.SecondaryCardsDatabaseInitializer;
import com.go.disney.disneycruise.athome.model.SingleCardItem;
import com.go.disney.disneycruise.athome.model.SingleCardType;
import com.go.disney.disneycruise.athome.model.UserData;
import com.go.disney.disneycruise.athome.model.athomeentry.AtHomeEntryItem;
import com.go.disney.disneycruise.athome.model.gifts.GiftAndAmenitiesItem;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.go.disney.disneycruise.athome.utils.CardUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.CustomLinearLayoutManager;
import com.go.disney.disneycruise.athome.utils.MagicBandHalfStackUIUtils;
import com.go.disney.disneycruise.athome.utils.ShipCode;
import com.go.disney.disneycruise.athome.utils.UserReservations;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.go.disney.disneycruise.athome.viewmodel.CountdownClockViewModel;
import com.go.disney.disneycruise.athome.viewmodel.CountdownClockViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.DashboardSharedViewModel;
import com.go.disney.disneycruise.athome.viewmodel.DashboardSharedViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.DashboardStateroomViewModel;
import com.go.disney.disneycruise.athome.viewmodel.DashboardStateroomViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.NotificationViewModel;
import com.go.disney.disneycruise.athome.viewmodel.NotificationViewModelFactory;
import com.go.disney.disneycruise.athome.views.StickyHeader;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.NotificationsPermissionHelper;
import com.go.disney.disneycruise.util.NotificationsPermissionStatusLiveData;
import com.go.disney.disneycruise.util.SingleEventObserver;
import com.go.disney.disneycruise.vo.NotificationsPermissionStatus;
import com.google.android.material.appbar.AppBarLayout;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Pair;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class DashboardStateroomFragment extends AtHomeBaseFragment implements AppBarLayout.OnOffsetChangedListener, CountdownClockView.CountdownTimerListener, DashboardStateroomDelegate.DashboardStateRoomListener, SecondaryCardDbListener, StackedCardsManager.SecondaryCardListener, DashboardSectionHeaderDelegate.ViewAllListener, PrimaryCardMakePaymentDelegate.PrimaryCardPaymentListener, PaymentSummaryFragment.TaxesFeesListener, PrimaryCardAcknowledgmentDelegate.PrimaryCardAcknowledgmentListener, PrimaryCardOLCIDelegate.PrimaryCardCheckInListener, DashboardKeepUpToDateDelegate.GoToSettingsListener, DashboardActivitiesDelegate.DashboardActivitiesListener, DetailStateroomFragment.DetailStateroomInteractionListener, SingleCardDelegate.SingleCardListener, DelegateClickEventListener, ProhibitedItemsAcknowledgeListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ANIMATION_DURATION = 1600;
    public static final String ARG_SHIP_NAME = "shipName";
    private static final String BUNDLE_RECYCLER_VIEW = "bundle_recycler_view";
    private static final int CLOCK_VIEW_ACCESSIBILITY_EVENT_DELAY = 1000;
    private static final float FIXED_NUMBER = 100.0f;
    private static final String LOCAL_ACTION_TYPE = "localAction";
    private static final String MAGIC_BAND_HALF_STACK = "MAGIC_BAND_HALF_STACK";
    private static final String PACKAGE = "package";
    private static final int STOP_SHIP_ANIMATION = 300;
    public static final String TAG = "dashboard_stateroom_fragment";
    private static final float TITLE_FIXED_NUMBER = 50.0f;
    private static final String URL_QUERY_PARAMETER_IDENTIFIER = "url=";
    private AsyncTask<String, Void, List<Integer>> ackAsyncTask;
    private DashboardStateroomAdapter adapter;
    private boolean animateDashboard;
    private AppBarLayout appBarLayout;
    private AtHomeEntryItem atHomeEntryItem;
    private CardsManager cardsManager;
    private View clockShipLayout;
    private CountdownClockView countdownClockView;
    private String cruiseDateTime;
    private float currentPosition;
    private CustomCardData customCardData;
    private Bundle dashboardBundle;
    private DashboardScreenListener dashboardScreenListener;
    private DashboardSharedViewModel dashboardSharedViewModel;

    @Inject
    DashboardSharedViewModelFactory dashboardSharedViewModelFactory;
    private View dashboardStateLayout;
    private DashboardStateroomViewModel dashboardStateroomViewModel;

    @Inject
    DashboardStateroomViewModelFactory dashboardStateroomViewModelFactory;

    @Inject
    @Named(Constants.AT_HOME_DCL_ROUTER)
    DclRouter dclRouter;
    private int deviceHeight;
    private GiftAndAmenitiesItem giftAndAmenitiesItem;
    private float halfWidth;
    private Date initialDate;
    private AppBarLayout.LayoutParams layoutParams;
    private RecyclerView mRecyclerView;
    private NestedScrollView nestedScrollView;
    private NotificationViewModel notificationViewModel;
    private float offset;

    @Inject
    @Named("ShipConnectToNetworkIntent")
    Intent onboardExperienceIntent;
    private List<ResProfile> profiles;
    private Item selectedItem;
    private LottieAnimationView shipAnimation;
    private StickyHeader stickyHeader;
    private int totalScrollRangeNumber;
    private CountdownClockViewModel viewModel;
    private Button viewReservationButton;
    private boolean isDashboardScrollActive = false;
    private float diffNumber = 1.0f;
    private List<Integer> acknowledgedCardList = new ArrayList();
    private boolean isDetached = true;

    public interface DashboardScreenListener {
        void onSelectedItemUpdated(Item updatedItem);

        void slideInComplete();

        void slideOutComplete();
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected boolean autoUpdate() {
        return true;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static DashboardStateroomFragment newInstance(Item item, List<ResProfile> profiles, CustomCardData cardData, boolean animateDashboard) {
        DashboardStateroomFragment dashboardStateroomFragment = new DashboardStateroomFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(Constants.SELECTED_ITEM, item);
        bundle.putSerializable(Constants.USER_PROFILE, new ArrayList(profiles));
        bundle.putSerializable(Constants.CARD_MAPPING, cardData);
        bundle.putBoolean(Constants.ANIMATE_DASHBOARD, animateDashboard);
        dashboardStateroomFragment.setArguments(bundle);
        return dashboardStateroomFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.isDetached = false;
        if (context instanceof DashboardScreenListener) {
            this.dashboardScreenListener = (DashboardScreenListener) context;
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void onDetach() {
        super.onDetach();
        this.isDetached = true;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((AtHomeComponentProvider) getActivity().getApplication()).getAtHomeComponent().inject(this);
        if (getArguments() != null) {
            this.selectedItem = (Item) getArguments().getSerializable(Constants.SELECTED_ITEM);
            this.profiles = (ArrayList) getArguments().getSerializable(Constants.USER_PROFILE);
            this.customCardData = (CustomCardData) getArguments().getSerializable(Constants.CARD_MAPPING);
            this.animateDashboard = getArguments().getBoolean(Constants.ANIMATE_DASHBOARD);
        }
        this.notificationViewModel = (NotificationViewModel) ViewModelProviders.of(this, new NotificationViewModelFactory(new NotificationsPermissionStatusLiveData(new NotificationsPermissionHelper(NotificationManagerCompat.from(requireActivity().getApplication()), requireActivity().getApplication().getSharedPreferences("notificationsPermissionHelper", 0))))).get(NotificationViewModel.class);
        this.dashboardSharedViewModel = (DashboardSharedViewModel) new ViewModelProvider(requireActivity(), this.dashboardSharedViewModelFactory).get(DashboardSharedViewModel.class);
        this.dashboardStateroomViewModel = (DashboardStateroomViewModel) new ViewModelProvider(this, this.dashboardStateroomViewModelFactory).get(DashboardStateroomViewModel.class);
        this.initialDate = getCurrentDate();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard_stateroom, container, false);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initializeCountDownClock();
        getHalfWidthWindowSize();
        initViews(view);
        setStateroomData();
        this.dashboardStateroomViewModel.getReservationDetailsState().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$0((Resource) obj);
            }
        });
        getReservationViewModel().getCurrentReservationData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$1((Pair) obj);
            }
        });
        this.dashboardStateroomViewModel.getPortArrivalState().observe(getViewLifecycleOwner(), new SingleEventObserver<Resource<String>>() { // from class: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment.1
            @Override // com.go.disney.disneycruise.util.SingleEventObserver
            public void onUnhandledEvent(Resource<String> state) {
                if (state instanceof Resource.Loading) {
                    DashboardStateroomFragment.this.hideErrorBanner();
                    DashboardStateroomFragment.this.showContentDialog();
                } else if ((state instanceof Resource.Success) && state.getData() != null) {
                    DashboardStateroomFragment.this.hideErrorBanner();
                    DashboardStateroomFragment.this.hideContentLoadingDialog();
                    Utils.openInBrowserDialog(state.getData(), DashboardStateroomFragment.this.requireActivity());
                } else if (state instanceof Resource.Error) {
                    DashboardStateroomFragment.this.hideContentLoadingDialog();
                    DashboardStateroomFragment.this.handlePortArrivalTokenError(state.getMessage());
                }
            }
        });
        if (savedInstanceState == null) {
            if (this.animateDashboard && !this.isDashboardScrollActive && !getReservationViewModel().isGJEEnabled()) {
                slideInRightClockShipAnimation();
                slideUpDashboardAnimation();
            } else {
                activateDashboardScroll();
            }
        } else if (savedInstanceState.getBoolean(Constants.ANIMATE_DASHBOARD, false)) {
            activateDashboardScroll();
            verifyTermsAndConditionsLastUpdate();
        }
        this.mRecyclerView.setAdapter(this.adapter);
        this.nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment$$ExternalSyntheticLambda4
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                this.f$0.lambda$onViewCreated$2(nestedScrollView, i, i2, i3, i4);
            }
        });
        this.dashboardSharedViewModel.getAcknowledgedDbChangedLiveData().observe(getViewLifecycleOwner(), new SingleEventObserver<Boolean>() { // from class: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment.2
            @Override // com.go.disney.disneycruise.util.SingleEventObserver
            public void onUnhandledEvent(Boolean content) {
                DashboardStateroomFragment.this.acknowledgedDbChanged(content.booleanValue());
            }
        });
        this.countdownClockView.init(getCruiseDateTimeInMillis(), this, false);
        this.dashboardStateroomViewModel.getHyperlinkWithConfirmation().observe(getViewLifecycleOwner(), new SingleEventObserver<String>() { // from class: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment.3
            @Override // com.go.disney.disneycruise.util.SingleEventObserver
            public void onUnhandledEvent(String hyperlink) {
                Utils.openInBrowserDialog(hyperlink, DashboardStateroomFragment.this.requireActivity());
            }
        });
        this.dashboardStateroomViewModel.getHyperlinkWithoutConfirmation().observe(getViewLifecycleOwner(), new SingleEventObserver<String>() { // from class: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment.4
            @Override // com.go.disney.disneycruise.util.SingleEventObserver
            public void onUnhandledEvent(String hyperlink) {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(hyperlink));
                if (intent.resolveActivity(DashboardStateroomFragment.this.getContext().getPackageManager()) != null) {
                    DashboardStateroomFragment.this.startActivity(intent);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(Resource resource) {
        if (resource instanceof Resource.Success) {
            Item item = (Item) resource.getData();
            if (item != null) {
                this.selectedItem = item;
                DashboardScreenListener dashboardScreenListener = this.dashboardScreenListener;
                if (dashboardScreenListener != null) {
                    dashboardScreenListener.onSelectedItemUpdated(item);
                }
                this.customCardData = CardUtils.populateSecondaryCardModel(item, Boolean.TRUE.equals(this.atHomeGuestData.getUserData().isAdult()));
                fetchDatabaseContent();
                this.mRecyclerView.setVisibility(0);
                this.dashboardStateLayout.setVisibility(8);
                return;
            }
            return;
        }
        this.mRecyclerView.setVisibility(8);
        this.dashboardStateLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(Pair pair) {
        if (pair == null) {
            if (getReservationViewModel().isGJEEnabled()) {
                requireActivity().backGjeToReservationList();
                return;
            } else {
                requireActivity().navigateBackToReservationList();
                return;
            }
        }
        if (this.selectedItem.getId().equals(((Item) pair.getFirst()).getId())) {
            if (this.selectedItem.getMyOnlineCheckIn() != null) {
                ((Item) pair.getFirst()).setMyOnlineCheckIn(this.selectedItem.getMyOnlineCheckIn());
            }
            this.selectedItem = (Item) pair.getFirst();
            this.profiles = (List) pair.getSecond();
            if (this.dashboardStateroomViewModel.isSelectedItemCompleted(this.selectedItem.getConfirmationNumber())) {
                refreshUi();
            } else {
                this.dashboardStateroomViewModel.getReservationDetails(this.selectedItem.getConfirmationNumber());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$2(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        if (nestedScrollView.getChildAt(nestedScrollView.getChildCount() - 1) == null || i2 <= i4) {
            return;
        }
        View viewFindViewById = this.mRecyclerView.findViewById(R$id.squareCardWithCtaLayout);
        if (isViewVisibleOnScroll(i2, viewFindViewById)) {
            this.dashboardStateroomViewModel.trackSquareCardViewed(viewFindViewById.getTag().toString());
        }
        if (isViewVisibleOnScroll(i2, this.mRecyclerView.findViewById(R$id.biteSizeCardWithCtaLayout))) {
            this.dashboardStateroomViewModel.trackBiteSizeCardViewed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePortArrivalTokenError(String errorMsg) {
        if (errorMsg != null && TextUtils.isDigitsOnly(errorMsg)) {
            int i = Integer.parseInt(errorMsg);
            try {
                if (getResources().getResourceName(i) != null) {
                    onError(null, getString(i));
                    return;
                }
                return;
            } catch (Resources.NotFoundException e) {
                this.atHomeAnalytics.recordHandledException(e);
                onError(getString(R.string.error_code, new Object[]{errorMsg}), getString(R.string.error_title));
                return;
            }
        }
        onError(errorMsg, getString(R.string.error_title));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showContentDialog() {
        showContentLoadingDialog(R$color.snowball_loader_background, R.color.lux_lite_blue);
    }

    private boolean isViewVisibleOnScroll(int scrollY, View view) {
        return view != null && view.getTop() - view.getMeasuredHeight() <= scrollY && view.getBottom() - view.getMeasuredHeight() >= scrollY;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.ENTITY_TYPE, "Dashboard").trackState(AnalyticsConstants.DASHBOARD_STATE);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onStart() {
        super.onStart();
        if (this.dashboardStateroomViewModel.isSelectedItemCompleted(this.selectedItem.getConfirmationNumber())) {
            fetchDatabaseContent();
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        setNotCollapseAppBarLayoutForAccessibility();
        setCountDownClockView();
        if (!this.initialDate.equals(getCurrentDate())) {
            this.initialDate = getCurrentDate();
        }
        if (this.dashboardStateroomViewModel.isSelectedItemCompleted(this.selectedItem.getConfirmationNumber())) {
            refreshUi();
        }
    }

    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean(Constants.ANIMATE_DASHBOARD, this.animateDashboard);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onPause() {
        super.onPause();
        AsyncTask<String, Void, List<Integer>> asyncTask = this.ackAsyncTask;
        if (asyncTask != null && asyncTask.getStatus() == AsyncTask.Status.RUNNING) {
            this.ackAsyncTask.cancel(true);
        }
        this.shipAnimation.pauseAnimation();
        this.countdownClockView.removeCallbacks();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onStop() {
        super.onStop();
        this.appBarLayout.removeOnOffsetChangedListener(this);
        if (isRemoving() || !this.olciWebTriggered) {
            return;
        }
        this.olciWebTriggered = false;
        UserReservations.getInstance().onDataChanged();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onDestroy() {
        super.onDestroy();
        CountdownClockView countdownClockView = this.countdownClockView;
        if (countdownClockView != null) {
            countdownClockView.removeCallbacks();
        }
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.DashboardStateroomDelegate.DashboardStateRoomListener
    public void onDashboardStateRoomClicked(List<ResProfile> profiles, Item item) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.DASHBOARD_LINK_CATEGORY_CONTEXT).trackAction("stateroom");
        DetailStateroomFragment detailStateroomFragmentNewInstance = DetailStateroomFragment.newInstance(item, profiles);
        stepToTheRight(detailStateroomFragmentNewInstance);
        detailStateroomFragmentNewInstance.setListener(this);
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.DashboardSectionHeaderDelegate.ViewAllListener
    public void onViewAllCards(CustomCardData customCardData, Item item, List<ResProfile> profiles) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.DASHBOARD_LINK_CATEGORY_CONTEXT).trackAction("viewall");
        stepToTheRight(ViewAllCardsFragment.newInstance(getAcknowledgedRecords(), customCardData, item, profiles));
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardMakePaymentDelegate.PrimaryCardPaymentListener
    public void onMakePaymentClicked() {
        primaryCardClicked(9, "");
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardMakePaymentDelegate.PrimaryCardPaymentListener, com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardAcknowledgmentDelegate.PrimaryCardAcknowledgmentListener
    public void onViewSummaryClicked(Item item, List<ResProfile> profiles, String actionText) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext("Dashboard", AnalyticsConstants.BALANCE, null, null, null)).trackAction(AnalyticsModel.filterAlphaNumericLowercase(actionText));
        PaymentSummaryFragment paymentSummaryFragment = (PaymentSummaryFragment) PaymentSummaryFragment.newInstance(item, profiles);
        paymentSummaryFragment.setListener(this);
        stepToTheRight(paymentSummaryFragment);
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardAcknowledgmentDelegate.PrimaryCardAcknowledgmentListener, com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardOLCIDelegate.PrimaryCardCheckInListener
    public void onOLCIClicked(String actionText) {
        primaryCardClicked(11, actionText);
    }

    private void stepToTheRight(Fragment fragment) {
        this.foundationListener.stepToTheRight(fragment);
    }

    public Animator slideDownScrollView(boolean isBackPressed) {
        return slideScrollView(this.nestedScrollView, this.currentPosition, this.deviceHeight, ANIMATION_DURATION, isBackPressed);
    }

    private Animator slideScrollView(View scrollView, float v, float v2, int d, boolean isBackPressed) {
        if (isBackPressed) {
            ViewCompat.setNestedScrollingEnabled(this.mRecyclerView, false);
            if (this.totalScrollRangeNumber == this.offset) {
                this.appBarLayout.removeOnOffsetChangedListener(this);
                Utils.avatarFadeInOut(this.stickyHeader, 1.0f, 0.0f, Constants.STICKY_HEADER_DURATION, false);
            }
            this.appBarLayout.setExpanded(true, false);
            hideErrorBanner();
            getReservationViewModel().hideErrorBanner();
            if (isAccessibilityEnabled()) {
                this.layoutParams.setScrollFlags(13);
            }
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(scrollView, "translationY", v, v2);
        objectAnimatorOfFloat.setDuration(d);
        if (!isBackPressed) {
            objectAnimatorOfFloat.setStartDelay(1800L);
        }
        objectAnimatorOfFloat.start();
        return objectAnimatorOfFloat;
    }

    public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
        this.currentPosition = verticalOffset;
        this.totalScrollRangeNumber = Utils.pxToDp(appBarLayout.getTotalScrollRange()) - Utils.pxToDp(this.stickyHeader.getHeight());
        float fPxToDp = Utils.pxToDp(Math.abs(verticalOffset));
        this.offset = fPxToDp;
        float f = this.totalScrollRangeNumber - fPxToDp;
        this.diffNumber = f;
        if (f <= FIXED_NUMBER) {
            Constants.stateRoomLastVisibleValue = 1.0f - ((FIXED_NUMBER - f) / FIXED_NUMBER);
        } else {
            Constants.stateRoomLastVisibleValue = 2.0f;
        }
        if (f <= 300.0f) {
            if (this.shipAnimation.isAnimating()) {
                this.shipAnimation.pauseAnimation();
            }
        } else {
            resumeShipLottie();
        }
        this.stickyHeader.fadeInOutHeader(this.diffNumber, FIXED_NUMBER);
        this.stickyHeader.fadeInOutHeaderTitle(this.diffNumber, TITLE_FIXED_NUMBER);
    }

    private void initViews(View view) {
        this.mRecyclerView = view.findViewById(R.id.stateroom_dashboard_rv);
        this.appBarLayout = view.findViewById(R.id.app_bar);
        this.stickyHeader = (StickyHeader) view.findViewById(R.id.stickyHeader);
        this.countdownClockView = (CountdownClockView) view.findViewById(R.id.countdown_clock_view);
        this.clockShipLayout = view.findViewById(R.id.state_room_header_layout);
        this.shipAnimation = view.findViewById(R.id.ship_animation);
        this.nestedScrollView = view.findViewById(R.id.dashboardNestedScrollView);
        this.viewReservationButton = (Button) view.findViewById(R.id.viewReservationButton);
        this.dashboardStateLayout = view.findViewById(R.id.dashboardStateLayout);
        this.deviceHeight = Utils.getDeviceHeight();
        this.stickyHeader.show();
        this.stickyHeader.showDividerView();
        this.stickyHeader.setAlpha(0.0f);
        this.layoutParams = view.findViewById(R.id.profile_collapsing_toolbar).getLayoutParams();
        this.dashboardBundle = new Bundle();
        this.viewReservationButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$initViews$3(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViews$3(View view) {
        if (this.dashboardStateroomViewModel.isFeatureLiteReservationEnabled() && (this.dashboardStateroomViewModel.getReservationDetailsState().getValue() instanceof Resource.Loading)) {
            return;
        }
        if (getReservationViewModel().isGJEEnabled()) {
            getReservationViewModel().hideErrorBanner();
            this.dclPresentationDelegate.setPendingError(false);
            requireActivity().backGjeToReservationList();
        } else {
            requireActivity().navigateBackToReservationList();
        }
        trackViewReservationsAction();
        this.flutterManager.resetFlutterLoadExplore();
    }

    private void trackViewReservationsAction() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.DASHBOARD_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.VIEW_RESERVATIONS_ACTION);
    }

    private void setStateroomData() {
        Item item = this.selectedItem;
        if (item != null) {
            this.stickyHeader.setHeaderTitle(getString(R.string.stateroom_text, new Object[]{item.getItemStateroom().getNumber()}));
            CustomLinearLayoutManager customLinearLayoutManager = new CustomLinearLayoutManager(getActivity(), 1, false);
            this.mRecyclerView.setItemAnimator(new DefaultItemAnimator());
            this.mRecyclerView.setLayoutManager(customLinearLayoutManager);
        }
    }

    public void primaryCardClicked(int delegateType, String actionText) {
        if (delegateType == 9) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext("Dashboard", AnalyticsConstants.BALANCE, AnalyticsConstants.BALANCE, AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1))).trackAction(AnalyticsConstants.MAKE_PAYMENT);
            hideErrorBanner();
            IntentNavigationEntry.Builder builderWithRequestCode = this.childNavigator.to(DclWebViewActivity.INSTANCE.createIntent(getContext(), this.selectedItem, WebConstants.ENTRY_POINT_ID_MAKE_PAYMENT)).withRequestCode(WebConstants.WEB_REQUEST);
            int i = com.disney.wdpro.R.anim.do_nothing;
            builderWithRequestCode.withAnimations(new NavigationEntry.CustomAnimations(i, i)).navigate();
            return;
        }
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext("Dashboard", AnalyticsConstants.MY_ONLINE_CHECK_IN, AnalyticsConstants.CHECK_IN, AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1))).trackAction(AnalyticsModel.filterAlphaNumericLowercase(actionText));
        makePassportTokenCall(this.selectedItem.getConfirmationNumber(), this.selectedItem.getOnlineCheckin().isOlciDisabled().booleanValue());
    }

    private void slideUpDashboardAnimation() {
        slideScrollView(this.nestedScrollView, this.deviceHeight, 0.0f, ANIMATION_DURATION, false).addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (DashboardStateroomFragment.this.getContext() == null) {
                    return;
                }
                DashboardStateroomFragment.this.activateDashboardScroll();
                DashboardStateroomFragment.this.verifyTermsAndConditionsLastUpdate();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void activateDashboardScroll() {
        this.isDashboardScrollActive = true;
        Constants.backClicked = false;
        setNotCollapseAppBarLayoutForAccessibility();
    }

    private void initializeCountDownClock() {
        this.cruiseDateTime = this.selectedItem.getStartDate();
        this.viewModel = (CountdownClockViewModel) ViewModelProviders.of(getActivity(), new CountdownClockViewModelFactory(new CountdownClockData(getActivity().getSharedPreferences(CountdownClockData.PREFS_NAME, 0)))).get(CountdownClockViewModel.class);
    }

    private void fetchDatabaseContent() {
        this.ackAsyncTask = AsyncTaskInstrumentation.execute(new SecondaryCardsDatabaseInitializer(this, SecondaryCardsDatabase.getDatabase(getContext()), this.selectedItem.getConfirmationNumber()), new String[]{Constants.SECONDARY_CARD_DB_FETCH});
    }

    @Override // com.go.disney.disneycruise.athome.fragment.CountdownClockView.CountdownTimerListener
    public void countdownFinished() {
        this.viewModel.updateCountdownFinished(true);
        this.countdownClockView.removeCallbacks();
    }

    @Override // com.go.disney.disneycruise.athome.database.SecondaryCardDbListener
    public void onFetchCompleted(List<Integer> acknowledgedCards) {
        if (this.isDetached) {
            return;
        }
        this.acknowledgedCardList.clear();
        this.acknowledgedCardList.addAll(acknowledgedCards);
        GiftAndAmenitiesItem giftAndAmenitiesItem = new GiftAndAmenitiesItem();
        this.giftAndAmenitiesItem = giftAndAmenitiesItem;
        giftAndAmenitiesItem.setSingleCardItem(getGiftAndAmenitiesItem());
        this.giftAndAmenitiesItem.setOnboardGiftFeatureEnabled(this.athomeConfigPreference.isOnboardGiftFeatureEnabled());
        setAtHomeEntryPointItem();
        int size = this.acknowledgedCardList.size();
        if (!this.acknowledgedCardList.isEmpty() && this.acknowledgedCardList.contains(13)) {
            size--;
        }
        int i = size;
        if (this.adapter == null) {
            if (this.dashboardStateroomViewModel.isSelectedItemCompleted(this.selectedItem.getConfirmationNumber())) {
                List<Card> stackedCardList = getStackedCardList();
                DashboardStateroomAdapter dashboardStateroomAdapter = new DashboardStateroomAdapter(this, this.profiles, this.customCardData, stackedCardList, i, this.selectedItem, this.giftAndAmenitiesItem, this.atHomeEntryItem, getDisneyPlusCardModel(), getHealthFormCardModel(), getKnowBeforeYouGoModel(), this.athomeConfigPreference.isDisneyPlusCardFeatureEnabled(), this.athomeConfigPreference, this, this, this, this, this, this, this, this, this, this.atHomeAnalytics, this, getTotalCountCardsList());
                this.adapter = dashboardStateroomAdapter;
                this.mRecyclerView.setAdapter(dashboardStateroomAdapter);
                this.adapter.setItem(this.selectedItem, !stackedCardList.isEmpty(), this.dashboardSharedViewModel.isProhibitedItemsAcknowledge(this.selectedItem.getConfirmationNumber()));
                if (this.customCardData.isFreezeWindow()) {
                    observerNotificationPermission();
                }
                if (this.dashboardStateroomViewModel.isFeatureLiteReservationEnabled()) {
                    refreshUi();
                    return;
                }
                return;
            }
            return;
        }
        if (!this.acknowledgedCardList.isEmpty() && this.acknowledgedCardList.contains(13)) {
            acknowledgedCards.remove((Object) 13);
        }
        this.adapter.updateStackList(acknowledgedCards);
    }

    public ArrayList<Integer> getAcknowledgedRecords() {
        return (ArrayList) this.acknowledgedCardList;
    }

    private boolean displayStackedCards(int count) {
        if (this.selectedItem.isClosed() || this.acknowledgedCardList.size() == count + 1) {
            return false;
        }
        return this.acknowledgedCardList.size() != count || this.acknowledgedCardList.contains(13);
    }

    private List<Card> getStackedCardList() {
        ArrayList arrayList = new ArrayList();
        CardsManager cardsManager = new CardsManager(this.acknowledgedCardList, this.customCardData, this.athomeConfigPreference);
        this.cardsManager = cardsManager;
        if (displayStackedCards(cardsManager.totalCount())) {
            arrayList.addAll(this.cardsManager.getUnAcknowledgedCards(this.atHomeAnalytics, this.athomeConfigPreference));
        }
        return arrayList;
    }

    private int getTotalCountCardsList() {
        CardsManager cardsManager = this.cardsManager;
        if (cardsManager != null) {
            return cardsManager.totalCount();
        }
        return 0;
    }

    public void playShipLottie() {
        AppBarLayout appBarLayout = this.appBarLayout;
        if (appBarLayout != null) {
            appBarLayout.addOnOffsetChangedListener(this);
        }
        LottieAnimationView lottieAnimationView = this.shipAnimation;
        if (lottieAnimationView != null) {
            lottieAnimationView.playAnimation();
        }
    }

    private void resumeShipLottie() {
        LottieAnimationView lottieAnimationView = this.shipAnimation;
        if (lottieAnimationView == null || lottieAnimationView.isAnimating()) {
            return;
        }
        this.shipAnimation.resumeAnimation();
    }

    private void slideInRightClockShipAnimation() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.clockShipLayout, "translationX", this.halfWidth, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.39f, 0.575f, 0.565f, 1.0f));
        objectAnimatorOfFloat.setStartDelay(1800L);
        objectAnimatorOfFloat.addListener(new AnonymousClass6());
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment$6, reason: invalid class name */
    class AnonymousClass6 extends AnimatorListenerAdapter {
        AnonymousClass6() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            super.onAnimationEnd(animation);
            DashboardStateroomFragment.this.dashboardScreenListener.slideInComplete();
            DashboardStateroomFragment.this.countdownClockView.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment$6$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onAnimationEnd$0();
                }
            }, 1000L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationEnd$0() {
            DashboardStateroomFragment.this.countdownClockView.sendAccessibilityEvent(8);
        }
    }

    public void slideOutRightClockShipAnimation() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.clockShipLayout, "translationX", 0.0f, this.halfWidth * 2.0f);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.47f, 0.0f, 0.745f, 0.715f));
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                DashboardStateroomFragment.this.dashboardScreenListener.slideOutComplete();
            }
        });
        objectAnimatorOfFloat.start();
    }

    private void getHalfWidthWindowSize() {
        Display defaultDisplay = getActivity().getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        this.halfWidth = point.x / 2.0f;
    }

    public void acknowledgedDbChanged(boolean dbChanged) {
        if (dbChanged) {
            fetchDatabaseContent();
        }
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.StackedCardsManager.SecondaryCardListener
    public void onCardChanged(int cardType, String actionText) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext("Dashboard", AnalyticsModel.getEntityType(cardType), AnalyticsModel.getEntityType(cardType), AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1))).trackAction(AnalyticsModel.filterAlphaNumericLowercase(actionText));
        if (cardType != 40) {
            switch (cardType) {
                case 14:
                    if (this.athomeConfigPreference.isDiningWaitlistFeatureEnabled()) {
                        startWebFlow(14, "dining");
                    } else {
                        startWebFlow(14, WebConstants.ENTRY_POINT_ID_DINING_LEGACY);
                    }
                    break;
                case 15:
                    startWebFlow(15, WebConstants.ENTRY_POINT_ID_MODIFY_INSURANCE);
                    break;
                case 16:
                    startWebFlow(16, WebConstants.ENTRY_POINT_ID_GROUND_TRANSFER);
                    break;
                case 17:
                    if (Constants.VIEW_DETAILS.equalsIgnoreCase(actionText)) {
                        startWebFlow(17, WebConstants.ENTRY_POINT_ID_AIR_VIEW_DETAILS);
                    } else {
                        Utils.openInBrowserDialog(getString(R.string.url_air_learn_more), requireContext());
                    }
                    break;
                case 18:
                    startWebFlow(18, WebConstants.ENTRY_POINT_ID_SPECIAL_REQUEST);
                    break;
            }
            return;
        }
        startWebFlow(40, WebConstants.ENTRY_POINT_ID_PREPAID_GRATUITY);
    }

    private void startWebFlow(int cardType, String entryPointIdDining) {
        hideErrorBanner();
        Intent intentCreateIntent = DclWebViewActivity.INSTANCE.createIntent(requireContext(), this.selectedItem, entryPointIdDining);
        intentCreateIntent.putExtra(WebConstants.CARD_TYPE_ID, cardType);
        this.dashboardBundle.putParcelable(BUNDLE_RECYCLER_VIEW, this.mRecyclerView.getLayoutManager().onSaveInstanceState());
        IntentNavigationEntry.Builder builderWithRequestCode = this.childNavigator.to(intentCreateIntent).withRequestCode(WebConstants.WEB_REQUEST);
        int i = com.disney.wdpro.R.anim.do_nothing;
        builderWithRequestCode.withAnimations(new NavigationEntry.CustomAnimations(i, i)).navigate();
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.StackedCardsManager.SecondaryCardListener
    public void onSecondaryAction(int cardType, String actionText) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext("Dashboard", AnalyticsModel.getEntityType(cardType), null, null, null)).trackAction(AnalyticsModel.filterAlphaNumericLowercase(actionText));
        if (this.acknowledgedCardList.contains(Integer.valueOf(cardType))) {
            return;
        }
        this.acknowledgedCardList.add(Integer.valueOf(cardType));
    }

    private void observerNotificationPermission() {
        this.notificationViewModel.getNotificationsPermissionStatusLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment$$ExternalSyntheticLambda6
            public final void onChanged(Object obj) {
                this.f$0.lambda$observerNotificationPermission$4((NotificationsPermissionStatus) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$observerNotificationPermission$4(NotificationsPermissionStatus notificationsPermissionStatus) {
        this.adapter.setNotificationsPermissionStatus(notificationsPermissionStatus);
        NotificationsPermissionStatus notificationsPermissionStatus2 = NotificationsPermissionStatus.ENABLED;
        if (notificationsPermissionStatus != notificationsPermissionStatus2 && this.adapter.getViewType(5) == 32 && Constants.reloadDashboardAdapter) {
            this.mRecyclerView.setAdapter(this.adapter);
        }
        if (notificationsPermissionStatus == notificationsPermissionStatus2 && this.adapter.getViewType(5) == 32) {
            this.adapter.showLottie(this.mRecyclerView.findViewHolderForAdapterPosition(5).itemView);
        }
    }

    private void setCountDownClockView() {
        if (DateUtils.parseLocalDate(this.cruiseDateTime).before(AtHomeDateUtils.getCurrentDate())) {
            this.countdownClockView.initZeroState();
            this.viewModel.updateCountdownFinished(true);
            this.countdownClockView.setContentDescription(getString(R.string.accessibility_countdownclock_freeze));
        } else {
            this.countdownClockView.setTimeInMillis(getCruiseDateTimeInMillis());
            this.countdownClockView.addCallbacks();
        }
    }

    private long getCruiseDateTimeInMillis() {
        return DateUtils.parseLocalDate(this.cruiseDateTime).getTime();
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void refreshUIData() {
        if (this.atHomeGuestData.getUserData() != null) {
            getReservationViewModel().loadReservationData(this.selectedItem.getId());
        } else {
            this.profileManager.logoutUser();
        }
    }

    private void refreshUi() {
        UserData userData = this.atHomeGuestData.getUserData();
        if (userData == null || !this.dashboardStateroomViewModel.isSelectedItemCompleted(this.selectedItem.getConfirmationNumber())) {
            return;
        }
        doAcknowledgeCard();
        this.customCardData = CardUtils.populateSecondaryCardModel(this.selectedItem, Boolean.TRUE.equals(userData.isAdult()));
        GiftAndAmenitiesItem giftAndAmenitiesItem = new GiftAndAmenitiesItem();
        this.giftAndAmenitiesItem = giftAndAmenitiesItem;
        giftAndAmenitiesItem.setSingleCardItem(getGiftAndAmenitiesItem());
        this.giftAndAmenitiesItem.setOnboardGiftFeatureEnabled(this.athomeConfigPreference.isOnboardGiftFeatureEnabled());
        setAtHomeEntryPointItem();
        List<Card> stackedCardList = getStackedCardList();
        int size = this.acknowledgedCardList.size();
        if (!this.acknowledgedCardList.isEmpty() && this.acknowledgedCardList.contains(13)) {
            size--;
        }
        this.stickyHeader.setHeaderTitle(getString(R.string.stateroom_text, new Object[]{this.selectedItem.getItemStateroom().getNumber()}));
        this.adapter = new DashboardStateroomAdapter(this, this.profiles, this.customCardData, stackedCardList, size, this.selectedItem, this.giftAndAmenitiesItem, this.atHomeEntryItem, getDisneyPlusCardModel(), getHealthFormCardModel(), getKnowBeforeYouGoModel(), this.athomeConfigPreference.isDisneyPlusCardFeatureEnabled(), this.athomeConfigPreference, this, this, this, this, this, this, this, this, this, this.atHomeAnalytics, this, getTotalCountCardsList());
        if (this.dashboardBundle.containsKey(BUNDLE_RECYCLER_VIEW)) {
            this.mRecyclerView.getLayoutManager().onRestoreInstanceState(this.dashboardBundle.getParcelable(BUNDLE_RECYCLER_VIEW));
        }
        this.mRecyclerView.setAdapter(this.adapter);
        this.adapter.setItem(this.selectedItem, !stackedCardList.isEmpty(), this.dashboardSharedViewModel.isProhibitedItemsAcknowledge(this.selectedItem.getConfirmationNumber()));
        if (getArguments() != null) {
            getArguments().putSerializable(Constants.SELECTED_ITEM, this.selectedItem);
            getArguments().putSerializable(Constants.USER_PROFILE, new ArrayList(this.profiles));
            getArguments().putSerializable(Constants.CARD_MAPPING, this.customCardData);
        }
        if (getReservationViewModel().isGJEEnabled()) {
            requireActivity().showHideTabBarWithoutAnimation(true);
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void onErrorWithRetry(String title, String msg) {
        if (getView() != null) {
            showErrorBannerWithRetry(getView(), msg, title);
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        super.onErrorBannerRetry();
        makeReservationsApiCall();
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void onError(String title, String msg) {
        if (title != null && msg != null) {
            showErrorBanner(getView(), title, msg);
        } else if (msg != null) {
            showErrorBanner(getView(), null, msg);
        }
    }

    public void dashboardActivitiesClicked(String title, String entityType, String selfServiceType) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.DASHBOARD_LINK_CATEGORY_CONTEXT).addContextData(this.atHomeAnalytics.createServiceActionContext("Dashboard", entityType, selfServiceType, AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1))).trackAction(AnalyticsModel.filterAlphaNumericLowercase(title));
        if (TextUtils.isEmpty(this.selectedItem.getConfirmationNumber()) || TextUtils.isEmpty(title) || TextUtils.isEmpty(this.selectedItem.getSailingAsset().getResShip().getCode())) {
            return;
        }
        Intent intentCreateIntent = DclWebViewActivity.INSTANCE.createIntent(requireContext(), this.selectedItem.getConfirmationNumber(), getString(Utils.getActivityType(title)), null, null, null, WebConstants.ENTRY_POINT_ID_EXPLORE_ACTIVITIES);
        this.dashboardBundle.putParcelable(BUNDLE_RECYCLER_VIEW, this.mRecyclerView.getLayoutManager().onSaveInstanceState());
        IntentNavigationEntry.Builder builderWithRequestCode = this.childNavigator.to(intentCreateIntent).withRequestCode(WebConstants.WEB_REQUEST);
        int i = com.disney.wdpro.R.anim.do_nothing;
        builderWithRequestCode.withAnimations(new NavigationEntry.CustomAnimations(i, i)).navigate();
    }

    private void setNotCollapseAppBarLayoutForAccessibility() {
        if (isAccessibilityEnabled()) {
            this.appBarLayout.removeOnOffsetChangedListener(this);
            this.stickyHeader.setVisibility(4);
            this.layoutParams.setScrollFlags(0);
            this.shipAnimation.setVisibility(8);
            return;
        }
        this.shipAnimation.setVisibility(0);
        this.appBarLayout.addOnOffsetChangedListener(this);
        this.stickyHeader.show();
        resumeShipLottie();
        this.layoutParams.setScrollFlags(13);
    }

    private boolean isAccessibilityEnabled() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return false;
        }
        return ((AccessibilityManager) activity.getSystemService("accessibility")).isEnabled();
    }

    public void setDashboardBundle(Intent data) {
        if (this.dashboardBundle == null) {
            this.dashboardBundle = new Bundle();
        }
        if (data != null) {
            this.dashboardBundle.putAll(data.getExtras());
        }
    }

    public void refreshDashboardOnResult() {
        if (this.dashboardStateroomViewModel.isSelectedItemCompleted(this.selectedItem.getConfirmationNumber())) {
            refreshUIData();
            fetchDatabaseContent();
            refreshUi();
        }
    }

    public void doAcknowledgeCard() {
        int i;
        Bundle bundle = this.dashboardBundle;
        if (bundle == null || this.adapter == null || (i = bundle.getInt(WebConstants.CARD_TYPE_ID, -1)) == -1 || this.acknowledgedCardList.contains(Integer.valueOf(i))) {
            return;
        }
        this.acknowledgedCardList.add(Integer.valueOf(i));
        this.adapter.doAcknowledgeCard(i);
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.SingleCardDelegate.SingleCardListener
    public void onCarouselClickedItemListener(String carouselTitle, int carouselPage, int pages) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext("Dashboard", null, null, null, null)).trackAction(String.format(AnalyticsConstants.SHOP_ONBOARD_GIFTS_CAROUSEL, Integer.valueOf(carouselPage)));
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.SingleCardDelegate.SingleCardListener
    public void onEntryPointListener() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext("Dashboard", null, null, null, null)).trackAction(AnalyticsConstants.AT_HOME_ENTRY_POINT);
        this.foundationListener.selectTabById(TabValue.EXPLORE, false);
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.SingleCardDelegate.SingleCardListener
    public void onCarouselClickedListener() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext("Dashboard", null, null, null, null)).trackAction(AnalyticsConstants.SHOP_ONBOARD_GIFTS);
        new AlertDialog.Builder(getContext()).setCancelable(false).setTitle(R.string.start_shopping_dialog_title).setMessage(R.string.start_shopping_dialog_message).setPositiveButton(R.string.continue_btn, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$onCarouselClickedListener$5(dialogInterface, i);
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCarouselClickedListener$5(DialogInterface dialogInterface, int i) {
        ((ClipboardManager) requireActivity().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(AtHomeMoreFragment.CONFIRMATION_NUMBER, this.selectedItem.getConfirmationNumber()));
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(String.format("%s/%s", this.athomeConfigPreference.getBaseDisneyCruiseUrl(), GiftAndAmenitiesItem.SHOP_URL)));
        if (intent.resolveActivity(getActivity().getPackageManager()) != null) {
            startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void verifyTermsAndConditionsLastUpdate() {
        if (this.athomeConfigPreference.isTermsAndConditionsDialogEnabled()) {
            String userSwid = this.authenticationManager.getUserSwid();
            String termsAndConditionsLastUpdatedDate = this.athomeConfigPreference.getTermsAndConditionsLastUpdatedDate();
            if (termsAndConditionsLastUpdatedDate != null) {
                Date localDate = DateUtils.parseLocalDate(termsAndConditionsLastUpdatedDate);
                Date currentDateNoTime = AtHomeDateUtils.getCurrentDateNoTime();
                String date = DateUtils.formatDate(localDate, ConfigValueConstants.TERMS_AND_CONDITIONS_FORMAT_DATE_PATTERN);
                if (TextUtils.isEmpty(this.athomeConfigPreference.getTermsAndConditionsUserDataIfExists(userSwid))) {
                    if (localDate.after(currentDateNoTime)) {
                        return;
                    }
                    showTermsAndConditionsDialog(userSwid, termsAndConditionsLastUpdatedDate, date);
                } else {
                    if (!localDate.after(DateUtils.parseLocalDate(this.athomeConfigPreference.getTermsAndConditionsUserDataIfExists(userSwid).split(ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR_REGEX)[1])) || localDate.after(currentDateNoTime)) {
                        return;
                    }
                    showTermsAndConditionsDialog(userSwid, termsAndConditionsLastUpdatedDate, date);
                }
            }
        }
    }

    private void showTermsAndConditionsDialog(final String userId, final String strLastUpdatedDate, String formattedDate) {
        new AlertDialog.Builder(getContext()).setTitle(R.string.terms_and_conditions_dialog_title).setMessage(getString(R.string.terms_and_conditions_dialog_message, new Object[]{formattedDate})).setPositiveButton(R.string.terms_and_conditions_dialog_positive_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showTermsAndConditionsDialog$6(userId, strLastUpdatedDate, dialogInterface, i);
            }
        }).setNegativeButton(R.string.terms_and_conditions_dialog_negative_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showTermsAndConditionsDialog$7(userId, strLastUpdatedDate, dialogInterface, i);
            }
        }).setCancelable(false).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showTermsAndConditionsDialog$6(String str, String str2, DialogInterface dialogInterface, int i) {
        this.athomeConfigPreference.setTermsAndConditionsUserData(str, str2);
        openTermsAndConditionsInBrowser(this.athomeConfigPreference.getFeatureTermsOfUseUrl(), getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showTermsAndConditionsDialog$7(String str, String str2, DialogInterface dialogInterface, int i) {
        this.athomeConfigPreference.setTermsAndConditionsUserData(str, str2);
        dialogInterface.dismiss();
    }

    private void openTermsAndConditionsInBrowser(String url, Context context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        }
    }

    private void launchOnboardExperience() {
        Intent intent = new Intent(this.onboardExperienceIntent);
        Bundle bundle = new Bundle();
        bundle.putString("shipName", this.selectedItem.getSailingAsset().getResShip().getName());
        intent.putExtras(bundle);
        startSecondLevelActivity(intent);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.PaymentSummaryFragment.TaxesFeesListener
    public void taxesFeesClicked() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.PAYMENT_SUMMARY_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.TAXES_ACTION);
        stepToTheRight(PaymentSummaryTaxesFeesFragment.newInstance());
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.DashboardActivitiesDelegate.DashboardActivitiesListener
    public void onDashboardActivitiesClicked(String title, String entityType, String selfServiceType) {
        dashboardActivitiesClicked(title, entityType, selfServiceType);
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.DashboardKeepUpToDateDelegate.GoToSettingsListener
    public void onGoToSettingsClicked() {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts(PACKAGE, getActivity().getPackageName(), null));
        startActivity(intent);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.DetailStateroomFragment.DetailStateroomInteractionListener
    public void onModifyStateRoomClick(Item item) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext(AnalyticsConstants.STATEROOM_DETAIL, null, "modifystateroom", AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1))).trackAction("modifystateroom");
        IntentNavigationEntry.Builder builderWithRequestCode = getNavigator().to(DclWebViewActivity.INSTANCE.createIntent((Context) requireActivity(), item, WebConstants.ENTRY_POINT_ID_MODIFY_STATEROOM)).withRequestCode(WebConstants.WEB_REQUEST);
        int i = com.disney.wdpro.R.anim.do_nothing;
        builderWithRequestCode.withAnimations(new NavigationEntry.CustomAnimations(i, i)).navigate();
    }

    @Override // com.go.disney.disneycruise.athome.fragment.DetailStateroomFragment.DetailStateroomInteractionListener
    public void onDeckPlanClick(Item item) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.STATEROOM_DETAIL_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.FIND_DECK_PLAN_ACTION);
        IntentNavigationEntry.Builder builderWithRequestCode = getNavigator().to(DclWebViewActivity.INSTANCE.createIntent((Context) requireActivity(), item, WebConstants.ENTRY_POINT_ID_DECK_PLAN)).withRequestCode(WebConstants.WEB_REQUEST);
        int i = com.disney.wdpro.R.anim.do_nothing;
        builderWithRequestCode.withAnimations(new NavigationEntry.CustomAnimations(i, i)).navigate();
    }

    private Navigator getNavigator() {
        return requireActivity().getNavigator();
    }

    @Override // com.go.disney.disneycruise.athome.adapter.delegate.SingleCardDelegate.SingleCardListener
    public void onSingleCardClickedListener(SingleCardItem singleCardItem) {
        this.dashboardStateroomViewModel.onSingleCardSelect(singleCardItem);
    }

    private void setAtHomeEntryPointItem() {
        AtHomeEntryItem atHomeEntryItem = new AtHomeEntryItem();
        this.atHomeEntryItem = atHomeEntryItem;
        atHomeEntryItem.setSingleCardItem(getAtHomeEntryItem());
        this.atHomeEntryItem.setIsEnabled(this.athomeConfigPreference.isAtHomeExploreFeatureEnabled(this.selectedItem.getSailingAsset().getResShip().getName().split(" ")[1].toLowerCase()));
    }

    private SingleCardItem getGiftAndAmenitiesItem() {
        SingleCardItem singleCardItem = new SingleCardItem();
        singleCardItem.setTitle(getString(R.string.gift_card_title));
        singleCardItem.setDescription(getString(R.string.gift_card_subtitle));
        singleCardItem.setLinkTitle(getString(R.string.gift_card_link_text));
        singleCardItem.setCardType(SingleCardType.GIFTS_AMENITIES);
        return singleCardItem;
    }

    private SingleCardItem getAtHomeEntryItem() {
        SingleCardItem singleCardItem = new SingleCardItem();
        singleCardItem.setTitle(getString(R.string.at_home_entry_title));
        singleCardItem.setDescription(getString(R.string.at_home_entry_subtitle));
        singleCardItem.setLinkTitle(getString(R.string.at_home_entry_link_text));
        singleCardItem.setCardType(SingleCardType.AT_HOME_ENTRY);
        return singleCardItem;
    }

    private SingleCardItem getKnowBeforeYouGoModel() {
        SingleCardItem singleCardItem = new SingleCardItem();
        singleCardItem.setTitle(getString(R.string.know_before_you_go_card_title));
        singleCardItem.setDescription(getString(R.string.know_before_you_go_card_subtitle));
        singleCardItem.setLinkTitle(getString(R.string.know_before_you_go_link_text));
        singleCardItem.setLinkURL(this.athomeConfigPreference.getDashKbysUrl());
        singleCardItem.setImage(getString(R.string.know_before_you_go_card_image));
        singleCardItem.setImageAltText(getString(R.string.know_before_you_go_card_alt_text));
        singleCardItem.setTrackAction(AnalyticsConstants.KNOW_BEFORE_YOU_GO);
        singleCardItem.setCardType(SingleCardType.KNOW_BEFORE_YOU_GO);
        return singleCardItem;
    }

    private SingleCardItem getHealthFormCardModel() {
        SingleCardItem singleCardItem = new SingleCardItem();
        singleCardItem.setTitle(getString(R.string.health_form_card_title));
        singleCardItem.setDescription(getString(R.string.health_form_card_subtitle));
        singleCardItem.setLinkTitle(getString(R.string.health_form_card_link_text));
        singleCardItem.setLinkURL(this.athomeConfigPreference.getDashHealthFormUrl(ShipCode.INSTANCE.getShip(this.selectedItem.getSailingAsset().getResShip().getCode())));
        singleCardItem.setImage(getString(R.string.health_form_card_image));
        singleCardItem.setImageAltText(getString(R.string.health_form_card_alt_text));
        singleCardItem.setTrackAction(AnalyticsConstants.HEALTH_FORM);
        singleCardItem.setCardType(SingleCardType.HEALTH_FORM);
        return singleCardItem;
    }

    private SingleCardItem getDisneyPlusCardModel() {
        SingleCardItem singleCardItem = new SingleCardItem();
        singleCardItem.setTitle(getString(R.string.disney_plus_card_title));
        singleCardItem.setDescription(getString(R.string.disney_plus_card_desc));
        singleCardItem.setLinkTitle(getString(R.string.disney_plus_card_hyperlink_text));
        singleCardItem.setLinkURL(getString(R.string.disney_plus_card_hyperlink));
        singleCardItem.setImage(this.athomeConfigPreference.getDisneyPlusImageUrl());
        singleCardItem.setImageAltText(getString(R.string.disney_plus_card_alt_text));
        singleCardItem.setTrackAction(AnalyticsConstants.DISNEY_PLUS);
        singleCardItem.setShowConfirmationDialog(true);
        singleCardItem.setCardType(SingleCardType.DISNEY_PLUS);
        return singleCardItem;
    }

    private void showMagicBandHalfStack() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.MANAGE_DISNEYBAND_LINK_CATEGORY).trackAction(AnalyticsConstants.MANAGE_DISNEYBAND_HALFSTACK);
        MagicBandHalfStackFragment.newInstance(R$style.DefaultHalfStackDialogTheme, true, true, Integer.valueOf(com.disney.wdpro.R.dimen.margin_normal), MagicBandHalfStackUIUtils.INSTANCE.getMagicBandHalfStackDto(getContext(), "magic-bands/halfstack")).show(getChildFragmentManager(), MAGIC_BAND_HALF_STACK);
    }

    @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener, com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
    public void onClickEvent(int actionEventId, Object action) {
        View viewFindViewById = this.mRecyclerView.findViewById(R$id.squareCardWithCtaLayout);
        switch (actionEventId) {
            case 1121:
                if (viewFindViewById != null && viewFindViewById.getTag() != null) {
                    this.dashboardStateroomViewModel.trackSquareCardPurchase(viewFindViewById.getTag().toString());
                }
                if (action instanceof Template414) {
                    Template414 template414 = (Template414) action;
                    if (LOCAL_ACTION_TYPE.matches(template414.getType())) {
                        String value = template414.getValue();
                        Utils.openInBrowserDialog(value.substring(value.lastIndexOf(URL_QUERY_PARAMETER_IDENTIFIER) + 4), requireContext());
                    } else {
                        getNavigator().navigateTo(this.dclRouter.getNavigationEntry(Uri.parse(template414.getValue())));
                    }
                }
                break;
            case 1122:
                if (viewFindViewById != null && viewFindViewById.getTag() != null) {
                    this.dashboardStateroomViewModel.trackSquareCardLearnMore(viewFindViewById.getTag().toString());
                }
                getNavigator().navigateTo(this.dclRouter.getNavigationEntry(Uri.parse("dcl://magic-bands/athome-guide")));
                break;
            case 1123:
                this.dashboardStateroomViewModel.trackBiteSizeCardLearnMore();
                getNavigator().navigateTo(this.dclRouter.getNavigationEntry(Uri.parse("dcl://magic-bands/athome-guide")));
                break;
            case 1124:
                this.dashboardStateroomViewModel.trackBiteSizeCardManageBands();
                showMagicBandHalfStack();
                break;
            case 1126:
                this.dashboardStateroomViewModel.trackConnectToShipAction();
                launchOnboardExperience();
                break;
            case 1127:
                this.atHomeAnalytics.trackProhibitedItemsAcknowledgedAction("Dashboard");
                openProhibitedItemsDetails();
                break;
            case 1128:
                this.atHomeAnalytics.trackProhibitedItemsDetailsAction("Dashboard");
                openProhibitedItemsDetails();
                break;
            case 1129:
                if (action instanceof String) {
                    primaryCardClicked(11, (String) action);
                }
                break;
            case 1130:
                this.atHomeAnalytics.trackPortArrivalAction();
                if (action instanceof String) {
                    hideErrorBanner();
                    this.dashboardStateroomViewModel.onPortArrivalClicked((String) action);
                }
                break;
        }
    }

    private void openProhibitedItemsDetails() {
        Item item = this.selectedItem;
        if (item == null || item.getProhibitedItemsModel() == null) {
            return;
        }
        String confirmationNumber = this.selectedItem.getConfirmationNumber();
        String reviewContent = this.selectedItem.getProhibitedItemsModel().getReviewContent();
        if (confirmationNumber == null || reviewContent == null) {
            return;
        }
        requireActivity().openProhibitedItemsDetails(ProhibitedItemsDetailsFragment.newInstance(confirmationNumber, reviewContent), ProhibitedItemsDetailsFragment.TAG);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.ProhibitedItemsAcknowledgeListener
    public void onProhibitedItemsAcknowledged() {
        refreshUi();
    }

    private Date getCurrentDate() {
        return AtHomeDateUtils.getCurrentDateNoTime();
    }
}
