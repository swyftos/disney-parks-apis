package com.disney.hkdluilib.view.optionpickerrevamp;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogItemDisplayModel;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "label", "remark", "isSelected", "", "accessibility", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogItemAccessibility;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogItemAccessibility;)V", "getId", "()Ljava/lang/String;", "getLabel", "getRemark", "()Z", "getAccessibility", "()Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogItemAccessibility;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OptionDialogItemDisplayModel {
    public static final int $stable = 0;
    private final OptionDialogItemAccessibility accessibility;
    private final String id;
    private final boolean isSelected;
    private final String label;
    private final String remark;

    public OptionDialogItemDisplayModel(String str, String str2, String str3, boolean z, OptionDialogItemAccessibility optionDialogItemAccessibility) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(str2, "label");
        this.id = str;
        this.label = str2;
        this.remark = str3;
        this.isSelected = z;
        this.accessibility = optionDialogItemAccessibility;
    }

    public static /* synthetic */ OptionDialogItemDisplayModel copy$default(OptionDialogItemDisplayModel optionDialogItemDisplayModel, String str, String str2, String str3, boolean z, OptionDialogItemAccessibility optionDialogItemAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            str = optionDialogItemDisplayModel.id;
        }
        if ((i & 2) != 0) {
            str2 = optionDialogItemDisplayModel.label;
        }
        if ((i & 4) != 0) {
            str3 = optionDialogItemDisplayModel.remark;
        }
        if ((i & 8) != 0) {
            z = optionDialogItemDisplayModel.isSelected;
        }
        if ((i & 16) != 0) {
            optionDialogItemAccessibility = optionDialogItemDisplayModel.accessibility;
        }
        OptionDialogItemAccessibility optionDialogItemAccessibility2 = optionDialogItemAccessibility;
        String str4 = str3;
        return optionDialogItemDisplayModel.copy(str, str2, str4, z, optionDialogItemAccessibility2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRemark() {
        return this.remark;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OptionDialogItemAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final OptionDialogItemDisplayModel copy(String id, String label, String remark, boolean isSelected, OptionDialogItemAccessibility accessibility) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(label, "label");
        return new OptionDialogItemDisplayModel(id, label, remark, isSelected, accessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptionDialogItemDisplayModel)) {
            return false;
        }
        OptionDialogItemDisplayModel optionDialogItemDisplayModel = (OptionDialogItemDisplayModel) other;
        return Intrinsics.areEqual(this.id, optionDialogItemDisplayModel.id) && Intrinsics.areEqual(this.label, optionDialogItemDisplayModel.label) && Intrinsics.areEqual(this.remark, optionDialogItemDisplayModel.remark) && this.isSelected == optionDialogItemDisplayModel.isSelected && Intrinsics.areEqual(this.accessibility, optionDialogItemDisplayModel.accessibility);
    }

    public final OptionDialogItemAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getRemark() {
        return this.remark;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.label.hashCode()) * 31;
        String str = this.remark;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isSelected)) * 31;
        OptionDialogItemAccessibility optionDialogItemAccessibility = this.accessibility;
        return iHashCode2 + (optionDialogItemAccessibility != null ? optionDialogItemAccessibility.hashCode() : 0);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public String toString() {
        return "OptionDialogItemDisplayModel(id=" + this.id + ", label=" + this.label + ", remark=" + this.remark + ", isSelected=" + this.isSelected + ", accessibility=" + this.accessibility + ")";
    }

    public /* synthetic */ OptionDialogItemDisplayModel(String str, String str2, String str3, boolean z, OptionDialogItemAccessibility optionDialogItemAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, z, (i & 16) != 0 ? null : optionDialogItemAccessibility);
    }
}
