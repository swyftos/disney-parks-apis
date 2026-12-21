package com.disney.cruise.disneycruise.feature.linkreservation;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.DashboardAnalytics;
import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinkYourReservationFragmentViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010\u000f\u001a\u00020\fJ\u0006\u0010\u0010\u001a\u00020\fJ\u0006\u0010\u0011\u001a\u00020\fJ\u0006\u0010\u0012\u001a\u00020\fJ\u0006\u0010\u0013\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/linkreservation/LinkYourReservationFragmentViewModel;", "Landroidx/lifecycle/ViewModel;", "dashboardAnalytics", "Lcom/disney/cruise/disneycruise/analytics/DashboardAnalytics;", "<init>", "(Lcom/disney/cruise/disneycruise/analytics/DashboardAnalytics;)V", "linkYourReservationViewState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/cruise/disneycruise/feature/linkreservation/LinkYourReservationViewState;", "getLinkYourReservationViewState", "()Landroidx/lifecycle/MutableLiveData;", "onGuestStateChanged", "", "state", "Lcom/disney/cruise/disneycruise/viewmodels/AuthenticationStatusViewModel$UserAuthenticationState;", "trackDashboardTapShipTimeAction", "trackDashboardTapChatAction", "trackGoToLinkYourStateroomAction", "trackExploreActivitiesAction", "trackNoStateroomLinkedState", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LinkYourReservationFragmentViewModel extends ViewModel {
    private final DashboardAnalytics dashboardAnalytics;
    private final MutableLiveData<LinkYourReservationViewState> linkYourReservationViewState;

    /* JADX INFO: compiled from: LinkYourReservationFragmentViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthenticationStatusViewModel.UserAuthenticationState.values().length];
            try {
                iArr[AuthenticationStatusViewModel.UserAuthenticationState.MINOR_DEACTIVATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AuthenticationStatusViewModel.UserAuthenticationState.USER_NOT_AUTHENTICATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AuthenticationStatusViewModel.UserAuthenticationState.NO_STATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public LinkYourReservationFragmentViewModel(DashboardAnalytics dashboardAnalytics) {
        Intrinsics.checkNotNullParameter(dashboardAnalytics, "dashboardAnalytics");
        this.dashboardAnalytics = dashboardAnalytics;
        this.linkYourReservationViewState = new MutableLiveData<>();
    }

    public final MutableLiveData<LinkYourReservationViewState> getLinkYourReservationViewState() {
        return this.linkYourReservationViewState;
    }

    public final void onGuestStateChanged(AuthenticationStatusViewModel.UserAuthenticationState state) {
        if (state != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
            if (i == 1) {
                this.linkYourReservationViewState.setValue(LinkYourReservationViewState.DeactivatedMinorState.INSTANCE);
            } else if (i == 2) {
                this.linkYourReservationViewState.setValue(LinkYourReservationViewState.UnauthenticatedState.INSTANCE);
            } else {
                if (i != 3) {
                    return;
                }
                this.linkYourReservationViewState.setValue(LinkYourReservationViewState.NoState.INSTANCE);
            }
        }
    }

    public final void trackDashboardTapShipTimeAction() {
        this.dashboardAnalytics.trackDashboardTapShipTimeAction();
    }

    public final void trackDashboardTapChatAction() {
        this.dashboardAnalytics.trackDashboardTapChatAction();
    }

    public final void trackGoToLinkYourStateroomAction() {
        this.dashboardAnalytics.trackGoToLinkYourStateroomAction();
    }

    public final void trackExploreActivitiesAction() {
        this.dashboardAnalytics.trackExploreActivitiesAction();
    }

    public final void trackNoStateroomLinkedState() {
        this.dashboardAnalytics.trackNoStateroomLinkedState();
    }
}
