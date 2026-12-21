package com.go.disney.disneycruise.onboard.pin.ui.viewmodel;

import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.onboard.pin.data.PinRepository;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinHalfStackAnalytics;
import com.go.disney.disneycruise.onboard.pin.ui.view.Loading;
import com.go.disney.disneycruise.onboard.pin.ui.view.PinHalfViewState;
import com.go.disney.disneycruise.onboard.pin.ui.view.Pristine;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: PinHalfStackViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u0014\u001a\u00020\u0012J\u0010\u0010\u0015\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinHalfStackViewModel;", "Landroidx/lifecycle/ViewModel;", "pinRepository", "Lcom/go/disney/disneycruise/onboard/pin/data/PinRepository;", "pinHalfStackAnalytics", "Lcom/go/disney/disneycruise/onboard/pin/data/analytics/PinHalfStackAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/pin/data/PinRepository;Lcom/go/disney/disneycruise/onboard/pin/data/analytics/PinHalfStackAnalytics;)V", "pinEntered", "", "_pinViewState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/onboard/pin/ui/view/PinHalfViewState;", "pinViewState", "Lkotlinx/coroutines/flow/Flow;", "getPinViewState", "()Lkotlinx/coroutines/flow/Flow;", "setPinEntered", "", "pin", "onConfirmClicked", "trackAction", "mobileAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PinHalfStackViewModel extends ViewModel {
    private final MutableLiveData<PinHalfViewState> _pinViewState;
    private String pinEntered;
    private final PinHalfStackAnalytics pinHalfStackAnalytics;
    private final PinRepository pinRepository;
    private final Flow<PinHalfViewState> pinViewState;

    @Inject
    public PinHalfStackViewModel(PinRepository pinRepository, PinHalfStackAnalytics pinHalfStackAnalytics) {
        Intrinsics.checkNotNullParameter(pinRepository, "pinRepository");
        Intrinsics.checkNotNullParameter(pinHalfStackAnalytics, "pinHalfStackAnalytics");
        this.pinRepository = pinRepository;
        this.pinHalfStackAnalytics = pinHalfStackAnalytics;
        MutableLiveData<PinHalfViewState> mutableLiveData = new MutableLiveData<>(Pristine.INSTANCE);
        this._pinViewState = mutableLiveData;
        this.pinViewState = FlowLiveDataConversions.asFlow(mutableLiveData);
    }

    public final Flow<PinHalfViewState> getPinViewState() {
        return this.pinViewState;
    }

    public final void setPinEntered(String pin) {
        this.pinEntered = pin;
    }

    public final void onConfirmClicked() {
        String str = this.pinEntered;
        if (str != null) {
            this._pinViewState.setValue(Loading.INSTANCE);
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new PinHalfStackViewModel$onConfirmClicked$1$1(this, str, null), 3, (Object) null);
        }
    }

    public final void trackAction(Analytics mobileAnalytics) {
        if (mobileAnalytics != null) {
            this.pinHalfStackAnalytics.track(mobileAnalytics);
        }
    }
}
