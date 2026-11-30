package com.disney.wdpro.facialpass.ui.views.adapter.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/adapter/model/FacialSelectModel;", "", UIProperty.action_value, "", "cardType", "selected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "getCardType", "setCardType", "getSelected", "()Z", "setSelected", "(Z)V", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacialSelectModel {
    private String cardType;
    private boolean selected;
    private String value;

    public FacialSelectModel(String value, String cardType, boolean z) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        this.value = value;
        this.cardType = cardType;
        this.selected = z;
    }

    public static /* synthetic */ FacialSelectModel copy$default(FacialSelectModel facialSelectModel, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facialSelectModel.value;
        }
        if ((i & 2) != 0) {
            str2 = facialSelectModel.cardType;
        }
        if ((i & 4) != 0) {
            z = facialSelectModel.selected;
        }
        return facialSelectModel.copy(str, str2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    public final FacialSelectModel copy(String value, String cardType, boolean selected) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        return new FacialSelectModel(value, cardType, selected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacialSelectModel)) {
            return false;
        }
        FacialSelectModel facialSelectModel = (FacialSelectModel) other;
        return Intrinsics.areEqual(this.value, facialSelectModel.value) && Intrinsics.areEqual(this.cardType, facialSelectModel.cardType) && this.selected == facialSelectModel.selected;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((this.value.hashCode() * 31) + this.cardType.hashCode()) * 31) + Boolean.hashCode(this.selected);
    }

    public final void setCardType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cardType = str;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public final void setValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.value = str;
    }

    public String toString() {
        return "FacialSelectModel(value=" + this.value + ", cardType=" + this.cardType + ", selected=" + this.selected + ")";
    }
}
