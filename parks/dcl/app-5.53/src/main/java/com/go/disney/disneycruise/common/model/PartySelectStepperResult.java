package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.view.PartySelectView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartySelectStepperResult.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/common/model/PartySelectStepperResult;", "", "", "stepperValue", "Lcom/go/disney/disneycruise/common/view/PartySelectView;", "view", "<init>", "(ILcom/go/disney/disneycruise/common/view/PartySelectView;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getStepperValue", "Lcom/go/disney/disneycruise/common/view/PartySelectView;", "getView", "()Lcom/go/disney/disneycruise/common/view/PartySelectView;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PartySelectStepperResult {
    private final int stepperValue;
    private final PartySelectView view;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public PartySelectStepperResult(int i) {
        PartySelectView partySelectView = null;
        this(i, partySelectView, 2, partySelectView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartySelectStepperResult)) {
            return false;
        }
        PartySelectStepperResult partySelectStepperResult = (PartySelectStepperResult) other;
        return this.stepperValue == partySelectStepperResult.stepperValue && Intrinsics.areEqual(this.view, partySelectStepperResult.view);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.stepperValue) * 31;
        PartySelectView partySelectView = this.view;
        return iHashCode + (partySelectView == null ? 0 : partySelectView.hashCode());
    }

    public String toString() {
        return "PartySelectStepperResult(stepperValue=" + this.stepperValue + ", view=" + this.view + ')';
    }

    @JvmOverloads
    public PartySelectStepperResult(int i, PartySelectView partySelectView) {
        this.stepperValue = i;
        this.view = partySelectView;
    }

    public /* synthetic */ PartySelectStepperResult(int i, PartySelectView partySelectView, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : partySelectView);
    }

    public final int getStepperValue() {
        return this.stepperValue;
    }

    public final PartySelectView getView() {
        return this.view;
    }
}
