package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: AddReservationViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AddReservationViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "_fragmentVisibility", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "fragmentVisibility", "Lkotlinx/coroutines/flow/StateFlow;", "getFragmentVisibility", "()Lkotlinx/coroutines/flow/StateFlow;", "_showImportantDetails", "showImportantDetails", "getShowImportantDetails", "setFragmentVisibility", "", "visibility", "setShowImportantDetails", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AddReservationViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> _fragmentVisibility;
    private final MutableStateFlow<Boolean> _showImportantDetails;

    public AddReservationViewModel() {
        Boolean bool = Boolean.FALSE;
        this._fragmentVisibility = StateFlowKt.MutableStateFlow(bool);
        this._showImportantDetails = StateFlowKt.MutableStateFlow(bool);
    }

    public final StateFlow<Boolean> getFragmentVisibility() {
        return FlowKt.asStateFlow(this._fragmentVisibility);
    }

    public final StateFlow<Boolean> getShowImportantDetails() {
        return FlowKt.asStateFlow(this._showImportantDetails);
    }

    public final void setFragmentVisibility(boolean visibility) {
        this._fragmentVisibility.setValue(Boolean.valueOf(visibility));
    }

    public final void setShowImportantDetails(boolean visibility) {
        this._showImportantDetails.setValue(Boolean.valueOf(visibility));
    }
}
