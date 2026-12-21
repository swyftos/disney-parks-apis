package com.go.disney.disneycruise.common.model;

import com.disney.wdpro.R;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextButtonState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0003\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u001eR\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u001eR\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u001e¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/common/model/TextButtonWithTextAppearance;", "Lcom/go/disney/disneycruise/common/model/TextButtonState;", "", "textViewId", "textAppearance", "marginStart", "marginEnd", "topMargin", "bottomMargin", "<init>", "(ILjava/lang/Integer;IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getTextViewId", "Ljava/lang/Integer;", "getTextAppearance", "()Ljava/lang/Integer;", "setTextAppearance", "(Ljava/lang/Integer;)V", "getMarginStart", "setMarginStart", "(I)V", "getMarginEnd", "setMarginEnd", "getTopMargin", "setTopMargin", "getBottomMargin", "setBottomMargin", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class TextButtonWithTextAppearance extends TextButtonState {
    private int bottomMargin;
    private int marginEnd;
    private int marginStart;
    private Integer textAppearance;
    private final int textViewId;
    private int topMargin;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextButtonWithTextAppearance)) {
            return false;
        }
        TextButtonWithTextAppearance textButtonWithTextAppearance = (TextButtonWithTextAppearance) other;
        return this.textViewId == textButtonWithTextAppearance.textViewId && Intrinsics.areEqual(this.textAppearance, textButtonWithTextAppearance.textAppearance) && this.marginStart == textButtonWithTextAppearance.marginStart && this.marginEnd == textButtonWithTextAppearance.marginEnd && this.topMargin == textButtonWithTextAppearance.topMargin && this.bottomMargin == textButtonWithTextAppearance.bottomMargin;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.textViewId) * 31;
        Integer num = this.textAppearance;
        return ((((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.marginStart)) * 31) + Integer.hashCode(this.marginEnd)) * 31) + Integer.hashCode(this.topMargin)) * 31) + Integer.hashCode(this.bottomMargin);
    }

    public String toString() {
        return "TextButtonWithTextAppearance(textViewId=" + this.textViewId + ", textAppearance=" + this.textAppearance + ", marginStart=" + this.marginStart + ", marginEnd=" + this.marginEnd + ", topMargin=" + this.topMargin + ", bottomMargin=" + this.bottomMargin + ')';
    }

    public final int getTextViewId() {
        return this.textViewId;
    }

    public final Integer getTextAppearance() {
        return this.textAppearance;
    }

    public /* synthetic */ TextButtonWithTextAppearance(int i, Integer num, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i6 & 2) != 0 ? null : num, (i6 & 4) != 0 ? R.dimen.zero_dimen : i2, (i6 & 8) != 0 ? R.dimen.zero_dimen : i3, (i6 & 16) != 0 ? R.dimen.zero_dimen : i4, (i6 & 32) != 0 ? R.dimen.zero_dimen : i5);
    }

    public final int getMarginStart() {
        return this.marginStart;
    }

    public final int getMarginEnd() {
        return this.marginEnd;
    }

    public final int getTopMargin() {
        return this.topMargin;
    }

    public final int getBottomMargin() {
        return this.bottomMargin;
    }

    public TextButtonWithTextAppearance(int i, Integer num, int i2, int i3, int i4, int i5) {
        super(null);
        this.textViewId = i;
        this.textAppearance = num;
        this.marginStart = i2;
        this.marginEnd = i3;
        this.topMargin = i4;
        this.bottomMargin = i5;
    }
}
