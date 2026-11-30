package com.disney.hkdluilib.view.optionpickerrevamp;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogItemAccessibility;", "", "containerContentDescription", "", "imageContentDescription", "optionContentDescription", "remarkContentDescriptions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContainerContentDescription", "()Ljava/lang/String;", "getImageContentDescription", "getOptionContentDescription", "getRemarkContentDescriptions", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OptionDialogItemAccessibility {
    public static final int $stable = 0;
    private final String containerContentDescription;
    private final String imageContentDescription;
    private final String optionContentDescription;
    private final String remarkContentDescriptions;

    public OptionDialogItemAccessibility() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ OptionDialogItemAccessibility copy$default(OptionDialogItemAccessibility optionDialogItemAccessibility, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = optionDialogItemAccessibility.containerContentDescription;
        }
        if ((i & 2) != 0) {
            str2 = optionDialogItemAccessibility.imageContentDescription;
        }
        if ((i & 4) != 0) {
            str3 = optionDialogItemAccessibility.optionContentDescription;
        }
        if ((i & 8) != 0) {
            str4 = optionDialogItemAccessibility.remarkContentDescriptions;
        }
        return optionDialogItemAccessibility.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageContentDescription() {
        return this.imageContentDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOptionContentDescription() {
        return this.optionContentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRemarkContentDescriptions() {
        return this.remarkContentDescriptions;
    }

    public final OptionDialogItemAccessibility copy(String containerContentDescription, String imageContentDescription, String optionContentDescription, String remarkContentDescriptions) {
        return new OptionDialogItemAccessibility(containerContentDescription, imageContentDescription, optionContentDescription, remarkContentDescriptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptionDialogItemAccessibility)) {
            return false;
        }
        OptionDialogItemAccessibility optionDialogItemAccessibility = (OptionDialogItemAccessibility) other;
        return Intrinsics.areEqual(this.containerContentDescription, optionDialogItemAccessibility.containerContentDescription) && Intrinsics.areEqual(this.imageContentDescription, optionDialogItemAccessibility.imageContentDescription) && Intrinsics.areEqual(this.optionContentDescription, optionDialogItemAccessibility.optionContentDescription) && Intrinsics.areEqual(this.remarkContentDescriptions, optionDialogItemAccessibility.remarkContentDescriptions);
    }

    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    public final String getImageContentDescription() {
        return this.imageContentDescription;
    }

    public final String getOptionContentDescription() {
        return this.optionContentDescription;
    }

    public final String getRemarkContentDescriptions() {
        return this.remarkContentDescriptions;
    }

    public int hashCode() {
        String str = this.containerContentDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageContentDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.optionContentDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.remarkContentDescriptions;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "OptionDialogItemAccessibility(containerContentDescription=" + this.containerContentDescription + ", imageContentDescription=" + this.imageContentDescription + ", optionContentDescription=" + this.optionContentDescription + ", remarkContentDescriptions=" + this.remarkContentDescriptions + ")";
    }

    public OptionDialogItemAccessibility(String str, String str2, String str3, String str4) {
        this.containerContentDescription = str;
        this.imageContentDescription = str2;
        this.optionContentDescription = str3;
        this.remarkContentDescriptions = str4;
    }

    public /* synthetic */ OptionDialogItemAccessibility(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }
}
