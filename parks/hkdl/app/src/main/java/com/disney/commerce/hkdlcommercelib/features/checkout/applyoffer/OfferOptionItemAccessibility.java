package com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/OfferOptionItemAccessibility;", C4Constants.LogDomain.DEFAULT, "btnContentDescription", C4Constants.LogDomain.DEFAULT, "titleContentDescription", "iconContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBtnContentDescription", "()Ljava/lang/String;", "getTitleContentDescription", "getIconContentDescription", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OfferOptionItemAccessibility {
    public static final int $stable = 0;
    private final String btnContentDescription;
    private final String iconContentDescription;
    private final String titleContentDescription;

    public OfferOptionItemAccessibility() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ OfferOptionItemAccessibility copy$default(OfferOptionItemAccessibility offerOptionItemAccessibility, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offerOptionItemAccessibility.btnContentDescription;
        }
        if ((i & 2) != 0) {
            str2 = offerOptionItemAccessibility.titleContentDescription;
        }
        if ((i & 4) != 0) {
            str3 = offerOptionItemAccessibility.iconContentDescription;
        }
        return offerOptionItemAccessibility.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBtnContentDescription() {
        return this.btnContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIconContentDescription() {
        return this.iconContentDescription;
    }

    public final OfferOptionItemAccessibility copy(String btnContentDescription, String titleContentDescription, String iconContentDescription) {
        return new OfferOptionItemAccessibility(btnContentDescription, titleContentDescription, iconContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferOptionItemAccessibility)) {
            return false;
        }
        OfferOptionItemAccessibility offerOptionItemAccessibility = (OfferOptionItemAccessibility) other;
        return Intrinsics.areEqual(this.btnContentDescription, offerOptionItemAccessibility.btnContentDescription) && Intrinsics.areEqual(this.titleContentDescription, offerOptionItemAccessibility.titleContentDescription) && Intrinsics.areEqual(this.iconContentDescription, offerOptionItemAccessibility.iconContentDescription);
    }

    public final String getBtnContentDescription() {
        return this.btnContentDescription;
    }

    public final String getIconContentDescription() {
        return this.iconContentDescription;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        String str = this.btnContentDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleContentDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iconContentDescription;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "OfferOptionItemAccessibility(btnContentDescription=" + this.btnContentDescription + ", titleContentDescription=" + this.titleContentDescription + ", iconContentDescription=" + this.iconContentDescription + ")";
    }

    public OfferOptionItemAccessibility(String str, String str2, String str3) {
        this.btnContentDescription = str;
        this.titleContentDescription = str2;
        this.iconContentDescription = str3;
    }

    public /* synthetic */ OfferOptionItemAccessibility(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
