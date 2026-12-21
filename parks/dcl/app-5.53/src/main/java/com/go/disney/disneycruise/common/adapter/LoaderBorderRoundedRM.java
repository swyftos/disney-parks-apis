package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;

/* JADX INFO: compiled from: LoaderBorderRoundedRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\u0007J\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/LoaderBorderRoundedRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "accessibilityDescription", "<init>", "(I)V", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getAccessibilityDescription", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class LoaderBorderRoundedRM implements RecyclerViewType {
    private final int accessibilityDescription;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LoaderBorderRoundedRM) && this.accessibilityDescription == ((LoaderBorderRoundedRM) other).accessibilityDescription;
    }

    public int getViewType() {
        return 154;
    }

    public int hashCode() {
        return Integer.hashCode(this.accessibilityDescription);
    }

    public String toString() {
        return "LoaderBorderRoundedRM(accessibilityDescription=" + this.accessibilityDescription + ')';
    }

    public LoaderBorderRoundedRM(int i) {
        this.accessibilityDescription = i;
    }

    public final int getAccessibilityDescription() {
        return this.accessibilityDescription;
    }
}
