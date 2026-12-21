package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.sdui.templates.Template451;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoundedCardWithCTARM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/RoundedCardWithCTARM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template451;", "template451", "<init>", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template451;)V", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template451;", "getTemplate451", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template451;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class RoundedCardWithCTARM implements RecyclerViewType {
    private final Template451 template451;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RoundedCardWithCTARM) && Intrinsics.areEqual(this.template451, ((RoundedCardWithCTARM) other).template451);
    }

    public int getViewType() {
        return 180;
    }

    public int hashCode() {
        Template451 template451 = this.template451;
        if (template451 == null) {
            return 0;
        }
        return template451.hashCode();
    }

    public String toString() {
        return "RoundedCardWithCTARM(template451=" + this.template451 + ')';
    }

    public RoundedCardWithCTARM(Template451 template451) {
        this.template451 = template451;
    }

    public final Template451 getTemplate451() {
        return this.template451;
    }
}
