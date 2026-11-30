package com.disney.hkdlcore.models.ui;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/hkdlcore/models/ui/HKDLNavigationBarAccessibility;", C4Constants.LogDomain.DEFAULT, "navBarContentDescription", C4Constants.LogDomain.DEFAULT, "titleContentDescription", "leftIconContentDescription", "rightIconContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNavBarContentDescription", "()Ljava/lang/String;", "getTitleContentDescription", "getLeftIconContentDescription", "getRightIconContentDescription", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class HKDLNavigationBarAccessibility {
    public static final int $stable = 0;
    private final String leftIconContentDescription;
    private final String navBarContentDescription;
    private final String rightIconContentDescription;
    private final String titleContentDescription;

    public HKDLNavigationBarAccessibility() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ HKDLNavigationBarAccessibility copy$default(HKDLNavigationBarAccessibility hKDLNavigationBarAccessibility, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hKDLNavigationBarAccessibility.navBarContentDescription;
        }
        if ((i & 2) != 0) {
            str2 = hKDLNavigationBarAccessibility.titleContentDescription;
        }
        if ((i & 4) != 0) {
            str3 = hKDLNavigationBarAccessibility.leftIconContentDescription;
        }
        if ((i & 8) != 0) {
            str4 = hKDLNavigationBarAccessibility.rightIconContentDescription;
        }
        return hKDLNavigationBarAccessibility.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNavBarContentDescription() {
        return this.navBarContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLeftIconContentDescription() {
        return this.leftIconContentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRightIconContentDescription() {
        return this.rightIconContentDescription;
    }

    public final HKDLNavigationBarAccessibility copy(String navBarContentDescription, String titleContentDescription, String leftIconContentDescription, String rightIconContentDescription) {
        return new HKDLNavigationBarAccessibility(navBarContentDescription, titleContentDescription, leftIconContentDescription, rightIconContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HKDLNavigationBarAccessibility)) {
            return false;
        }
        HKDLNavigationBarAccessibility hKDLNavigationBarAccessibility = (HKDLNavigationBarAccessibility) other;
        return Intrinsics.areEqual(this.navBarContentDescription, hKDLNavigationBarAccessibility.navBarContentDescription) && Intrinsics.areEqual(this.titleContentDescription, hKDLNavigationBarAccessibility.titleContentDescription) && Intrinsics.areEqual(this.leftIconContentDescription, hKDLNavigationBarAccessibility.leftIconContentDescription) && Intrinsics.areEqual(this.rightIconContentDescription, hKDLNavigationBarAccessibility.rightIconContentDescription);
    }

    public final String getLeftIconContentDescription() {
        return this.leftIconContentDescription;
    }

    public final String getNavBarContentDescription() {
        return this.navBarContentDescription;
    }

    public final String getRightIconContentDescription() {
        return this.rightIconContentDescription;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        String str = this.navBarContentDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleContentDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.leftIconContentDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rightIconContentDescription;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "HKDLNavigationBarAccessibility(navBarContentDescription=" + this.navBarContentDescription + ", titleContentDescription=" + this.titleContentDescription + ", leftIconContentDescription=" + this.leftIconContentDescription + ", rightIconContentDescription=" + this.rightIconContentDescription + ")";
    }

    public HKDLNavigationBarAccessibility(String str, String str2, String str3, String str4) {
        this.navBarContentDescription = str;
        this.titleContentDescription = str2;
        this.leftIconContentDescription = str3;
        this.rightIconContentDescription = str4;
    }

    public /* synthetic */ HKDLNavigationBarAccessibility(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }
}
