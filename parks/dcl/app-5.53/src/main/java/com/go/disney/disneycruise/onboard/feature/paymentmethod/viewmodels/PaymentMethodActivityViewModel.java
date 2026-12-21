package com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels;

import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: PaymentMethodActivityViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\f\u001a\u00020\r2\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006R&\u0010\u0004\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "_pageTitle", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "", "pageTitle", "Lkotlinx/coroutines/flow/Flow;", "getPageTitle", "()Lkotlinx/coroutines/flow/Flow;", "setPageTitle", "", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PaymentMethodActivityViewModel extends ViewModel {
    private final MutableLiveData<Pair<String, String>> _pageTitle;
    private final Flow<Pair<String, String>> pageTitle;

    @Inject
    public PaymentMethodActivityViewModel() {
        MutableLiveData<Pair<String, String>> mutableLiveData = new MutableLiveData<>((Object) null);
        this._pageTitle = mutableLiveData;
        this.pageTitle = FlowLiveDataConversions.asFlow(mutableLiveData);
    }

    public final Flow<Pair<String, String>> getPageTitle() {
        return this.pageTitle;
    }

    public final void setPageTitle(Pair<String, String> pageTitle) {
        this._pageTitle.setValue(pageTitle);
    }
}
