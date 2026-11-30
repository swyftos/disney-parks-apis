package com.disney.hkdluilib.view.optionpickerrevamp;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\rHÆ\u0003JW\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogDisplayModel;", "", "isVisible", "", "pickerId", "", "dialogId", "title", "confirmButtonLabel", "optionItemList", "", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogItemDisplayModel;", "accessibility", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogAccessibility;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogAccessibility;)V", "()Z", "getPickerId", "()Ljava/lang/String;", "getDialogId", "getTitle", "getConfirmButtonLabel", "getOptionItemList", "()Ljava/util/List;", "getAccessibility", "()Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogAccessibility;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OptionDialogDisplayModel {
    public static final int $stable = 0;
    private final OptionDialogAccessibility accessibility;
    private final String confirmButtonLabel;
    private final String dialogId;
    private final boolean isVisible;
    private final List<OptionDialogItemDisplayModel> optionItemList;
    private final String pickerId;
    private final String title;

    public OptionDialogDisplayModel(boolean z, String str, String str2, String str3, String str4, List<OptionDialogItemDisplayModel> list, OptionDialogAccessibility optionDialogAccessibility) {
        Intrinsics.checkNotNullParameter(str, "pickerId");
        Intrinsics.checkNotNullParameter(str2, "dialogId");
        Intrinsics.checkNotNullParameter(str3, "title");
        Intrinsics.checkNotNullParameter(str4, "confirmButtonLabel");
        Intrinsics.checkNotNullParameter(list, "optionItemList");
        this.isVisible = z;
        this.pickerId = str;
        this.dialogId = str2;
        this.title = str3;
        this.confirmButtonLabel = str4;
        this.optionItemList = list;
        this.accessibility = optionDialogAccessibility;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OptionDialogDisplayModel copy$default(OptionDialogDisplayModel optionDialogDisplayModel, boolean z, String str, String str2, String str3, String str4, List list, OptionDialogAccessibility optionDialogAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            z = optionDialogDisplayModel.isVisible;
        }
        if ((i & 2) != 0) {
            str = optionDialogDisplayModel.pickerId;
        }
        if ((i & 4) != 0) {
            str2 = optionDialogDisplayModel.dialogId;
        }
        if ((i & 8) != 0) {
            str3 = optionDialogDisplayModel.title;
        }
        if ((i & 16) != 0) {
            str4 = optionDialogDisplayModel.confirmButtonLabel;
        }
        if ((i & 32) != 0) {
            list = optionDialogDisplayModel.optionItemList;
        }
        if ((i & 64) != 0) {
            optionDialogAccessibility = optionDialogDisplayModel.accessibility;
        }
        List list2 = list;
        OptionDialogAccessibility optionDialogAccessibility2 = optionDialogAccessibility;
        String str5 = str4;
        String str6 = str2;
        return optionDialogDisplayModel.copy(z, str, str6, str3, str5, list2, optionDialogAccessibility2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPickerId() {
        return this.pickerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDialogId() {
        return this.dialogId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getConfirmButtonLabel() {
        return this.confirmButtonLabel;
    }

    public final List<OptionDialogItemDisplayModel> component6() {
        return this.optionItemList;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OptionDialogAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final OptionDialogDisplayModel copy(boolean isVisible, String pickerId, String dialogId, String title, String confirmButtonLabel, List<OptionDialogItemDisplayModel> optionItemList, OptionDialogAccessibility accessibility) {
        Intrinsics.checkNotNullParameter(pickerId, "pickerId");
        Intrinsics.checkNotNullParameter(dialogId, "dialogId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(confirmButtonLabel, "confirmButtonLabel");
        Intrinsics.checkNotNullParameter(optionItemList, "optionItemList");
        return new OptionDialogDisplayModel(isVisible, pickerId, dialogId, title, confirmButtonLabel, optionItemList, accessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptionDialogDisplayModel)) {
            return false;
        }
        OptionDialogDisplayModel optionDialogDisplayModel = (OptionDialogDisplayModel) other;
        return this.isVisible == optionDialogDisplayModel.isVisible && Intrinsics.areEqual(this.pickerId, optionDialogDisplayModel.pickerId) && Intrinsics.areEqual(this.dialogId, optionDialogDisplayModel.dialogId) && Intrinsics.areEqual(this.title, optionDialogDisplayModel.title) && Intrinsics.areEqual(this.confirmButtonLabel, optionDialogDisplayModel.confirmButtonLabel) && Intrinsics.areEqual(this.optionItemList, optionDialogDisplayModel.optionItemList) && Intrinsics.areEqual(this.accessibility, optionDialogDisplayModel.accessibility);
    }

    public final OptionDialogAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final String getConfirmButtonLabel() {
        return this.confirmButtonLabel;
    }

    public final String getDialogId() {
        return this.dialogId;
    }

    public final List<OptionDialogItemDisplayModel> getOptionItemList() {
        return this.optionItemList;
    }

    public final String getPickerId() {
        return this.pickerId;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Boolean.hashCode(this.isVisible) * 31) + this.pickerId.hashCode()) * 31) + this.dialogId.hashCode()) * 31) + this.title.hashCode()) * 31) + this.confirmButtonLabel.hashCode()) * 31) + this.optionItemList.hashCode()) * 31;
        OptionDialogAccessibility optionDialogAccessibility = this.accessibility;
        return iHashCode + (optionDialogAccessibility == null ? 0 : optionDialogAccessibility.hashCode());
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public String toString() {
        return "OptionDialogDisplayModel(isVisible=" + this.isVisible + ", pickerId=" + this.pickerId + ", dialogId=" + this.dialogId + ", title=" + this.title + ", confirmButtonLabel=" + this.confirmButtonLabel + ", optionItemList=" + this.optionItemList + ", accessibility=" + this.accessibility + ")";
    }

    public /* synthetic */ OptionDialogDisplayModel(boolean z, String str, String str2, String str3, String str4, List list, OptionDialogAccessibility optionDialogAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, str2, str3, str4, list, (i & 64) != 0 ? null : optionDialogAccessibility);
    }
}
