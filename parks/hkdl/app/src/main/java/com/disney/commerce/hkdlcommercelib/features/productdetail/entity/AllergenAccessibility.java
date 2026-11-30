package com.disney.commerce.hkdlcommercelib.features.productdetail.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/AllergenAccessibility;", C4Constants.LogDomain.DEFAULT, "containerContentDescription", C4Constants.LogDomain.DEFAULT, "titleContentDescription", "remarkContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContainerContentDescription", "()Ljava/lang/String;", "getTitleContentDescription", "getRemarkContentDescription", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AllergenAccessibility {
    public static final int $stable = 0;
    private final String containerContentDescription;
    private final String remarkContentDescription;
    private final String titleContentDescription;

    public AllergenAccessibility() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ AllergenAccessibility copy$default(AllergenAccessibility allergenAccessibility, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = allergenAccessibility.containerContentDescription;
        }
        if ((i & 2) != 0) {
            str2 = allergenAccessibility.titleContentDescription;
        }
        if ((i & 4) != 0) {
            str3 = allergenAccessibility.remarkContentDescription;
        }
        return allergenAccessibility.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRemarkContentDescription() {
        return this.remarkContentDescription;
    }

    public final AllergenAccessibility copy(String containerContentDescription, String titleContentDescription, String remarkContentDescription) {
        return new AllergenAccessibility(containerContentDescription, titleContentDescription, remarkContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllergenAccessibility)) {
            return false;
        }
        AllergenAccessibility allergenAccessibility = (AllergenAccessibility) other;
        return Intrinsics.areEqual(this.containerContentDescription, allergenAccessibility.containerContentDescription) && Intrinsics.areEqual(this.titleContentDescription, allergenAccessibility.titleContentDescription) && Intrinsics.areEqual(this.remarkContentDescription, allergenAccessibility.remarkContentDescription);
    }

    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    public final String getRemarkContentDescription() {
        return this.remarkContentDescription;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        String str = this.containerContentDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleContentDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.remarkContentDescription;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "AllergenAccessibility(containerContentDescription=" + this.containerContentDescription + ", titleContentDescription=" + this.titleContentDescription + ", remarkContentDescription=" + this.remarkContentDescription + ")";
    }

    public AllergenAccessibility(String str, String str2, String str3) {
        this.containerContentDescription = str;
        this.titleContentDescription = str2;
        this.remarkContentDescription = str3;
    }

    public /* synthetic */ AllergenAccessibility(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
