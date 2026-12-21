package com.disney.cruise.disneycruise.feature.futurecruise.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.Data;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.cruise.disneycruise.analytics.FinderAnalytics;
import com.disney.cruise.disneycruise.di.DclAppComponent;
import com.disney.cruise.disneycruise.di.DclAppComponentProvider;
import com.disney.cruise.disneycruise.feature.futurecruise.viewstate.VacationPlanningDeskViewState;
import com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment;
import com.disney.cruise.disneycruise.fragments.RefreshableFragment;
import com.disney.cruise.disneycruise.manager.FinderDetailsActivityOverviewDataProvider;
import com.disney.cruise.disneycruise.manager.RefreshManagerWorker;
import com.disney.cruise.disneycruise.model.FinderListItemInfo;
import com.disney.cruise.disneycruise.onboard.authentication.AuthenticationActivity;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider;
import com.disney.cruise.disneycruise.utils.Utils;
import com.disney.cruise.disneycruise.utils.VenueUtils;
import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModel;
import com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskRefactorViewModel;
import com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskRefactorViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModel;
import com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModelFactory;
import com.disney.cruise.disneycruise.views.DeactivatedMinorDialog;
import com.disney.cruise.disneycruise.views.ImageTitleBoxView;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.R$color;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclFoundationActivityType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.analytics.VacationPlanningAnalytics;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSection;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.SingleEventObserver;
import com.go.disney.disneycruise.widget.CarouselItem;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDesk;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDeskEvent;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningTitleSectionItem;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class VacationPlanningFragment extends RefreshableFragment implements VacationPlanningAdapter.OnInteractionListener, OnHyperlinkClickListener {
    private AccessibilityManager accessibilityManager;
    private VacationPlanningAdapter adapter;
    private boolean alreadyVisited;
    private AuthenticationStatusViewModel authenticationStatusViewModel;
    private TextView closeButton;
    private FinderAnalytics finderAnalytics;
    private FinderListItemInfo finderListItemInfo;
    private List<FutureCruiseSection> futureCruiseVacationPlanning;
    private ImageTitleBoxView imageTitleBoxView;
    private boolean isBookingLoading;
    private LinearLayout layoutContainer;
    private String presentation;
    private FinderDetailsActivityOverviewDataProvider provider;
    private RecyclerView recyclerView;
    private View rootView;
    private VacationPlanningAnalytics vacationPlanningAnalytics;
    private VacationPlanningDeskRefactorViewModel vacationPlanningDeskRefactorViewModel;
    private VacationPlanningDeskViewModel vacationPlanningDeskViewModel;
    private VoyageStateManager voyageStateManager;
    private boolean refreshingAfterSuccessBook = false;
    private final Observer<List<FutureCruiseSection>> vacationPlanningObserver = new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment$$ExternalSyntheticLambda1
        public final void onChanged(Object obj) {
            this.f$0.lambda$new$0((List) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(List list) {
        this.isBookingLoading = false;
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                FutureCruiseSection futureCruiseSection = (FutureCruiseSection) it.next();
                if (futureCruiseSection.getCode().equals("0000001")) {
                    ((CarouselItem) futureCruiseSection.getValue()).setPlaceholderResId(Utils.getPlaceHolderImageIdByShipName());
                    ((CarouselItem) futureCruiseSection.getValue()).setLifecycleOwner(this);
                    ((CarouselItem) futureCruiseSection.getValue()).setFragmentManager(getFragmentManager());
                    ((CarouselItem) futureCruiseSection.getValue()).setStarted(false);
                    break;
                }
            }
        }
        this.adapter.setVacationPlanningData(list);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null && recyclerView.getChildAt(0) != null) {
            this.recyclerView.getChildAt(0).requestFocus();
            this.recyclerView.getChildAt(0).sendAccessibilityEvent(8);
        }
        setAlreadyVisited(list);
    }

    public static VacationPlanningFragment newInstance(Bundle bundle) {
        VacationPlanningFragment vacationPlanningFragment = new VacationPlanningFragment();
        vacationPlanningFragment.setArguments(bundle);
        return vacationPlanningFragment;
    }

    private void setAlreadyVisited(List<FutureCruiseSection> vacationPlanningData) {
        if (this.alreadyVisited) {
            return;
        }
        this.alreadyVisited = true;
        this.futureCruiseVacationPlanning = vacationPlanningData;
        trackFinderState();
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    public void onPause() {
        super.onPause();
        this.alreadyVisited = false;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = getActivity().getApplication().getDclOnBoardCommonsComponent();
        DclOnBoardContentComponent dclOnBoardContentComponent = getActivity().getApplication().getDclOnBoardContentComponent();
        this.voyageStateManager = dclOnBoardCommonsComponent.provideVoyageStateManager();
        GuestData guestDataProvideGuestData = getActivity().getApplication().getDclOnBoardCommonsComponent().provideGuestData();
        ShipConnectivityLiveData shipConnectivityLiveDataProvideShipConnectivityLiveData = getActivity().getApplication().getDclOnBoardCommonsComponent().provideShipConnectivityLiveData();
        RefreshSchedulerLiveData refreshSchedulerLiveDataProvideRefreshSchedulerLiveData = getActivity().getApplication().getDclOnBoardCommonsComponent().provideRefreshSchedulerLiveData();
        RemoteConfig remoteConfigProvideRemoteConfig = getActivity().getApplication().getDclOnBoardCommonsComponent().provideRemoteConfig();
        DclOnBoardAuthenticationComponent dclOnBoardAuthenticationComponent = ((DclOnBoardAuthenticationComponentProvider) getActivity().getApplication()).getDclOnBoardAuthenticationComponent();
        DclAppComponent dclAppComponent = ((DclAppComponentProvider) requireActivity().getApplication()).getDclAppComponent();
        this.finderAnalytics = new FinderAnalytics(dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        this.vacationPlanningAnalytics = new VacationPlanningAnalytics(dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        this.finderListItemInfo = (FinderListItemInfo) getArguments().getSerializable("finderListItemInfo");
        this.adapter = new VacationPlanningAdapter(this, this, getActivity());
        this.provider = new FinderDetailsActivityOverviewDataProvider(this.finderListItemInfo.getActivityId(), this.finderListItemInfo.getVenueId(), this.finderListItemInfo.getScheduleDate());
        AuthenticationStatusViewModel authenticationStatusViewModel = (AuthenticationStatusViewModel) ViewModelProviders.of(this, dclOnBoardAuthenticationComponent.provideMinorStatusViewModelFactory()).get(AuthenticationStatusViewModel.class);
        this.authenticationStatusViewModel = authenticationStatusViewModel;
        authenticationStatusViewModel.getGuestStateLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.onGuestStateChanged((AuthenticationStatusViewModel.UserAuthenticationState) obj);
            }
        });
        this.vacationPlanningDeskViewModel = ViewModelProviders.of(this, new VacationPlanningDeskViewModelFactory(getActivity().getApplication(), this.finderAnalytics, dclOnBoardContentComponent.provideDashboardUseCases(), dclAppComponent.getVacationPlanningDeskRepository(), this.provider, guestDataProvideGuestData, shipConnectivityLiveDataProvideShipConnectivityLiveData, refreshSchedulerLiveDataProvideRefreshSchedulerLiveData, remoteConfigProvideRemoteConfig)).get(VacationPlanningDeskViewModel.class);
        if (VenueUtils.isVacationPlanningDeskVenue(this.finderListItemInfo.getVenueId())) {
            this.vacationPlanningDeskViewModel.getVacationPlanningDeskEvent().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment$$ExternalSyntheticLambda3
                public final void onChanged(Object obj) {
                    this.f$0.lambda$onCreate$1((VacationPlanningDeskEvent) obj);
                }
            });
            this.vacationPlanningDeskViewModel.getGeneralErrorObservable().observe(this, new SingleEventObserver<Boolean>() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment.1
                public void onUnhandledEvent(Boolean content) {
                    VacationPlanningFragment.this.showGeneralServiceErrorBanner(false);
                }
            });
            this.vacationPlanningDeskViewModel.getRemoveFromQueueConfirmationObservable().observe(this, new SingleEventObserver<Integer>() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment.2
                public void onUnhandledEvent(Integer content) {
                    VacationPlanningFragment.this.showRemoveFromQueueConfirmDialog(content.intValue());
                }
            });
            this.vacationPlanningDeskViewModel.getFeatureToggleObservable().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment$$ExternalSyntheticLambda4
                public final void onChanged(Object obj) {
                    this.f$0.lambda$onCreate$2((Boolean) obj);
                }
            });
        }
        VacationPlanningDeskRefactorViewModel vacationPlanningDeskRefactorViewModel = ViewModelProviders.of(this, new VacationPlanningDeskRefactorViewModelFactory(getActivity().getApplication(), dclOnBoardContentComponent.provideFutureCruiseLandingUseCases())).get(VacationPlanningDeskRefactorViewModel.class);
        this.vacationPlanningDeskRefactorViewModel = vacationPlanningDeskRefactorViewModel;
        vacationPlanningDeskRefactorViewModel.getFutureCruiseInfo().observe(this, this.vacationPlanningObserver);
        this.vacationPlanningDeskRefactorViewModel.getVacationPlanningDeskViewState().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment$$ExternalSyntheticLambda5
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$3((VacationPlanningDeskViewState) obj);
            }
        });
        this.accessibilityManager = (AccessibilityManager) getActivity().getSystemService("accessibility");
        this.presentation = getArguments().getString("presentation", "");
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$widget$adapter$delegate$model$VacationPlanningDeskEvent$Status;

        static {
            int[] iArr = new int[VacationPlanningDeskEvent.Status.values().length];
            $SwitchMap$com$go$disney$disneycruise$widget$adapter$delegate$model$VacationPlanningDeskEvent$Status = iArr;
            try {
                iArr[VacationPlanningDeskEvent.Status.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$widget$adapter$delegate$model$VacationPlanningDeskEvent$Status[VacationPlanningDeskEvent.Status.LINE_ME_UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$widget$adapter$delegate$model$VacationPlanningDeskEvent$Status[VacationPlanningDeskEvent.Status.POSITION_IN_LINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(VacationPlanningDeskEvent vacationPlanningDeskEvent) {
        if (vacationPlanningDeskEvent != null) {
            int i = AnonymousClass3.$SwitchMap$com$go$disney$disneycruise$widget$adapter$delegate$model$VacationPlanningDeskEvent$Status[vacationPlanningDeskEvent.status.ordinal()];
            if (i == 1) {
                this.adapter.showFutureCruiseLoader(vacationPlanningDeskEvent.data);
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                this.adapter.showPositionInLine(vacationPlanningDeskEvent.data);
            } else {
                VacationPlanningDesk vacationPlanningDesk = vacationPlanningDeskEvent.data;
                if (vacationPlanningDesk != null) {
                    vacationPlanningDesk.setTitle(getString(R$string.new_future_cruise_line_me_up_title));
                    vacationPlanningDeskEvent.data.setCtaText(getString(R$string.new_future_cruise_line_me_up_cta));
                }
                this.adapter.showLineMeUp(vacationPlanningDeskEvent.data);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2(Boolean bool) {
        if (bool == null || bool.booleanValue()) {
            return;
        }
        this.adapter.hideFutureCruiseSection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$3(VacationPlanningDeskViewState vacationPlanningDeskViewState) {
        if (vacationPlanningDeskViewState != null) {
            onVacationPlanningDeskViewState(vacationPlanningDeskViewState);
        }
    }

    private void trackFinderState() {
        List<FutureCruiseSection> list = this.futureCruiseVacationPlanning;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (FutureCruiseSection futureCruiseSection : this.futureCruiseVacationPlanning) {
            if (futureCruiseSection.getCode().equals("0000002")) {
                VacationPlanningTitleSectionItem vacationPlanningTitleSectionItem = (VacationPlanningTitleSectionItem) futureCruiseSection.getValue();
                this.vacationPlanningAnalytics.trackFinderDetailsState(vacationPlanningTitleSectionItem.getTitle(), vacationPlanningTitleSectionItem.getDescription(), this.finderListItemInfo.getTabName());
                return;
            }
        }
    }

    private void showDeactivatedMinorDialog() {
        DeactivatedMinorDialog.show(getContext());
    }

    private void launchAuthenticationFlow() {
        startSecondLevelActivityForResult(new Intent((Context) getActivity(), (Class<?>) AuthenticationActivity.class), 100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGuestStateChanged(Enum state) {
        if (state == AuthenticationStatusViewModel.UserAuthenticationState.MINOR_DEACTIVATED) {
            showDeactivatedMinorDialog();
        } else if (state == AuthenticationStatusViewModel.UserAuthenticationState.USER_NOT_AUTHENTICATED) {
            launchAuthenticationFlow();
        } else if (state == AuthenticationStatusViewModel.UserAuthenticationState.USER_AUTHENTICATED) {
            this.vacationPlanningDeskViewModel.addGuestToQueue();
        }
    }

    private void onVacationPlanningDeskViewState(VacationPlanningDeskViewState vacationPlanningDeskViewState) {
        if (vacationPlanningDeskViewState instanceof VacationPlanningDeskViewState.Success) {
            this.layoutContainer.setVisibility(8);
            return;
        }
        List<FutureCruiseSection> list = this.futureCruiseVacationPlanning;
        if (list == null || list.size() == 0) {
            this.layoutContainer.setVisibility(0);
            this.recyclerView.setBackgroundColor(getContext().getResources().getColor(R$color.white));
            this.closeButton.setText(getContext().getString(R.string.peptasia_close_button));
            this.adapter.setVenueError();
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(R$layout.fragment_vacation_planning, container, false);
        this.rootView = viewInflate;
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        this.recyclerView = view.findViewById(R$id.vacation_planning_rv);
        this.closeButton = (TextView) view.findViewById(R$id.closeButton);
        this.imageTitleBoxView = (ImageTitleBoxView) view.findViewById(R$id.image_title_box);
        this.layoutContainer = (LinearLayout) view.findViewById(R$id.layout_container);
        view.findViewById(R$id.title_section).setVisibility(8);
        this.imageTitleBoxView.setUpNavigationButtonAsCloseButton(8);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.setAdapter(this.adapter);
        this.recyclerView.getRecycledViewPool().setMaxRecycledViews(ViewType.CAROUSEL_VIEW.ordinal(), 10);
        initCloseButton();
    }

    private void initCloseButton() {
        if ("stack".equals(this.presentation)) {
            this.closeButton.setVisibility(0);
        }
        this.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initCloseButton$4(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initCloseButton$4(View view) {
        getActivity().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRemoveFromQueueConfirmDialog(int messageResId) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(getString(com.go.disney.disneycruise.onboard.R.string.future_cruise_remove_me_title));
        builder.setMessage(getString(messageResId));
        builder.setPositiveButton(com.go.disney.disneycruise.onboard.R.string.future_cruise_remove_me_yes_option, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showRemoveFromQueueConfirmDialog$5(dialogInterface, i);
            }
        });
        builder.setNegativeButton(getString(com.go.disney.disneycruise.onboard.R.string.future_cruise_remove_me_no_option), (DialogInterface.OnClickListener) null);
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showRemoveFromQueueConfirmDialog$5(DialogInterface dialogInterface, int i) {
        this.vacationPlanningDeskViewModel.removeGuestFromQueue();
        this.finderAnalytics.trackFinderDetailPlanningDeskRemoveMeFromQueue(GuestData.getInstance().getVacationPlanningQueuePosition());
    }

    public void onStart() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onStart();
        this.vacationPlanningDeskViewModel.fetchOverviewData();
    }

    public void onStop() {
        this.provider.cancel();
        super/*com.go.disney.disneycruise.app.DclFragment*/.onStop();
    }

    private void carouselPageAccessibilitySetup(String carouselTitle, int carouselPage, int pages) {
        String str = carouselTitle + ", " + getString(R.string.accessibility_carousel_page, new Object[]{Integer.valueOf(carouselPage), Integer.valueOf(pages)});
        if (this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.setClassName(getClass().getName());
            accessibilityEventObtain.setPackageName(getActivity().getPackageName());
            accessibilityEventObtain.getText().add(str);
            this.accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public void onBookingCompleted() {
        this.isBookingLoading = true;
        this.adapter.showLoadingStateItem();
        this.recyclerView.scrollToPosition(this.adapter.getStatePosition());
        this.vacationPlanningDeskRefactorViewModel.startRemoteFutureCruiseContentState();
        startRefreshManagerWorker();
        this.refreshingAfterSuccessBook = true;
    }

    private void startRefreshManagerWorker() {
        OneTimeWorkRequest.Builder builder = new OneTimeWorkRequest.Builder(RefreshManagerWorker.class);
        Data.Builder builder2 = new Data.Builder();
        builder2.putInt("executionMode", 2);
        builder.setInputData(builder2.build());
        WorkManager.getInstance(requireContext()).enqueueUniqueWork("RefreshManagerWorker", ExistingWorkPolicy.APPEND_OR_REPLACE, builder.build());
    }

    public void enableAccessibility() {
        View view = this.rootView;
        if (view != null) {
            view.setImportantForAccessibility(1);
        }
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    protected void onDataRefresh() {
        if (this.refreshingAfterSuccessBook) {
            this.vacationPlanningDeskRefactorViewModel.getLocalFutureCruiseContent(true);
            this.refreshingAfterSuccessBook = false;
        } else {
            this.vacationPlanningDeskViewModel.fetchOverviewData();
            this.vacationPlanningDeskViewModel.onDataRefresh();
        }
    }

    protected void trackState() {
        if (this.alreadyVisited) {
            return;
        }
        trackFinderState();
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    public void onResume() {
        VacationPlanningDeskRefactorViewModel vacationPlanningDeskRefactorViewModel;
        if (!this.isBookingLoading && (vacationPlanningDeskRefactorViewModel = this.vacationPlanningDeskRefactorViewModel) != null) {
            vacationPlanningDeskRefactorViewModel.getLocalFutureCruiseContent(false);
        }
        super.onResume();
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    protected void onChargingPrivilegesRefresh() {
        this.vacationPlanningDeskViewModel.onChargingPrivilegesRefresh();
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningAdapter.OnInteractionListener
    public void onLineMeUpButtonClicked() {
        hideServiceErrorBanner();
        this.authenticationStatusViewModel.refreshGuestState();
        this.finderAnalytics.trackFinderDetailPlanningDeskJoinVirtualQueue();
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningAdapter.OnInteractionListener
    public void onRemoveFromLineButtonClicked() {
        hideServiceErrorBanner();
        this.vacationPlanningDeskViewModel.attemptToRemoveFromQueue();
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningAdapter.OnInteractionListener
    public void onHowDoesItWorkCtaClicked() {
        this.vacationPlanningAnalytics.trackGetDetailsAction();
        DclFoundationActivityType dclFoundationActivityType = ((DclFragment) this).foundationListener;
        if (dclFoundationActivityType != null) {
            dclFoundationActivityType.stepToTheRight(HowDoesItWorkFragment.newInstance(getArguments()));
        } else {
            ((DclFragment) this).stackListener.stepToTheRight(HowDoesItWorkFragment.newInstance(getArguments()));
        }
        this.rootView.setImportantForAccessibility(4);
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningAdapter.OnInteractionListener
    public void onReservePlaceholderButtonClicked() {
        this.vacationPlanningAnalytics.trackReservePlaceholderAction();
        startSecondLevelActivityForResult(PlaceholderBookingFlowActivity.INSTANCE.createIntent(getActivity()), 200);
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningAdapter.OnInteractionListener
    public void onViewMoreLinkClicked() {
        this.vacationPlanningAnalytics.trackViewMoreAction();
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            if (requestCode == 100) {
                this.vacationPlanningDeskViewModel.addGuestToQueue();
            } else {
                if (requestCode != 200) {
                    return;
                }
                onBookingCompleted();
            }
        }
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningAdapter.OnInteractionListener
    public void onPageSelected(int position, String title, int pages) {
        carouselPageAccessibilitySetup(title, position, pages);
        this.vacationPlanningAnalytics.trackNextVacationImageAction(String.valueOf(position), this.finderListItemInfo.getTabName());
    }

    public void onHyperlinkClicked(final String url) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(R.string.misc_openInBrowser);
        builder.setNegativeButton(R.string.dialog_cancel_button, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(R.string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$onHyperlinkClicked$6(url, dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onHyperlinkClicked$6(String str, DialogInterface dialogInterface, int i) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.putExtra("noAnimationFlag", true);
        intent.setData(Uri.parse(str));
        requireActivity().startActivity(intent);
    }

    public static NavigationEntry getNavigationEntry() {
        return new FragmentNavigationEntry.Builder(DashboardAuthenticatedFragment.getPlanningDeskDetailFragment(RemoteConfig.getInstance().getFutureCruisePlanningDeskVenueId())).withContainerId(R.id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right)).build2();
    }

    public void onNetworkConnectivityLost() {
        if (this.voyageStateManager.isStateInVoyage()) {
            super/*com.go.disney.disneycruise.app.DclFragment*/.onNetworkConnectivityLost();
        }
    }
}
