package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LabelViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B»\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\u0018\"\u0004\b!\u0010\"R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010%\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b,\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b-\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b.\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b/\u0010'R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010%\u001a\u0004\b0\u0010'\"\u0004\b1\u0010)R$\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010%\u001a\u0004\b2\u0010'\"\u0004\b3\u0010)R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b9\u0010\u0018\"\u0004\b:\u0010\"R$\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b;\u0010\u0018\"\u0004\b<\u0010\"R$\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010%\u001a\u0004\b=\u0010'\"\u0004\b>\u0010)R$\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010%\u001a\u0004\b?\u0010'\"\u0004\b@\u0010)¨\u0006A"}, d2 = {"Lcom/go/disney/disneycruise/common/model/LabelModel;", "Lcom/go/disney/disneycruise/common/model/LabelViewState;", "Ljava/io/Serializable;", "", "titleText", "amountText", "", "titleTextAppearance", "amountTextAppearance", "topMargin", "bottomMargin", "marginEnd", "marginStart", "transactionTitleViewId", "transactionAmountViewId", "", "splitViewForAccessibility", "amountTextContentDescription", "titleContentDescription", "lines", "gravity", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitleText", "setTitleText", "(Ljava/lang/String;)V", "getAmountText", "setAmountText", "Ljava/lang/Integer;", "getTitleTextAppearance", "()Ljava/lang/Integer;", "setTitleTextAppearance", "(Ljava/lang/Integer;)V", "getAmountTextAppearance", "setAmountTextAppearance", "getTopMargin", "getBottomMargin", "getMarginEnd", "getMarginStart", "getTransactionTitleViewId", "setTransactionTitleViewId", "getTransactionAmountViewId", "setTransactionAmountViewId", "Ljava/lang/Boolean;", "getSplitViewForAccessibility", "()Ljava/lang/Boolean;", "setSplitViewForAccessibility", "(Ljava/lang/Boolean;)V", "getAmountTextContentDescription", "setAmountTextContentDescription", "getTitleContentDescription", "setTitleContentDescription", "getLines", "setLines", "getGravity", "setGravity", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class LabelModel extends LabelViewState implements Serializable {
    private String amountText;
    private Integer amountTextAppearance;
    private String amountTextContentDescription;
    private final Integer bottomMargin;
    private Integer gravity;
    private Integer lines;
    private final Integer marginEnd;
    private final Integer marginStart;
    private Boolean splitViewForAccessibility;
    private String titleContentDescription;
    private String titleText;
    private Integer titleTextAppearance;
    private final Integer topMargin;
    private Integer transactionAmountViewId;
    private Integer transactionTitleViewId;

    public LabelModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LabelModel)) {
            return false;
        }
        LabelModel labelModel = (LabelModel) other;
        return Intrinsics.areEqual(this.titleText, labelModel.titleText) && Intrinsics.areEqual(this.amountText, labelModel.amountText) && Intrinsics.areEqual(this.titleTextAppearance, labelModel.titleTextAppearance) && Intrinsics.areEqual(this.amountTextAppearance, labelModel.amountTextAppearance) && Intrinsics.areEqual(this.topMargin, labelModel.topMargin) && Intrinsics.areEqual(this.bottomMargin, labelModel.bottomMargin) && Intrinsics.areEqual(this.marginEnd, labelModel.marginEnd) && Intrinsics.areEqual(this.marginStart, labelModel.marginStart) && Intrinsics.areEqual(this.transactionTitleViewId, labelModel.transactionTitleViewId) && Intrinsics.areEqual(this.transactionAmountViewId, labelModel.transactionAmountViewId) && Intrinsics.areEqual(this.splitViewForAccessibility, labelModel.splitViewForAccessibility) && Intrinsics.areEqual(this.amountTextContentDescription, labelModel.amountTextContentDescription) && Intrinsics.areEqual(this.titleContentDescription, labelModel.titleContentDescription) && Intrinsics.areEqual(this.lines, labelModel.lines) && Intrinsics.areEqual(this.gravity, labelModel.gravity);
    }

    public int hashCode() {
        String str = this.titleText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.amountText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.titleTextAppearance;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.amountTextAppearance;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.topMargin;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.bottomMargin;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.marginEnd;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.marginStart;
        int iHashCode8 = (iHashCode7 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.transactionTitleViewId;
        int iHashCode9 = (iHashCode8 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.transactionAmountViewId;
        int iHashCode10 = (iHashCode9 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Boolean bool = this.splitViewForAccessibility;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.amountTextContentDescription;
        int iHashCode12 = (iHashCode11 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.titleContentDescription;
        int iHashCode13 = (iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num9 = this.lines;
        int iHashCode14 = (iHashCode13 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.gravity;
        return iHashCode14 + (num10 != null ? num10.hashCode() : 0);
    }

    public String toString() {
        return "LabelModel(titleText=" + this.titleText + ", amountText=" + this.amountText + ", titleTextAppearance=" + this.titleTextAppearance + ", amountTextAppearance=" + this.amountTextAppearance + ", topMargin=" + this.topMargin + ", bottomMargin=" + this.bottomMargin + ", marginEnd=" + this.marginEnd + ", marginStart=" + this.marginStart + ", transactionTitleViewId=" + this.transactionTitleViewId + ", transactionAmountViewId=" + this.transactionAmountViewId + ", splitViewForAccessibility=" + this.splitViewForAccessibility + ", amountTextContentDescription=" + this.amountTextContentDescription + ", titleContentDescription=" + this.titleContentDescription + ", lines=" + this.lines + ", gravity=" + this.gravity + ')';
    }

    public /* synthetic */ LabelModel(String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Boolean bool, String str3, String str4, Integer num9, Integer num10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : num3, (i & 32) != 0 ? null : num4, (i & 64) != 0 ? null : num5, (i & 128) != 0 ? null : num6, (i & 256) != 0 ? null : num7, (i & 512) != 0 ? null : num8, (i & 1024) != 0 ? null : bool, (i & 2048) != 0 ? null : str3, (i & 4096) != 0 ? null : str4, (i & 8192) != 0 ? null : num9, (i & 16384) != 0 ? null : num10);
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public final String getAmountText() {
        return this.amountText;
    }

    public final Integer getTitleTextAppearance() {
        return this.titleTextAppearance;
    }

    public final Integer getAmountTextAppearance() {
        return this.amountTextAppearance;
    }

    public final Integer getTopMargin() {
        return this.topMargin;
    }

    public final Integer getBottomMargin() {
        return this.bottomMargin;
    }

    public final Integer getMarginEnd() {
        return this.marginEnd;
    }

    public final Integer getTransactionTitleViewId() {
        return this.transactionTitleViewId;
    }

    public final Integer getTransactionAmountViewId() {
        return this.transactionAmountViewId;
    }

    public final Boolean getSplitViewForAccessibility() {
        return this.splitViewForAccessibility;
    }

    public final String getAmountTextContentDescription() {
        return this.amountTextContentDescription;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public final Integer getLines() {
        return this.lines;
    }

    public final Integer getGravity() {
        return this.gravity;
    }

    public LabelModel(String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Boolean bool, String str3, String str4, Integer num9, Integer num10) {
        super(null);
        this.titleText = str;
        this.amountText = str2;
        this.titleTextAppearance = num;
        this.amountTextAppearance = num2;
        this.topMargin = num3;
        this.bottomMargin = num4;
        this.marginEnd = num5;
        this.marginStart = num6;
        this.transactionTitleViewId = num7;
        this.transactionAmountViewId = num8;
        this.splitViewForAccessibility = bool;
        this.amountTextContentDescription = str3;
        this.titleContentDescription = str4;
        this.lines = num9;
        this.gravity = num10;
    }
}
