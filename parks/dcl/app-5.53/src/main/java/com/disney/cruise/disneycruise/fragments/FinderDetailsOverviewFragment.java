package com.disney.cruise.disneycruise.fragments;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.AppStateManager;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.UserDataSession;
import com.disney.cruise.disneycruise.activities.FinderDetailsActivity;
import com.disney.cruise.disneycruise.activities.MenuActivity;
import com.disney.cruise.disneycruise.adapters.FinderDetailsOverviewAdapter;
import com.disney.cruise.disneycruise.analytics.FinderAnalytics;
import com.disney.cruise.disneycruise.analytics.FinderDetailAnalytics;
import com.disney.cruise.disneycruise.analytics.FinderDetailMetricsAnalytics;
import com.disney.cruise.disneycruise.analytics.FinderMetricsAnalytics;
import com.disney.cruise.disneycruise.di.DclAppComponent;
import com.disney.cruise.disneycruise.di.DclAppComponentProvider;
import com.disney.cruise.disneycruise.manager.FinderDetailsActivityOverviewDataProvider;
import com.disney.cruise.disneycruise.model.BookableCta;
import com.disney.cruise.disneycruise.model.FinderDetailsInfo;
import com.disney.cruise.disneycruise.model.FinderListItemInfo;
import com.disney.cruise.disneycruise.onboard.authentication.AuthenticationActivity;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.cruise.disneycruise.utils.Utils;
import com.disney.cruise.disneycruise.utils.VenueUtils;
import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModel;
import com.disney.cruise.disneycruise.viewmodels.OnboardBookablesViewModel;
import com.disney.cruise.disneycruise.viewmodels.OnboardBookablesViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModel;
import com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModelFactory;
import com.disney.cruise.disneycruise.views.DeactivatedMinorDialog;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.feature.dashboard.di.DclOnBoardDashboardComponent;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.SingleEventObserver;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDeskEvent;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderDetailsOverviewFragment extends RefreshableFragment implements FinderDetailsOverviewAdapter.OnInteractionListener, OnHyperlinkClickListener {
    private static final String TAG = "FinderDetailsOverviewFragment";
    private int REQUEST;
    private FinderDetailsOverviewAdapter adapter;
    private AuthenticationStatusViewModel authenticationStatusViewModel;
    private BookableCta bookableCTA;
    private String description;
    private FinderAnalytics finderAnalytics;
    private FinderDetailAnalytics finderDetailAnalytics;
    private FinderDetailMetricsAnalytics finderDetailMetricsAnalytics;
    private FinderListItemInfo finderListItemInfo;
    private FinderMetricsAnalytics finderMetricsAnalytics;
    private onInteractionDiningMenuListener listener;
    private OnBoardDclRouter onBoardDclRouter;
    private OnboardBookablesViewModel onboardBookablesViewModel;
    private FinderDetailsActivityOverviewDataProvider provider;
    private String tabName;
    private VacationPlanningDeskViewModel vacationPlanningDeskViewModel;

    public interface onInteractionDiningMenuListener {
        void onDiningMenuCtaClicked(String scheduleId, boolean isRoomService, List<String> menus, String title, String mealPeriodType, String mealPeriod);
    }

    protected void trackState() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onAttach(context);
        if (context instanceof onInteractionDiningMenuListener) {
            this.listener = (onInteractionDiningMenuListener) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement onInteractionDiningMenuListener");
    }

    public static FinderDetailsOverviewFragment newInstance(FinderListItemInfo finderListItemInfo, String description, String source) {
        return newInstance(finderListItemInfo, "", description, source);
    }

    public static FinderDetailsOverviewFragment newInstance(FinderListItemInfo finderListItemInfo, String tabName, String description, String source) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("finderListItemInfo", finderListItemInfo);
        bundle.putString("tabName", tabName);
        bundle.putString("description", description);
        bundle.putString("source", source);
        FinderDetailsOverviewFragment finderDetailsOverviewFragment = new FinderDetailsOverviewFragment();
        finderDetailsOverviewFragment.setArguments(bundle);
        return finderDetailsOverviewFragment;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = getActivity().getApplication().getDclOnBoardCommonsComponent();
        DclOnBoardContentComponent dclOnBoardContentComponent = getActivity().getApplication().getDclOnBoardContentComponent();
        DclOnBoardAuthenticationComponent dclOnBoardAuthenticationComponent = ((DclOnBoardAuthenticationComponentProvider) getActivity().getApplication()).getDclOnBoardAuthenticationComponent();
        DclOnBoardDashboardComponent dclOnBoardDashboardComponent = getActivity().getApplication().getDclOnBoardDashboardComponent();
        DclAppComponent dclAppComponent = ((DclAppComponentProvider) requireActivity().getApplication()).getDclAppComponent();
        GuestData guestDataProvideGuestData = dclOnBoardCommonsComponent.provideGuestData();
        ShipConnectivityLiveData shipConnectivityLiveDataProvideShipConnectivityLiveData = dclOnBoardCommonsComponent.provideShipConnectivityLiveData();
        RefreshSchedulerLiveData refreshSchedulerLiveDataProvideRefreshSchedulerLiveData = dclOnBoardCommonsComponent.provideRefreshSchedulerLiveData();
        RemoteConfig remoteConfigProvideRemoteConfig = dclOnBoardCommonsComponent.provideRemoteConfig();
        this.finderAnalytics = new FinderAnalytics(dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        this.finderMetricsAnalytics = new FinderMetricsAnalytics(dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper());
        this.finderDetailAnalytics = new FinderDetailAnalytics(dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        this.finderDetailMetricsAnalytics = new FinderDetailMetricsAnalytics(dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper());
        this.finderListItemInfo = (FinderListItemInfo) getArguments().getSerializable("finderListItemInfo");
        this.tabName = getArguments().getString("tabName", "");
        this.description = getArguments().getString("description", "");
        this.adapter = new FinderDetailsOverviewAdapter(this, this, getContext(), getArguments().getString("source"));
        this.provider = new FinderDetailsActivityOverviewDataProvider(this.finderListItemInfo.getActivityId(), this.finderListItemInfo.getVenueId(), this.finderListItemInfo.getScheduleDate());
        AuthenticationStatusViewModel authenticationStatusViewModel = (AuthenticationStatusViewModel) ViewModelProviders.of(this, dclOnBoardAuthenticationComponent.provideMinorStatusViewModelFactory()).get(AuthenticationStatusViewModel.class);
        this.authenticationStatusViewModel = authenticationStatusViewModel;
        authenticationStatusViewModel.getGuestStateLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsOverviewFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                this.f$0.onGuestStateChanged((AuthenticationStatusViewModel.UserAuthenticationState) obj);
            }
        });
        this.onBoardDclRouter = dclOnBoardCommonsComponent.provideOnBoardDclRouter();
        this.vacationPlanningDeskViewModel = ViewModelProviders.of(this, new VacationPlanningDeskViewModelFactory(getActivity().getApplication(), this.finderAnalytics, dclOnBoardContentComponent.provideDashboardUseCases(), dclAppComponent.getVacationPlanningDeskRepository(), this.provider, guestDataProvideGuestData, shipConnectivityLiveDataProvideShipConnectivityLiveData, refreshSchedulerLiveDataProvideRefreshSchedulerLiveData, remoteConfigProvideRemoteConfig)).get(VacationPlanningDeskViewModel.class);
        this.onboardBookablesViewModel = (OnboardBookablesViewModel) ViewModelProviders.of(this, new OnboardBookablesViewModelFactory(dclOnBoardDashboardComponent.provideDashboardRepository(), dclOnBoardCommonsComponent.provideRefreshSchedulerLiveData())).get(OnboardBookablesViewModel.class);
        if (VenueUtils.isVacationPlanningDeskVenue(this.finderListItemInfo.getVenueId())) {
            this.vacationPlanningDeskViewModel.getVacationPlanningDeskEvent().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsOverviewFragment$$ExternalSyntheticLambda2
                public final void onChanged(Object obj) {
                    this.f$0.lambda$onCreate$0((VacationPlanningDeskEvent) obj);
                }
            });
            this.vacationPlanningDeskViewModel.getGeneralErrorObservable().observe(this, new SingleEventObserver<Boolean>() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsOverviewFragment.1
                public void onUnhandledEvent(Boolean content) {
                    FinderDetailsOverviewFragment.this.showGeneralServiceErrorBanner(false);
                }
            });
            this.vacationPlanningDeskViewModel.getRemoveFromQueueConfirmationObservable().observe(this, new SingleEventObserver<Integer>() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsOverviewFragment.2
                public void onUnhandledEvent(Integer content) {
                    FinderDetailsOverviewFragment.this.showRemoveFromQueueConfirmDialog(content.intValue());
                }
            });
            this.vacationPlanningDeskViewModel.getLaunchAuthenticationFlowObservable().observe(this, new SingleEventObserver<Boolean>() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsOverviewFragment.3
                public void onUnhandledEvent(Boolean content) {
                    FinderDetailsOverviewFragment.this.launchAuthenticationFlow();
                }
            });
            this.vacationPlanningDeskViewModel.getFeatureToggleObservable().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsOverviewFragment$$ExternalSyntheticLambda3
                public final void onChanged(Object obj) {
                    this.f$0.lambda$onCreate$1((Boolean) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.fragments.FinderDetailsOverviewFragment$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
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
    public /* synthetic */ void lambda$onCreate$0(VacationPlanningDeskEvent vacationPlanningDeskEvent) {
        if (vacationPlanningDeskEvent != null) {
            int i = AnonymousClass5.$SwitchMap$com$go$disney$disneycruise$widget$adapter$delegate$model$VacationPlanningDeskEvent$Status[vacationPlanningDeskEvent.status.ordinal()];
            if (i == 1) {
                this.adapter.showFutureCruiseLoader(vacationPlanningDeskEvent.data);
            } else if (i == 2) {
                this.adapter.showLineMeUp(vacationPlanningDeskEvent.data);
            } else {
                if (i != 3) {
                    return;
                }
                this.adapter.showPositionInLine(vacationPlanningDeskEvent.data);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(Boolean bool) {
        if (bool == null || bool.booleanValue()) {
            return;
        }
        this.adapter.hideFutureCruiseSection();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.finder_details_overview_fragment, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.finder_details_overview_rv);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewFindViewById.setAdapter(this.adapter);
    }

    public void onStart() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onStart();
        fetchOverviewData();
    }

    public void onStop() {
        this.provider.cancel();
        super/*com.go.disney.disneycruise.app.DclFragment*/.onStop();
    }

    private void showDeactivatedMinorDialog() {
        DeactivatedMinorDialog.show(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchAuthenticationFlow() {
        startSecondLevelActivityForResult(new Intent((Context) getActivity(), (Class<?>) AuthenticationActivity.class), this.REQUEST);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGuestStateChanged(Enum state) {
        if (state == AuthenticationStatusViewModel.UserAuthenticationState.MINOR_DEACTIVATED) {
            showDeactivatedMinorDialog();
        } else if (state == AuthenticationStatusViewModel.UserAuthenticationState.USER_NOT_AUTHENTICATED) {
            launchAuthenticationFlow();
        } else if (state == AuthenticationStatusViewModel.UserAuthenticationState.USER_AUTHENTICATED) {
            processRequestCode(this.REQUEST);
        }
    }

    private void fetchOverviewData() {
        this.provider.executeTransaction(new DatabaseCallback<FinderDetailsInfo>() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsOverviewFragment.4
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(FinderDetailsInfo data) {
                data.setBookableEnabled(FinderDetailsOverviewFragment.this.onboardBookablesViewModel.shouldShowBookablesSection());
                FinderDetailsOverviewFragment.this.adapter.setOverviewInfo(data);
                if (VenueUtils.isConnectAtSeaVenue(data.getVenueId())) {
                    FinderDetailsOverviewFragment.this.adapter.showConnectAtSeaSection();
                }
                if (FinderDetailsOverviewFragment.this.getActivity() instanceof FinderDetailsActivity) {
                    FinderDetailsOverviewFragment.this.getActivity().setTitleSectionVisibility(Boolean.TRUE);
                }
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                if (FinderDetailsOverviewFragment.this.tabName.equals("Overview")) {
                    return;
                }
                if (FinderDetailsOverviewFragment.this.finderListItemInfo.isActivity()) {
                    FinderDetailsOverviewFragment finderDetailsOverviewFragment = FinderDetailsOverviewFragment.this;
                    finderDetailsOverviewFragment.showServiceErrorBanner(finderDetailsOverviewFragment.getString(R$string.banner_deleted_activity_venue_error_message), FinderDetailsOverviewFragment.this.getString(R$string.banner_deleted_activity_venue_error_title));
                    FinderDetailsOverviewFragment.this.adapter.setDeletedEventDescription(FinderDetailsOverviewFragment.this.description);
                } else {
                    FinderDetailsOverviewFragment.this.adapter.setVenueError();
                    if (FinderDetailsOverviewFragment.this.getActivity() instanceof FinderDetailsActivity) {
                        FinderDetailsOverviewFragment.this.getActivity().setTitleSectionVisibility(Boolean.FALSE);
                    }
                }
            }
        });
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    protected void onDataRefresh() {
        fetchOverviewData();
        this.vacationPlanningDeskViewModel.onDataRefresh();
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    protected void onChargingPrivilegesRefresh() {
        this.vacationPlanningDeskViewModel.onChargingPrivilegesRefresh();
    }

    @Override // com.disney.cruise.disneycruise.adapters.FinderDetailsOverviewAdapter.OnInteractionListener
    public void onLineMeUpButtonClicked() {
        hideServiceErrorBanner();
        this.REQUEST = 100;
        this.authenticationStatusViewModel.refreshGuestState();
        this.finderAnalytics.trackFinderDetailPlanningDeskJoinVirtualQueue();
        this.finderMetricsAnalytics.trackFinderDetailPlanningDeskJoinVirtualQueue(TAG);
    }

    @Override // com.disney.cruise.disneycruise.adapters.FinderDetailsOverviewAdapter.OnInteractionListener
    public void onRemoveFromLineButtonClicked() {
        hideServiceErrorBanner();
        this.vacationPlanningDeskViewModel.attemptToRemoveFromQueue();
    }

    @Override // com.disney.cruise.disneycruise.adapters.FinderDetailsOverviewAdapter.OnInteractionListener
    public void onDiningClicked(boolean isRoomService, List<String> menus, String scheduleTimeId, String mealPeriodType, String mealPeriod) {
        this.listener.onDiningMenuCtaClicked(scheduleTimeId, isRoomService, menus, this.finderListItemInfo.getVenueName(), mealPeriodType, mealPeriod);
        if (isRoomService) {
            this.finderDetailAnalytics.trackFinderDetailRoomServiceMenuAction(this.finderListItemInfo, this.tabName, UserDataSession.getInstance().getDaySelectDay());
            this.finderDetailMetricsAnalytics.trackFinderDetailRoomServiceMenuAction(TAG);
        } else {
            this.finderDetailAnalytics.trackFinderDetailViewMenuAction(this.finderListItemInfo, this.tabName, UserDataSession.getInstance().getDaySelectDay(), mealPeriodType);
            this.finderDetailMetricsAnalytics.trackFinderDetailViewMenuAction(TAG);
        }
    }

    @Override // com.disney.cruise.disneycruise.adapters.FinderDetailsOverviewAdapter.OnInteractionListener
    public void navigateToLearnMore() {
        navigate((String) null, MenuActivity.INSTANCE.getNavigationEntry(requireContext(), Uri.parse("dcl://menu/learn_more")));
        this.finderDetailAnalytics.trackLearnMoreCTAActionTap();
    }

    @Override // com.disney.cruise.disneycruise.adapters.FinderDetailsOverviewAdapter.OnInteractionListener
    public void onConnectAtSeaLearnMoreClicked() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(R$string.open_in_browser);
        builder.setNegativeButton(R.string.dialog_cancel_button, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(R.string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsOverviewFragment$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$onConnectAtSeaLearnMoreClicked$2(dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnectAtSeaLearnMoreClicked$2(DialogInterface dialogInterface, int i) {
        String connectAtSeaUrl = RemoteConfig.getInstance().getConnectAtSeaUrl();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(connectAtSeaUrl));
        startActivity(intent);
    }

    @Override // com.disney.cruise.disneycruise.adapters.FinderDetailsOverviewAdapter.OnInteractionListener
    public void onBookableCtaClicked(BookableCta bookableCTA) {
        this.bookableCTA = bookableCTA;
        this.REQUEST = C4Constants.HttpError.SWITCH_PROTOCOL;
        this.authenticationStatusViewModel.refreshGuestState();
    }

    private void bookableCTAAction() {
        HashMap map = new HashMap();
        map.put("bookablesTitles", Uri.encode(this.bookableCTA.getLabel()));
        map.put("dayOfVoyage", UserDataSession.getInstance().getDaySelectDay());
        if (getActivity() instanceof NavigationExecutor) {
            NavigationEntry<?> navigationEntry = this.onBoardDclRouter.getNavigationEntry(Uri.parse(Utils.buildDeepLink(this.bookableCTA.getAction(), map)));
            if (navigationEntry != null) {
                getActivity().navigate(null, navigationEntry);
            } else {
                this.finderMetricsAnalytics.trackBookableCtaInvalidDeeplink(this.bookableCTA.getAction());
            }
        }
        this.finderDetailAnalytics.trackBookableCTAActionTap(this.bookableCTA.getLabel(), this.bookableCTA.getAction());
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            processRequestCode(requestCode);
        }
    }

    private void processRequestCode(int requestCode) {
        if (requestCode == 100) {
            this.vacationPlanningDeskViewModel.addGuestToQueue();
        } else {
            if (requestCode != 101) {
                return;
            }
            bookableCTAAction();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRemoveFromQueueConfirmDialog(int messageResId) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(getString(com.go.disney.disneycruise.onboard.R.string.future_cruise_remove_me_title));
        builder.setMessage(getString(messageResId));
        builder.setPositiveButton(com.go.disney.disneycruise.onboard.R.string.future_cruise_remove_me_yes_option, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsOverviewFragment$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showRemoveFromQueueConfirmDialog$3(dialogInterface, i);
            }
        });
        builder.setNegativeButton(getString(com.go.disney.disneycruise.onboard.R.string.future_cruise_remove_me_no_option), (DialogInterface.OnClickListener) null);
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showRemoveFromQueueConfirmDialog$3(DialogInterface dialogInterface, int i) {
        this.vacationPlanningDeskViewModel.removeGuestFromQueue();
        this.finderAnalytics.trackFinderDetailPlanningDeskRemoveMeFromQueue(GuestData.getInstance().getVacationPlanningQueuePosition());
        this.finderMetricsAnalytics.trackFinderDetailPlanningDeskRemoveMeFromQueue(TAG, GuestData.getInstance().getVacationPlanningQueuePosition());
    }

    public void onHyperlinkClicked(final String url) {
        NavigationEntry<?> navigationEntry;
        if (url.startsWith("dcl://")) {
            if (!(getActivity() instanceof NavigationExecutor) || (navigationEntry = this.onBoardDclRouter.getNavigationEntry(Uri.parse(url))) == null) {
                return;
            }
            getActivity().navigate(null, navigationEntry);
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(R.string.misc_openInBrowser);
        builder.setNegativeButton(R.string.dcl_dialog_cancel, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(R.string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsOverviewFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$onHyperlinkClicked$4(url, dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onHyperlinkClicked$4(String str, DialogInterface dialogInterface, int i) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.putExtra("noAnimationFlag", true);
        intent.setData(Uri.parse(str));
        requireActivity().startActivity(intent);
    }

    public void onNetworkConnectivityLost() {
        if (AppStateManager.getInstance().calculateState().equals(AppVoyageState.IN_VOYAGE)) {
            super/*com.go.disney.disneycruise.app.DclFragment*/.onNetworkConnectivityLost();
        }
    }
}
