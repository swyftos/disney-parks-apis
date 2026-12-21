package com.disney.cruise.disneycruise.onboard.authentication.viewmodel;

import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.remote.ShipMessagesManager;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardEmbarking;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import com.go.disney.disneycruise.onboard.pin.data.model.PinFlowType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticationMainViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationMainViewModel;", "Landroidx/lifecycle/ViewModel;", "pinAnalytics", "Lcom/go/disney/disneycruise/onboard/pin/data/analytics/PinAnalytics;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "shipMessagesManager", "Lcom/go/disney/disneycruise/chat/data/remote/ShipMessagesManager;", "myAccountAnalytics", "Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;", "atHomeToOnboardEmbarking", "Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardEmbarking;", "<init>", "(Lcom/go/disney/disneycruise/onboard/pin/data/analytics/PinAnalytics;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/chat/data/remote/ShipMessagesManager;Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardEmbarking;)V", "trackCreatePinDismissAction", "", "trackLinkReservationDismissAction", "trackCreatePinBackButtonAction", "showWelcomeMessage", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AuthenticationMainViewModel extends ViewModel {
    private final AtHomeToOnboardEmbarking atHomeToOnboardEmbarking;
    private final GuestData guestData;
    private final MyAccountAnalytics myAccountAnalytics;
    private final PinAnalytics pinAnalytics;
    private final ShipMessagesManager shipMessagesManager;

    public AuthenticationMainViewModel(PinAnalytics pinAnalytics, GuestData guestData, ShipMessagesManager shipMessagesManager, MyAccountAnalytics myAccountAnalytics, AtHomeToOnboardEmbarking atHomeToOnboardEmbarking) {
        Intrinsics.checkNotNullParameter(pinAnalytics, "pinAnalytics");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(shipMessagesManager, "shipMessagesManager");
        Intrinsics.checkNotNullParameter(myAccountAnalytics, "myAccountAnalytics");
        Intrinsics.checkNotNullParameter(atHomeToOnboardEmbarking, "atHomeToOnboardEmbarking");
        this.pinAnalytics = pinAnalytics;
        this.guestData = guestData;
        this.shipMessagesManager = shipMessagesManager;
        this.myAccountAnalytics = myAccountAnalytics;
        this.atHomeToOnboardEmbarking = atHomeToOnboardEmbarking;
    }

    public final void trackCreatePinDismissAction() {
        if (this.guestData.isAuthenticated()) {
            this.pinAnalytics.trackDismissAction(PinFlowType.AUTHENTICATION_FLOW);
        }
    }

    public final void trackLinkReservationDismissAction() {
        this.myAccountAnalytics.trackLinkReservationDismissAction(this.atHomeToOnboardEmbarking.getData() != null);
    }

    public final void trackCreatePinBackButtonAction() {
        this.pinAnalytics.trackCreatePinBackButtonAction();
    }

    public final void showWelcomeMessage() {
        this.shipMessagesManager.init();
    }
}
