package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualQueueCardViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/common/model/VirtualQueueLeaveQueueLoading;", "Lcom/go/disney/disneycruise/common/model/VirtualQueueCardViewState;", "Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "cardHeaderModel", "", "Lcom/go/disney/disneycruise/common/model/RoundedButtonViewState;", "cardButtons", "<init>", "(Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;Ljava/util/List;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "getCardHeaderModel", "()Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "setCardHeaderModel", "(Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;)V", "Ljava/util/List;", "getCardButtons", "()Ljava/util/List;", "setCardButtons", "(Ljava/util/List;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class VirtualQueueLeaveQueueLoading extends VirtualQueueCardViewState {
    private List<? extends RoundedButtonViewState> cardButtons;
    private CardTitleSubtitleViewState cardHeaderModel;

    public String toString() {
        return "VirtualQueueLeaveQueueLoading(cardHeaderModel=" + this.cardHeaderModel + ", cardButtons=" + this.cardButtons + ')';
    }

    public final CardTitleSubtitleViewState getCardHeaderModel() {
        return this.cardHeaderModel;
    }

    public final List<RoundedButtonViewState> getCardButtons() {
        return this.cardButtons;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VirtualQueueLeaveQueueLoading(CardTitleSubtitleViewState cardTitleSubtitleViewState, List<? extends RoundedButtonViewState> list) {
        super(null);
        Intrinsics.checkNotNullParameter(cardTitleSubtitleViewState, "cardHeaderModel");
        Intrinsics.checkNotNullParameter(list, "cardButtons");
        this.cardHeaderModel = cardTitleSubtitleViewState;
        this.cardButtons = list;
    }

    public boolean equals(Object other) {
        return other instanceof VirtualQueueLeaveQueueLoading;
    }

    public int hashCode() {
        return (this.cardHeaderModel.hashCode() * 31) + this.cardButtons.hashCode();
    }
}
