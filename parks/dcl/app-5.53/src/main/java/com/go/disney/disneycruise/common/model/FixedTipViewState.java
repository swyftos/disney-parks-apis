package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FixedTipViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0001)Bm\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u0007\u0010\u001f\"\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b%\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b&\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b'\u0010$R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b(\u0010\u0012R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u000e\u0010\u001f¨\u0006*"}, d2 = {"Lcom/go/disney/disneycruise/common/model/FixedTipViewState;", "Ljava/io/Serializable;", "", "fixedTipText", "", "fixedTipValue", "", "isSelected", "", "textAppearance", "selectedTextAppearance", "selectedStateBackgroundColor", "selectedStateIndicatorColor", "contentDescription", "isAccessibilityFocused", "<init>", "(Ljava/lang/String;DZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFixedTipText", "D", "getFixedTipValue", "()D", "Z", "()Z", "setSelected", "(Z)V", "Ljava/lang/Integer;", "getTextAppearance", "()Ljava/lang/Integer;", "getSelectedTextAppearance", "getSelectedStateBackgroundColor", "getSelectedStateIndicatorColor", "getContentDescription", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class FixedTipViewState implements Serializable {
    private final String contentDescription;
    private final String fixedTipText;
    private final double fixedTipValue;
    private final boolean isAccessibilityFocused;
    private boolean isSelected;
    private final Integer selectedStateBackgroundColor;
    private final Integer selectedStateIndicatorColor;
    private final Integer selectedTextAppearance;
    private final Integer textAppearance;
    public static final int $stable = 8;

    public FixedTipViewState() {
        this(null, FolioConstants.AMOUNT_ZERO, false, null, null, null, null, null, false, 511, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FixedTipViewState)) {
            return false;
        }
        FixedTipViewState fixedTipViewState = (FixedTipViewState) other;
        return Intrinsics.areEqual(this.fixedTipText, fixedTipViewState.fixedTipText) && Double.compare(this.fixedTipValue, fixedTipViewState.fixedTipValue) == 0 && this.isSelected == fixedTipViewState.isSelected && Intrinsics.areEqual(this.textAppearance, fixedTipViewState.textAppearance) && Intrinsics.areEqual(this.selectedTextAppearance, fixedTipViewState.selectedTextAppearance) && Intrinsics.areEqual(this.selectedStateBackgroundColor, fixedTipViewState.selectedStateBackgroundColor) && Intrinsics.areEqual(this.selectedStateIndicatorColor, fixedTipViewState.selectedStateIndicatorColor) && Intrinsics.areEqual(this.contentDescription, fixedTipViewState.contentDescription) && this.isAccessibilityFocused == fixedTipViewState.isAccessibilityFocused;
    }

    public int hashCode() {
        String str = this.fixedTipText;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + Double.hashCode(this.fixedTipValue)) * 31) + Boolean.hashCode(this.isSelected)) * 31;
        Integer num = this.textAppearance;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.selectedTextAppearance;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.selectedStateBackgroundColor;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.selectedStateIndicatorColor;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str2 = this.contentDescription;
        return ((iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isAccessibilityFocused);
    }

    public String toString() {
        return "FixedTipViewState(fixedTipText=" + this.fixedTipText + ", fixedTipValue=" + this.fixedTipValue + ", isSelected=" + this.isSelected + ", textAppearance=" + this.textAppearance + ", selectedTextAppearance=" + this.selectedTextAppearance + ", selectedStateBackgroundColor=" + this.selectedStateBackgroundColor + ", selectedStateIndicatorColor=" + this.selectedStateIndicatorColor + ", contentDescription=" + this.contentDescription + ", isAccessibilityFocused=" + this.isAccessibilityFocused + ')';
    }

    public FixedTipViewState(String str, double d, boolean z, Integer num, Integer num2, Integer num3, Integer num4, String str2, boolean z2) {
        this.fixedTipText = str;
        this.fixedTipValue = d;
        this.isSelected = z;
        this.textAppearance = num;
        this.selectedTextAppearance = num2;
        this.selectedStateBackgroundColor = num3;
        this.selectedStateIndicatorColor = num4;
        this.contentDescription = str2;
        this.isAccessibilityFocused = z2;
    }

    public /* synthetic */ FixedTipViewState(String str, double d, boolean z, Integer num, Integer num2, Integer num3, Integer num4, String str2, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? FolioConstants.AMOUNT_ZERO : d, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? null : num4, (i & 128) != 0 ? null : str2, (i & 256) != 0 ? false : z2);
    }

    public final String getFixedTipText() {
        return this.fixedTipText;
    }

    public final double getFixedTipValue() {
        return this.fixedTipValue;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final Integer getTextAppearance() {
        return this.textAppearance;
    }

    public final Integer getSelectedTextAppearance() {
        return this.selectedTextAppearance;
    }

    public final Integer getSelectedStateBackgroundColor() {
        return this.selectedStateBackgroundColor;
    }

    public final Integer getSelectedStateIndicatorColor() {
        return this.selectedStateIndicatorColor;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* JADX INFO: renamed from: isAccessibilityFocused, reason: from getter */
    public final boolean getIsAccessibilityFocused() {
        return this.isAccessibilityFocused;
    }
}
