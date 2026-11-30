package com.disney.commerce.hkdlcommercelib.features.checkout.recommended.displaymodel;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/recommended/displaymodel/RecommendedItemDisplayModelAccessibility;", C4Constants.LogDomain.DEFAULT, "containerContentDescription", C4Constants.LogDomain.DEFAULT, "imageContentDescription", "productNameContentDescription", "priceContentDescription", "ctaContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContainerContentDescription", "()Ljava/lang/String;", "getImageContentDescription", "getProductNameContentDescription", "getPriceContentDescription", "getCtaContentDescription", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RecommendedItemDisplayModelAccessibility {
    public static final int $stable = 0;
    private final String containerContentDescription;
    private final String ctaContentDescription;
    private final String imageContentDescription;
    private final String priceContentDescription;
    private final String productNameContentDescription;

    public RecommendedItemDisplayModelAccessibility() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ RecommendedItemDisplayModelAccessibility copy$default(RecommendedItemDisplayModelAccessibility recommendedItemDisplayModelAccessibility, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommendedItemDisplayModelAccessibility.containerContentDescription;
        }
        if ((i & 2) != 0) {
            str2 = recommendedItemDisplayModelAccessibility.imageContentDescription;
        }
        if ((i & 4) != 0) {
            str3 = recommendedItemDisplayModelAccessibility.productNameContentDescription;
        }
        if ((i & 8) != 0) {
            str4 = recommendedItemDisplayModelAccessibility.priceContentDescription;
        }
        if ((i & 16) != 0) {
            str5 = recommendedItemDisplayModelAccessibility.ctaContentDescription;
        }
        String str6 = str5;
        String str7 = str3;
        return recommendedItemDisplayModelAccessibility.copy(str, str2, str7, str4, str6);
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
    public final String getProductNameContentDescription() {
        return this.productNameContentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPriceContentDescription() {
        return this.priceContentDescription;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCtaContentDescription() {
        return this.ctaContentDescription;
    }

    public final RecommendedItemDisplayModelAccessibility copy(String containerContentDescription, String imageContentDescription, String productNameContentDescription, String priceContentDescription, String ctaContentDescription) {
        return new RecommendedItemDisplayModelAccessibility(containerContentDescription, imageContentDescription, productNameContentDescription, priceContentDescription, ctaContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendedItemDisplayModelAccessibility)) {
            return false;
        }
        RecommendedItemDisplayModelAccessibility recommendedItemDisplayModelAccessibility = (RecommendedItemDisplayModelAccessibility) other;
        return Intrinsics.areEqual(this.containerContentDescription, recommendedItemDisplayModelAccessibility.containerContentDescription) && Intrinsics.areEqual(this.imageContentDescription, recommendedItemDisplayModelAccessibility.imageContentDescription) && Intrinsics.areEqual(this.productNameContentDescription, recommendedItemDisplayModelAccessibility.productNameContentDescription) && Intrinsics.areEqual(this.priceContentDescription, recommendedItemDisplayModelAccessibility.priceContentDescription) && Intrinsics.areEqual(this.ctaContentDescription, recommendedItemDisplayModelAccessibility.ctaContentDescription);
    }

    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    public final String getCtaContentDescription() {
        return this.ctaContentDescription;
    }

    public final String getImageContentDescription() {
        return this.imageContentDescription;
    }

    public final String getPriceContentDescription() {
        return this.priceContentDescription;
    }

    public final String getProductNameContentDescription() {
        return this.productNameContentDescription;
    }

    public int hashCode() {
        String str = this.containerContentDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageContentDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productNameContentDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.priceContentDescription;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ctaContentDescription;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "RecommendedItemDisplayModelAccessibility(containerContentDescription=" + this.containerContentDescription + ", imageContentDescription=" + this.imageContentDescription + ", productNameContentDescription=" + this.productNameContentDescription + ", priceContentDescription=" + this.priceContentDescription + ", ctaContentDescription=" + this.ctaContentDescription + ")";
    }

    public RecommendedItemDisplayModelAccessibility(String str, String str2, String str3, String str4, String str5) {
        this.containerContentDescription = str;
        this.imageContentDescription = str2;
        this.productNameContentDescription = str3;
        this.priceContentDescription = str4;
        this.ctaContentDescription = str5;
    }

    public /* synthetic */ RecommendedItemDisplayModelAccessibility(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
    }
}
