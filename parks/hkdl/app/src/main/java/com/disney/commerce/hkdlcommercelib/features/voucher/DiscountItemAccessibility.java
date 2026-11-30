package com.disney.commerce.hkdlcommercelib.features.voucher;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemAccessibility;", C4Constants.LogDomain.DEFAULT, "imageContentDescription", C4Constants.LogDomain.DEFAULT, "cardNameContentDescription", "cardNumberContentDescription", "cardTagContentDescription", "removeLabelContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImageContentDescription", "()Ljava/lang/String;", "getCardNameContentDescription", "getCardNumberContentDescription", "getCardTagContentDescription", "getRemoveLabelContentDescription", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class DiscountItemAccessibility {
    public static final int $stable = 0;
    private final String cardNameContentDescription;
    private final String cardNumberContentDescription;
    private final String cardTagContentDescription;
    private final String imageContentDescription;
    private final String removeLabelContentDescription;

    public DiscountItemAccessibility() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ DiscountItemAccessibility copy$default(DiscountItemAccessibility discountItemAccessibility, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = discountItemAccessibility.imageContentDescription;
        }
        if ((i & 2) != 0) {
            str2 = discountItemAccessibility.cardNameContentDescription;
        }
        if ((i & 4) != 0) {
            str3 = discountItemAccessibility.cardNumberContentDescription;
        }
        if ((i & 8) != 0) {
            str4 = discountItemAccessibility.cardTagContentDescription;
        }
        if ((i & 16) != 0) {
            str5 = discountItemAccessibility.removeLabelContentDescription;
        }
        String str6 = str5;
        String str7 = str3;
        return discountItemAccessibility.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageContentDescription() {
        return this.imageContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardNameContentDescription() {
        return this.cardNameContentDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardNumberContentDescription() {
        return this.cardNumberContentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCardTagContentDescription() {
        return this.cardTagContentDescription;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRemoveLabelContentDescription() {
        return this.removeLabelContentDescription;
    }

    public final DiscountItemAccessibility copy(String imageContentDescription, String cardNameContentDescription, String cardNumberContentDescription, String cardTagContentDescription, String removeLabelContentDescription) {
        return new DiscountItemAccessibility(imageContentDescription, cardNameContentDescription, cardNumberContentDescription, cardTagContentDescription, removeLabelContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscountItemAccessibility)) {
            return false;
        }
        DiscountItemAccessibility discountItemAccessibility = (DiscountItemAccessibility) other;
        return Intrinsics.areEqual(this.imageContentDescription, discountItemAccessibility.imageContentDescription) && Intrinsics.areEqual(this.cardNameContentDescription, discountItemAccessibility.cardNameContentDescription) && Intrinsics.areEqual(this.cardNumberContentDescription, discountItemAccessibility.cardNumberContentDescription) && Intrinsics.areEqual(this.cardTagContentDescription, discountItemAccessibility.cardTagContentDescription) && Intrinsics.areEqual(this.removeLabelContentDescription, discountItemAccessibility.removeLabelContentDescription);
    }

    public final String getCardNameContentDescription() {
        return this.cardNameContentDescription;
    }

    public final String getCardNumberContentDescription() {
        return this.cardNumberContentDescription;
    }

    public final String getCardTagContentDescription() {
        return this.cardTagContentDescription;
    }

    public final String getImageContentDescription() {
        return this.imageContentDescription;
    }

    public final String getRemoveLabelContentDescription() {
        return this.removeLabelContentDescription;
    }

    public int hashCode() {
        String str = this.imageContentDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cardNameContentDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cardNumberContentDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cardTagContentDescription;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.removeLabelContentDescription;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "DiscountItemAccessibility(imageContentDescription=" + this.imageContentDescription + ", cardNameContentDescription=" + this.cardNameContentDescription + ", cardNumberContentDescription=" + this.cardNumberContentDescription + ", cardTagContentDescription=" + this.cardTagContentDescription + ", removeLabelContentDescription=" + this.removeLabelContentDescription + ")";
    }

    public DiscountItemAccessibility(String str, String str2, String str3, String str4, String str5) {
        this.imageContentDescription = str;
        this.cardNameContentDescription = str2;
        this.cardNumberContentDescription = str3;
        this.cardTagContentDescription = str4;
        this.removeLabelContentDescription = str5;
    }

    public /* synthetic */ DiscountItemAccessibility(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
    }
}
