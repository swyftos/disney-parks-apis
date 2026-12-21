package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.CardTitleSubtitleViewState;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardTitleSubtitleViewRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\tR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CardTitleSubtitleViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "cardTitleSubtitleViewState", "<init>", "(Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;)V", "", "getViewType", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "getCardTitleSubtitleViewState", "()Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "setCardTitleSubtitleViewState", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CardTitleSubtitleViewRM implements RecyclerViewType, Serializable {
    private CardTitleSubtitleViewState cardTitleSubtitleViewState;

    public int getViewType() {
        return 117;
    }

    public CardTitleSubtitleViewRM(CardTitleSubtitleViewState cardTitleSubtitleViewState) {
        Intrinsics.checkNotNullParameter(cardTitleSubtitleViewState, "cardTitleSubtitleViewState");
        this.cardTitleSubtitleViewState = cardTitleSubtitleViewState;
    }

    public final CardTitleSubtitleViewState getCardTitleSubtitleViewState() {
        return this.cardTitleSubtitleViewState;
    }

    public boolean equals(Object other) {
        if (other instanceof CardTitleSubtitleViewRM) {
            return ((CardTitleSubtitleViewRM) other).getViewType() == getViewType();
        }
        return super.equals(other);
    }

    public int hashCode() {
        return this.cardTitleSubtitleViewState.hashCode();
    }
}
