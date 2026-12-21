package com.disney.cruise.disneycruise.onboard.authentication.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.remote.ShipMessagesManager;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardEmbarking;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticationMainViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u0002H\u000f\"\b\b\u0000\u0010\u000f*\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0012H\u0016¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationMainViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "pinAnalytics", "Lcom/go/disney/disneycruise/onboard/pin/data/analytics/PinAnalytics;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "shipMessagesManager", "Lcom/go/disney/disneycruise/chat/data/remote/ShipMessagesManager;", "myAccountAnalytics", "Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;", "atHomeToOnboardEmbarking", "Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardEmbarking;", "<init>", "(Lcom/go/disney/disneycruise/onboard/pin/data/analytics/PinAnalytics;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/chat/data/remote/ShipMessagesManager;Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardEmbarking;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AuthenticationMainViewModelFactory implements ViewModelProvider.Factory {
    private final AtHomeToOnboardEmbarking atHomeToOnboardEmbarking;
    private final GuestData guestData;
    private final MyAccountAnalytics myAccountAnalytics;
    private final PinAnalytics pinAnalytics;
    private final ShipMessagesManager shipMessagesManager;

    @Inject
    public AuthenticationMainViewModelFactory(PinAnalytics pinAnalytics, GuestData guestData, ShipMessagesManager shipMessagesManager, MyAccountAnalytics myAccountAnalytics, AtHomeToOnboardEmbarking atHomeToOnboardEmbarking) {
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

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new AuthenticationMainViewModel(this.pinAnalytics, this.guestData, this.shipMessagesManager, this.myAccountAnalytics, this.atHomeToOnboardEmbarking);
    }
}
