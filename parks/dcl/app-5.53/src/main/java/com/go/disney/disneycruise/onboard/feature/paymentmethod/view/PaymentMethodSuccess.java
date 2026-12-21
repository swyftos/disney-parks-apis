package com.go.disney.disneycruise.onboard.feature.paymentmethod.view;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentMethodViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodSuccess;", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodViewState;", "rms", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "<init>", "(Ljava/util/List;)V", "getRms", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PaymentMethodSuccess extends PaymentMethodViewState {
    private final List<RecyclerViewType> rms;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentMethodSuccess copy$default(PaymentMethodSuccess paymentMethodSuccess, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = paymentMethodSuccess.rms;
        }
        return paymentMethodSuccess.copy(list);
    }

    public final List<RecyclerViewType> component1() {
        return this.rms;
    }

    public final PaymentMethodSuccess copy(List<? extends RecyclerViewType> rms) {
        Intrinsics.checkNotNullParameter(rms, "rms");
        return new PaymentMethodSuccess(rms);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PaymentMethodSuccess) && Intrinsics.areEqual(this.rms, ((PaymentMethodSuccess) other).rms);
    }

    public int hashCode() {
        return this.rms.hashCode();
    }

    public String toString() {
        return "PaymentMethodSuccess(rms=" + this.rms + ")";
    }

    public final List<RecyclerViewType> getRms() {
        return this.rms;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentMethodSuccess(List<? extends RecyclerViewType> list) {
        super(null);
        Intrinsics.checkNotNullParameter(list, "rms");
        this.rms = list;
    }
}
