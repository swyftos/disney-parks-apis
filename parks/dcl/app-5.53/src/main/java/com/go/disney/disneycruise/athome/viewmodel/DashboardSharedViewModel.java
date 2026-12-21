package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.util.SingleEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DashboardSharedViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/DashboardSharedViewModel;", "Landroidx/lifecycle/ViewModel;", "atHomeGuestData", "Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "<init>", "(Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;)V", "acknowledgedDbChangedMutableLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/util/SingleEvent;", "", "acknowledgedDbChangedLiveData", "Landroidx/lifecycle/LiveData;", "getAcknowledgedDbChangedLiveData", "()Landroidx/lifecycle/LiveData;", "acknowledgedDbChanged", "", "isProhibitedItemsAcknowledge", "confirmationNumber", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DashboardSharedViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<SingleEvent<Boolean>> acknowledgedDbChangedMutableLiveData;
    private final AtHomeGuestData atHomeGuestData;

    public DashboardSharedViewModel(AtHomeGuestData atHomeGuestData) {
        Intrinsics.checkNotNullParameter(atHomeGuestData, "atHomeGuestData");
        this.atHomeGuestData = atHomeGuestData;
        this.acknowledgedDbChangedMutableLiveData = new MutableLiveData<>();
    }

    public final LiveData<SingleEvent<Boolean>> getAcknowledgedDbChangedLiveData() {
        return this.acknowledgedDbChangedMutableLiveData;
    }

    public final void acknowledgedDbChanged() {
        this.acknowledgedDbChangedMutableLiveData.setValue(new SingleEvent(Boolean.TRUE));
    }

    public final boolean isProhibitedItemsAcknowledge(String confirmationNumber) {
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        return this.atHomeGuestData.isProhibitedItemsAcknowledged(confirmationNumber);
    }
}
