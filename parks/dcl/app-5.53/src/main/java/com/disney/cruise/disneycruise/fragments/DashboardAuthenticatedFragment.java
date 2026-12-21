package com.disney.cruise.disneycruise.fragments;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.adapters.BaseDelegateAdapter;
import com.disney.cruise.disneycruise.adapters.DashboardAdapter;
import com.disney.cruise.disneycruise.adapters.PlanAdapter;
import com.disney.cruise.disneycruise.adapters.delegates.CruiseInfoCtaSectionDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.DashboardPurchaseDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.PositionInLineDashboardDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.SubtitleSectionDelegate;
import com.disney.cruise.disneycruise.analytics.DashboardAnalytics;
import com.disney.cruise.disneycruise.analytics.DashboardMetricsAnalytics;
import com.disney.cruise.disneycruise.analytics.FinderAnalytics;
import com.disney.cruise.disneycruise.cache.MyPlansCacheInfo;
import com.disney.cruise.disneycruise.di.DclAppComponent;
import com.disney.cruise.disneycruise.di.DclAppComponentProvider;
import com.disney.cruise.disneycruise.feature.dmuster.MusterDrillDashboardNewRelicHandler;
import com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment;
import com.disney.cruise.disneycruise.feature.menu.view.DiningMenuDetailsFragment;
import com.disney.cruise.disneycruise.feature.menu.view.DiningMenuListFragment;
import com.disney.cruise.disneycruise.manager.BookableDataProvider;
import com.disney.cruise.disneycruise.manager.DisneyUnchartedAdventureDataProvider;
import com.disney.cruise.disneycruise.manager.FavoritingSyncedHandler;
import com.disney.cruise.disneycruise.manager.FinderDetailsActivityOverviewDataProvider;
import com.disney.cruise.disneycruise.manager.MagicBandPlusCardDataProvider;
import com.disney.cruise.disneycruise.manager.MusterDrillCardDataProvider;
import com.disney.cruise.disneycruise.manager.MusterDrillDataProvider;
import com.disney.cruise.disneycruise.manager.NextActivityDataProvider;
import com.disney.cruise.disneycruise.manager.RefreshManager;
import com.disney.cruise.disneycruise.manager.RefreshManagerWorker;
import com.disney.cruise.disneycruise.menu.di.MenuComponent;
import com.disney.cruise.disneycruise.menu.di.MenuComponentProvider;
import com.disney.cruise.disneycruise.model.FinderListItemInfo;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.disney.cruise.disneycruise.onboard.authentication.repository.HomeRepository;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.cruise.disneycruise.utils.MenuIndexUtils;
import com.disney.cruise.disneycruise.utils.Utils;
import com.disney.cruise.disneycruise.viewmodels.DashBoardViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.DashboardViewModel;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModel;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.OnboardBookablesViewModel;
import com.disney.cruise.disneycruise.viewmodels.OnboardBookablesViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModel;
import com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModelFactory;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity;
import com.go.disney.disneycruise.app.navigation.TabValue;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.presentation.activities.ChatInboxActivity;
import com.go.disney.disneycruise.common.adapter.BiteSizeRoundedCardRM;
import com.go.disney.disneycruise.common.adapter.HeaderHomeSectionDA;
import com.go.disney.disneycruise.common.adapter.MusterDrillCardDA;
import com.go.disney.disneycruise.common.adapter.RecentPurchaseEntryViewDA;
import com.go.disney.disneycruise.common.adapter.RecentPurchaseEntryViewRM;
import com.go.disney.disneycruise.common.adapter.RoundedCardWithCTARM;
import com.go.disney.disneycruise.common.adapter.VirtualQueueDA;
import com.go.disney.disneycruise.common.adapter.VirtualQueueRM;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.PartySelectStepperResult;
import com.go.disney.disneycruise.common.model.RoundedButtonActionModel;
import com.go.disney.disneycruise.common.model.alertmodel.LeaveQueueAlertMessage;
import com.go.disney.disneycruise.common.view.ChatIconBaymaxView;
import com.go.disney.disneycruise.common.view.PartySelectView;
import com.go.disney.disneycruise.data.model.ReportPrefs;
import com.go.disney.disneycruise.halfstack.HalfStackDialogFragment;
import com.go.disney.disneycruise.halfstack.HalfStackDto;
import com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.home.bookables.adapter.BookableTileDelegate;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.R;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.DebarkationInfoFragment;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.DestinationInfoFragment;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.SpotlightDetailsFragment;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.view.SpotlightCardsCarousel;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.onboard.data.favorites.FavoritesRepository;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesComponent;
import com.go.disney.disneycruise.onboard.eservices.ui.RoomServiceActivity;
import com.go.disney.disneycruise.onboard.eservices.ui.view.RoomServiceCardView;
import com.go.disney.disneycruise.onboard.feature.dashboard.data.DashboardRepository;
import com.go.disney.disneycruise.onboard.feature.dashboard.di.DclOnBoardDashboardComponent;
import com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo.CruiseInfoSectionCtaLabels;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponent;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.model.VirtualQueueErrorModel;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueViewModel;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueViewModelFactory;
import com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent;
import com.go.disney.disneycruise.onboard.folio.ui.FolioActivity;
import com.go.disney.disneycruise.onboard.folio.ui.model.FolioHomeScreenErrorState;
import com.go.disney.disneycruise.onboard.folio.ui.model.FolioHomeScreenSuccessState;
import com.go.disney.disneycruise.onboard.folio.ui.model.FolioHomeScreenViewState;
import com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioHomeScreenViewModel;
import com.go.disney.disneycruise.onboard.model.PartySelectRequestBody;
import com.go.disney.disneycruise.onboard.model.VirtualQueue;
import com.go.disney.disneycruise.onboard.model.folio.Order;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.FavoritesUtils;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.SingleEventObserver;
import com.go.disney.disneycruise.util.VersionUtil;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDesk;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDeskEvent;
import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DashboardAuthenticatedFragment extends RefreshableFragment implements BookableTileDelegate.OnBookableTileClickListener, SpotlightCardsCarousel.OnInteractionListener, CruiseInfoCtaSectionDelegate.CTASectionListener, SubtitleSectionDelegate.SubtitleClickListener, PositionInLineDashboardDelegate.PositionInLineClickListener, RoomServiceCardView.OnInteractionListener, DashboardAdapter.OnInteractionListener, HeaderHomeSectionDA.OnInteractionListener, VirtualQueueDA.ActionListener, MusterDrillCardDA.OnMusterCardClickListener, HalfStackListener, DashboardPurchaseDelegate.PurchaseClickListener, RecentPurchaseEntryViewDA.PurchaseEntryListener, DelegateClickEventListener {
    private static final String TAG = "DashboardAuthenticatedFragment";
    private AlertDialog alertDialog;
    private BookableDataProvider bookableDataProvider;
    private DashboardAdapter dashboardAdapter;
    private DashboardAnalytics dashboardAnalytics;
    private DashboardMetricsAnalytics dashboardMetricsAnalytics;
    private DashboardRepository dashboardRepository;
    private DashboardViewModel dashboardViewModel;
    public FavoritesRepository favoritesRepository;
    private FolioHomeScreenViewModel folioHomeScreenViewModel;
    public GuestData guestData;
    private HalfStackDialogFragment halfStackDialogFragment;
    private IntentFilter intentFilter;
    private LinearLayoutManager linearLayoutManager;
    private ChatIconBaymaxView linkYourReservationChatIcon;
    private MenuLearnMoreViewModel menuLearnMoreViewModel;
    private NextActivityDataProvider nextActivityDataProvider;
    private DclOnBoardCommonsComponent onBoardCommonsComponent;
    private OnBoardDclRouter onBoardDclRouter;
    private OnboardBookablesViewModel onboardBookablesViewModel;
    private RecyclerView recyclerView;
    private RemoteConfig remoteConfig;
    private ShipNetworkViewModel shipNetworkViewModel;
    private long timeToRefresh;
    private VacationPlanningDeskViewModel vacationPlanningDeskViewModel;
    private VacationPlanningDeskViewModelFactory vacationPlanningDeskViewModelFactory;
    private VirtualQueueViewModel virtualQueueViewModel;
    private boolean isUpdatingNextActivity = false;
    private boolean retryFetchNextActivity = false;
    private int spotlightPosition = -1;
    private PartySelectStepperResult partySelectStepperResult = new PartySelectStepperResult(1);
    private final SingleEventObserver<Boolean> generalErrorObserver = new SingleEventObserver<Boolean>() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment.1
        public void onUnhandledEvent(Boolean content) {
            DashboardAuthenticatedFragment.this.showGeneralServiceErrorBanner(false);
        }
    };
    private final SingleEventObserver<Integer> removeFromQueueConfirmationObserver = new SingleEventObserver<Integer>() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment.2
        public void onUnhandledEvent(Integer content) {
            DashboardAuthenticatedFragment.this.showRemoveFromQueueConfirmDialog(content.intValue());
        }
    };
    private final Observer<VacationPlanningDeskEvent> vacationPlanningDeskEventObserver = new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda1
        public final void onChanged(Object obj) {
            this.f$0.lambda$new$0((VacationPlanningDeskEvent) obj);
        }
    };
    private Observer<NavigationEntry<?>> virtualQueueNavigationStateObserver = new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda2
        public final void onChanged(Object obj) {
            this.f$0.lambda$new$1((NavigationEntry) obj);
        }
    };
    private Observer<NavigationEntry<?>> menuLearnMoreNavigationStateObserver = new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda3
        public final void onChanged(Object obj) {
            this.f$0.lambda$new$2((NavigationEntry) obj);
        }
    };
    private final Observer<Boolean> vacationPlanningDeskEnabledObserver = new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda4
        public final void onChanged(Object obj) {
            this.f$0.lambda$new$3((Boolean) obj);
        }
    };
    private final BroadcastReceiver timeChangedReceiver = new BroadcastReceiver() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment.3
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.TIME_TICK".equals(intent.getAction())) {
                Calendar currentCalendar = OnBoardDateUtils.getCurrentCalendar();
                if ((DashboardAuthenticatedFragment.this.timeToRefresh <= 0 || currentCalendar.getTime().getTime() < DashboardAuthenticatedFragment.this.timeToRefresh) && !(currentCalendar.get(11) == 0 && currentCalendar.get(12) == 0)) {
                    return;
                }
                DashboardAuthenticatedFragment.this.fetchDashboard();
            }
        }
    };
    private final Observer<FolioHomeScreenViewState> folioHomeScreenDataObserver = new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda5
        public final void onChanged(Object obj) {
            this.f$0.lambda$new$13((FolioHomeScreenViewState) obj);
        }
    };
    private final Observer<String> shipTimeDataObserver = new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda6
        public final void onChanged(Object obj) {
            this.f$0.lambda$new$14((String) obj);
        }
    };
    private final Observer<Boolean> shipTimeErrorStateDataObserver = new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda7
        public final void onChanged(Object obj) {
            this.f$0.lambda$new$15((Boolean) obj);
        }
    };
    private Observer<VirtualQueue> virtualQueueJoinSuccessObserver = new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda8
        public final void onChanged(Object obj) {
            this.f$0.lambda$new$16((VirtualQueue) obj);
        }
    };
    private Observer<List<VirtualQueueRM<VirtualQueue>>> virtualQueueRMsObserver = new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda9
        public final void onChanged(Object obj) {
            this.f$0.lambda$new$17((List) obj);
        }
    };
    private Observer<VirtualQueueErrorModel> virtualQueueErrorModelObserver = new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda10
        public final void onChanged(Object obj) {
            this.f$0.lambda$new$18((VirtualQueueErrorModel) obj);
        }
    };

    public void onSaveInstanceStateHalfStack() {
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$13, reason: invalid class name */
    static /* synthetic */ class AnonymousClass13 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$widget$adapter$delegate$model$VacationPlanningDeskEvent$Status;

        static {
            int[] iArr = new int[VacationPlanningDeskEvent.Status.values().length];
            $SwitchMap$com$go$disney$disneycruise$widget$adapter$delegate$model$VacationPlanningDeskEvent$Status = iArr;
            try {
                iArr[VacationPlanningDeskEvent.Status.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$widget$adapter$delegate$model$VacationPlanningDeskEvent$Status[VacationPlanningDeskEvent.Status.POSITION_IN_LINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$widget$adapter$delegate$model$VacationPlanningDeskEvent$Status[VacationPlanningDeskEvent.Status.LINE_ME_UP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(VacationPlanningDeskEvent vacationPlanningDeskEvent) {
        if (vacationPlanningDeskEvent != null) {
            int i = AnonymousClass13.$SwitchMap$com$go$disney$disneycruise$widget$adapter$delegate$model$VacationPlanningDeskEvent$Status[vacationPlanningDeskEvent.status.ordinal()];
            if (i == 1) {
                VacationPlanningDesk vacationPlanningDesk = vacationPlanningDeskEvent.data;
                if (vacationPlanningDesk != null) {
                    vacationPlanningDesk.setLoading(true);
                }
                this.dashboardAdapter.showVacationPlanningDeskSection(vacationPlanningDeskEvent.data);
                return;
            }
            if (i == 2) {
                VacationPlanningDesk vacationPlanningDesk2 = vacationPlanningDeskEvent.data;
                if (vacationPlanningDesk2 != null) {
                    vacationPlanningDesk2.setLoading(false);
                }
                this.dashboardAdapter.showVacationPlanningDeskSection(vacationPlanningDeskEvent.data);
                return;
            }
            if (i != 3) {
                return;
            }
            VacationPlanningDesk vacationPlanningDesk3 = vacationPlanningDeskEvent.data;
            if (vacationPlanningDesk3 == null || vacationPlanningDesk3.getState() == null) {
                this.dashboardAdapter.hideFutureCruiseSection();
            } else {
                this.dashboardAdapter.showVacationPlanningDeskSection(vacationPlanningDeskEvent.data);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(NavigationEntry navigationEntry) {
        navigate((String) null, navigationEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(NavigationEntry navigationEntry) {
        navigate((String) null, navigationEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        this.dashboardAdapter.hideFCPositionInLineSection();
    }

    public static DashboardAuthenticatedFragment newInstance(boolean dashboardOpened) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("ARG_DASHBOARD_OPEN", dashboardOpened);
        DashboardAuthenticatedFragment dashboardAuthenticatedFragment = new DashboardAuthenticatedFragment();
        dashboardAuthenticatedFragment.setArguments(bundle);
        return dashboardAuthenticatedFragment;
    }

    public void onAttach(Context context) {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onAttach(context);
        if (!(context instanceof DclFoundationBaseActivity)) {
            throw new RuntimeException(" Foundation fragments need to implement DclFoundationBaseActivity");
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((DclFragment) this).isFragmentViewCreated = false;
        this.onBoardCommonsComponent = getActivity().getApplication().getDclOnBoardCommonsComponent();
        DclOnBoardContentComponent dclOnBoardContentComponent = getActivity().getApplication().getDclOnBoardContentComponent();
        DclOnBoardDashboardComponent dclOnBoardDashboardComponent = getActivity().getApplication().getDclOnBoardDashboardComponent();
        DclAppComponent dclAppComponent = ((DclAppComponentProvider) requireActivity().getApplication()).getDclAppComponent();
        this.guestData = this.onBoardCommonsComponent.provideGuestData();
        ShipConnectivityLiveData shipConnectivityLiveDataProvideShipConnectivityLiveData = this.onBoardCommonsComponent.provideShipConnectivityLiveData();
        RefreshSchedulerLiveData refreshSchedulerLiveDataProvideRefreshSchedulerLiveData = this.onBoardCommonsComponent.provideRefreshSchedulerLiveData();
        this.remoteConfig = this.onBoardCommonsComponent.provideRemoteConfig();
        this.dashboardAnalytics = new DashboardAnalytics(this.onBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        this.dashboardMetricsAnalytics = new DashboardMetricsAnalytics(this.onBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper());
        this.dashboardAdapter = new DashboardAdapter(this, getContext(), this, GuestData.getInstance().getNickname(), this.onBoardCommonsComponent.provideShipImageUtils(), this.remoteConfig);
        this.dashboardRepository = dclOnBoardDashboardComponent.provideDashboardRepository();
        this.onBoardDclRouter = this.onBoardCommonsComponent.provideOnBoardDclRouter();
        this.dashboardAdapter.setOnItemRemovedListener(new BaseDelegateAdapter.OnItemRemovedListener() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda18
            @Override // com.disney.cruise.disneycruise.adapters.BaseDelegateAdapter.OnItemRemovedListener
            public final void onItemRemoved() {
                this.f$0.updateNextActivity();
            }
        });
        this.dashboardAdapter.setMyPlanRemovedListener(new PlanAdapter.MyPlanRemovedListener() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda19
            @Override // com.disney.cruise.disneycruise.adapters.PlanAdapter.MyPlanRemovedListener
            public final void onPlanRemoved(int i, Plan plan) {
                this.f$0.lambda$onCreate$4(i, plan);
            }
        });
        this.dashboardAdapter.setOnLearnMoreButtonClickListener(new PlanDelegate.OnLearnMoreButtonClickListener() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda20
            @Override // com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate.OnLearnMoreButtonClickListener
            public final void onLearnMoreButtonClicked(Plan plan) {
                this.f$0.lambda$onCreate$5(plan);
            }
        });
        this.dashboardAdapter.setOnViewMenuButtonClickListener(new PlanDelegate.OnViewMenuButtonClickListener() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda21
            @Override // com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate.OnViewMenuButtonClickListener
            public final void onViewMenuButtonClicked(Plan plan) {
                this.f$0.lambda$onCreate$6(plan);
            }
        });
        this.dashboardAdapter.setDisplayShipTime(Boolean.valueOf(this.remoteConfig.isShipTimeDisplayEnabled()));
        this.nextActivityDataProvider = new NextActivityDataProvider(this.dashboardRepository.isOnboardBookableToggleEnabled());
        this.bookableDataProvider = new BookableDataProvider();
        this.intentFilter = new IntentFilter("android.intent.action.TIME_TICK");
        FinderListItemInfo finderListItemInfo = getFinderListItemInfo();
        VacationPlanningDeskViewModelFactory vacationPlanningDeskViewModelFactory = new VacationPlanningDeskViewModelFactory(getActivity().getApplication(), new FinderAnalytics(this.onBoardCommonsComponent.provideDclOnBoardAnalyticsHelper()), dclOnBoardContentComponent.provideDashboardUseCases(), dclAppComponent.getVacationPlanningDeskRepository(), new FinderDetailsActivityOverviewDataProvider(finderListItemInfo.getActivityId(), finderListItemInfo.getVenueId(), finderListItemInfo.getScheduleDate()), this.guestData, shipConnectivityLiveDataProvideShipConnectivityLiveData, refreshSchedulerLiveDataProvideRefreshSchedulerLiveData, this.remoteConfig);
        this.vacationPlanningDeskViewModelFactory = vacationPlanningDeskViewModelFactory;
        VacationPlanningDeskViewModel vacationPlanningDeskViewModel = ViewModelProviders.of(this, vacationPlanningDeskViewModelFactory).get(VacationPlanningDeskViewModel.class);
        this.vacationPlanningDeskViewModel = vacationPlanningDeskViewModel;
        vacationPlanningDeskViewModel.getFeatureToggleObservable().observe(this, this.vacationPlanningDeskEnabledObserver);
        if (getArguments() != null && getArguments().getBoolean("ARG_DASHBOARD_OPEN", false)) {
            addVacationPlanningDeskEventObserver();
        }
        this.favoritesRepository = this.onBoardCommonsComponent.provideFavoritesRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$4(int i, Plan plan) {
        this.dashboardViewModel.trackDashboardTapUnfavorite(plan);
        this.dashboardMetricsAnalytics.trackDashboardTapUnfavorite(TAG, plan);
        String name = " ";
        if (plan.getVenue() != null && plan.getVenue().getName() != null) {
            name = plan.getVenue().getName();
        }
        final ScheduleElement scheduleElement = new ScheduleElement();
        scheduleElement.setScheduleTimeId(plan.getScheduleId());
        scheduleElement.setVenueName(name);
        scheduleElement.setActivityId(plan.getActivityId());
        scheduleElement.setActivityName(plan.getActivity().getName());
        updateRemoteFavorite(scheduleElement, false, new MegalodonCallback<Void>() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment.4
            public void onResponseSuccess(Void aVoid, boolean fromCache) {
                if (RefreshManager.getInstance().getExecutionInProgress()) {
                    RefreshManager.getInstance().addToPendingFavorites(scheduleElement.getScheduleTimeId(), false);
                } else {
                    DashboardAuthenticatedFragment.this.updateSyncedLocalFavorite(scheduleElement, true);
                }
            }

            public void onResponseError(int errorCode) {
                RefreshManager.getInstance().addToPendingFavoritesWithExecutionInProgressValidation(scheduleElement.getScheduleTimeId(), false);
            }

            public void onFailure(Exception e) {
                RefreshManager.getInstance().addToPendingFavoritesWithExecutionInProgressValidation(scheduleElement.getScheduleTimeId(), false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$5(Plan plan) {
        if (getContext() != null) {
            navigateToLearnMore();
            this.dashboardAnalytics.trackLearnMoreCTAActionTap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$6(Plan plan) {
        hideServiceErrorBanner();
        if (plan.hasCta()) {
            onBookableViewDetailsClicked(plan);
            return;
        }
        if (plan.showViewDetailsCta()) {
            onActivityViewDetailsClicked(plan);
            return;
        }
        String mealPeriod = plan.getMealPeriod();
        String mealPeriodType = plan.getMealPeriodType();
        Bundle bundle = new Bundle();
        bundle.putString("scheduleId", plan.getScheduleId());
        bundle.putBoolean("isRoomService", plan.getScheduleTime().isRoomService().booleanValue());
        bundle.putStringArrayList("menuType", new ArrayList<>(plan.getScheduleTime().getMenus()));
        bundle.putString("mealPeriodType", mealPeriodType);
        bundle.putString("day", Utils.getVoyageDay(plan));
        bundle.putString("title", plan.getVenueNameOrTitle());
        if (MenuIndexUtils.shouldLoadMenuIndex(plan.getScheduleTime().getMenus(), mealPeriodType)) {
            bundle.putBoolean("finder", false);
            bundle.putString("selectedDate", plan.getDate());
            bundle.putString("mealPeriod", mealPeriod);
            ((DclFragment) this).foundationListener.stepToTheRight(DiningMenuListFragment.newInstance(bundle));
        } else {
            ((DclFragment) this).foundationListener.stepToTheRight(DiningMenuDetailsFragment.newInstance(bundle));
        }
        this.dashboardViewModel.trackDashboardTapViewMenu(plan);
        this.dashboardMetricsAnalytics.trackDashboardTapViewMenu(TAG, plan);
    }

    private void onBookableViewDetailsClicked(Plan plan) {
        HashMap map = new HashMap();
        map.put("bookablesTitles", Uri.encode(plan.getName()));
        map.put("requestCode", 2);
        if (getActivity() instanceof NavigationExecutor) {
            getActivity().navigate(null, this.onBoardDclRouter.getNavigationEntry(Uri.parse(Utils.buildDeepLink(plan.getCtas().get(0).getAction(), map))));
        }
    }

    private void onActivityViewDetailsClicked(Plan plan) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("finderListItemInfo", new FinderListItemInfo(plan.getId(), plan.getVenueId(), OnBoardDateUtils.formatCurrentLocalDate(), "", ""));
        ((DclFragment) this).foundationListener.stepToTheRight(FinderDetailsFragment.newInstance(bundle));
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    public void onResume() {
        super.onResume();
        VacationPlanningDeskViewModel vacationPlanningDeskViewModel = this.vacationPlanningDeskViewModel;
        if (vacationPlanningDeskViewModel != null) {
            vacationPlanningDeskViewModel.getBookingState();
        }
        this.dashboardViewModel.onResume();
        if (Boolean.FALSE.equals(MyPlansCacheInfo.getInstance().loadData())) {
            WorkManager.getInstance(getContext()).enqueueUniqueWork("RefreshManagerWorker", ExistingWorkPolicy.APPEND_OR_REPLACE, OneTimeWorkRequest.from(RefreshManagerWorker.class));
        }
        this.recyclerView.post(new DashboardAuthenticatedFragment$$ExternalSyntheticLambda0(this));
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_list_dashboard_authenticated, container, false);
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        DclOnBoardDashboardComponent dclOnBoardDashboardComponent = getActivity().getApplication().getDclOnBoardDashboardComponent();
        DclOnboardEServicesComponent dclOnboardEServicesComponent = getActivity().getApplication().getDclOnboardEServicesComponent();
        DclOnBoardVirtualQueueComponent dclOnBoardVirtualQueueComponent = getActivity().getApplication().getDclOnBoardVirtualQueueComponent();
        DclOnBoardFolioComponent dclOnBoardFolioComponent = getActivity().getApplication().getDclOnBoardFolioComponent();
        MenuComponent menuComponent = ((MenuComponentProvider) getActivity().getApplication()).getMenuComponent();
        DashBoardViewModelFactory dashBoardViewModelFactory = new DashBoardViewModelFactory(dclOnboardEServicesComponent.provideRoomServiceRepository(), this.dashboardRepository, dclOnboardEServicesComponent.provideEservicesMetricsAnalytics(), this.dashboardAnalytics, this.onBoardCommonsComponent.provideDateChangedLiveData(), this.onBoardCommonsComponent.provideRefreshSchedulerLiveData(), dclOnBoardDashboardComponent.provideMusterDrillContentDataManager(), new MusterDrillDataProvider(), new MusterDrillCardDataProvider(), this.onBoardCommonsComponent.provideMusterDrillSettings(), new MusterDrillDashboardNewRelicHandler(getDclCommonsComponent().provideAppMetricsHelper(), this.onBoardDclRouter), this.guestData, new HomeRepository(this.onBoardCommonsComponent.provideAssemblyServiceApiClient()), new DisneyUnchartedAdventureDataProvider(), new MagicBandPlusCardDataProvider());
        getDclCommonsComponent().provideViewModelFactory();
        VirtualQueueViewModelFactory virtualQueueViewModelFactoryProvideVirtualQueueViewModelFactory = dclOnBoardVirtualQueueComponent.provideVirtualQueueViewModelFactory();
        ViewModelProvider.Factory factoryProvideViewModelFactory = dclOnBoardFolioComponent.provideViewModelFactory();
        OnboardBookablesViewModelFactory onboardBookablesViewModelFactory = new OnboardBookablesViewModelFactory(this.dashboardRepository, this.onBoardCommonsComponent.provideRefreshSchedulerLiveData());
        MenuLearnMoreViewModelFactory menuLearnMoreViewModelFactoryProvideMenuLearnMoreViewModelFactory = menuComponent.provideMenuLearnMoreViewModelFactory();
        this.virtualQueueViewModel = ViewModelProviders.of(this, virtualQueueViewModelFactoryProvideVirtualQueueViewModelFactory).get(VirtualQueueViewModel.class);
        this.onboardBookablesViewModel = (OnboardBookablesViewModel) ViewModelProviders.of(this, onboardBookablesViewModelFactory).get(OnboardBookablesViewModel.class);
        this.dashboardViewModel = (DashboardViewModel) ViewModelProviders.of(this, dashBoardViewModelFactory).get(DashboardViewModel.class);
        this.folioHomeScreenViewModel = ViewModelProviders.of(this, factoryProvideViewModelFactory).get(FolioHomeScreenViewModel.class);
        this.shipNetworkViewModel = ShipNetworkViewModel.Companion.getInstance(requireActivity());
        this.dashboardViewModel.getObservableSpotlightItemList().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda11
            public final void onChanged(Object obj) {
                this.f$0.lambda$onActivityCreated$7((List) obj);
            }
        });
        this.menuLearnMoreViewModel = (MenuLearnMoreViewModel) ViewModelProviders.of(this, menuLearnMoreViewModelFactoryProvideMenuLearnMoreViewModelFactory).get(MenuLearnMoreViewModel.class);
        int i = this.spotlightPosition;
        if (i != -1) {
            this.dashboardAdapter.setSpotlightPosition(i);
            this.spotlightPosition = -1;
        }
        this.dashboardAdapter.showFutureCruiseSectionCta();
        this.dashboardViewModel.getCruiseInfoSectionCtaLabelsLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda12
            public final void onChanged(Object obj) {
                this.f$0.lambda$onActivityCreated$8((CruiseInfoSectionCtaLabels) obj);
            }
        });
        if (this.dashboardViewModel.shouldShowMobileOrderingSection()) {
            this.dashboardAdapter.setRoomServiceSection();
        }
        this.virtualQueueViewModel.getFeatureToggleLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda13
            public final void onChanged(Object obj) {
                this.f$0.lambda$onActivityCreated$9((Boolean) obj);
            }
        });
        this.onboardBookablesViewModel.getOnboardBookableToggleLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda14
            public final void onChanged(Object obj) {
                this.f$0.lambda$onActivityCreated$10((Boolean) obj);
            }
        });
        this.dashboardViewModel.getMusterDrillCard().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda15
            public final void onChanged(Object obj) {
                this.f$0.showMusterDrillCard((RecyclerViewType) obj);
            }
        });
        this.dashboardViewModel.getDisneyUnchartedAdventureCard().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda16
            public final void onChanged(Object obj) {
                this.f$0.showDisneyUnchartedAdventureCard((RoundedCardWithCTARM) obj);
            }
        });
        this.dashboardViewModel.getMagicBandCard().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda17
            public final void onChanged(Object obj) {
                this.f$0.showMagicBandCard((BiteSizeRoundedCardRM) obj);
            }
        });
        this.folioHomeScreenViewModel.getFolioHomeScreen().observe(this, this.folioHomeScreenDataObserver);
        if (this.remoteConfig.isShipTimeDisplayEnabled()) {
            this.shipNetworkViewModel.getShipTime().observe(this, this.shipTimeDataObserver);
            this.shipNetworkViewModel.isShipTimeErrorState().observe(this, this.shipTimeErrorStateDataObserver);
        }
        this.menuLearnMoreViewModel.getNavigationStateLiveData().observe(this, this.menuLearnMoreNavigationStateObserver);
        onDashboardOpened();
        initChatFlow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityCreated$7(List list) {
        this.dashboardAdapter.setSpotlightSection(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityCreated$8(CruiseInfoSectionCtaLabels cruiseInfoSectionCtaLabels) {
        this.dashboardAdapter.setCruiseInfoCtaSectionLabels(cruiseInfoSectionCtaLabels);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityCreated$9(Boolean bool) {
        if (bool.booleanValue()) {
            this.virtualQueueViewModel.getVirtualQueues().observe(this, this.virtualQueueRMsObserver);
            this.virtualQueueViewModel.getServiceErrorListener().observe(this, this.virtualQueueErrorModelObserver);
            this.virtualQueueViewModel.getNavigationStateLiveData().observe(this, this.virtualQueueNavigationStateObserver);
            this.virtualQueueViewModel.getOnQueueJoinedListener().observe(this, this.virtualQueueJoinSuccessObserver);
            return;
        }
        this.dashboardAdapter.clearVirtualQueueSection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityCreated$10(Boolean bool) {
        if (bool.booleanValue()) {
            getBookableData();
        } else {
            this.dashboardAdapter.clearBookablesSection();
        }
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        this.linkYourReservationChatIcon = view.findViewById(R$id.linkYourReservationChatIcon);
        this.recyclerView = view.findViewById(R$id.dashboard_recyclerview);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.linearLayoutManager = linearLayoutManager;
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.nextActivityDataProvider = new NextActivityDataProvider(this.dashboardRepository.isOnboardBookableToggleEnabled());
        this.bookableDataProvider = new BookableDataProvider();
        this.recyclerView.setAdapter(this.dashboardAdapter);
        this.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment.5
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                int iFindFirstCompletelyVisibleItemPosition = DashboardAuthenticatedFragment.this.linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                int iFindLastCompletelyVisibleItemPosition = DashboardAuthenticatedFragment.this.linearLayoutManager.findLastCompletelyVisibleItemPosition();
                if (iFindFirstCompletelyVisibleItemPosition > 0) {
                    DashboardAuthenticatedFragment.this.dashboardAdapter.trackSectionsByPosition(iFindFirstCompletelyVisibleItemPosition, iFindLastCompletelyVisibleItemPosition);
                }
            }
        });
        this.recyclerView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment.6
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setCollectionInfo(null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMusterDrillCard(RecyclerViewType musterDrillCardRM) {
        this.dashboardAdapter.showMusterDrillItem(musterDrillCardRM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDisneyUnchartedAdventureCard(RoundedCardWithCTARM roundedCardWithCTARM) {
        if (roundedCardWithCTARM != null) {
            this.dashboardAdapter.showDisneyUnchartedAdventureItem(roundedCardWithCTARM);
        } else {
            this.dashboardAdapter.removeDisneyUnchartedAdventureItem();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMagicBandCard(BiteSizeRoundedCardRM biteSizeRoundedCardRM) {
        if (biteSizeRoundedCardRM != null) {
            this.dashboardAdapter.showMagicBandItem(biteSizeRoundedCardRM);
        }
    }

    public void onStart() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onStart();
        getActivity().registerReceiver(this.timeChangedReceiver, this.intentFilter);
        fetchDashboard();
    }

    public void onStop() {
        this.nextActivityDataProvider.cancel();
        this.bookableDataProvider.cancel();
        getActivity().unregisterReceiver(this.timeChangedReceiver);
        super/*com.go.disney.disneycruise.app.DclFragment*/.onStop();
    }

    public void onDestroy() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onDestroy();
        ((DclFragment) this).isFragmentViewCreated = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchNextActivity() {
        if (!this.isUpdatingNextActivity) {
            this.nextActivityDataProvider.executeTransaction(new DatabaseCallback<List<Plan>>() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment.7
                @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                public void onSuccess(List<Plan> data) {
                    if (!CollectionsUtils.isNullOrEmpty(data)) {
                        DashboardAuthenticatedFragment.this.updateTimeToRefresh(data.get(0));
                        DashboardAuthenticatedFragment.this.dashboardMetricsAnalytics.trackDashboardTapUserPlansState(DashboardAuthenticatedFragment.TAG, data.size());
                    } else {
                        DashboardAuthenticatedFragment.this.timeToRefresh = 0L;
                        DashboardAuthenticatedFragment.this.dashboardMetricsAnalytics.trackDashboardTapUserPlansState(DashboardAuthenticatedFragment.TAG, 0);
                    }
                    DashboardAuthenticatedFragment.this.assignResourceIdsForDiningPlans(data);
                    DashboardAuthenticatedFragment.this.dashboardAdapter.setMyPlansSection(data);
                }

                @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                public void onFailure(Exception e) {
                    DashboardAuthenticatedFragment.this.showGeneralErrorBanner(e, new ReportPrefs(false, (String) null), false);
                }
            });
        } else {
            this.retryFetchNextActivity = true;
        }
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    protected void onDataRefreshFailure() {
        if (MyPlansCacheInfo.getInstance().loadData().booleanValue() || RefreshManager.getInstance().getExecutionInProgress()) {
            return;
        }
        this.dashboardAdapter.clearLoadingMyPlans();
        showGeneralServiceErrorBanner(false);
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    protected void onDataRefreshStarted() {
        super.onDataRefreshStarted();
        if (MyPlansCacheInfo.getInstance().loadData().booleanValue()) {
            return;
        }
        this.dashboardAdapter.showLoadingMyPlans();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNextActivity() {
        this.isUpdatingNextActivity = true;
        this.nextActivityDataProvider.executeTransaction(new DatabaseCallback<List<Plan>>() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment.8
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(List<Plan> data) {
                if (!CollectionsUtils.isNullOrEmpty(data)) {
                    DashboardAuthenticatedFragment.this.updateTimeToRefresh(data.get(0));
                }
                DashboardAuthenticatedFragment.this.assignResourceIdsForDiningPlans(data);
                DashboardAuthenticatedFragment.this.dashboardAdapter.animateMyPlansSection(data);
                DashboardAuthenticatedFragment.this.isUpdatingNextActivity = false;
                if (DashboardAuthenticatedFragment.this.retryFetchNextActivity) {
                    DashboardAuthenticatedFragment.this.retryFetchNextActivity = false;
                    DashboardAuthenticatedFragment.this.fetchNextActivity();
                }
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                DashboardAuthenticatedFragment.this.showGeneralServiceErrorBanner(false, new ReportPrefs(false, DashboardAuthenticatedFragment.this.remoteConfig.getMyPlansEndpointPath()));
                DashboardAuthenticatedFragment.this.isUpdatingNextActivity = false;
                if (DashboardAuthenticatedFragment.this.retryFetchNextActivity) {
                    DashboardAuthenticatedFragment.this.retryFetchNextActivity = false;
                    DashboardAuthenticatedFragment.this.fetchNextActivity();
                }
            }
        });
    }

    private void getBookableData() {
        this.bookableDataProvider.executeTransaction(new DatabaseCallback<HomeScreenContent.Bookables>() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment.9
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(HomeScreenContent.Bookables data) {
                DashboardAuthenticatedFragment.this.dashboardAdapter.setBookableSection(data);
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                DashboardAuthenticatedFragment.this.showGeneralServiceErrorBanner(false, new ReportPrefs(false, DashboardAuthenticatedFragment.this.remoteConfig.getHomeScreenEndpointPath()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTimeToRefresh(Plan nextActivity) {
        if (2 != nextActivity.getType()) {
            this.timeToRefresh = nextActivity.getStartDate().getTime() + DateUtils.NEXT_ACTIVITY_PERSISTENCE_TIME;
        } else {
            this.timeToRefresh = 0L;
        }
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    protected void onDataRefresh() {
        fetchDashboard();
        this.onboardBookablesViewModel.onDataRefresh();
        this.vacationPlanningDeskViewModel.onDataRefresh();
        this.virtualQueueViewModel.onDataRefresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchDashboard() {
        if (!isAdded() || ((DclFragment) this).foundationListener.isClearingBackStack()) {
            return;
        }
        fetchNextActivity();
    }

    public void onDashboardOpened() {
        fetchDashboard();
        showNetworkErrorBannerIfNecessary();
        addVacationPlanningDeskEventObserver();
    }

    private void addVacationPlanningDeskEventObserver() {
        this.vacationPlanningDeskViewModel.getVacationPlanningDeskEvent().observe(this, this.vacationPlanningDeskEventObserver);
        this.vacationPlanningDeskViewModel.getRemoveFromQueueConfirmationObservable().observe(this, this.removeFromQueueConfirmationObserver);
        this.vacationPlanningDeskViewModel.getGeneralErrorObservable().observe(this, this.generalErrorObserver);
    }

    protected void trackState() {
        this.dashboardViewModel.trackDashboardAuthenticatedState();
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.SubtitleSectionDelegate.SubtitleClickListener
    public void onSubtitleClicked(String subtitle) {
        if (subtitle.equals(getString(R$string.dashboard_see_all_plans))) {
            this.dashboardViewModel.trackDashboardTapViewAllMyPlans();
            this.dashboardMetricsAnalytics.trackDashboardTapViewAllMyPlans(TAG, subtitle);
            ((DclFragment) this).foundationListener.selectTabById(TabValue.MY_PLANS, false);
        }
    }

    public void onSpotlightCardClicked(SpotlightItem spotlightItem, int position) {
        hideServiceErrorBanner();
        int i = position + 1;
        this.dashboardViewModel.trackDashboardTapSpotlightCardAction(spotlightItem, i);
        this.dashboardMetricsAnalytics.trackDashboardTapSpotlightCardAction(TAG, i);
        ((DclFragment) this).foundationListener.stepToTheRight(SpotlightDetailsFragment.newInstance(spotlightItem));
        this.spotlightPosition = position;
    }

    public void onSpotlightCardsCarouselScrolled(SpotlightItem spotlightItem, int position) {
        this.dashboardViewModel.trackDashboardViewSpotlightCardAction(spotlightItem, position);
        this.dashboardMetricsAnalytics.trackDashboardViewSpotlightCardAction(TAG, position);
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.CruiseInfoCtaSectionDelegate.CTASectionListener
    public void onDestinationInfoClicked() {
        hideServiceErrorBanner();
        ((DclFragment) this).foundationListener.stepToTheRight(DestinationInfoFragment.newInstance(OnBoardDateUtils.formatCurrentLocalDate()));
        this.dashboardViewModel.trackDashboardTapMyItinerary();
        this.dashboardMetricsAnalytics.trackDashboardTapMyItinerary(TAG, getString(R$string.dashboard_destination_info));
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.CruiseInfoCtaSectionDelegate.CTASectionListener
    public void onDebarkationClicked() {
        hideServiceErrorBanner();
        ((DclFragment) this).foundationListener.stepToTheRight(new DebarkationInfoFragment());
        this.dashboardViewModel.trackDashboardTapDebarkationInformation();
        this.dashboardMetricsAnalytics.trackDashboardTapDebarkationInformation(TAG, getString(R$string.dashboard_debarkation_information));
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.CruiseInfoCtaSectionDelegate.CTASectionListener
    public void onFutureCruiseClicked() {
        hideServiceErrorBanner();
        navigateToPlanningDeskDetailPage();
        this.dashboardViewModel.trackDashboardTapFutureCruiseSection();
        this.dashboardMetricsAnalytics.trackDashboardTapFutureCruiseSection(TAG, getString(R.string.future_cruise_dashboard_cta));
    }

    private void navigateToPlanningDeskDetailPage() {
        String futureCruisePlanningDeskVenueId = RemoteConfig.getInstance().getFutureCruisePlanningDeskVenueId();
        if (Strings.isNullOrEmpty(futureCruisePlanningDeskVenueId) && !shouldOpenNewFutureCruiseLandingPage()) {
            this.dashboardMetricsAnalytics.recordHandledException(new IllegalThreadStateException("Venue ID for Vacation Planning Desk FC 1.0 is not available"));
        } else {
            ((DclFragment) this).foundationListener.stepToTheRight(getPlanningDeskDetailFragment(futureCruisePlanningDeskVenueId));
        }
    }

    private FinderListItemInfo getFinderListItemInfo() {
        return new FinderListItemInfo(this.remoteConfig.getFutureCruisePlanningDeskVenueId(), OnBoardDateUtils.formatCurrentLocalDate(), "Dashboard", "");
    }

    public static Fragment getPlanningDeskDetailFragment(String planningDeskId) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("finderListItemInfo", new FinderListItemInfo(planningDeskId, OnBoardDateUtils.formatCurrentLocalDate(), "Dashboard"));
        if (shouldOpenNewFutureCruiseLandingPage()) {
            return VacationPlanningFragment.newInstance(bundle);
        }
        return FinderDetailsFragment.newInstance(bundle);
    }

    private static boolean shouldOpenNewFutureCruiseLandingPage() {
        return !TextUtils.isEmpty(RemoteConfig.getInstance().getFutureCruiseLandingPageMinVersion()) && VersionUtil.compareVersion("5.53.0", RemoteConfig.getInstance().getFutureCruiseLandingPageMinVersion()) <= 0 && RemoteConfig.getInstance().isFutureCruiseLandingPageEnabled();
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.PositionInLineDashboardDelegate.PositionInLineClickListener
    public void onPositionInLineSubtitleClicked() {
        navigateToPlanningDeskDetailPage();
        this.dashboardViewModel.trackDashboardTapPlanningDeskLearnMore();
        this.dashboardMetricsAnalytics.trackDashboardTapPlanningDeskLearnMore(TAG);
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.PositionInLineDashboardDelegate.PositionInLineClickListener
    public void onPositionInLineRemoveButtonClicked() {
        this.vacationPlanningDeskViewModel.attemptToRemoveFromQueue();
        hideServiceErrorBanner();
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.PositionInLineDashboardDelegate.PositionInLineClickListener
    public void onStateButtonClicked() {
        navigateToPlanningDeskDetailPage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRemoveFromQueueConfirmDialog(int messageResId) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(getString(R.string.future_cruise_remove_me_title));
        builder.setMessage(getString(messageResId));
        builder.setPositiveButton(R.string.future_cruise_remove_me_yes_option, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda23
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showRemoveFromQueueConfirmDialog$11(dialogInterface, i);
            }
        });
        builder.setNegativeButton(getString(R.string.future_cruise_remove_me_no_option), (DialogInterface.OnClickListener) null);
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showRemoveFromQueueConfirmDialog$11(DialogInterface dialogInterface, int i) {
        this.vacationPlanningDeskViewModel.removeGuestFromQueue();
        this.dashboardViewModel.trackDashboardTapPlanningDeskRemoveMeFromQueue(GuestData.getInstance().getVacationPlanningQueuePosition());
        this.dashboardMetricsAnalytics.trackDashboardTapPlanningDeskRemoveMeFromQueue(TAG);
    }

    public void onRoomServiceCardClicked() {
        openRoomServiceWebView("menu_list");
        this.dashboardViewModel.trackCoveCafeCardTapEvents("order.drinks");
    }

    public void onOrderHistoryClicked() {
        openRoomServiceWebView("order_history");
        this.dashboardViewModel.trackCoveCafeCardTapEvents("order.history");
    }

    private void openRoomServiceWebView(String actionToOpen) {
        Intent intent = new Intent((Context) getActivity(), (Class<?>) RoomServiceActivity.class);
        intent.putExtra("level2Flag", true);
        intent.putExtra("entry_point", actionToOpen);
        startActivityForResult(intent, 1);
        getActivity().overridePendingTransition(R$anim.pull_up_from_bottom, R$anim.do_nothing);
    }

    @Override // com.disney.cruise.disneycruise.adapters.DashboardAdapter.OnInteractionListener
    public void onMyPlansSubtitleSectionViewed() {
        this.dashboardViewModel.trackDashboardViewSubtitleSection();
    }

    @Override // com.disney.cruise.disneycruise.adapters.DashboardAdapter.OnInteractionListener
    public void onSpotlightSectionViewed(SpotlightItem spotlightItem) {
        this.dashboardViewModel.trackDashboardViewSpotlightCardAction(spotlightItem, 1);
    }

    @Override // com.disney.cruise.disneycruise.adapters.DashboardAdapter.OnInteractionListener
    public void onVirtualQueueCardViewed() {
        playVirtualQueueIntroAnimation();
    }

    @Override // com.disney.cruise.disneycruise.adapters.DashboardAdapter.OnInteractionListener
    public void onRecentPurchaseSectionViewed() {
        this.dashboardViewModel.trackDashboardViewPurchaseAvailableAction();
    }

    @Override // com.disney.cruise.disneycruise.adapters.DashboardAdapter.OnInteractionListener
    public void onDuaCardViewed() {
        this.dashboardViewModel.disneyUnchartedAdventureCardViewState();
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (resultCode == 2) {
            showServiceErrorBanner(getResources().getString(com.go.disney.disneycruise.onboard.eservices.R.string.mobile_ordering_error_banner_message), getResources().getString(com.go.disney.disneycruise.onboard.eservices.R.string.mobile_ordering_error_banner_tittle));
        }
    }

    public void onShipTimeClicked() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        ShipTimeHelpFragment.Companion companion = ShipTimeHelpFragment.INSTANCE;
        if (childFragmentManager.findFragmentByTag(companion.getTAG()) == null) {
            this.dashboardViewModel.trackDashboardTapShipTimeAction();
            companion.newInstance().show(getChildFragmentManager(), companion.getTAG());
        }
    }

    public void onChatIconSelected() {
        this.dashboardViewModel.trackDashboardTapChatAction();
        startSecondLevelActivity(new Intent((Context) getActivity(), (Class<?>) ChatInboxActivity.class));
    }

    public void onBookableTileClicked(HomeScreenContent.Bookables.Section.Tile bookableTile, int position) {
        hideServiceErrorBanner();
        if (bookableTile.getAction().isEmpty() || !bookableTile.getAction().contains("url=")) {
            return;
        }
        HashMap map = new HashMap();
        map.put("bookablesTitles", Uri.encode(bookableTile.getLabel()));
        map.put("requestCode", 1);
        if (getActivity() instanceof NavigationExecutor) {
            getActivity().hideServiceErrorBanner();
            getActivity().navigate(null, this.onBoardDclRouter.getNavigationEntry(Uri.parse(Utils.buildDeepLink(bookableTile.getAction(), map))));
        }
        this.dashboardAnalytics.trackDashboardTapBookable(bookableTile);
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.DashboardPurchaseDelegate.PurchaseClickListener
    public void onViewAllClicked(String actionUrl) {
        this.dashboardViewModel.trackDashboardTapViewAllPurchasesAction();
        if (!(getActivity() instanceof NavigationExecutor) || actionUrl == null) {
            return;
        }
        getActivity().navigate(null, this.onBoardDclRouter.getNavigationEntry(Uri.parse(actionUrl)));
    }

    public void onPurchaseItemClicked(RecentPurchaseEntryViewRM<?> item) {
        String description;
        Object data = item.getData();
        if ((getActivity() instanceof NavigationExecutor) && (data instanceof Order)) {
            Order order = (Order) data;
            if (order.getPurchaseDetails().getDescription() == null) {
                description = "";
            } else {
                description = order.getPurchaseDetails().getDescription();
                if (description != null) {
                    this.dashboardViewModel.trackDashboardTapViewReceiptAction(description);
                }
            }
            getActivity().navigate(null, this.onBoardDclRouter.getNavigationEntry(Uri.parse(FolioActivity.getFolioDetailRoute(order.getOrderId(), description))));
        }
    }

    public void onClickEvent(int actionEventId, Object action) {
        hideServiceErrorBanner();
        if (action instanceof ActionEvent) {
            ActionEvent actionEvent = (ActionEvent) action;
            this.dashboardViewModel.trackCardTapAction(actionEvent.getAnalyticsAction(), actionEvent.getAnalyticsParams());
            navigateWithDeepLink(actionEvent.getDeepLink());
        }
    }

    private void updateRemoteFavorite(ScheduleElement scheduleElement, boolean isFavorite, MegalodonCallback callback) {
        this.favoritesRepository.updateFavorite(FavoritesUtils.INSTANCE.createFavorite(scheduleElement.getScheduleTimeId(), scheduleElement.getActivityName(), scheduleElement.getActivityId(), isFavorite), this.guestData.getToken(), String.valueOf(this.guestData.getGuestId()), callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSyncedLocalFavorite(ScheduleElement scheduleElement, boolean synced) {
        new FavoritingSyncedHandler(scheduleElement, synced).executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment.10
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(Boolean data) {
            }
        });
    }

    private void initChatFlow() {
        getActivity().getChatViewModel().getChatNotificationCounterLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment$$ExternalSyntheticLambda22
            public final void onChanged(Object obj) {
                this.f$0.lambda$initChatFlow$12((Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initChatFlow$12(Integer num) {
        if (num != null) {
            this.dashboardAdapter.updateChatIconCount(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$13(FolioHomeScreenViewState folioHomeScreenViewState) {
        if (folioHomeScreenViewState instanceof FolioHomeScreenSuccessState) {
            FolioHomeScreenSuccessState folioHomeScreenSuccessState = (FolioHomeScreenSuccessState) folioHomeScreenViewState;
            this.dashboardAdapter.setPurchaseSection(folioHomeScreenSuccessState.getFolioHomeScreenData(), folioHomeScreenSuccessState.getRecyclerViewTypes());
        } else if (folioHomeScreenViewState instanceof FolioHomeScreenErrorState) {
            this.dashboardAdapter.clearPurchaseItem();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$14(String str) {
        this.dashboardAdapter.updateShipTime(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$15(Boolean bool) {
        this.dashboardAdapter.updateShipTimeErrorState(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$16(VirtualQueue virtualQueue) {
        if (virtualQueue != null) {
            this.virtualQueueViewModel.trackDebarkationQueueJoined(virtualQueue);
        }
        this.virtualQueueViewModel.resetOnQueueJoinedListener();
    }

    public void onClickLearnMore(VirtualQueueRM<?> virtualQueueRM) {
        if (virtualQueueRM == null || virtualQueueRM.getLearnMorePath() == null) {
            return;
        }
        this.virtualQueueViewModel.actionLearnMore(virtualQueueRM.getLearnMorePath());
    }

    public void onClickLeaveQueue(VirtualQueueRM<?> virtualQueueRM) {
        if (virtualQueueRM == null || !(virtualQueueRM.getData() instanceof VirtualQueue)) {
            return;
        }
        VirtualQueue virtualQueue = (VirtualQueue) virtualQueueRM.getData();
        if (virtualQueue != null && virtualQueue.getLeaveQueueAlertMessage() != null) {
            showLeavingQueueAlert(virtualQueue);
            return;
        }
        VirtualQueueViewModel virtualQueueViewModel = this.virtualQueueViewModel;
        Objects.requireNonNull(virtualQueue);
        virtualQueueViewModel.leaveQueue(virtualQueue.getQueueName());
    }

    public void onClickViewTicket(VirtualQueueRM<?> virtualQueueRM) {
        if (virtualQueueRM == null || virtualQueueRM.getViewTicketPath() == null) {
            return;
        }
        this.virtualQueueViewModel.actionViewTicket(virtualQueueRM.getViewTicketPath());
    }

    public void onMusterCardClicked(ActionEvent action) {
        if (action != null) {
            this.dashboardViewModel.trackCardTapAction(action.getAnalyticsAction(), action.getAnalyticsParams());
            navigateWithDeepLink(action.getDeepLink());
        }
    }

    public void onMusterCardButtonClicked(ActionEvent action) {
        if (action != null) {
            this.dashboardViewModel.trackCardTapAction(action.getAnalyticsAction(), action.getAnalyticsParams());
            navigateWithDeepLink(action.getDeepLink());
        }
    }

    private void showLeavingQueueAlert(final VirtualQueue virtualQueue) {
        LeaveQueueAlertMessage leaveQueueAlertMessage = virtualQueue.getLeaveQueueAlertMessage();
        this.alertDialog = new AlertDialog.Builder(getContext()).setTitle(leaveQueueAlertMessage.getContent().getTitle()).setMessage(leaveQueueAlertMessage.getContent().getSubtitle()).setPositiveButton(leaveQueueAlertMessage.getButtons().getCtaYesButton().getLabel(), new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment.12
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                VirtualQueueViewModel virtualQueueViewModel = DashboardAuthenticatedFragment.this.virtualQueueViewModel;
                String queueName = virtualQueue.getQueueName();
                Objects.requireNonNull(queueName);
                virtualQueueViewModel.leaveQueue(queueName);
            }
        }).setNegativeButton(leaveQueueAlertMessage.getButtons().getCtaNoButton().getLabel(), new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment.11
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                DashboardAuthenticatedFragment.this.alertDialog.dismiss();
            }
        }).show();
    }

    private void navigateWithDeepLink(String deepLink) {
        if (getActivity() instanceof NavigationExecutor) {
            getActivity().navigate(null, this.onBoardDclRouter.getNavigationEntry(Uri.parse(deepLink)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playVirtualQueueIntroAnimation() {
        LinearLayoutManager linearLayoutManager = this.linearLayoutManager;
        if (linearLayoutManager != null) {
            int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            if (iFindFirstCompletelyVisibleItemPosition == -1) {
                iFindFirstCompletelyVisibleItemPosition = 0;
            }
            int iFindLastCompletelyVisibleItemPosition = this.linearLayoutManager.findLastCompletelyVisibleItemPosition();
            while (iFindFirstCompletelyVisibleItemPosition <= iFindLastCompletelyVisibleItemPosition) {
                VirtualQueueRM<?> virtualQueueRm = this.dashboardAdapter.getVirtualQueueRm(iFindFirstCompletelyVisibleItemPosition);
                if (virtualQueueRm != null) {
                    VirtualQueue virtualQueue = (VirtualQueue) virtualQueueRm.getData();
                    if (!this.virtualQueueViewModel.isIntroAnimationPlayed(virtualQueue.getQueueName())) {
                        this.virtualQueueViewModel.setIntroAnimationPlayed(virtualQueue.getQueueName(), virtualQueueRm.playIntroAnimation());
                    }
                }
                iFindFirstCompletelyVisibleItemPosition++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$17(List list) {
        if (list != null) {
            this.dashboardAdapter.setVirtualQueueSection(list);
            this.recyclerView.post(new DashboardAuthenticatedFragment$$ExternalSyntheticLambda0(this));
        }
    }

    public void onClickJoinQueue(VirtualQueueRM<?> virtualQueueRM) {
        if (virtualQueueRM == null || !(virtualQueueRM.getData() instanceof VirtualQueue)) {
            return;
        }
        VirtualQueueViewModel virtualQueueViewModel = this.virtualQueueViewModel;
        String queueName = ((VirtualQueue) virtualQueueRM.getData()).getQueueName();
        Objects.requireNonNull(queueName);
        virtualQueueViewModel.trackActionJoinQueue(queueName);
        if (((VirtualQueue) virtualQueueRM.getData()).getMaxPartySize() != null) {
            showPartySelectView((VirtualQueue) virtualQueueRM.getData());
            return;
        }
        VirtualQueueViewModel virtualQueueViewModel2 = this.virtualQueueViewModel;
        String queueName2 = ((VirtualQueue) virtualQueueRM.getData()).getQueueName();
        Objects.requireNonNull(queueName2);
        virtualQueueViewModel2.joinQueue(queueName2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$18(VirtualQueueErrorModel virtualQueueErrorModel) {
        if (virtualQueueErrorModel != null) {
            if (virtualQueueErrorModel.getHideErrorBanner()) {
                hideServiceErrorBanner();
            } else if (virtualQueueErrorModel.getMessageId() > 0) {
                showServiceErrorBanner(virtualQueueErrorModel.getMessageId());
            }
        }
        this.virtualQueueViewModel.getServiceErrorListener().postValue((Object) null);
    }

    private void navigateToLearnMore() {
        MenuLearnMoreViewModel menuLearnMoreViewModel = this.menuLearnMoreViewModel;
        menuLearnMoreViewModel.actionLearnMore(menuLearnMoreViewModel.getLearnMorePath());
    }

    private void showPartySelectView(VirtualQueue virtualQueue) {
        HalfStackDialogFragment halfStackDialogFragmentNewInstance = HalfStackDialogFragment.newInstance(new HalfStackDto(this.virtualQueueViewModel.getPartySelectorHeaderRMs(), this.virtualQueueViewModel.getPartySelectContentsRMs(virtualQueue), this.virtualQueueViewModel.getPartySelectFooterRMs(virtualQueue)), com.go.disney.disneycruise.R.style.DefaultHalfStackDialogTheme, true, false, Integer.valueOf(com.go.disney.disneycruise.R.dimen.padding0));
        this.halfStackDialogFragment = halfStackDialogFragmentNewInstance;
        halfStackDialogFragmentNewInstance.show(getChildFragmentManager(), "PARTY_SELECT_HALF_STACK_TAG");
    }

    public void onDismissHalfStack() {
        this.partySelectStepperResult = new PartySelectStepperResult(1);
    }

    public void onItemClicked(Object actionData) {
        if (actionData instanceof RoundedButtonActionModel) {
            RoundedButtonActionModel roundedButtonActionModel = (RoundedButtonActionModel) actionData;
            if (roundedButtonActionModel.getActionData() instanceof VirtualQueue) {
                VirtualQueue virtualQueue = (VirtualQueue) roundedButtonActionModel.getActionData();
                if (roundedButtonActionModel.getActionButtonPosition() == 1) {
                    this.virtualQueueViewModel.trackActionGuestSelection(virtualQueue.getQueueName());
                    VirtualQueueViewModel virtualQueueViewModel = this.virtualQueueViewModel;
                    String queueName = virtualQueue.getQueueName();
                    Objects.requireNonNull(queueName);
                    virtualQueueViewModel.joinQueue(queueName, new PartySelectRequestBody(this.partySelectStepperResult.getStepperValue()));
                } else {
                    this.virtualQueueViewModel.trackActionCancelPartySelector(virtualQueue);
                }
            }
            this.halfStackDialogFragment.dismiss();
            return;
        }
        if (actionData instanceof PartySelectStepperResult) {
            PartySelectStepperResult partySelectStepperResult = (PartySelectStepperResult) actionData;
            if (partySelectStepperResult.getStepperValue() != this.partySelectStepperResult.getStepperValue()) {
                this.partySelectStepperResult = partySelectStepperResult;
                PartySelectView view = partySelectStepperResult.getView();
                if (view != null) {
                    view.setStepDownContentDescription(getResources().getString(com.go.disney.disneycruise.R.string.accessibility_party_select_step_down, Integer.valueOf(this.partySelectStepperResult.getStepperValue())));
                    view.setStepUpContentDescription(getResources().getString(com.go.disney.disneycruise.R.string.accessibility_party_select_step_up, Integer.valueOf(this.partySelectStepperResult.getStepperValue())));
                }
                if (getContext() != null) {
                    AccessibilityUtils.INSTANCE.sendAnnouncementEvent(getContext(), getResources().getString(com.go.disney.disneycruise.R.string.accessibility_party_select_selected_guests, Integer.valueOf(this.partySelectStepperResult.getStepperValue())));
                }
            }
        }
    }

    public void assignResourceIdsForDiningPlans(List<Plan> plans) {
        if (CollectionsUtils.isNullOrEmpty(plans)) {
            return;
        }
        for (Plan plan : plans) {
            if (2 == plan.getType()) {
                plan.setTitleAccessibilityId(com.go.disney.disneycruise.athome.R.id.title_dining);
                plan.setNameAccessibilityId(com.go.disney.disneycruise.athome.R.id.name_dining);
            }
        }
    }
}
