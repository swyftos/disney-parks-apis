package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SeparatorRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/SeparatorRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "theme", "", "topPadding", "bottomPadding", "rightPadding", "leftPadding", "<init>", "(Ljava/lang/String;IIII)V", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTheme", "I", "getTopPadding", "getBottomPadding", "getRightPadding", "getLeftPadding", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class SeparatorRM implements RecyclerViewType {
    private final int bottomPadding;
    private final int leftPadding;
    private final int rightPadding;
    private final String theme;
    private final int topPadding;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeparatorRM)) {
            return false;
        }
        SeparatorRM separatorRM = (SeparatorRM) other;
        return Intrinsics.areEqual(this.theme, separatorRM.theme) && this.topPadding == separatorRM.topPadding && this.bottomPadding == separatorRM.bottomPadding && this.rightPadding == separatorRM.rightPadding && this.leftPadding == separatorRM.leftPadding;
    }

    public int getViewType() {
        return 170;
    }

    public int hashCode() {
        String str = this.theme;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.topPadding)) * 31) + Integer.hashCode(this.bottomPadding)) * 31) + Integer.hashCode(this.rightPadding)) * 31) + Integer.hashCode(this.leftPadding);
    }

    public String toString() {
        return "SeparatorRM(theme=" + this.theme + ", topPadding=" + this.topPadding + ", bottomPadding=" + this.bottomPadding + ", rightPadding=" + this.rightPadding + ", leftPadding=" + this.leftPadding + ')';
    }

    public SeparatorRM(String str, int i, int i2, int i3, int i4) {
        this.theme = str;
        this.topPadding = i;
        this.bottomPadding = i2;
        this.rightPadding = i3;
        this.leftPadding = i4;
    }

    public final String getTheme() {
        return this.theme;
    }

    public final int getTopPadding() {
        return this.topPadding;
    }

    public final int getBottomPadding() {
        return this.bottomPadding;
    }

    public final int getRightPadding() {
        return this.rightPadding;
    }

    public final int getLeftPadding() {
        return this.leftPadding;
    }
}
