package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardCounterViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u001dR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010 \u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010)\u001a\u0004\b\u000b\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/go/disney/disneycruise/common/model/CardCounterModel;", "Lcom/go/disney/disneycruise/common/model/CardCounterViewState;", "", "position", "", "message", "info", "messageTextAppearance", "infoTextAppearance", "background", "", "isEmojiVisible", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getPosition", "setPosition", "(I)V", "Ljava/lang/String;", "getMessage", "setMessage", "(Ljava/lang/String;)V", "getInfo", "setInfo", "Ljava/lang/Integer;", "getMessageTextAppearance", "()Ljava/lang/Integer;", "setMessageTextAppearance", "(Ljava/lang/Integer;)V", "getInfoTextAppearance", "setInfoTextAppearance", "getBackground", "setBackground", "Z", "()Z", "setEmojiVisible", "(Z)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class CardCounterModel extends CardCounterViewState {
    private Integer background;
    private String info;
    private Integer infoTextAppearance;
    private boolean isEmojiVisible;
    private String message;
    private Integer messageTextAppearance;
    private int position;

    public CardCounterModel() {
        this(0, null, null, null, null, null, false, 127, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardCounterModel)) {
            return false;
        }
        CardCounterModel cardCounterModel = (CardCounterModel) other;
        return this.position == cardCounterModel.position && Intrinsics.areEqual(this.message, cardCounterModel.message) && Intrinsics.areEqual(this.info, cardCounterModel.info) && Intrinsics.areEqual(this.messageTextAppearance, cardCounterModel.messageTextAppearance) && Intrinsics.areEqual(this.infoTextAppearance, cardCounterModel.infoTextAppearance) && Intrinsics.areEqual(this.background, cardCounterModel.background) && this.isEmojiVisible == cardCounterModel.isEmojiVisible;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.position) * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.info;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.messageTextAppearance;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.infoTextAppearance;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.background;
        return ((iHashCode5 + (num3 != null ? num3.hashCode() : 0)) * 31) + Boolean.hashCode(this.isEmojiVisible);
    }

    public String toString() {
        return "CardCounterModel(position=" + this.position + ", message=" + this.message + ", info=" + this.info + ", messageTextAppearance=" + this.messageTextAppearance + ", infoTextAppearance=" + this.infoTextAppearance + ", background=" + this.background + ", isEmojiVisible=" + this.isEmojiVisible + ')';
    }

    public /* synthetic */ CardCounterModel(int i, String str, String str2, Integer num, Integer num2, Integer num3, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : num2, (i2 & 32) != 0 ? null : num3, (i2 & 64) != 0 ? false : z);
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getInfo() {
        return this.info;
    }

    public final Integer getMessageTextAppearance() {
        return this.messageTextAppearance;
    }

    public final Integer getInfoTextAppearance() {
        return this.infoTextAppearance;
    }

    public final Integer getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: isEmojiVisible, reason: from getter */
    public final boolean getIsEmojiVisible() {
        return this.isEmojiVisible;
    }

    public CardCounterModel(int i, String str, String str2, Integer num, Integer num2, Integer num3, boolean z) {
        super(null);
        this.position = i;
        this.message = str;
        this.info = str2;
        this.messageTextAppearance = num;
        this.infoTextAppearance = num2;
        this.background = num3;
        this.isEmojiVisible = z;
    }
}
