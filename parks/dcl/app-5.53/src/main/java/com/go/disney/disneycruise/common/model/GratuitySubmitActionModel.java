package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GratuitySubmitActionModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/common/model/GratuitySubmitActionModel;", "Ljava/io/Serializable;", "Lcom/go/disney/disneycruise/common/model/TipSelectorActionModel;", "tipSelectorAction", "<init>", "(Lcom/go/disney/disneycruise/common/model/TipSelectorActionModel;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/TipSelectorActionModel;", "getTipSelectorAction", "()Lcom/go/disney/disneycruise/common/model/TipSelectorActionModel;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GratuitySubmitActionModel implements Serializable {
    private final TipSelectorActionModel tipSelectorAction;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GratuitySubmitActionModel) && Intrinsics.areEqual(this.tipSelectorAction, ((GratuitySubmitActionModel) other).tipSelectorAction);
    }

    public int hashCode() {
        return this.tipSelectorAction.hashCode();
    }

    public String toString() {
        return "GratuitySubmitActionModel(tipSelectorAction=" + this.tipSelectorAction + ')';
    }

    public GratuitySubmitActionModel(TipSelectorActionModel tipSelectorActionModel) {
        Intrinsics.checkNotNullParameter(tipSelectorActionModel, "tipSelectorAction");
        this.tipSelectorAction = tipSelectorActionModel;
    }

    public final TipSelectorActionModel getTipSelectorAction() {
        return this.tipSelectorAction;
    }
}
