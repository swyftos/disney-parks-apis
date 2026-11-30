package com.disney.commerce.hkdlcommercelib.features.membership.data.response;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.models.responses.EligibilityResponse;
import com.squareup.moshi.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JM\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\""}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/EntitlementResponse;", C4Constants.LogDomain.DEFAULT, "voucherCode", C4Constants.LogDomain.DEFAULT, "plu", "eligibilities", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/EligibilityResponse;", "cardCategory", "cardNumber", "pricingTier", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVoucherCode", "()Ljava/lang/String;", "getPlu", "getEligibilities", "()Ljava/util/List;", "getCardCategory", "getCardNumber", "getPricingTier", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class EntitlementResponse {
    public static final int $stable = 8;
    private final String cardCategory;
    private final String cardNumber;
    private final List<EligibilityResponse> eligibilities;
    private final String plu;
    private final String pricingTier;
    private final String voucherCode;

    public EntitlementResponse(String str, String str2, List<EligibilityResponse> list, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "voucherCode");
        Intrinsics.checkNotNullParameter(list, "eligibilities");
        Intrinsics.checkNotNullParameter(str3, "cardCategory");
        Intrinsics.checkNotNullParameter(str4, "cardNumber");
        Intrinsics.checkNotNullParameter(str5, "pricingTier");
        this.voucherCode = str;
        this.plu = str2;
        this.eligibilities = list;
        this.cardCategory = str3;
        this.cardNumber = str4;
        this.pricingTier = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EntitlementResponse copy$default(EntitlementResponse entitlementResponse, String str, String str2, List list, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = entitlementResponse.voucherCode;
        }
        if ((i & 2) != 0) {
            str2 = entitlementResponse.plu;
        }
        if ((i & 4) != 0) {
            list = entitlementResponse.eligibilities;
        }
        if ((i & 8) != 0) {
            str3 = entitlementResponse.cardCategory;
        }
        if ((i & 16) != 0) {
            str4 = entitlementResponse.cardNumber;
        }
        if ((i & 32) != 0) {
            str5 = entitlementResponse.pricingTier;
        }
        String str6 = str4;
        String str7 = str5;
        return entitlementResponse.copy(str, str2, list, str3, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVoucherCode() {
        return this.voucherCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlu() {
        return this.plu;
    }

    public final List<EligibilityResponse> component3() {
        return this.eligibilities;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCardCategory() {
        return this.cardCategory;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCardNumber() {
        return this.cardNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPricingTier() {
        return this.pricingTier;
    }

    public final EntitlementResponse copy(String voucherCode, String plu, List<EligibilityResponse> eligibilities, String cardCategory, String cardNumber, String pricingTier) {
        Intrinsics.checkNotNullParameter(voucherCode, "voucherCode");
        Intrinsics.checkNotNullParameter(eligibilities, "eligibilities");
        Intrinsics.checkNotNullParameter(cardCategory, "cardCategory");
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        Intrinsics.checkNotNullParameter(pricingTier, "pricingTier");
        return new EntitlementResponse(voucherCode, plu, eligibilities, cardCategory, cardNumber, pricingTier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntitlementResponse)) {
            return false;
        }
        EntitlementResponse entitlementResponse = (EntitlementResponse) other;
        return Intrinsics.areEqual(this.voucherCode, entitlementResponse.voucherCode) && Intrinsics.areEqual(this.plu, entitlementResponse.plu) && Intrinsics.areEqual(this.eligibilities, entitlementResponse.eligibilities) && Intrinsics.areEqual(this.cardCategory, entitlementResponse.cardCategory) && Intrinsics.areEqual(this.cardNumber, entitlementResponse.cardNumber) && Intrinsics.areEqual(this.pricingTier, entitlementResponse.pricingTier);
    }

    public final String getCardCategory() {
        return this.cardCategory;
    }

    public final String getCardNumber() {
        return this.cardNumber;
    }

    public final List<EligibilityResponse> getEligibilities() {
        return this.eligibilities;
    }

    public final String getPlu() {
        return this.plu;
    }

    public final String getPricingTier() {
        return this.pricingTier;
    }

    public final String getVoucherCode() {
        return this.voucherCode;
    }

    public int hashCode() {
        int iHashCode = this.voucherCode.hashCode() * 31;
        String str = this.plu;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.eligibilities.hashCode()) * 31) + this.cardCategory.hashCode()) * 31) + this.cardNumber.hashCode()) * 31) + this.pricingTier.hashCode();
    }

    public String toString() {
        return "EntitlementResponse(voucherCode=" + this.voucherCode + ", plu=" + this.plu + ", eligibilities=" + this.eligibilities + ", cardCategory=" + this.cardCategory + ", cardNumber=" + this.cardNumber + ", pricingTier=" + this.pricingTier + ")";
    }
}
