package com.disney.hkdluilib.view.scanner;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/hkdluilib/view/scanner/CameraAccessibility;", "", "navbarTitleContentDescription", "", "descriptionContentDescription", "deniedBtnContentDescription", "manualInputBtnContentDescription", "scanPromptContentDescription", "scanningContentDescription", "scanningTextContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNavbarTitleContentDescription", "()Ljava/lang/String;", "getDescriptionContentDescription", "getDeniedBtnContentDescription", "getManualInputBtnContentDescription", "getScanPromptContentDescription", "getScanningContentDescription", "getScanningTextContentDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CameraAccessibility {
    public static final int $stable = 0;
    private final String deniedBtnContentDescription;
    private final String descriptionContentDescription;
    private final String manualInputBtnContentDescription;
    private final String navbarTitleContentDescription;
    private final String scanPromptContentDescription;
    private final String scanningContentDescription;
    private final String scanningTextContentDescription;

    public CameraAccessibility() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ CameraAccessibility copy$default(CameraAccessibility cameraAccessibility, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cameraAccessibility.navbarTitleContentDescription;
        }
        if ((i & 2) != 0) {
            str2 = cameraAccessibility.descriptionContentDescription;
        }
        if ((i & 4) != 0) {
            str3 = cameraAccessibility.deniedBtnContentDescription;
        }
        if ((i & 8) != 0) {
            str4 = cameraAccessibility.manualInputBtnContentDescription;
        }
        if ((i & 16) != 0) {
            str5 = cameraAccessibility.scanPromptContentDescription;
        }
        if ((i & 32) != 0) {
            str6 = cameraAccessibility.scanningContentDescription;
        }
        if ((i & 64) != 0) {
            str7 = cameraAccessibility.scanningTextContentDescription;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return cameraAccessibility.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNavbarTitleContentDescription() {
        return this.navbarTitleContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescriptionContentDescription() {
        return this.descriptionContentDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeniedBtnContentDescription() {
        return this.deniedBtnContentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getManualInputBtnContentDescription() {
        return this.manualInputBtnContentDescription;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getScanPromptContentDescription() {
        return this.scanPromptContentDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getScanningContentDescription() {
        return this.scanningContentDescription;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getScanningTextContentDescription() {
        return this.scanningTextContentDescription;
    }

    public final CameraAccessibility copy(String navbarTitleContentDescription, String descriptionContentDescription, String deniedBtnContentDescription, String manualInputBtnContentDescription, String scanPromptContentDescription, String scanningContentDescription, String scanningTextContentDescription) {
        return new CameraAccessibility(navbarTitleContentDescription, descriptionContentDescription, deniedBtnContentDescription, manualInputBtnContentDescription, scanPromptContentDescription, scanningContentDescription, scanningTextContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraAccessibility)) {
            return false;
        }
        CameraAccessibility cameraAccessibility = (CameraAccessibility) other;
        return Intrinsics.areEqual(this.navbarTitleContentDescription, cameraAccessibility.navbarTitleContentDescription) && Intrinsics.areEqual(this.descriptionContentDescription, cameraAccessibility.descriptionContentDescription) && Intrinsics.areEqual(this.deniedBtnContentDescription, cameraAccessibility.deniedBtnContentDescription) && Intrinsics.areEqual(this.manualInputBtnContentDescription, cameraAccessibility.manualInputBtnContentDescription) && Intrinsics.areEqual(this.scanPromptContentDescription, cameraAccessibility.scanPromptContentDescription) && Intrinsics.areEqual(this.scanningContentDescription, cameraAccessibility.scanningContentDescription) && Intrinsics.areEqual(this.scanningTextContentDescription, cameraAccessibility.scanningTextContentDescription);
    }

    public final String getDeniedBtnContentDescription() {
        return this.deniedBtnContentDescription;
    }

    public final String getDescriptionContentDescription() {
        return this.descriptionContentDescription;
    }

    public final String getManualInputBtnContentDescription() {
        return this.manualInputBtnContentDescription;
    }

    public final String getNavbarTitleContentDescription() {
        return this.navbarTitleContentDescription;
    }

    public final String getScanPromptContentDescription() {
        return this.scanPromptContentDescription;
    }

    public final String getScanningContentDescription() {
        return this.scanningContentDescription;
    }

    public final String getScanningTextContentDescription() {
        return this.scanningTextContentDescription;
    }

    public int hashCode() {
        String str = this.navbarTitleContentDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.descriptionContentDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deniedBtnContentDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.manualInputBtnContentDescription;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.scanPromptContentDescription;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.scanningContentDescription;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.scanningTextContentDescription;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "CameraAccessibility(navbarTitleContentDescription=" + this.navbarTitleContentDescription + ", descriptionContentDescription=" + this.descriptionContentDescription + ", deniedBtnContentDescription=" + this.deniedBtnContentDescription + ", manualInputBtnContentDescription=" + this.manualInputBtnContentDescription + ", scanPromptContentDescription=" + this.scanPromptContentDescription + ", scanningContentDescription=" + this.scanningContentDescription + ", scanningTextContentDescription=" + this.scanningTextContentDescription + ")";
    }

    public CameraAccessibility(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.navbarTitleContentDescription = str;
        this.descriptionContentDescription = str2;
        this.deniedBtnContentDescription = str3;
        this.manualInputBtnContentDescription = str4;
        this.scanPromptContentDescription = str5;
        this.scanningContentDescription = str6;
        this.scanningTextContentDescription = str7;
    }

    public /* synthetic */ CameraAccessibility(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }
}
