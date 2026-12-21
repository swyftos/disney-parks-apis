package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GratuityHalfStackButtonsLayoutViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0003\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0004\u0010\u0012\"\u0004\b\u0015\u0010\u0014R$\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/common/model/GratuityHalfStackButtonsLayoutViewState;", "", "", "isButtonsVisible", "isPrimaryButtonEnabled", "primaryButtonActionData", "<init>", "(ZZLjava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "()Z", "setButtonsVisible", "(Z)V", "setPrimaryButtonEnabled", "Ljava/lang/Object;", "getPrimaryButtonActionData", "()Ljava/lang/Object;", "setPrimaryButtonActionData", "(Ljava/lang/Object;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GratuityHalfStackButtonsLayoutViewState {
    private boolean isButtonsVisible;
    private boolean isPrimaryButtonEnabled;
    private Object primaryButtonActionData;

    public GratuityHalfStackButtonsLayoutViewState() {
        this(false, false, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GratuityHalfStackButtonsLayoutViewState)) {
            return false;
        }
        GratuityHalfStackButtonsLayoutViewState gratuityHalfStackButtonsLayoutViewState = (GratuityHalfStackButtonsLayoutViewState) other;
        return this.isButtonsVisible == gratuityHalfStackButtonsLayoutViewState.isButtonsVisible && this.isPrimaryButtonEnabled == gratuityHalfStackButtonsLayoutViewState.isPrimaryButtonEnabled && Intrinsics.areEqual(this.primaryButtonActionData, gratuityHalfStackButtonsLayoutViewState.primaryButtonActionData);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isButtonsVisible) * 31) + Boolean.hashCode(this.isPrimaryButtonEnabled)) * 31;
        Object obj = this.primaryButtonActionData;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "GratuityHalfStackButtonsLayoutViewState(isButtonsVisible=" + this.isButtonsVisible + ", isPrimaryButtonEnabled=" + this.isPrimaryButtonEnabled + ", primaryButtonActionData=" + this.primaryButtonActionData + ')';
    }

    public GratuityHalfStackButtonsLayoutViewState(boolean z, boolean z2, Object obj) {
        this.isButtonsVisible = z;
        this.isPrimaryButtonEnabled = z2;
        this.primaryButtonActionData = obj;
    }

    public /* synthetic */ GratuityHalfStackButtonsLayoutViewState(boolean z, boolean z2, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? null : obj);
    }
}
