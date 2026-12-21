package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonHorizontalSeparatorDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\tJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonHorizontalSeparatorRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "backgroundColor", "", "colorRes", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBackgroundColor", "Ljava/lang/Integer;", "getColorRes", "()Ljava/lang/Integer;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class CommonHorizontalSeparatorRM implements RecyclerViewType {
    private final String backgroundColor;
    private final Integer colorRes;

    /* JADX WARN: Multi-variable type inference failed */
    public CommonHorizontalSeparatorRM() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonHorizontalSeparatorRM)) {
            return false;
        }
        CommonHorizontalSeparatorRM commonHorizontalSeparatorRM = (CommonHorizontalSeparatorRM) other;
        return Intrinsics.areEqual(this.backgroundColor, commonHorizontalSeparatorRM.backgroundColor) && Intrinsics.areEqual(this.colorRes, commonHorizontalSeparatorRM.colorRes);
    }

    public int getViewType() {
        return 156;
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.colorRes;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "CommonHorizontalSeparatorRM(backgroundColor=" + this.backgroundColor + ", colorRes=" + this.colorRes + ')';
    }

    public CommonHorizontalSeparatorRM(String str, Integer num) {
        this.backgroundColor = str;
        this.colorRes = num;
    }

    public /* synthetic */ CommonHorizontalSeparatorRM(String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Integer getColorRes() {
        return this.colorRes;
    }
}
