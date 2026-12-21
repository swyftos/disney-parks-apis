package com.disney.cruise.disneycruise.myplans.presentation;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.disney.cruise.disneycruise.adapters.PlanAdapter;
import com.disney.cruise.disneycruise.adapters.delegates.MyPlansDateHeaderItemDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate;
import com.disney.cruise.disneycruise.analytics.MyPlansAnalytics;
import com.disney.cruise.disneycruise.analytics.MyPlansMetricsAnalytics;
import com.disney.cruise.disneycruise.cache.MyPlansCacheInfo;
import com.disney.cruise.disneycruise.feature.menu.view.DiningMenuDetailsFragment;
import com.disney.cruise.disneycruise.feature.menu.view.DiningMenuListFragment;
import com.disney.cruise.disneycruise.fragments.FinderDetailsFragment;
import com.disney.cruise.disneycruise.fragments.RefreshableFragment;
import com.disney.cruise.disneycruise.manager.BookableDataProvider;
import com.disney.cruise.disneycruise.manager.FavoritingSyncedHandler;
import com.disney.cruise.disneycruise.manager.MyPlansDataProvider;
import com.disney.cruise.disneycruise.manager.RefreshManager;
import com.disney.cruise.disneycruise.manager.RefreshManagerWorker;
import com.disney.cruise.disneycruise.menu.di.MenuComponentProvider;
import com.disney.cruise.disneycruise.model.FinderListItemInfo;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.cruise.disneycruise.utils.MenuIndexUtils;
import com.disney.cruise.disneycruise.utils.Utils;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModel;
import com.disney.cruise.disneycruise.viewmodels.OnboardBookablesViewModel;
import com.disney.cruise.disneycruise.viewmodels.OnboardBookablesViewModelFactory;
import com.disney.cruise.disneycruise.widget.ChatIconView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.go.disney.disneycruise.actionsheet.ActionSheetFragment;
import com.go.disney.disneycruise.actionsheet.model.ActionItem;
import com.go.disney.disneycruise.actionsheet.model.ActionItemData;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclFoundationActivityType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.presentation.activities.ChatInboxActivity;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.data.model.ReportPrefs;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.DestinationInfoFragment;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.feature.dashboard.data.DashboardRepository;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.FavoritesUtils;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.widget.HeaderView;
import com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeadersLinearLayoutManager;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class MyPlansFragment extends RefreshableFragment {
    private static final String TAG = "MyPlansFragment";
    private PlanAdapter adapter;
    private BookableDataProvider bookableDataProvider;
    private ChatIconView chatIconView;
    private boolean comeFromDetails;
    private DashboardRepository dashboardRepository;
    public GuestData guestData;
    private HeaderView headerView;
    private LinearLayoutManager layoutManager;
    private Observer<NavigationEntry<?>> menuLearnMoreNavigationStateObserver = new Observer() { // from class: com.disney.cruise.disneycruise.myplans.presentation.MyPlansFragment$$ExternalSyntheticLambda5
        public final void onChanged(Object obj) {
            this.f$0.lambda$new$0((NavigationEntry) obj);
        }
    };
    private MenuLearnMoreViewModel menuLearnMoreViewModel;
    private MyPlansAnalytics myPlansAnalytics;
    private MyPlansFragmentViewModel myPlansFragmentViewModel;

    @Inject
    MyPlansFragmentViewModelFactory myPlansFragmentViewModelFactory;
    private MyPlansMetricsAnalytics myPlansMetricsAnalytics;
    private DclOnBoardCommonsComponent onBoardCommonsComponent;
    private OnBoardDclRouter onBoardDclRouter;
    private OnboardBookablesViewModel onboardBookablesViewModel;
    private Plan planToFocus;
    private MyPlansDataProvider provider;
    private RecyclerView recyclerView;
    private Bundle recyclerViewBundle;
    private RemoteConfig remoteConfig;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(NavigationEntry navigationEntry) {
        navigate((String) null, navigationEntry);
    }

    public static MyPlansFragment newInstance(Bundle bundle) {
        MyPlansFragment myPlansFragment = new MyPlansFragment();
        myPlansFragment.setArguments(bundle);
        return myPlansFragment;
    }

    public void onAttach(Context context) {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onAttach(context);
        if (context instanceof DclFoundationActivityType) {
            return;
        }
        throw new RuntimeException(context.toString() + " Foundation fragments need to implement DclFoundationBaseActivity");
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((DclFragment) this).isFragmentViewCreated = false;
        this.onBoardCommonsComponent = getActivity().getApplication().getDclOnBoardCommonsComponent();
        this.dashboardRepository = getActivity().getApplication().getDclOnBoardDashboardComponent().provideDashboardRepository();
        this.onboardBookablesViewModel = (OnboardBookablesViewModel) ViewModelProviders.of(this, new OnboardBookablesViewModelFactory(this.dashboardRepository, this.onBoardCommonsComponent.provideRefreshSchedulerLiveData())).get(OnboardBookablesViewModel.class);
        this.bookableDataProvider = new BookableDataProvider();
        this.onBoardDclRouter = this.onBoardCommonsComponent.provideOnBoardDclRouter();
        this.remoteConfig = this.onBoardCommonsComponent.provideRemoteConfig();
        MenuLearnMoreViewModel menuLearnMoreViewModel = (MenuLearnMoreViewModel) ViewModelProviders.of(this, ((MenuComponentProvider) getActivity().getApplication()).getMenuComponent().provideMenuLearnMoreViewModelFactory()).get(MenuLearnMoreViewModel.class);
        this.menuLearnMoreViewModel = menuLearnMoreViewModel;
        menuLearnMoreViewModel.getNavigationStateLiveData().observe(this, this.menuLearnMoreNavigationStateObserver);
        initMyPlansFlow();
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        this.comeFromDetails = requestCode == 2;
    }

    private void initChatFlow() {
        getActivity().getChatViewModel().getChatNotificationCounterLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.myplans.presentation.MyPlansFragment$$ExternalSyntheticLambda8
            public final void onChanged(Object obj) {
                this.f$0.lambda$initChatFlow$1((Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initChatFlow$1(Integer num) {
        if (num != null) {
            this.chatIconView.setCounter(num.intValue());
        }
    }

    private void initMyPlansFlow() {
        this.myPlansAnalytics = new MyPlansAnalytics(this.onBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        this.provider = new MyPlansDataProvider(this.dashboardRepository.isOnboardBookableToggleEnabled());
        this.myPlansFragmentViewModelFactory = new MyPlansFragmentViewModelFactory(this.onBoardCommonsComponent.provideFavoritesRepository(), this.myPlansAnalytics, this.provider);
        this.myPlansFragmentViewModel = (MyPlansFragmentViewModel) new ViewModelProvider(this, this.myPlansFragmentViewModelFactory).get(MyPlansFragmentViewModel.class);
        if (getArguments() != null && getArguments().containsKey("plan_to_focus")) {
            this.planToFocus = (Plan) getArguments().getSerializable("plan_to_focus");
        }
        this.myPlansMetricsAnalytics = new MyPlansMetricsAnalytics(this.onBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper());
        PlanAdapter planAdapter = new PlanAdapter(getContext(), this.remoteConfig);
        this.adapter = planAdapter;
        planAdapter.setMyPlanRemovedListener(new PlanAdapter.MyPlanRemovedListener() { // from class: com.disney.cruise.disneycruise.myplans.presentation.MyPlansFragment$$ExternalSyntheticLambda0
            @Override // com.disney.cruise.disneycruise.adapters.PlanAdapter.MyPlanRemovedListener
            public final void onPlanRemoved(int i, Plan plan) {
                this.f$0.lambda$initMyPlansFlow$2(i, plan);
            }
        });
        this.adapter.setOnDestinationButtonClickListener(new MyPlansDateHeaderItemDelegate.OnDestinationButtonClickListener() { // from class: com.disney.cruise.disneycruise.myplans.presentation.MyPlansFragment$$ExternalSyntheticLambda1
            @Override // com.disney.cruise.disneycruise.adapters.delegates.MyPlansDateHeaderItemDelegate.OnDestinationButtonClickListener
            public final void onDestinationButtonClicked(String str, String str2) {
                this.f$0.lambda$initMyPlansFlow$3(str, str2);
            }
        });
        this.onboardBookablesViewModel.getOnboardBookableToggleLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.myplans.presentation.MyPlansFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.lambda$initMyPlansFlow$4((Boolean) obj);
            }
        });
        this.adapter.setOnLearnMoreButtonClickListener(new PlanDelegate.OnLearnMoreButtonClickListener() { // from class: com.disney.cruise.disneycruise.myplans.presentation.MyPlansFragment$$ExternalSyntheticLambda3
            @Override // com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate.OnLearnMoreButtonClickListener
            public final void onLearnMoreButtonClicked(Plan plan) {
                this.f$0.lambda$initMyPlansFlow$5(plan);
            }
        });
        this.adapter.setOnViewMenuButtonClickListener(new PlanDelegate.OnViewMenuButtonClickListener() { // from class: com.disney.cruise.disneycruise.myplans.presentation.MyPlansFragment$$ExternalSyntheticLambda4
            @Override // com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate.OnViewMenuButtonClickListener
            public final void onViewMenuButtonClicked(Plan plan) {
                this.f$0.lambda$initMyPlansFlow$6(plan);
            }
        });
        this.guestData = this.onBoardCommonsComponent.provideGuestData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initMyPlansFlow$2(int i, Plan plan) {
        this.adapter.removeItem(i);
        String name = " ";
        if (plan.getVenue() != null && plan.getVenue().getName() != null) {
            name = plan.getVenue().getName();
        }
        final ScheduleElement scheduleElement = new ScheduleElement();
        scheduleElement.setScheduleTimeId(plan.getScheduleId());
        scheduleElement.setVenueName(name);
        scheduleElement.setActivityId(plan.getActivityId());
        scheduleElement.setActivityName(plan.getActivity().getName());
        updateRemoteFavorite(scheduleElement, false, new MegalodonCallback<Void>() { // from class: com.disney.cruise.disneycruise.myplans.presentation.MyPlansFragment.1
            public void onResponseSuccess(Void aVoid, boolean fromCache) {
                if (RefreshManager.getInstance().getExecutionInProgress()) {
                    RefreshManager.getInstance().addToPendingFavorites(scheduleElement.getScheduleTimeId(), false);
                } else {
                    MyPlansFragment.this.updateSyncedLocalFavorite(scheduleElement, true);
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
    public /* synthetic */ void lambda$initMyPlansFlow$3(String str, String str2) {
        this.myPlansFragmentViewModel.trackMyPlansDestinationTap(str2);
        if (str == null) {
            str = OnBoardDateUtils.formatCurrentLocalDate();
        }
        ((DclFragment) this).foundationListener.stepToTheRight(DestinationInfoFragment.newInstance(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initMyPlansFlow$4(Boolean bool) {
        this.adapter.shouldShowBookableAddButton(bool.booleanValue());
        if (bool.booleanValue()) {
            getBookableData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initMyPlansFlow$5(Plan plan) {
        if (getContext() != null) {
            navigateToLearnMore();
            this.myPlansAnalytics.trackLearnMoreCTATap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initMyPlansFlow$6(Plan plan) {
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
        bundle.putString("title", plan.getVenueNameOrTitle());
        bundle.putString("mealPeriodType", mealPeriodType);
        bundle.putString("day", Utils.getVoyageDay(plan));
        if (MenuIndexUtils.shouldLoadMenuIndex(plan.getScheduleTime().getMenus(), mealPeriodType)) {
            bundle.putBoolean("finder", false);
            bundle.putString("selectedDate", plan.getDate());
            bundle.putString("mealPeriod", mealPeriod);
            ((DclFragment) this).foundationListener.stepToTheRight(DiningMenuListFragment.newInstance(bundle));
        } else {
            ((DclFragment) this).foundationListener.stepToTheRight(DiningMenuDetailsFragment.newInstance(bundle));
        }
        this.myPlansAnalytics.trackViewMenuCTATap(plan, AnalyticsConstants.MY_PLANS_CONTEXT);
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

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.myplans.presentation.MyPlansFragment$2, reason: invalid class name */
    class AnonymousClass2 implements DatabaseCallback<HomeScreenContent.Bookables> {
        AnonymousClass2() {
        }

        @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
        public void onSuccess(HomeScreenContent.Bookables data) {
            List sections = data.getSections();
            if (CollectionsUtils.isNullOrEmpty(sections)) {
                return;
            }
            final List tiles = ((HomeScreenContent.Bookables.Section) sections.get(0)).getTiles();
            if (CollectionsUtils.isNullOrEmpty(tiles)) {
                return;
            }
            MyPlansFragment.this.adapter.setBookableAddActivitiesListener(new MyPlansDateHeaderItemDelegate.BookableAddActivitiesListener() { // from class: com.disney.cruise.disneycruise.myplans.presentation.MyPlansFragment$2$$ExternalSyntheticLambda0
                @Override // com.disney.cruise.disneycruise.adapters.delegates.MyPlansDateHeaderItemDelegate.BookableAddActivitiesListener
                public final void onBookableAddActivitiesClicked(String str) {
                    this.f$0.lambda$onSuccess$0(tiles, str);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess$0(List list, String str) {
            MyPlansFragment.this.myPlansAnalytics.trackMyPlansAddActivitiesTap();
            MyPlansFragment.this.showActionSheet(MyPlansFragment.this.getActionItems(HomeScreenContent.Bookables.Section.Tile.Companion.getValidTiles(list), str));
        }

        @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
        public void onFailure(Exception e) {
            MyPlansFragment.this.showGeneralServiceErrorBanner(false, new ReportPrefs(false, MyPlansFragment.this.remoteConfig.getHomeScreenEndpointPath()));
        }
    }

    private void getBookableData() {
        this.bookableDataProvider.executeTransaction(new AnonymousClass2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showActionSheet(ArrayList<ActionItem> actionItems) {
        ActionSheetFragment.newInstance(actionItems).show(getFragmentManager(), "actionSheet");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<ActionItem> getActionItems(List<HomeScreenContent.Bookables.Section.Tile> tiles, String dayOfVoyage) {
        ArrayList<ActionItem> arrayList = new ArrayList<>();
        for (HomeScreenContent.Bookables.Section.Tile tile : tiles) {
            HashMap mapNewHashMap = Maps.newHashMap();
            mapNewHashMap.put("entity.type", tile.getLabel());
            mapNewHashMap.put("link.category=", "My Plans");
            mapNewHashMap.put("selfservice.initiated=", Integer.toString(1));
            mapNewHashMap.put("selfservice.type=", (String) com.go.disney.disneycruise.athome.utils.AnalyticsConstants.ENTITY_TYPES_TO_SELFSERVICE_TYPES.getOrDefault(tile.getLabel(), "unknown"));
            ActionItem actionItem = new ActionItem(tile.getLabel(), tile.getIcon(), tile.getAction(), tile.getLabel(), new Analytics((String) null, "trackAction", "MyPlansBookables_AddActivity", mapNewHashMap), new ActionItemData(dayOfVoyage));
            actionItem.setAction(tile.getAction());
            arrayList.add(actionItem);
        }
        return arrayList;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_my_plans, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        HeaderView headerViewFindViewById = view.findViewById(R$id.my_plan_header_view);
        this.headerView = headerViewFindViewById;
        headerViewFindViewById.setText(R$string.my_plans);
        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.my_plans_rv);
        this.recyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setAdapter(this.adapter);
        ChatIconView chatIconView = (ChatIconView) view.findViewById(R$id.chat_button);
        this.chatIconView = chatIconView;
        chatIconView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.myplans.presentation.MyPlansFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$7(view2);
            }
        });
        this.myPlansFragmentViewModel.getMyPlansLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.myplans.presentation.MyPlansFragment$$ExternalSyntheticLambda7
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$8((MyPlansResult) obj);
            }
        });
        initChatFlow();
        this.headerView.focusOnTitleForAccessibility(500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$7(View view) {
        startSecondLevelActivity(new Intent((Context) getActivity(), (Class<?>) ChatInboxActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$8(MyPlansResult myPlansResult) {
        if (myPlansResult instanceof MyPlansResult.Success) {
            this.adapter.setVoyageDays(((MyPlansResult.Success) myPlansResult).getVoyageDays());
            if (this.layoutManager != null) {
                if (this.planToFocus != null && this.adapter.getItems().contains(this.planToFocus)) {
                    this.layoutManager.scrollToPositionWithOffset(this.adapter.getItems().indexOf(this.planToFocus), 0);
                    return;
                }
                Bundle bundle = this.recyclerViewBundle;
                if (bundle != null) {
                    this.layoutManager.onRestoreInstanceState(bundle.getParcelable("recycler_state"));
                    return;
                }
                return;
            }
            return;
        }
        if (myPlansResult instanceof MyPlansResult.Failure) {
            this.adapter.hideLoader();
            showGeneralServiceErrorBanner(false, new ReportPrefs(false, this.remoteConfig.getMyPlansEndpointPath()));
        }
    }

    public void onDestroyView() {
        if (this.layoutManager != null) {
            Bundle bundle = new Bundle();
            this.recyclerViewBundle = bundle;
            bundle.putParcelable("recycler_state", this.layoutManager.onSaveInstanceState());
        }
        super/*com.go.disney.disneycruise.app.DclFragment*/.onDestroyView();
    }

    public void onStart() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onStart();
        if (this.comeFromDetails || shouldRequestExecuteRefreshManager()) {
            return;
        }
        fetchMyPlans();
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    public void onResume() {
        super.onResume();
        if (this.comeFromDetails) {
            this.comeFromDetails = false;
        } else {
            if (AccessibilityUtil.getInstance(getContext()).isVoiceOverEnabled()) {
                this.layoutManager = new LinearLayoutManager(getContext());
            } else {
                this.layoutManager = new StickyHeadersLinearLayoutManager(getContext());
            }
            this.recyclerView.setLayoutManager(this.layoutManager);
            if (((DclFragment) this).isFragmentViewCreated) {
                focusOnViewForAccessibility(this.headerView.getTitleTextView(), 500L);
            } else {
                ((DclFragment) this).isFragmentViewCreated = true;
            }
        }
        if (this.guestData.isAuthenticated() && isConnectedToShipNetwork() && Boolean.FALSE.equals(MyPlansCacheInfo.getInstance().loadData())) {
            WorkManager.getInstance(getContext()).enqueueUniqueWork("RefreshManagerWorker", ExistingWorkPolicy.APPEND_OR_REPLACE, OneTimeWorkRequest.from(RefreshManagerWorker.class));
        }
    }

    public void onStop() {
        this.provider.cancel();
        this.bookableDataProvider.cancel();
        super/*com.go.disney.disneycruise.app.DclFragment*/.onStop();
    }

    public void onDestroy() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onDestroy();
        ((DclFragment) this).isFragmentViewCreated = false;
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    protected void onDataRefreshStarted() {
        if (Boolean.FALSE.equals(MyPlansCacheInfo.getInstance().loadData())) {
            hideServiceErrorBanner();
            this.adapter.showLoader(getContext().getResources().getString(R$string.my_plans_data_loader));
        }
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    protected void onDataRefresh() {
        this.adapter.hideLoader();
        fetchMyPlans();
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    protected void onDataRefreshFailure() {
        this.adapter.hideLoader();
        if (Boolean.FALSE.equals(MyPlansCacheInfo.getInstance().loadData())) {
            fetchMyPlans();
            showGeneralServiceErrorBanner(false);
        }
    }

    private void fetchMyPlans() {
        this.adapter.showLoader(getContext().getResources().getString(R$string.my_plans_data_loader));
        this.myPlansFragmentViewModel.fetchMyPlans();
    }

    protected void trackState() {
        this.myPlansFragmentViewModel.trackMyPlansState();
        this.myPlansMetricsAnalytics.trackMyPlansState(TAG);
    }

    private void updateRemoteFavorite(ScheduleElement scheduleElement, boolean isFavorite, MegalodonCallback callback) {
        this.myPlansFragmentViewModel.updateFavorite(FavoritesUtils.INSTANCE.createFavorite(scheduleElement.getScheduleTimeId(), scheduleElement.getActivityName(), scheduleElement.getActivityId(), isFavorite), this.guestData, callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSyncedLocalFavorite(ScheduleElement scheduleElement, boolean synced) {
        new FavoritingSyncedHandler(scheduleElement, synced).executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.myplans.presentation.MyPlansFragment.3
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(Boolean data) {
            }
        });
    }

    private void navigateToLearnMore() {
        MenuLearnMoreViewModel menuLearnMoreViewModel = this.menuLearnMoreViewModel;
        menuLearnMoreViewModel.actionLearnMore(menuLearnMoreViewModel.getLearnMorePath());
    }

    private boolean shouldRequestExecuteRefreshManager() {
        return this.guestData.isAuthenticated() && isConnectedToShipNetwork() && Boolean.FALSE.equals(MyPlansCacheInfo.getInstance().loadData());
    }

    protected Map<String, String> getContextData() {
        return this.myPlansAnalytics.getGlobalContextData();
    }
}
