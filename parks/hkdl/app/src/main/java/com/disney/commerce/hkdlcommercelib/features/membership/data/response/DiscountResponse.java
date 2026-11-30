package com.disney.commerce.hkdlcommercelib.features.membership.data.response;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JU\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/DiscountResponse;", C4Constants.LogDomain.DEFAULT, "pricingTier", C4Constants.LogDomain.DEFAULT, "cardCategory", "cardNumber", "isPrimary", C4Constants.LogDomain.DEFAULT, "cardTier", "isAllowBenefit", "benefits", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/BenefitResponse;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/util/List;)V", "getPricingTier", "()Ljava/lang/String;", "getCardCategory", "getCardNumber", "()Z", "getCardTier", "getBenefits", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class DiscountResponse {
    public static final int $stable = 8;
    private final List<BenefitResponse> benefits;
    private final String cardCategory;
    private final String cardNumber;
    private final String cardTier;
    private final boolean isAllowBenefit;
    private final boolean isPrimary;
    private final String pricingTier;

    public DiscountResponse(String str, String str2, String str3, boolean z, String str4, boolean z2, List<BenefitResponse> list) {
        Intrinsics.checkNotNullParameter(str, "pricingTier");
        Intrinsics.checkNotNullParameter(str2, "cardCategory");
        Intrinsics.checkNotNullParameter(str3, "cardNumber");
        Intrinsics.checkNotNullParameter(str4, "cardTier");
        Intrinsics.checkNotNullParameter(list, "benefits");
        this.pricingTier = str;
        this.cardCategory = str2;
        this.cardNumber = str3;
        this.isPrimary = z;
        this.cardTier = str4;
        this.isAllowBenefit = z2;
        this.benefits = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DiscountResponse copy$default(DiscountResponse discountResponse, String str, String str2, String str3, boolean z, String str4, boolean z2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = discountResponse.pricingTier;
        }
        if ((i & 2) != 0) {
            str2 = discountResponse.cardCategory;
        }
        if ((i & 4) != 0) {
            str3 = discountResponse.cardNumber;
        }
        if ((i & 8) != 0) {
            z = discountResponse.isPrimary;
        }
        if ((i & 16) != 0) {
            str4 = discountResponse.cardTier;
        }
        if ((i & 32) != 0) {
            z2 = discountResponse.isAllowBenefit;
        }
        if ((i & 64) != 0) {
            list = discountResponse.benefits;
        }
        boolean z3 = z2;
        List list2 = list;
        String str5 = str4;
        String str6 = str3;
        return discountResponse.copy(str, str2, str6, z, str5, z3, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPricingTier() {
        return this.pricingTier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardCategory() {
        return this.cardCategory;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardNumber() {
        return this.cardNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsPrimary() {
        return this.isPrimary;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCardTier() {
        return this.cardTier;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsAllowBenefit() {
        return this.isAllowBenefit;
    }

    public final List<BenefitResponse> component7() {
        return this.benefits;
    }

    public final DiscountResponse copy(String pricingTier, String cardCategory, String cardNumber, boolean isPrimary, String cardTier, boolean isAllowBenefit, List<BenefitResponse> benefits) {
        Intrinsics.checkNotNullParameter(pricingTier, "pricingTier");
        Intrinsics.checkNotNullParameter(cardCategory, "cardCategory");
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        Intrinsics.checkNotNullParameter(cardTier, "cardTier");
        Intrinsics.checkNotNullParameter(benefits, "benefits");
        return new DiscountResponse(pricingTier, cardCategory, cardNumber, isPrimary, cardTier, isAllowBenefit, benefits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscountResponse)) {
            return false;
        }
        DiscountResponse discountResponse = (DiscountResponse) other;
        return Intrinsics.areEqual(this.pricingTier, discountResponse.pricingTier) && Intrinsics.areEqual(this.cardCategory, discountResponse.cardCategory) && Intrinsics.areEqual(this.cardNumber, discountResponse.cardNumber) && this.isPrimary == discountResponse.isPrimary && Intrinsics.areEqual(this.cardTier, discountResponse.cardTier) && this.isAllowBenefit == discountResponse.isAllowBenefit && Intrinsics.areEqual(this.benefits, discountResponse.benefits);
    }

    public final List<BenefitResponse> getBenefits() {
        return this.benefits;
    }

    public final String getCardCategory() {
        return this.cardCategory;
    }

    public final String getCardNumber() {
        return this.cardNumber;
    }

    public final String getCardTier() {
        return this.cardTier;
    }

    public final String getPricingTier() {
        return this.pricingTier;
    }

    public int hashCode() {
        return (((((((((((this.pricingTier.hashCode() * 31) + this.cardCategory.hashCode()) * 31) + this.cardNumber.hashCode()) * 31) + Boolean.hashCode(this.isPrimary)) * 31) + this.cardTier.hashCode()) * 31) + Boolean.hashCode(this.isAllowBenefit)) * 31) + this.benefits.hashCode();
    }

    public final boolean isAllowBenefit() {
        return this.isAllowBenefit;
    }

    public final boolean isPrimary() {
        return this.isPrimary;
    }

    public String toString() {
        return "DiscountResponse(pricingTier=" + this.pricingTier + ", cardCategory=" + this.cardCategory + ", cardNumber=" + this.cardNumber + ", isPrimary=" + this.isPrimary + ", cardTier=" + this.cardTier + ", isAllowBenefit=" + this.isAllowBenefit + ", benefits=" + this.benefits + ")";
    }

    public /* synthetic */ DiscountResponse(String str, String str2, String str3, boolean z, String str4, boolean z2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z, str4, z2, (i & 64) != 0 ? CollectionsKt.emptyList() : list);
    }
}
