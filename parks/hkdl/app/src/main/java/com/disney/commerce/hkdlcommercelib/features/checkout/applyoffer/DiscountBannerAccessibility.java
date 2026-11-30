package com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/DiscountBannerAccessibility;", C4Constants.LogDomain.DEFAULT, "submitBtnContentDescription", C4Constants.LogDomain.DEFAULT, "bannerRedirectTextContentDescription", "bannerRedirectBtnContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSubmitBtnContentDescription", "()Ljava/lang/String;", "getBannerRedirectTextContentDescription", "getBannerRedirectBtnContentDescription", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class DiscountBannerAccessibility {
    public static final int $stable = 0;
    private final String bannerRedirectBtnContentDescription;
    private final String bannerRedirectTextContentDescription;
    private final String submitBtnContentDescription;

    public DiscountBannerAccessibility() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ DiscountBannerAccessibility copy$default(DiscountBannerAccessibility discountBannerAccessibility, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = discountBannerAccessibility.submitBtnContentDescription;
        }
        if ((i & 2) != 0) {
            str2 = discountBannerAccessibility.bannerRedirectTextContentDescription;
        }
        if ((i & 4) != 0) {
            str3 = discountBannerAccessibility.bannerRedirectBtnContentDescription;
        }
        return discountBannerAccessibility.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubmitBtnContentDescription() {
        return this.submitBtnContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBannerRedirectTextContentDescription() {
        return this.bannerRedirectTextContentDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBannerRedirectBtnContentDescription() {
        return this.bannerRedirectBtnContentDescription;
    }

    public final DiscountBannerAccessibility copy(String submitBtnContentDescription, String bannerRedirectTextContentDescription, String bannerRedirectBtnContentDescription) {
        return new DiscountBannerAccessibility(submitBtnContentDescription, bannerRedirectTextContentDescription, bannerRedirectBtnContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscountBannerAccessibility)) {
            return false;
        }
        DiscountBannerAccessibility discountBannerAccessibility = (DiscountBannerAccessibility) other;
        return Intrinsics.areEqual(this.submitBtnContentDescription, discountBannerAccessibility.submitBtnContentDescription) && Intrinsics.areEqual(this.bannerRedirectTextContentDescription, discountBannerAccessibility.bannerRedirectTextContentDescription) && Intrinsics.areEqual(this.bannerRedirectBtnContentDescription, discountBannerAccessibility.bannerRedirectBtnContentDescription);
    }

    public final String getBannerRedirectBtnContentDescription() {
        return this.bannerRedirectBtnContentDescription;
    }

    public final String getBannerRedirectTextContentDescription() {
        return this.bannerRedirectTextContentDescription;
    }

    public final String getSubmitBtnContentDescription() {
        return this.submitBtnContentDescription;
    }

    public int hashCode() {
        String str = this.submitBtnContentDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bannerRedirectTextContentDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bannerRedirectBtnContentDescription;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "DiscountBannerAccessibility(submitBtnContentDescription=" + this.submitBtnContentDescription + ", bannerRedirectTextContentDescription=" + this.bannerRedirectTextContentDescription + ", bannerRedirectBtnContentDescription=" + this.bannerRedirectBtnContentDescription + ")";
    }

    public DiscountBannerAccessibility(String str, String str2, String str3) {
        this.submitBtnContentDescription = str;
        this.bannerRedirectTextContentDescription = str2;
        this.bannerRedirectBtnContentDescription = str3;
    }

    public /* synthetic */ DiscountBannerAccessibility(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
