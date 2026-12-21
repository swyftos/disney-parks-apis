package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MoreInfoViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/common/model/MoreInfoItem;", "Lcom/go/disney/disneycruise/common/model/MoreInfoViewState;", "Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "titleSubtitleViewState", "Lcom/go/disney/disneycruise/common/model/CommonPleaseNoteViewState;", "commonPleaseNoteViewState", "<init>", "(Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;Lcom/go/disney/disneycruise/common/model/CommonPleaseNoteViewState;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "getTitleSubtitleViewState", "()Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "setTitleSubtitleViewState", "(Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;)V", "Lcom/go/disney/disneycruise/common/model/CommonPleaseNoteViewState;", "getCommonPleaseNoteViewState", "()Lcom/go/disney/disneycruise/common/model/CommonPleaseNoteViewState;", "setCommonPleaseNoteViewState", "(Lcom/go/disney/disneycruise/common/model/CommonPleaseNoteViewState;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MoreInfoItem extends MoreInfoViewState {
    private CommonPleaseNoteViewState commonPleaseNoteViewState;
    private CardTitleSubtitleViewState titleSubtitleViewState;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MoreInfoItem)) {
            return false;
        }
        MoreInfoItem moreInfoItem = (MoreInfoItem) other;
        return Intrinsics.areEqual(this.titleSubtitleViewState, moreInfoItem.titleSubtitleViewState) && Intrinsics.areEqual(this.commonPleaseNoteViewState, moreInfoItem.commonPleaseNoteViewState);
    }

    public int hashCode() {
        CardTitleSubtitleViewState cardTitleSubtitleViewState = this.titleSubtitleViewState;
        int iHashCode = (cardTitleSubtitleViewState == null ? 0 : cardTitleSubtitleViewState.hashCode()) * 31;
        CommonPleaseNoteViewState commonPleaseNoteViewState = this.commonPleaseNoteViewState;
        return iHashCode + (commonPleaseNoteViewState != null ? commonPleaseNoteViewState.hashCode() : 0);
    }

    public String toString() {
        return "MoreInfoItem(titleSubtitleViewState=" + this.titleSubtitleViewState + ", commonPleaseNoteViewState=" + this.commonPleaseNoteViewState + ')';
    }

    public final CardTitleSubtitleViewState getTitleSubtitleViewState() {
        return this.titleSubtitleViewState;
    }

    public final CommonPleaseNoteViewState getCommonPleaseNoteViewState() {
        return this.commonPleaseNoteViewState;
    }

    public MoreInfoItem(CardTitleSubtitleViewState cardTitleSubtitleViewState, CommonPleaseNoteViewState commonPleaseNoteViewState) {
        super(null);
        this.titleSubtitleViewState = cardTitleSubtitleViewState;
        this.commonPleaseNoteViewState = commonPleaseNoteViewState;
    }
}
