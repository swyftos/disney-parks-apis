package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccordionListViewRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\nJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/AccordionListViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "", "Lcom/go/disney/disneycruise/common/adapter/AccordionViewRM;", "accordionViewRMs", "<init>", "(Ljava/util/List;)V", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getAccordionViewRMs", "()Ljava/util/List;", "setAccordionViewRMs", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class AccordionListViewRM implements RecyclerViewType, Serializable {
    private List<AccordionViewRM> accordionViewRMs;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AccordionListViewRM) && Intrinsics.areEqual(this.accordionViewRMs, ((AccordionListViewRM) other).accordionViewRMs);
    }

    public int getViewType() {
        return 159;
    }

    public int hashCode() {
        return this.accordionViewRMs.hashCode();
    }

    public String toString() {
        return "AccordionListViewRM(accordionViewRMs=" + this.accordionViewRMs + ')';
    }

    public AccordionListViewRM(List<AccordionViewRM> list) {
        Intrinsics.checkNotNullParameter(list, "accordionViewRMs");
        this.accordionViewRMs = list;
    }

    public final List<AccordionViewRM> getAccordionViewRMs() {
        return this.accordionViewRMs;
    }
}
