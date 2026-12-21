package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector.HawkeyeHubGuest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeSharedManageScreenViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/HawkeyeSharedManageScreenViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;", "newGuest", "", "newGuestSelected", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;)V", "Landroidx/lifecycle/MutableLiveData;", "_guestSelectionLiveData", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "guestSelectionLiveData", "Landroidx/lifecycle/LiveData;", "getGuestSelectionLiveData", "()Landroidx/lifecycle/LiveData;", "", "numberOfUsers", "I", "getNumberOfUsers", "()I", "setNumberOfUsers", "(I)V", "positionOfUser", "getPositionOfUser", "setPositionOfUser", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HawkeyeSharedManageScreenViewModel extends ViewModel {
    private final MutableLiveData<HawkeyeHubGuest> _guestSelectionLiveData;
    private final LiveData<HawkeyeHubGuest> guestSelectionLiveData;
    private int numberOfUsers;
    private int positionOfUser;

    public HawkeyeSharedManageScreenViewModel() {
        MutableLiveData<HawkeyeHubGuest> mutableLiveData = new MutableLiveData<>();
        this._guestSelectionLiveData = mutableLiveData;
        this.guestSelectionLiveData = mutableLiveData;
        this.numberOfUsers = -1;
        this.positionOfUser = -1;
    }

    public final LiveData<HawkeyeHubGuest> getGuestSelectionLiveData() {
        return this.guestSelectionLiveData;
    }

    public final void setNumberOfUsers(int i) {
        this.numberOfUsers = i;
    }

    public final void setPositionOfUser(int i) {
        this.positionOfUser = i;
    }

    public final void newGuestSelected(HawkeyeHubGuest newGuest) {
        Intrinsics.checkNotNullParameter(newGuest, "newGuest");
        this._guestSelectionLiveData.setValue(newGuest);
    }
}
