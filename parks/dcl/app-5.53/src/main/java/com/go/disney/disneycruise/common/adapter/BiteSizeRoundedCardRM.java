package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.sdui.templates.Template452;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BiteSizeRoundedCardRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\tJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0006¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/BiteSizeRoundedCardRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template452;", "template452", "<init>", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template452;)V", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template452;", "getTemplate452", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template452;", "setTemplate452", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class BiteSizeRoundedCardRM implements RecyclerViewType, Serializable {
    private Template452 template452;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BiteSizeRoundedCardRM) && Intrinsics.areEqual(this.template452, ((BiteSizeRoundedCardRM) other).template452);
    }

    public int getViewType() {
        return 187;
    }

    public int hashCode() {
        return this.template452.hashCode();
    }

    public String toString() {
        return "BiteSizeRoundedCardRM(template452=" + this.template452 + ')';
    }

    public BiteSizeRoundedCardRM(Template452 template452) {
        Intrinsics.checkNotNullParameter(template452, "template452");
        this.template452 = template452;
    }

    public final Template452 getTemplate452() {
        return this.template452;
    }
}
