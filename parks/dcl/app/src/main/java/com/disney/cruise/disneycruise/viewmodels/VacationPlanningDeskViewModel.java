package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.disney.cruise.disneycruise.analytics.FinderAnalytics;
import com.disney.cruise.disneycruise.feature.futurecruise.VacationPlanningDeskRepository;
import com.disney.cruise.disneycruise.feature.futurecruise.vo.AddToQueueResource;
import com.disney.cruise.disneycruise.feature.futurecruise.vo.CheckPositionInQueueResource;
import com.disney.cruise.disneycruise.feature.futurecruise.vo.RemoveFromQueueResource;
import com.disney.cruise.disneycruise.manager.FinderDetailsActivityOverviewDataProvider;
import com.disney.cruise.disneycruise.model.FinderDetailsInfo;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.R;
import com.go.disney.disneycruise.onboard.content.data.local.DashboardViewModelCallback;
import com.go.disney.disneycruise.onboard.content.domain.DashboardUseCasesImpl;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.SingleEvent;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDashboardBookingStateItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDesk;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDeskEvent;

/* JADX INFO: loaded from: classes3.dex */
public class VacationPlanningDeskViewModel extends AndroidViewModel {
    private LiveData<AddToQueueResource> addGuestToQueueResource;
    private LiveData<CheckPositionInQueueResource> checkGuestPositionInQueueResource;
    private DashboardUseCasesImpl dashboardUseCases;
    private VacationPlanningDeskEvent event;
    private final MediatorLiveData<Boolean> featureToggleLiveData;
    private FinderAnalytics finderAnalytics;
    private boolean focusViewForAccessibility;
    private final MutableLiveData<SingleEvent<Boolean>> generalErrorLiveData;
    private final GuestData guestData;
    private final MutableLiveData<SingleEvent<Boolean>> launchAuthenticationFlowLiveData;
    private final FinderDetailsActivityOverviewDataProvider provider;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private final RemoteConfig remoteConfig;
    private final MutableLiveData<SingleEvent<Integer>> removeFromQueueConfirmLiveData;
    private LiveData<RemoveFromQueueResource> removeGuestFromQueueResource;
    private final VacationPlanningDeskRepository repository;
    private final ShipConnectivityLiveData shipConnectivityLiveData;
    private final MediatorLiveData<VacationPlanningDeskEvent> vacationPlanningDeskEventLiveData;

