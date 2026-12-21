package com.go.disney.disneycruise.onboard.folio.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.TipSelectorIndex;
import com.go.disney.disneycruise.onboard.model.folio.AdditionalGratuity;
import com.go.disney.disneycruise.onboard.model.folio.AutoGratuity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GratuityHalfStackContentData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b+\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010'J\t\u00104\u001a\u00020\u000bHÆ\u0003Jh\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u00020\u000b2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\tHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\"\"\u0004\b%\u0010$R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u000f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\"\"\u0004\b,\u0010$¨\u0006<"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/model/GratuityHalfStackContentData;", "", "autoGratuity", "Lcom/go/disney/disneycruise/onboard/model/folio/AutoGratuity;", "additionalGratuity", "Lcom/go/disney/disneycruise/onboard/model/folio/AdditionalGratuity;", "selectedTipIndex", "Lcom/go/disney/disneycruise/common/model/TipSelectorIndex;", "otherAmountText", "", "isOtherAmountFocused", "", "isOtherAmountConfirmed", "totalCharge", "", "enabledAccessibilityFocusForFixedTipAmount", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/folio/AutoGratuity;Lcom/go/disney/disneycruise/onboard/model/folio/AdditionalGratuity;Lcom/go/disney/disneycruise/common/model/TipSelectorIndex;Ljava/lang/String;ZZLjava/lang/Double;Z)V", "getAutoGratuity", "()Lcom/go/disney/disneycruise/onboard/model/folio/AutoGratuity;", "setAutoGratuity", "(Lcom/go/disney/disneycruise/onboard/model/folio/AutoGratuity;)V", "getAdditionalGratuity", "()Lcom/go/disney/disneycruise/onboard/model/folio/AdditionalGratuity;", "setAdditionalGratuity", "(Lcom/go/disney/disneycruise/onboard/model/folio/AdditionalGratuity;)V", "getSelectedTipIndex", "()Lcom/go/disney/disneycruise/common/model/TipSelectorIndex;", "setSelectedTipIndex", "(Lcom/go/disney/disneycruise/common/model/TipSelectorIndex;)V", "getOtherAmountText", "()Ljava/lang/String;", "setOtherAmountText", "(Ljava/lang/String;)V", "()Z", "setOtherAmountFocused", "(Z)V", "setOtherAmountConfirmed", "getTotalCharge", "()Ljava/lang/Double;", "setTotalCharge", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getEnabledAccessibilityFocusForFixedTipAmount", "setEnabledAccessibilityFocusForFixedTipAmount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/go/disney/disneycruise/onboard/model/folio/AutoGratuity;Lcom/go/disney/disneycruise/onboard/model/folio/AdditionalGratuity;Lcom/go/disney/disneycruise/common/model/TipSelectorIndex;Ljava/lang/String;ZZLjava/lang/Double;Z)Lcom/go/disney/disneycruise/onboard/folio/data/model/GratuityHalfStackContentData;", "equals", "other", "hashCode", "", "toString", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GratuityHalfStackContentData {
    private AdditionalGratuity additionalGratuity;
    private AutoGratuity autoGratuity;
    private boolean enabledAccessibilityFocusForFixedTipAmount;
    private boolean isOtherAmountConfirmed;
    private boolean isOtherAmountFocused;
    private String otherAmountText;
    private TipSelectorIndex selectedTipIndex;
    private Double totalCharge;

    public static /* synthetic */ GratuityHalfStackContentData copy$default(GratuityHalfStackContentData gratuityHalfStackContentData, AutoGratuity autoGratuity, AdditionalGratuity additionalGratuity, TipSelectorIndex tipSelectorIndex, String str, boolean z, boolean z2, Double d, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            autoGratuity = gratuityHalfStackContentData.autoGratuity;
        }
        if ((i & 2) != 0) {
            additionalGratuity = gratuityHalfStackContentData.additionalGratuity;
        }
        if ((i & 4) != 0) {
            tipSelectorIndex = gratuityHalfStackContentData.selectedTipIndex;
        }
        if ((i & 8) != 0) {
            str = gratuityHalfStackContentData.otherAmountText;
        }
        if ((i & 16) != 0) {
            z = gratuityHalfStackContentData.isOtherAmountFocused;
        }
        if ((i & 32) != 0) {
            z2 = gratuityHalfStackContentData.isOtherAmountConfirmed;
        }
        if ((i & 64) != 0) {
            d = gratuityHalfStackContentData.totalCharge;
        }
        if ((i & 128) != 0) {
            z3 = gratuityHalfStackContentData.enabledAccessibilityFocusForFixedTipAmount;
        }
        Double d2 = d;
        boolean z4 = z3;
        boolean z5 = z;
        boolean z6 = z2;
        return gratuityHalfStackContentData.copy(autoGratuity, additionalGratuity, tipSelectorIndex, str, z5, z6, d2, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AutoGratuity getAutoGratuity() {
        return this.autoGratuity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AdditionalGratuity getAdditionalGratuity() {
        return this.additionalGratuity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TipSelectorIndex getSelectedTipIndex() {
        return this.selectedTipIndex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOtherAmountText() {
        return this.otherAmountText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsOtherAmountFocused() {
        return this.isOtherAmountFocused;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsOtherAmountConfirmed() {
        return this.isOtherAmountConfirmed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getTotalCharge() {
        return this.totalCharge;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getEnabledAccessibilityFocusForFixedTipAmount() {
        return this.enabledAccessibilityFocusForFixedTipAmount;
    }

    public final GratuityHalfStackContentData copy(AutoGratuity autoGratuity, AdditionalGratuity additionalGratuity, TipSelectorIndex selectedTipIndex, String otherAmountText, boolean isOtherAmountFocused, boolean isOtherAmountConfirmed, Double totalCharge, boolean enabledAccessibilityFocusForFixedTipAmount) {
        return new GratuityHalfStackContentData(autoGratuity, additionalGratuity, selectedTipIndex, otherAmountText, isOtherAmountFocused, isOtherAmountConfirmed, totalCharge, enabledAccessibilityFocusForFixedTipAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GratuityHalfStackContentData)) {
            return false;
        }
        GratuityHalfStackContentData gratuityHalfStackContentData = (GratuityHalfStackContentData) other;
        return Intrinsics.areEqual(this.autoGratuity, gratuityHalfStackContentData.autoGratuity) && Intrinsics.areEqual(this.additionalGratuity, gratuityHalfStackContentData.additionalGratuity) && Intrinsics.areEqual(this.selectedTipIndex, gratuityHalfStackContentData.selectedTipIndex) && Intrinsics.areEqual(this.otherAmountText, gratuityHalfStackContentData.otherAmountText) && this.isOtherAmountFocused == gratuityHalfStackContentData.isOtherAmountFocused && this.isOtherAmountConfirmed == gratuityHalfStackContentData.isOtherAmountConfirmed && Intrinsics.areEqual(this.totalCharge, gratuityHalfStackContentData.totalCharge) && this.enabledAccessibilityFocusForFixedTipAmount == gratuityHalfStackContentData.enabledAccessibilityFocusForFixedTipAmount;
    }

    public int hashCode() {
        AutoGratuity autoGratuity = this.autoGratuity;
        int iHashCode = (autoGratuity == null ? 0 : autoGratuity.hashCode()) * 31;
        AdditionalGratuity additionalGratuity = this.additionalGratuity;
        int iHashCode2 = (iHashCode + (additionalGratuity == null ? 0 : additionalGratuity.hashCode())) * 31;
        TipSelectorIndex tipSelectorIndex = this.selectedTipIndex;
        int iHashCode3 = (iHashCode2 + (tipSelectorIndex == null ? 0 : tipSelectorIndex.hashCode())) * 31;
        String str = this.otherAmountText;
        int iHashCode4 = (((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isOtherAmountFocused)) * 31) + Boolean.hashCode(this.isOtherAmountConfirmed)) * 31;
        Double d = this.totalCharge;
        return ((iHashCode4 + (d != null ? d.hashCode() : 0)) * 31) + Boolean.hashCode(this.enabledAccessibilityFocusForFixedTipAmount);
    }

    public String toString() {
        return "GratuityHalfStackContentData(autoGratuity=" + this.autoGratuity + ", additionalGratuity=" + this.additionalGratuity + ", selectedTipIndex=" + this.selectedTipIndex + ", otherAmountText=" + this.otherAmountText + ", isOtherAmountFocused=" + this.isOtherAmountFocused + ", isOtherAmountConfirmed=" + this.isOtherAmountConfirmed + ", totalCharge=" + this.totalCharge + ", enabledAccessibilityFocusForFixedTipAmount=" + this.enabledAccessibilityFocusForFixedTipAmount + ")";
    }

    public GratuityHalfStackContentData(AutoGratuity autoGratuity, AdditionalGratuity additionalGratuity, TipSelectorIndex tipSelectorIndex, String str, boolean z, boolean z2, Double d, boolean z3) {
        this.autoGratuity = autoGratuity;
        this.additionalGratuity = additionalGratuity;
        this.selectedTipIndex = tipSelectorIndex;
        this.otherAmountText = str;
        this.isOtherAmountFocused = z;
        this.isOtherAmountConfirmed = z2;
        this.totalCharge = d;
        this.enabledAccessibilityFocusForFixedTipAmount = z3;
    }

    public /* synthetic */ GratuityHalfStackContentData(AutoGratuity autoGratuity, AdditionalGratuity additionalGratuity, TipSelectorIndex tipSelectorIndex, String str, boolean z, boolean z2, Double d, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(autoGratuity, additionalGratuity, (i & 4) != 0 ? null : tipSelectorIndex, (i & 8) != 0 ? null : str, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2, d, (i & 128) != 0 ? false : z3);
    }

    public final AutoGratuity getAutoGratuity() {
        return this.autoGratuity;
    }

    public final void setAutoGratuity(AutoGratuity autoGratuity) {
        this.autoGratuity = autoGratuity;
    }

    public final AdditionalGratuity getAdditionalGratuity() {
        return this.additionalGratuity;
    }

    public final void setAdditionalGratuity(AdditionalGratuity additionalGratuity) {
        this.additionalGratuity = additionalGratuity;
    }

    public final TipSelectorIndex getSelectedTipIndex() {
        return this.selectedTipIndex;
    }

    public final void setSelectedTipIndex(TipSelectorIndex tipSelectorIndex) {
        this.selectedTipIndex = tipSelectorIndex;
    }

    public final String getOtherAmountText() {
        return this.otherAmountText;
    }

    public final void setOtherAmountText(String str) {
        this.otherAmountText = str;
    }

    public final boolean isOtherAmountFocused() {
        return this.isOtherAmountFocused;
    }

    public final void setOtherAmountFocused(boolean z) {
        this.isOtherAmountFocused = z;
    }

    public final boolean isOtherAmountConfirmed() {
        return this.isOtherAmountConfirmed;
    }

    public final void setOtherAmountConfirmed(boolean z) {
        this.isOtherAmountConfirmed = z;
    }

    public final Double getTotalCharge() {
        return this.totalCharge;
    }

    public final void setTotalCharge(Double d) {
        this.totalCharge = d;
    }

    public final boolean getEnabledAccessibilityFocusForFixedTipAmount() {
        return this.enabledAccessibilityFocusForFixedTipAmount;
    }

    public final void setEnabledAccessibilityFocusForFixedTipAmount(boolean z) {
        this.enabledAccessibilityFocusForFixedTipAmount = z;
    }
}
