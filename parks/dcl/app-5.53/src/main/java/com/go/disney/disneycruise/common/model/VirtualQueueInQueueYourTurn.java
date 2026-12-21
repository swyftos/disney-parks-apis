package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualQueueCardViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/common/model/VirtualQueueInQueueYourTurn;", "Lcom/go/disney/disneycruise/common/model/VirtualQueueCardViewState;", "Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "cardHeaderModel", "Lcom/go/disney/disneycruise/common/model/CardCounterViewState;", "cardCounterModel", "", "Lcom/go/disney/disneycruise/common/model/RoundedButtonViewState;", "cardButtons", "<init>", "(Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;Lcom/go/disney/disneycruise/common/model/CardCounterViewState;Ljava/util/List;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "getCardHeaderModel", "()Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "setCardHeaderModel", "(Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;)V", "Lcom/go/disney/disneycruise/common/model/CardCounterViewState;", "getCardCounterModel", "()Lcom/go/disney/disneycruise/common/model/CardCounterViewState;", "setCardCounterModel", "(Lcom/go/disney/disneycruise/common/model/CardCounterViewState;)V", "Ljava/util/List;", "getCardButtons", "()Ljava/util/List;", "setCardButtons", "(Ljava/util/List;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class VirtualQueueInQueueYourTurn extends VirtualQueueCardViewState {
    private List<? extends RoundedButtonViewState> cardButtons;
    private CardCounterViewState cardCounterModel;
    private CardTitleSubtitleViewState cardHeaderModel;

    public String toString() {
        return "VirtualQueueInQueueYourTurn(cardHeaderModel=" + this.cardHeaderModel + ", cardCounterModel=" + this.cardCounterModel + ", cardButtons=" + this.cardButtons + ')';
    }

    public final CardTitleSubtitleViewState getCardHeaderModel() {
        return this.cardHeaderModel;
    }

    public final CardCounterViewState getCardCounterModel() {
        return this.cardCounterModel;
    }

    public final List<RoundedButtonViewState> getCardButtons() {
        return this.cardButtons;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VirtualQueueInQueueYourTurn(CardTitleSubtitleViewState cardTitleSubtitleViewState, CardCounterViewState cardCounterViewState, List<? extends RoundedButtonViewState> list) {
        super(null);
        Intrinsics.checkNotNullParameter(cardTitleSubtitleViewState, "cardHeaderModel");
        Intrinsics.checkNotNullParameter(cardCounterViewState, "cardCounterModel");
        Intrinsics.checkNotNullParameter(list, "cardButtons");
        this.cardHeaderModel = cardTitleSubtitleViewState;
        this.cardCounterModel = cardCounterViewState;
        this.cardButtons = list;
    }

    public boolean equals(Object other) {
        return other instanceof VirtualQueueInQueueYourTurn;
    }

    public int hashCode() {
        return (((this.cardHeaderModel.hashCode() * 31) + this.cardCounterModel.hashCode()) * 31) + this.cardButtons.hashCode();
    }
}
