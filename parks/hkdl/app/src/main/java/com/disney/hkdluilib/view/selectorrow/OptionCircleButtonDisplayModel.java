package com.disney.hkdluilib.view.selectorrow;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/hkdluilib/view/selectorrow/OptionCircleButtonDisplayModel;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "isSelected", "", "value", "accessibility", "Lcom/disney/hkdluilib/view/selectorrow/CircleOptionPickerAccessibility;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lcom/disney/hkdluilib/view/selectorrow/CircleOptionPickerAccessibility;)V", "getId", "()Ljava/lang/String;", "()Z", "getValue", "getAccessibility", "()Lcom/disney/hkdluilib/view/selectorrow/CircleOptionPickerAccessibility;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OptionCircleButtonDisplayModel {
    public static final int $stable = 0;
    private final CircleOptionPickerAccessibility accessibility;
    private final String id;
    private final boolean isSelected;
    private final String value;

    public OptionCircleButtonDisplayModel(String str, boolean z, String str2, CircleOptionPickerAccessibility circleOptionPickerAccessibility) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(str2, "value");
        this.id = str;
        this.isSelected = z;
        this.value = str2;
        this.accessibility = circleOptionPickerAccessibility;
    }

    public static /* synthetic */ OptionCircleButtonDisplayModel copy$default(OptionCircleButtonDisplayModel optionCircleButtonDisplayModel, String str, boolean z, String str2, CircleOptionPickerAccessibility circleOptionPickerAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            str = optionCircleButtonDisplayModel.id;
        }
        if ((i & 2) != 0) {
            z = optionCircleButtonDisplayModel.isSelected;
        }
        if ((i & 4) != 0) {
            str2 = optionCircleButtonDisplayModel.value;
        }
        if ((i & 8) != 0) {
            circleOptionPickerAccessibility = optionCircleButtonDisplayModel.accessibility;
        }
        return optionCircleButtonDisplayModel.copy(str, z, str2, circleOptionPickerAccessibility);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CircleOptionPickerAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final OptionCircleButtonDisplayModel copy(String id, boolean isSelected, String value, CircleOptionPickerAccessibility accessibility) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(value, "value");
        return new OptionCircleButtonDisplayModel(id, isSelected, value, accessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptionCircleButtonDisplayModel)) {
            return false;
        }
        OptionCircleButtonDisplayModel optionCircleButtonDisplayModel = (OptionCircleButtonDisplayModel) other;
        return Intrinsics.areEqual(this.id, optionCircleButtonDisplayModel.id) && this.isSelected == optionCircleButtonDisplayModel.isSelected && Intrinsics.areEqual(this.value, optionCircleButtonDisplayModel.value) && Intrinsics.areEqual(this.accessibility, optionCircleButtonDisplayModel.accessibility);
    }

    public final CircleOptionPickerAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final String getId() {
        return this.id;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + Boolean.hashCode(this.isSelected)) * 31) + this.value.hashCode()) * 31;
        CircleOptionPickerAccessibility circleOptionPickerAccessibility = this.accessibility;
        return iHashCode + (circleOptionPickerAccessibility == null ? 0 : circleOptionPickerAccessibility.hashCode());
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public String toString() {
        return "OptionCircleButtonDisplayModel(id=" + this.id + ", isSelected=" + this.isSelected + ", value=" + this.value + ", accessibility=" + this.accessibility + ")";
    }

    public /* synthetic */ OptionCircleButtonDisplayModel(String str, boolean z, String str2, CircleOptionPickerAccessibility circleOptionPickerAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, str2, (i & 8) != 0 ? null : circleOptionPickerAccessibility);
    }
}
