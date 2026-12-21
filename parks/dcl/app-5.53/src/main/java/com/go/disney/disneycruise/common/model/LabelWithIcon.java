package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LabelWithIconViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\u0015R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0016\u0010\n\"\u0004\b\u0017\u0010\u0015R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/common/model/LabelWithIcon;", "Lcom/go/disney/disneycruise/common/model/LabelWithIconViewState;", "", "iconText", "labelText", "", "labelTextAppearance", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIconText", "setIconText", "(Ljava/lang/String;)V", "getLabelText", "setLabelText", "Ljava/lang/Integer;", "getLabelTextAppearance", "()Ljava/lang/Integer;", "setLabelTextAppearance", "(Ljava/lang/Integer;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class LabelWithIcon extends LabelWithIconViewState {
    private String iconText;
    private String labelText;
    private Integer labelTextAppearance;

    public LabelWithIcon() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LabelWithIcon)) {
            return false;
        }
        LabelWithIcon labelWithIcon = (LabelWithIcon) other;
        return Intrinsics.areEqual(this.iconText, labelWithIcon.iconText) && Intrinsics.areEqual(this.labelText, labelWithIcon.labelText) && Intrinsics.areEqual(this.labelTextAppearance, labelWithIcon.labelTextAppearance);
    }

    public int hashCode() {
        String str = this.iconText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.labelText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.labelTextAppearance;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "LabelWithIcon(iconText=" + this.iconText + ", labelText=" + this.labelText + ", labelTextAppearance=" + this.labelTextAppearance + ')';
    }

    public /* synthetic */ LabelWithIcon(String str, String str2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num);
    }

    public final String getIconText() {
        return this.iconText;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final Integer getLabelTextAppearance() {
        return this.labelTextAppearance;
    }

    public LabelWithIcon(String str, String str2, Integer num) {
        super(null);
        this.iconText = str;
        this.labelText = str2;
        this.labelTextAppearance = num;
    }
}
