package com.disney.hkdlcore.models.ui;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/hkdlcore/models/ui/ManualInputAccessibility;", C4Constants.LogDomain.DEFAULT, "titleContentDescription", C4Constants.LogDomain.DEFAULT, "descriptionContentDescription", "inputBoxInputContentDescription", "inputBoxErrorContentDescription", "infoContentDescription", "submitBtnContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitleContentDescription", "()Ljava/lang/String;", "getDescriptionContentDescription", "getInputBoxInputContentDescription", "getInputBoxErrorContentDescription", "getInfoContentDescription", "getSubmitBtnContentDescription", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ManualInputAccessibility {
    public static final int $stable = 0;
    private final String descriptionContentDescription;
    private final String infoContentDescription;
    private final String inputBoxErrorContentDescription;
    private final String inputBoxInputContentDescription;
    private final String submitBtnContentDescription;
    private final String titleContentDescription;

    public ManualInputAccessibility() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ ManualInputAccessibility copy$default(ManualInputAccessibility manualInputAccessibility, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = manualInputAccessibility.titleContentDescription;
        }
        if ((i & 2) != 0) {
            str2 = manualInputAccessibility.descriptionContentDescription;
        }
        if ((i & 4) != 0) {
            str3 = manualInputAccessibility.inputBoxInputContentDescription;
        }
        if ((i & 8) != 0) {
            str4 = manualInputAccessibility.inputBoxErrorContentDescription;
        }
        if ((i & 16) != 0) {
            str5 = manualInputAccessibility.infoContentDescription;
        }
        if ((i & 32) != 0) {
            str6 = manualInputAccessibility.submitBtnContentDescription;
        }
        String str7 = str5;
        String str8 = str6;
        return manualInputAccessibility.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescriptionContentDescription() {
        return this.descriptionContentDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInputBoxInputContentDescription() {
        return this.inputBoxInputContentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInputBoxErrorContentDescription() {
        return this.inputBoxErrorContentDescription;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInfoContentDescription() {
        return this.infoContentDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubmitBtnContentDescription() {
        return this.submitBtnContentDescription;
    }

    public final ManualInputAccessibility copy(String titleContentDescription, String descriptionContentDescription, String inputBoxInputContentDescription, String inputBoxErrorContentDescription, String infoContentDescription, String submitBtnContentDescription) {
        return new ManualInputAccessibility(titleContentDescription, descriptionContentDescription, inputBoxInputContentDescription, inputBoxErrorContentDescription, infoContentDescription, submitBtnContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManualInputAccessibility)) {
            return false;
        }
        ManualInputAccessibility manualInputAccessibility = (ManualInputAccessibility) other;
        return Intrinsics.areEqual(this.titleContentDescription, manualInputAccessibility.titleContentDescription) && Intrinsics.areEqual(this.descriptionContentDescription, manualInputAccessibility.descriptionContentDescription) && Intrinsics.areEqual(this.inputBoxInputContentDescription, manualInputAccessibility.inputBoxInputContentDescription) && Intrinsics.areEqual(this.inputBoxErrorContentDescription, manualInputAccessibility.inputBoxErrorContentDescription) && Intrinsics.areEqual(this.infoContentDescription, manualInputAccessibility.infoContentDescription) && Intrinsics.areEqual(this.submitBtnContentDescription, manualInputAccessibility.submitBtnContentDescription);
    }

    public final String getDescriptionContentDescription() {
        return this.descriptionContentDescription;
    }

    public final String getInfoContentDescription() {
        return this.infoContentDescription;
    }

    public final String getInputBoxErrorContentDescription() {
        return this.inputBoxErrorContentDescription;
    }

    public final String getInputBoxInputContentDescription() {
        return this.inputBoxInputContentDescription;
    }

    public final String getSubmitBtnContentDescription() {
        return this.submitBtnContentDescription;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        String str = this.titleContentDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.descriptionContentDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.inputBoxInputContentDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.inputBoxErrorContentDescription;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.infoContentDescription;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.submitBtnContentDescription;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "ManualInputAccessibility(titleContentDescription=" + this.titleContentDescription + ", descriptionContentDescription=" + this.descriptionContentDescription + ", inputBoxInputContentDescription=" + this.inputBoxInputContentDescription + ", inputBoxErrorContentDescription=" + this.inputBoxErrorContentDescription + ", infoContentDescription=" + this.infoContentDescription + ", submitBtnContentDescription=" + this.submitBtnContentDescription + ")";
    }

    public ManualInputAccessibility(String str, String str2, String str3, String str4, String str5, String str6) {
        this.titleContentDescription = str;
        this.descriptionContentDescription = str2;
        this.inputBoxInputContentDescription = str3;
        this.inputBoxErrorContentDescription = str4;
        this.infoContentDescription = str5;
        this.submitBtnContentDescription = str6;
    }

    public /* synthetic */ ManualInputAccessibility(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }
}
