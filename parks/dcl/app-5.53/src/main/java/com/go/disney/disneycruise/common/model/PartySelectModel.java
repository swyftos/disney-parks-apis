package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartySelectModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u001dR$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0016\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010\u0019R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0016\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010\u0019¨\u0006+"}, d2 = {"Lcom/go/disney/disneycruise/common/model/PartySelectModel;", "Ljava/io/Serializable;", "", "label", "", "minimumValue", "maximumValue", "labelTextAppearance", "stepperValueTextAppearance", "stepUpCtaContentDescription", "stepDownCtaContentDescription", "<init>", "(Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLabel", "setLabel", "(Ljava/lang/String;)V", "I", "getMinimumValue", "setMinimumValue", "(I)V", "getMaximumValue", "setMaximumValue", "Ljava/lang/Integer;", "getLabelTextAppearance", "()Ljava/lang/Integer;", "setLabelTextAppearance", "(Ljava/lang/Integer;)V", "getStepperValueTextAppearance", "setStepperValueTextAppearance", "getStepUpCtaContentDescription", "setStepUpCtaContentDescription", "getStepDownCtaContentDescription", "setStepDownCtaContentDescription", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PartySelectModel implements Serializable {
    private String label;
    private Integer labelTextAppearance;
    private int maximumValue;
    private int minimumValue;
    private String stepDownCtaContentDescription;
    private String stepUpCtaContentDescription;
    private Integer stepperValueTextAppearance;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartySelectModel)) {
            return false;
        }
        PartySelectModel partySelectModel = (PartySelectModel) other;
        return Intrinsics.areEqual(this.label, partySelectModel.label) && this.minimumValue == partySelectModel.minimumValue && this.maximumValue == partySelectModel.maximumValue && Intrinsics.areEqual(this.labelTextAppearance, partySelectModel.labelTextAppearance) && Intrinsics.areEqual(this.stepperValueTextAppearance, partySelectModel.stepperValueTextAppearance) && Intrinsics.areEqual(this.stepUpCtaContentDescription, partySelectModel.stepUpCtaContentDescription) && Intrinsics.areEqual(this.stepDownCtaContentDescription, partySelectModel.stepDownCtaContentDescription);
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.minimumValue)) * 31) + Integer.hashCode(this.maximumValue)) * 31;
        Integer num = this.labelTextAppearance;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.stepperValueTextAppearance;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.stepUpCtaContentDescription;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.stepDownCtaContentDescription;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "PartySelectModel(label=" + this.label + ", minimumValue=" + this.minimumValue + ", maximumValue=" + this.maximumValue + ", labelTextAppearance=" + this.labelTextAppearance + ", stepperValueTextAppearance=" + this.stepperValueTextAppearance + ", stepUpCtaContentDescription=" + this.stepUpCtaContentDescription + ", stepDownCtaContentDescription=" + this.stepDownCtaContentDescription + ')';
    }

    public PartySelectModel(String str, int i, int i2, Integer num, Integer num2, String str2, String str3) {
        this.label = str;
        this.minimumValue = i;
        this.maximumValue = i2;
        this.labelTextAppearance = num;
        this.stepperValueTextAppearance = num2;
        this.stepUpCtaContentDescription = str2;
        this.stepDownCtaContentDescription = str3;
    }

    public /* synthetic */ PartySelectModel(String str, int i, int i2, Integer num, Integer num2, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, i, i2, (i3 & 8) != 0 ? null : num, (i3 & 16) != 0 ? null : num2, (i3 & 32) != 0 ? null : str2, (i3 & 64) != 0 ? null : str3);
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getMinimumValue() {
        return this.minimumValue;
    }

    public final int getMaximumValue() {
        return this.maximumValue;
    }

    public final Integer getLabelTextAppearance() {
        return this.labelTextAppearance;
    }

    public final Integer getStepperValueTextAppearance() {
        return this.stepperValueTextAppearance;
    }

    public final String getStepUpCtaContentDescription() {
        return this.stepUpCtaContentDescription;
    }

    public final String getStepDownCtaContentDescription() {
        return this.stepDownCtaContentDescription;
    }
}
