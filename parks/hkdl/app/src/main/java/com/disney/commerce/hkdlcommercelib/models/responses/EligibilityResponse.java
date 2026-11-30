package com.disney.commerce.hkdlcommercelib.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JK\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/EligibilityResponse;", C4Constants.LogDomain.DEFAULT, "eligibilityId", C4Constants.LogDomain.DEFAULT, "eligibilityTypeId", "couponCode", "voucherType", "poiCodes", C4Constants.LogDomain.DEFAULT, "expiryDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getEligibilityId", "()Ljava/lang/String;", "getEligibilityTypeId", "getCouponCode", "getVoucherType", "getPoiCodes", "()Ljava/util/List;", "getExpiryDate", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class EligibilityResponse {
    public static final int $stable = 8;
    private final String couponCode;
    private final String eligibilityId;
    private final String eligibilityTypeId;
    private final String expiryDate;
    private final List<String> poiCodes;
    private final String voucherType;

    public EligibilityResponse(String str, String str2, String str3, String str4, List<String> list, String str5) {
        Intrinsics.checkNotNullParameter(str, "eligibilityId");
        Intrinsics.checkNotNullParameter(str2, "eligibilityTypeId");
        Intrinsics.checkNotNullParameter(str3, "couponCode");
        Intrinsics.checkNotNullParameter(str4, "voucherType");
        Intrinsics.checkNotNullParameter(list, "poiCodes");
        Intrinsics.checkNotNullParameter(str5, "expiryDate");
        this.eligibilityId = str;
        this.eligibilityTypeId = str2;
        this.couponCode = str3;
        this.voucherType = str4;
        this.poiCodes = list;
        this.expiryDate = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EligibilityResponse copy$default(EligibilityResponse eligibilityResponse, String str, String str2, String str3, String str4, List list, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eligibilityResponse.eligibilityId;
        }
        if ((i & 2) != 0) {
            str2 = eligibilityResponse.eligibilityTypeId;
        }
        if ((i & 4) != 0) {
            str3 = eligibilityResponse.couponCode;
        }
        if ((i & 8) != 0) {
            str4 = eligibilityResponse.voucherType;
        }
        if ((i & 16) != 0) {
            list = eligibilityResponse.poiCodes;
        }
        if ((i & 32) != 0) {
            str5 = eligibilityResponse.expiryDate;
        }
        List list2 = list;
        String str6 = str5;
        return eligibilityResponse.copy(str, str2, str3, str4, list2, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEligibilityId() {
        return this.eligibilityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEligibilityTypeId() {
        return this.eligibilityTypeId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCouponCode() {
        return this.couponCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVoucherType() {
        return this.voucherType;
    }

    public final List<String> component5() {
        return this.poiCodes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExpiryDate() {
        return this.expiryDate;
    }

    public final EligibilityResponse copy(String eligibilityId, String eligibilityTypeId, String couponCode, String voucherType, List<String> poiCodes, String expiryDate) {
        Intrinsics.checkNotNullParameter(eligibilityId, "eligibilityId");
        Intrinsics.checkNotNullParameter(eligibilityTypeId, "eligibilityTypeId");
        Intrinsics.checkNotNullParameter(couponCode, "couponCode");
        Intrinsics.checkNotNullParameter(voucherType, "voucherType");
        Intrinsics.checkNotNullParameter(poiCodes, "poiCodes");
        Intrinsics.checkNotNullParameter(expiryDate, "expiryDate");
        return new EligibilityResponse(eligibilityId, eligibilityTypeId, couponCode, voucherType, poiCodes, expiryDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EligibilityResponse)) {
            return false;
        }
        EligibilityResponse eligibilityResponse = (EligibilityResponse) other;
        return Intrinsics.areEqual(this.eligibilityId, eligibilityResponse.eligibilityId) && Intrinsics.areEqual(this.eligibilityTypeId, eligibilityResponse.eligibilityTypeId) && Intrinsics.areEqual(this.couponCode, eligibilityResponse.couponCode) && Intrinsics.areEqual(this.voucherType, eligibilityResponse.voucherType) && Intrinsics.areEqual(this.poiCodes, eligibilityResponse.poiCodes) && Intrinsics.areEqual(this.expiryDate, eligibilityResponse.expiryDate);
    }

    public final String getCouponCode() {
        return this.couponCode;
    }

    public final String getEligibilityId() {
        return this.eligibilityId;
    }

    public final String getEligibilityTypeId() {
        return this.eligibilityTypeId;
    }

    public final String getExpiryDate() {
        return this.expiryDate;
    }

    public final List<String> getPoiCodes() {
        return this.poiCodes;
    }

    public final String getVoucherType() {
        return this.voucherType;
    }

    public int hashCode() {
        return (((((((((this.eligibilityId.hashCode() * 31) + this.eligibilityTypeId.hashCode()) * 31) + this.couponCode.hashCode()) * 31) + this.voucherType.hashCode()) * 31) + this.poiCodes.hashCode()) * 31) + this.expiryDate.hashCode();
    }

    public String toString() {
        return "EligibilityResponse(eligibilityId=" + this.eligibilityId + ", eligibilityTypeId=" + this.eligibilityTypeId + ", couponCode=" + this.couponCode + ", voucherType=" + this.voucherType + ", poiCodes=" + this.poiCodes + ", expiryDate=" + this.expiryDate + ")";
    }
}
