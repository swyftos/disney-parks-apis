package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.CommonPleaseNoteViewState;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonPleaseNoteRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u000bJ\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonPleaseNoteRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "Lcom/go/disney/disneycruise/common/model/CommonPleaseNoteViewState;", "commonPleaseNoteViewState", "", "markTitleAsHeadingForAccessibility", "<init>", "(Lcom/go/disney/disneycruise/common/model/CommonPleaseNoteViewState;Z)V", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/CommonPleaseNoteViewState;", "getCommonPleaseNoteViewState", "()Lcom/go/disney/disneycruise/common/model/CommonPleaseNoteViewState;", "setCommonPleaseNoteViewState", "(Lcom/go/disney/disneycruise/common/model/CommonPleaseNoteViewState;)V", "Z", "getMarkTitleAsHeadingForAccessibility", "()Z", "setMarkTitleAsHeadingForAccessibility", "(Z)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class CommonPleaseNoteRM implements RecyclerViewType, Serializable {
    private CommonPleaseNoteViewState commonPleaseNoteViewState;
    private boolean markTitleAsHeadingForAccessibility;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonPleaseNoteRM)) {
            return false;
        }
        CommonPleaseNoteRM commonPleaseNoteRM = (CommonPleaseNoteRM) other;
        return Intrinsics.areEqual(this.commonPleaseNoteViewState, commonPleaseNoteRM.commonPleaseNoteViewState) && this.markTitleAsHeadingForAccessibility == commonPleaseNoteRM.markTitleAsHeadingForAccessibility;
    }

    public int getViewType() {
        return 121;
    }

    public int hashCode() {
        return (this.commonPleaseNoteViewState.hashCode() * 31) + Boolean.hashCode(this.markTitleAsHeadingForAccessibility);
    }

    public String toString() {
        return "CommonPleaseNoteRM(commonPleaseNoteViewState=" + this.commonPleaseNoteViewState + ", markTitleAsHeadingForAccessibility=" + this.markTitleAsHeadingForAccessibility + ')';
    }

    public CommonPleaseNoteRM(CommonPleaseNoteViewState commonPleaseNoteViewState, boolean z) {
        Intrinsics.checkNotNullParameter(commonPleaseNoteViewState, "commonPleaseNoteViewState");
        this.commonPleaseNoteViewState = commonPleaseNoteViewState;
        this.markTitleAsHeadingForAccessibility = z;
    }

    public /* synthetic */ CommonPleaseNoteRM(CommonPleaseNoteViewState commonPleaseNoteViewState, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(commonPleaseNoteViewState, (i & 2) != 0 ? false : z);
    }

    public final CommonPleaseNoteViewState getCommonPleaseNoteViewState() {
        return this.commonPleaseNoteViewState;
    }

    public final boolean getMarkTitleAsHeadingForAccessibility() {
        return this.markTitleAsHeadingForAccessibility;
    }
}
