package com.disney.commerce.hkdlcommercelib.features.membership.data.response;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/BenefitResponse;", C4Constants.LogDomain.DEFAULT, "discountCode", C4Constants.LogDomain.DEFAULT, "discountName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDiscountCode", "()Ljava/lang/String;", "getDiscountName", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class BenefitResponse {
    public static final int $stable = 0;
    private final String discountCode;
    private final String discountName;

    public BenefitResponse(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "discountCode");
        Intrinsics.checkNotNullParameter(str2, "discountName");
        this.discountCode = str;
        this.discountName = str2;
    }

    public static /* synthetic */ BenefitResponse copy$default(BenefitResponse benefitResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = benefitResponse.discountCode;
        }
        if ((i & 2) != 0) {
            str2 = benefitResponse.discountName;
        }
        return benefitResponse.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDiscountCode() {
        return this.discountCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDiscountName() {
        return this.discountName;
    }

    public final BenefitResponse copy(String discountCode, String discountName) {
        Intrinsics.checkNotNullParameter(discountCode, "discountCode");
        Intrinsics.checkNotNullParameter(discountName, "discountName");
        return new BenefitResponse(discountCode, discountName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BenefitResponse)) {
            return false;
        }
        BenefitResponse benefitResponse = (BenefitResponse) other;
        return Intrinsics.areEqual(this.discountCode, benefitResponse.discountCode) && Intrinsics.areEqual(this.discountName, benefitResponse.discountName);
    }

    public final String getDiscountCode() {
        return this.discountCode;
    }

    public final String getDiscountName() {
        return this.discountName;
    }

    public int hashCode() {
        return (this.discountCode.hashCode() * 31) + this.discountName.hashCode();
    }

    public String toString() {
        return "BenefitResponse(discountCode=" + this.discountCode + ", discountName=" + this.discountName + ")";
    }
}
