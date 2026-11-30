package com.go.disney.disneycruise.common.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualQueueCardViewState.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/go/disney/disneycruise/common/model/VirtualQueueUpcoming;", "Lcom/go/disney/disneycruise/common/model/VirtualQueueCardViewState;", "Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "cardHeaderModel", "cardBodyModel", "", "Lcom/go/disney/disneycruise/common/model/RoundedButtonViewState;", "cardButtons", "<init>", "(Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;Ljava/util/List;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "getCardHeaderModel", "()Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "setCardHeaderModel", "(Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;)V", "getCardBodyModel", "setCardBodyModel", "Ljava/util/List;", "getCardButtons", "()Ljava/util/List;", "setCardButtons", "(Ljava/util/List;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VirtualQueueUpcoming extends VirtualQueueCardViewState {
    private CardTitleSubtitleViewState cardBodyModel;
    private List<? extends RoundedButtonViewState> cardButtons;
    private CardTitleSubtitleViewState cardHeaderModel;

    public String toString() {
        return "VirtualQueueUpcoming(cardHeaderModel=" + this.cardHeaderModel + ", cardBodyModel=" + this.cardBodyModel + ", cardButtons=" + this.cardButtons + ')';
    }

    public final CardTitleSubtitleViewState getCardHeaderModel() {
        return this.cardHeaderModel;
    }

    public final CardTitleSubtitleViewState getCardBodyModel() {
        return this.cardBodyModel;
    }

    public final List<RoundedButtonViewState> getCardButtons() {
        return this.cardButtons;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VirtualQueueUpcoming(CardTitleSubtitleViewState cardHeaderModel, CardTitleSubtitleViewState cardBodyModel, List<? extends RoundedButtonViewState> cardButtons) {
        super(null);
        Intrinsics.checkNotNullParameter(cardHeaderModel, "cardHeaderModel");
        Intrinsics.checkNotNullParameter(cardBodyModel, "cardBodyModel");
        Intrinsics.checkNotNullParameter(cardButtons, "cardButtons");
        this.cardHeaderModel = cardHeaderModel;
        this.cardBodyModel = cardBodyModel;
        this.cardButtons = cardButtons;
    }

    public boolean equals(Object other) {
        return other instanceof VirtualQueueUpcoming;
    }

    public int hashCode() {
        return (((this.cardHeaderModel.hashCode() * 31) + this.cardBodyModel.hashCode()) * 31) + this.cardButtons.hashCode();
    }
}
