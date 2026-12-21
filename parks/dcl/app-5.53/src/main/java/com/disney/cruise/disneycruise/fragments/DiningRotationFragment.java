package com.disney.cruise.disneycruise.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.adapters.DiningRotationAdapter;
import com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate;
import com.disney.cruise.disneycruise.analytics.MyPlansAnalytics;
import com.disney.cruise.disneycruise.analytics.MyPlansMetricsAnalytics;
import com.disney.cruise.disneycruise.cache.MyPlansCacheInfo;
import com.disney.cruise.disneycruise.feature.menu.view.DiningMenuDetailsFragment;
import com.disney.cruise.disneycruise.feature.menu.view.DiningMenuListFragment;
import com.disney.cruise.disneycruise.manager.RefreshManagerWorker;
import com.disney.cruise.disneycruise.manager.VoyageDayDataProvider;
import com.disney.cruise.disneycruise.menu.di.MenuComponentProvider;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.model.VoyageDay;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.cruise.disneycruise.utils.MenuIndexUtils;
import com.disney.cruise.disneycruise.utils.Utils;
import com.disney.cruise.disneycruise.viewmodels.DiningRotationViewModel;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModel;
import com.disney.cruise.disneycruise.widget.ChatIconView;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.widget.HeaderView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DiningRotationFragment extends RefreshableFragment {
    private static final String TAG = "DiningRotationFragment";
    private DiningRotationAdapter adapter;
    private LinearLayoutManager linearLayoutManager;
    private MenuLearnMoreViewModel menuLearnMoreViewModel;
    private MyPlansAnalytics myPlansAnalytics;
    private MyPlansMetricsAnalytics myPlansMetricsAnalytics;
    private RecyclerView recyclerViewDiningRotation;
    private RemoteConfig remoteConfig;
    private DiningRotationViewModel viewModel;
    private VoyageDayDataProvider voyageDayDataProvider;
    private Observer<NavigationEntry<?>> menuLearnMoreNavigationStateObserver = new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DiningRotationFragment$$ExternalSyntheticLambda0
        public final void onChanged(Object obj) {
            this.f$0.lambda$new$0((NavigationEntry) obj);
        }
    };
    private List<Plan> myDiningRotationList = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(NavigationEntry navigationEntry) {
        navigate((String) null, navigationEntry);
    }

    public void onAttach(Context context) {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onAttach(context);
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = getActivity().getApplication().getDclOnBoardCommonsComponent();
        this.remoteConfig = dclOnBoardCommonsComponent.provideRemoteConfig();
        this.voyageDayDataProvider = new VoyageDayDataProvider();
        this.myPlansAnalytics = new MyPlansAnalytics(dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        this.myPlansMetricsAnalytics = new MyPlansMetricsAnalytics(dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper());
        DiningRotationAdapter diningRotationAdapter = new DiningRotationAdapter(this.remoteConfig);
        this.adapter = diningRotationAdapter;
        diningRotationAdapter.setOnViewMenuButtonClickListener(new PlanDelegate.OnViewMenuButtonClickListener() { // from class: com.disney.cruise.disneycruise.fragments.DiningRotationFragment$$ExternalSyntheticLambda2
            @Override // com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate.OnViewMenuButtonClickListener
            public final void onViewMenuButtonClicked(Plan plan) {
                this.f$0.lambda$onCreate$1(plan);
            }
        });
        this.adapter.setOnLearnMoreButtonClickListener(new PlanDelegate.OnLearnMoreButtonClickListener() { // from class: com.disney.cruise.disneycruise.fragments.DiningRotationFragment$$ExternalSyntheticLambda3
            @Override // com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate.OnLearnMoreButtonClickListener
            public final void onLearnMoreButtonClicked(Plan plan) {
                this.f$0.lambda$onCreate$2(plan);
            }
        });
        this.viewModel = (DiningRotationViewModel) ViewModelProviders.of(this).get(DiningRotationViewModel.class);
        MenuLearnMoreViewModel menuLearnMoreViewModel = (MenuLearnMoreViewModel) ViewModelProviders.of(this, ((MenuComponentProvider) getActivity().getApplication()).getMenuComponent().provideMenuLearnMoreViewModelFactory()).get(MenuLearnMoreViewModel.class);
        this.menuLearnMoreViewModel = menuLearnMoreViewModel;
        menuLearnMoreViewModel.getNavigationStateLiveData().observe(this, this.menuLearnMoreNavigationStateObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(Plan plan) {
        String mealPeriod = plan.getMealPeriod();
        String mealPeriodType = plan.getMealPeriodType();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isRoomService", plan.getScheduleTime().isRoomService().booleanValue());
        bundle.putStringArrayList("menuType", new ArrayList<>(plan.getScheduleTime().getMenus()));
        bundle.putString("scheduleId", plan.getScheduleId());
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
        this.myPlansAnalytics.trackViewMenuCTATap(plan, AnalyticsConstants.DINING_ROTATION_LINK_CATEGORY_CONTEXT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2(Plan plan) {
        if (getContext() != null) {
            navigateToLearnMore();
            this.myPlansAnalytics.trackDiningRotationLearnMoreCTATap();
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_my_plans, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        ((ChatIconView) view.findViewById(R$id.chat_button)).setVisibility(8);
        HeaderView headerViewFindViewById = view.findViewById(R$id.my_plan_header_view);
        headerViewFindViewById.setText(R$string.my_plans_my_dining_rotation);
        focusOnViewForAccessibility(headerViewFindViewById.getTitleTextView(), 550L);
        this.recyclerViewDiningRotation = view.findViewById(R$id.my_plans_rv);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.linearLayoutManager = linearLayoutManager;
        this.recyclerViewDiningRotation.setLayoutManager(linearLayoutManager);
        this.recyclerViewDiningRotation.setAdapter(this.adapter);
        if (Boolean.FALSE.equals(MyPlansCacheInfo.getInstance().loadData())) {
            WorkManager.getInstance(getContext()).enqueueUniqueWork("RefreshManagerWorker", ExistingWorkPolicy.APPEND_OR_REPLACE, OneTimeWorkRequest.from(RefreshManagerWorker.class));
        } else {
            this.adapter.showLoader(getContext().getResources().getString(R$string.my_plans_data_loader));
        }
        this.viewModel.getDiningRotationListMediator().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.fragments.DiningRotationFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                this.f$0.onDiningRotationListChanged((List) obj);
            }
        });
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    protected void onDataRefresh() {
        this.adapter.hideLoader();
        if (this.adapter.getItemCount() == 0) {
            this.viewModel.setRefreshing(Boolean.FALSE);
            this.viewModel.addDiningRotationLiveDataSources();
        }
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    protected void onDataRefreshStarted() {
        if (Boolean.FALSE.equals(MyPlansCacheInfo.getInstance().loadData())) {
            this.adapter.showLoader(getContext().getResources().getString(R$string.my_plans_data_loader));
        }
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    protected void onDataRefreshFailure() {
        this.adapter.hideLoader();
        if (Boolean.FALSE.equals(MyPlansCacheInfo.getInstance().loadData())) {
            this.adapter.clearItems();
            this.adapter.setDiningRotation(this.myDiningRotationList);
            showGeneralServiceErrorBanner(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDiningRotationListChanged(List<Plan> diningRotationList) {
        this.myDiningRotationList = diningRotationList;
        this.adapter.clearItems();
        this.adapter.setDiningRotation(diningRotationList);
        this.adapter.hideLoader();
        this.adapter.scrollToUpcomingMealCard(this.linearLayoutManager);
    }

    protected void trackState() {
        trackDiningRotationState();
        this.myPlansMetricsAnalytics.trackDiningRotationState(TAG);
    }

    public static NavigationEntry getNavigationEntry() {
        return new FragmentNavigationEntry.Builder(new DiningRotationFragment()).withContainerId(R.id.fragment_container).withLoginCheck().withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right)).build2();
    }

    private void navigateToLearnMore() {
        MenuLearnMoreViewModel menuLearnMoreViewModel = this.menuLearnMoreViewModel;
        menuLearnMoreViewModel.actionLearnMore(menuLearnMoreViewModel.getLearnMorePath());
    }

    private void trackDiningRotationState() {
        this.voyageDayDataProvider.executeTransaction(new DatabaseCallback<VoyageDay>() { // from class: com.disney.cruise.disneycruise.fragments.DiningRotationFragment.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(VoyageDay day) {
                DiningRotationFragment.this.myPlansAnalytics.trackDiningRotationState(day.getDay());
            }
        });
    }
}