    public VacationPlanningDeskViewModel(Application application, FinderAnalytics finderAnalytics, DashboardUseCasesImpl dashboardUseCases, VacationPlanningDeskRepository repository, FinderDetailsActivityOverviewDataProvider provider, GuestData guestData, ShipConnectivityLiveData shipConnectivityLiveData, final RefreshSchedulerLiveData refreshSchedulerLiveData, RemoteConfig remoteConfig) {
        super(application);
        this.finderAnalytics = finderAnalytics;
        this.dashboardUseCases = dashboardUseCases;
        this.repository = repository;
        this.provider = provider;
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this.featureToggleLiveData = mediatorLiveData;
        MediatorLiveData<VacationPlanningDeskEvent> mediatorLiveData2 = new MediatorLiveData<>();
        this.vacationPlanningDeskEventLiveData = mediatorLiveData2;
        this.removeFromQueueConfirmLiveData = new MutableLiveData<>();
        this.generalErrorLiveData = new MutableLiveData<>();
        this.launchAuthenticationFlowLiveData = new MutableLiveData<>();
        this.guestData = guestData;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        this.remoteConfig = remoteConfig;
        mediatorLiveData2.addSource(refreshSchedulerLiveData, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModel$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$0((Boolean) obj);
            }
        });
        mediatorLiveData2.addSource(shipConnectivityLiveData, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModel$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$1(refreshSchedulerLiveData, (Boolean) obj);
            }
        });
        mediatorLiveData.setValue(Boolean.valueOf(isFeatureEnabled()));
        VacationPlanningDesk vacationPlanningDesk = new VacationPlanningDesk();
        vacationPlanningDesk.setGuestPositionInQueue(-1);
        this.event = VacationPlanningDeskEvent.lineMeUp(vacationPlanningDesk);
        getBookingState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Boolean bool) {
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(RefreshSchedulerLiveData refreshSchedulerLiveData, Boolean bool) {
        if (!bool.booleanValue()) {
            cancelAutoRefresh();
        }
        refreshSchedulerLiveData.refreshNow();
    }

    public void getBookingState() {
        this.dashboardUseCases.getDashBoardData(new DashboardViewModelCallback() { // from class: com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModel.1
            @Override // com.go.disney.disneycruise.onboard.content.data.local.DashboardViewModelCallback
            public void onSuccess(VacationPlanningDashboardBookingStateItem state) {
                if (VacationPlanningDeskViewModel.this.event.data != null) {
                    VacationPlanningDeskViewModel.this.event.data.setState(state);
                }
                VacationPlanningDeskViewModel.this.vacationPlanningDeskEventLiveData.postValue(VacationPlanningDeskViewModel.this.event);
            }

            @Override // com.go.disney.disneycruise.onboard.content.data.local.DashboardViewModelCallback
            public void onError() {
                VacationPlanningDeskViewModel.this.vacationPlanningDeskEventLiveData.postValue(VacationPlanningDeskViewModel.this.event);
            }
        });
    }

    public LiveData<Boolean> getFeatureToggleObservable() {
        return this.featureToggleLiveData;
    }

    public LiveData<VacationPlanningDeskEvent> getVacationPlanningDeskEvent() {
        return this.vacationPlanningDeskEventLiveData;
    }

    public LiveData<SingleEvent<Integer>> getRemoveFromQueueConfirmationObservable() {
        return this.removeFromQueueConfirmLiveData;
    }

    public LiveData<SingleEvent<Boolean>> getGeneralErrorObservable() {
        return this.generalErrorLiveData;
    }

    public LiveData<SingleEvent<Boolean>> getLaunchAuthenticationFlowObservable() {
        return this.launchAuthenticationFlowLiveData;
    }

    public void addGuestToQueue() {
        if (!this.guestData.isAuthenticated()) {
            notifyGuestNotAuthenticated();
            return;
        }
        if (!this.guestData.hasChargingPrivileges() || !this.guestData.isAdult()) {
            this.focusViewForAccessibility = true;
            notifyNoChargingPrivilegesLineMeUp();
            checkGuestPositionInQueue();
        } else {
            this.vacationPlanningDeskEventLiveData.removeSource(this.addGuestToQueueResource);
            LiveData<AddToQueueResource> liveDataAddGuestToQueue = this.repository.addGuestToQueue();
            this.addGuestToQueueResource = liveDataAddGuestToQueue;
            this.vacationPlanningDeskEventLiveData.addSource(liveDataAddGuestToQueue, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModel$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f$0.lambda$addGuestToQueue$2((AddToQueueResource) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModel$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$AddToQueueResource$Status;
        static final /* synthetic */ int[] $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$CheckPositionInQueueResource$Status;
        static final /* synthetic */ int[] $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$RemoveFromQueueResource$Status;

        static {
            int[] iArr = new int[AddToQueueResource.Status.values().length];
            $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$AddToQueueResource$Status = iArr;
            try {
                iArr[AddToQueueResource.Status.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$AddToQueueResource$Status[AddToQueueResource.Status.ERROR_GUEST_NOT_ELIGIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$AddToQueueResource$Status[AddToQueueResource.Status.ERROR_PLANNING_DESK_CLOSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$AddToQueueResource$Status[AddToQueueResource.Status.ERROR_OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$AddToQueueResource$Status[AddToQueueResource.Status.LOADING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[RemoveFromQueueResource.Status.values().length];
            $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$RemoveFromQueueResource$Status = iArr2;
            try {
                iArr2[RemoveFromQueueResource.Status.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$RemoveFromQueueResource$Status[RemoveFromQueueResource.Status.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$RemoveFromQueueResource$Status[RemoveFromQueueResource.Status.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$RemoveFromQueueResource$Status[RemoveFromQueueResource.Status.ALERT_CAN_REJOIN_NOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$RemoveFromQueueResource$Status[RemoveFromQueueResource.Status.ALERT_CAN_REJOIN_LATER.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$RemoveFromQueueResource$Status[RemoveFromQueueResource.Status.ALERT_CANNOT_REJOIN.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            int[] iArr3 = new int[CheckPositionInQueueResource.Status.values().length];
            $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$CheckPositionInQueueResource$Status = iArr3;
            try {
                iArr3[CheckPositionInQueueResource.Status.SUCCESS_GUEST_POSITION_IN_QUEUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$CheckPositionInQueueResource$Status[CheckPositionInQueueResource.Status.SUCCESS_GUEST_NOT_IN_QUEUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$CheckPositionInQueueResource$Status[CheckPositionInQueueResource.Status.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addGuestToQueue$2(AddToQueueResource addToQueueResource) {
        if (addToQueueResource == null) {
            return;
        }
        int i = AnonymousClass4.$SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$AddToQueueResource$Status[addToQueueResource.status.ordinal()];
        if (i == 1) {
            int position = addToQueueResource.data.getPosition();
            this.focusViewForAccessibility = true;
            onGuestInQueue(position);
            this.finderAnalytics.trackFinderDetailPlanningDeskJoinVirtualQueue(position);
            return;
        }
        if (i == 2) {
            this.focusViewForAccessibility = true;
            notifyNoChargingPrivilegesLineMeUp();
            scheduleAutoRefresh();
        } else if (i == 3) {
            this.focusViewForAccessibility = true;
            notifyClosedVenueLineMeUp();
            scheduleAutoRefresh();
        } else if (i == 4) {
            notifyGeneralError();
            onGuestNotInQueue();
        } else {
            if (i != 5) {
                return;
            }
            this.focusViewForAccessibility = true;
            notifyLineMeUpLoader();
        }
    }

    public void attemptToRemoveFromQueue() {
        this.vacationPlanningDeskEventLiveData.removeSource(this.removeGuestFromQueueResource);
        LiveData<RemoveFromQueueResource> liveDataAttemptToRemoveFromQueue = this.repository.attemptToRemoveFromQueue();
        this.removeGuestFromQueueResource = liveDataAttemptToRemoveFromQueue;
        this.vacationPlanningDeskEventLiveData.addSource(liveDataAttemptToRemoveFromQueue, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModel$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$attemptToRemoveFromQueue$3((RemoveFromQueueResource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$attemptToRemoveFromQueue$3(RemoveFromQueueResource removeFromQueueResource) {
        if (removeFromQueueResource == null) {
            return;
        }
        int i = AnonymousClass4.$SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$RemoveFromQueueResource$Status[removeFromQueueResource.status.ordinal()];
        if (i == 4) {
            notifyRemoveFromQueueConfirmation(R.string.future_cruise_remove_me_open_desk_description);
        } else if (i == 5) {
            notifyRemoveFromQueueConfirmation(R.string.future_cruise_remove_me_close_desk_description);
        } else {
            if (i != 6) {
                return;
            }
            notifyRemoveFromQueueConfirmation(R.string.future_cruise_remove_me_close_second_to_last_day_desk_description);
        }
    }

    public void removeGuestFromQueue() {
        this.vacationPlanningDeskEventLiveData.removeSource(this.removeGuestFromQueueResource);
        LiveData<RemoveFromQueueResource> liveDataRemoveFromQueue = this.repository.removeFromQueue();
        this.removeGuestFromQueueResource = liveDataRemoveFromQueue;
        this.vacationPlanningDeskEventLiveData.addSource(liveDataRemoveFromQueue, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModel$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$removeGuestFromQueue$4((RemoveFromQueueResource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeGuestFromQueue$4(RemoveFromQueueResource removeFromQueueResource) {
        if (removeFromQueueResource == null) {
            return;
        }
        int i = AnonymousClass4.$SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$RemoveFromQueueResource$Status[removeFromQueueResource.status.ordinal()];
        if (i == 1) {
            this.focusViewForAccessibility = true;
            onGuestNotInQueue();
        } else if (i == 2) {
            onGuestInQueue(removeFromQueueResource.data.getPosition());
            notifyGeneralError();
        } else {
            if (i != 3) {
                return;
            }
            this.focusViewForAccessibility = true;
            notifyRemoveFromQueueLoader();
        }
    }

    public void fetchOverviewData() {
        this.provider.executeTransaction(new DatabaseCallback<FinderDetailsInfo>() { // from class: com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModel.2
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(FinderDetailsInfo data) {
            }
        });
    }

    private void refresh() {
        if (isFeatureEnabled()) {
            this.featureToggleLiveData.setValue(Boolean.TRUE);
            if (this.guestData.isAuthenticated()) {
                if (this.vacationPlanningDeskEventLiveData.getValue() != null) {
                    if (this.vacationPlanningDeskEventLiveData.getValue().status == VacationPlanningDeskEvent.Status.GUEST_NOT_AUTHENTICATED) {
                        return;
                    }
                    if (this.vacationPlanningDeskEventLiveData.getValue().status == VacationPlanningDeskEvent.Status.LOADING) {
                        MediatorLiveData<VacationPlanningDeskEvent> mediatorLiveData = this.vacationPlanningDeskEventLiveData;
                        mediatorLiveData.setValue(mediatorLiveData.getValue());
                        return;
                    }
                }
                checkGuestPositionInQueue();
                return;
            }
            onGuestNotInQueue();
            return;
        }
        this.featureToggleLiveData.setValue(Boolean.FALSE);
        this.repository.invalidatePositionCache();
        cancelAutoRefresh();
    }

    private void checkGuestPositionInQueue() {
        this.vacationPlanningDeskEventLiveData.removeSource(this.checkGuestPositionInQueueResource);
        LiveData<CheckPositionInQueueResource> liveDataCheckPositionInQueue = this.repository.checkPositionInQueue();
        this.checkGuestPositionInQueueResource = liveDataCheckPositionInQueue;
        this.vacationPlanningDeskEventLiveData.addSource(liveDataCheckPositionInQueue, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModel$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$checkGuestPositionInQueue$5((CheckPositionInQueueResource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkGuestPositionInQueue$5(CheckPositionInQueueResource checkPositionInQueueResource) {
        if (checkPositionInQueueResource == null) {
            return;
        }
        int i = AnonymousClass4.$SwitchMap$com$disney$cruise$disneycruise$feature$futurecruise$vo$CheckPositionInQueueResource$Status[checkPositionInQueueResource.status.ordinal()];
        if (i == 1) {
            onGuestInQueue(checkPositionInQueueResource.data.getPosition());
        } else {
            if (i != 2) {
                return;
            }
            onGuestNotInQueue();
        }
    }

    private void onGuestInQueue(int positionInQueue) {
        if (!this.shipConnectivityLiveData.isConnectedToShipNetwork()) {
            notifyNotConnectedToShipNetworkPositionInQueue(positionInQueue);
        } else {
            notifyAvailablePositionInQueue(positionInQueue);
            scheduleAutoRefresh();
        }
    }

    private void onGuestNotInQueue() {
        final LiveData<Boolean> liveDataIsDeskOpen = this.repository.isDeskOpen();
        this.vacationPlanningDeskEventLiveData.addSource(liveDataIsDeskOpen, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModel$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onGuestNotInQueue$6(liveDataIsDeskOpen, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onGuestNotInQueue$6(LiveData liveData, Boolean bool) {
        this.vacationPlanningDeskEventLiveData.removeSource(liveData);
        if (!this.shipConnectivityLiveData.isConnectedToShipNetwork()) {
            notifyNotConnectedToShipNetworkLineMeUp();
            return;
        }
        if (this.guestData.isAuthenticated()) {
            if (!this.guestData.hasChargingPrivileges() || !this.guestData.isAdult()) {
                notifyNoChargingPrivilegesLineMeUp();
            } else if (!bool.booleanValue()) {
                notifyClosedVenueLineMeUp();
            } else {
                notifyAvailableLineMeUp();
            }
            scheduleAutoRefresh();
            return;
        }
        if (!bool.booleanValue()) {
            notifyClosedVenueLineMeUp();
        } else {
            notifyAvailableLineMeUp();
        }
    }

    private void notifyAvailableLineMeUp() {
        VacationPlanningDesk vacationPlanningDesk = new VacationPlanningDesk();
        vacationPlanningDesk.setFocusedForAccessibility(this.focusViewForAccessibility);
        vacationPlanningDesk.setGuestPositionInQueue(-1);
        notifyVacationPlanningDeskEvent(VacationPlanningDeskEvent.lineMeUp(vacationPlanningDesk));
    }

    private void notifyNotConnectedToShipNetworkLineMeUp() {
        VacationPlanningDesk vacationPlanningDesk = new VacationPlanningDesk();
        vacationPlanningDesk.setUnavailable(R.string.future_cruise_line_me_up_not_dcl_network_subtitle);
        vacationPlanningDesk.setFocusedForAccessibility(this.focusViewForAccessibility);
        vacationPlanningDesk.setGuestPositionInQueue(-1);
        notifyVacationPlanningDeskEvent(VacationPlanningDeskEvent.lineMeUp(vacationPlanningDesk));
    }

    private void notifyNoChargingPrivilegesLineMeUp() {
        VacationPlanningDesk vacationPlanningDesk = new VacationPlanningDesk();
        vacationPlanningDesk.setUnavailable(R.string.future_cruise_line_me_up_no_charging_privileges);
        vacationPlanningDesk.setFocusedForAccessibility(this.focusViewForAccessibility);
        vacationPlanningDesk.setGuestPositionInQueue(-1);
        notifyVacationPlanningDeskEvent(VacationPlanningDeskEvent.lineMeUp(vacationPlanningDesk));
    }

    private void notifyClosedVenueLineMeUp() {
        VacationPlanningDesk vacationPlanningDesk = new VacationPlanningDesk();
        vacationPlanningDesk.setUnavailable(R.string.future_cruise_line_me_up_out_operation_hours_subtitle);
        vacationPlanningDesk.setFocusedForAccessibility(this.focusViewForAccessibility);
        vacationPlanningDesk.setGuestPositionInQueue(-1);
        notifyVacationPlanningDeskEvent(VacationPlanningDeskEvent.lineMeUp(vacationPlanningDesk));
    }

    private void notifyLineMeUpLoader() {
        VacationPlanningDesk vacationPlanningDesk = new VacationPlanningDesk();
        vacationPlanningDesk.setOperationInProgressMessageResId(R.string.future_cruise_line_me_up_loader_message);
        vacationPlanningDesk.setFocusedForAccessibility(this.focusViewForAccessibility);
        notifyVacationPlanningDeskEvent(VacationPlanningDeskEvent.loading(vacationPlanningDesk));
    }

    private void notifyAvailablePositionInQueue(int positionInQueue) {
        VacationPlanningDesk vacationPlanningDesk = new VacationPlanningDesk();
        vacationPlanningDesk.setGuestPositionInQueue(positionInQueue);
        vacationPlanningDesk.setFocusedForAccessibility(this.focusViewForAccessibility);
        notifyVacationPlanningDeskEvent(VacationPlanningDeskEvent.positionInLine(vacationPlanningDesk));
    }

    private void notifyNotConnectedToShipNetworkPositionInQueue(int positionInQueue) {
        VacationPlanningDesk vacationPlanningDesk = new VacationPlanningDesk();
        vacationPlanningDesk.setGuestPositionInQueue(positionInQueue);
        vacationPlanningDesk.setUnavailable(R.string.future_cruise_position_lost_connectivity);
        vacationPlanningDesk.setFocusedForAccessibility(this.focusViewForAccessibility);
        notifyVacationPlanningDeskEvent(VacationPlanningDeskEvent.positionInLine(vacationPlanningDesk));
    }

    private void notifyRemoveFromQueueLoader() {
        VacationPlanningDesk vacationPlanningDesk = new VacationPlanningDesk();
        vacationPlanningDesk.setOperationInProgressMessageResId(R.string.future_cruise_remove_from_queue_loader_message);
        vacationPlanningDesk.setFocusedForAccessibility(this.focusViewForAccessibility);
        notifyVacationPlanningDeskEvent(VacationPlanningDeskEvent.loading(vacationPlanningDesk));
    }

    private void notifyVacationPlanningDeskEvent(final VacationPlanningDeskEvent event) {
        if (event == null || event.data == null) {
            return;
        }
        this.dashboardUseCases.getDashBoardData(new DashboardViewModelCallback() { // from class: com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskViewModel.3
            @Override // com.go.disney.disneycruise.onboard.content.data.local.DashboardViewModelCallback
            public void onSuccess(VacationPlanningDashboardBookingStateItem state) {
                event.data.setState(state);
                VacationPlanningDeskViewModel.this.updateVacationPlanningDeskEvent(event);
            }

            @Override // com.go.disney.disneycruise.onboard.content.data.local.DashboardViewModelCallback
            public void onError() {
                VacationPlanningDeskViewModel.this.updateVacationPlanningDeskEvent(event);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateVacationPlanningDeskEvent(VacationPlanningDeskEvent event) {
        this.event = event;
        this.vacationPlanningDeskEventLiveData.postValue(event);
        this.focusViewForAccessibility = false;
    }

    private void notifyGuestNotAuthenticated() {
        this.launchAuthenticationFlowLiveData.setValue(new SingleEvent<>(Boolean.TRUE));
    }

    private void notifyRemoveFromQueueConfirmation(int stringResId) {
        this.removeFromQueueConfirmLiveData.setValue(new SingleEvent<>(Integer.valueOf(stringResId)));
    }

    private void notifyGeneralError() {
        this.generalErrorLiveData.setValue(new SingleEvent<>(Boolean.TRUE));
    }

    private boolean isFeatureEnabled() {
        return this.remoteConfig.isFutureCruiseToggleEnabled();
    }

    public void onChargingPrivilegesRefresh() {
        this.refreshSchedulerLiveData.refreshNow();
    }

    public void onDataRefresh() {
        this.refreshSchedulerLiveData.refreshNow();
    }

    private void scheduleAutoRefresh() {
        long cacheDuration;
        if (this.repository.isCacheValid()) {
            cacheDuration = DateUtils.getTimeUntilEndOfEvent(this.repository.getCacheTime(), this.repository.getCacheDuration());
        } else {
            cacheDuration = this.repository.getCacheDuration();
        }
        this.refreshSchedulerLiveData.refreshDelayed(cacheDuration);
    }

    private void cancelAutoRefresh() {
        this.refreshSchedulerLiveData.cancel();
    }
}
