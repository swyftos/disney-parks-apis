package com.disney.commerce.hkdlcommercelib.domain.entity.response;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\bHÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001bJb\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0018\u0010\u0012R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0019\u0010\u0012R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/Price;", C4Constants.LogDomain.DEFAULT, "originalPrice", C4Constants.LogDomain.DEFAULT, "netPrice", "code", C4Constants.LogDomain.DEFAULT, "resultType", C4Constants.LogDomain.DEFAULT, "discountPercentage", "discountAmount", "maRelated", C4Constants.LogDomain.DEFAULT, "<init>", "(DLjava/lang/Double;Ljava/lang/String;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;)V", "getOriginalPrice", "()D", "getNetPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCode", "()Ljava/lang/String;", "getResultType", "()Ljava/util/List;", "getDiscountPercentage", "getDiscountAmount", "getMaRelated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(DLjava/lang/Double;Ljava/lang/String;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;)Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/Price;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Price {
    public static final int $stable = 8;
    private final String code;
    private final Double discountAmount;
    private final Double discountPercentage;
    private final Boolean maRelated;
    private final Double netPrice;
    private final double originalPrice;
    private final List<String> resultType;

    public Price(double d, Double d2, String str, List<String> list, Double d3, Double d4, Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "code");
        Intrinsics.checkNotNullParameter(list, "resultType");
        this.originalPrice = d;
        this.netPrice = d2;
        this.code = str;
        this.resultType = list;
        this.discountPercentage = d3;
        this.discountAmount = d4;
        this.maRelated = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Price copy$default(Price price, double d, Double d2, String str, List list, Double d3, Double d4, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            d = price.originalPrice;
        }
        double d5 = d;
        if ((i & 2) != 0) {
            d2 = price.netPrice;
        }
        Double d6 = d2;
        if ((i & 4) != 0) {
            str = price.code;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            list = price.resultType;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            d3 = price.discountPercentage;
        }
        return price.copy(d5, d6, str2, list2, d3, (i & 32) != 0 ? price.discountAmount : d4, (i & 64) != 0 ? price.maRelated : bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getOriginalPrice() {
        return this.originalPrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getNetPrice() {
        return this.netPrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    public final List<String> component4() {
        return this.resultType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getDiscountPercentage() {
        return this.discountPercentage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getDiscountAmount() {
        return this.discountAmount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getMaRelated() {
        return this.maRelated;
    }

    public final Price copy(double originalPrice, Double netPrice, String code, List<String> resultType, Double discountPercentage, Double discountAmount, Boolean maRelated) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        return new Price(originalPrice, netPrice, code, resultType, discountPercentage, discountAmount, maRelated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Price)) {
            return false;
        }
        Price price = (Price) other;
        return Double.compare(this.originalPrice, price.originalPrice) == 0 && Intrinsics.areEqual(this.netPrice, price.netPrice) && Intrinsics.areEqual(this.code, price.code) && Intrinsics.areEqual(this.resultType, price.resultType) && Intrinsics.areEqual(this.discountPercentage, price.discountPercentage) && Intrinsics.areEqual(this.discountAmount, price.discountAmount) && Intrinsics.areEqual(this.maRelated, price.maRelated);
    }

    public final String getCode() {
        return this.code;
    }

    public final Double getDiscountAmount() {
        return this.discountAmount;
    }

    public final Double getDiscountPercentage() {
        return this.discountPercentage;
    }

    public final Boolean getMaRelated() {
        return this.maRelated;
    }

    public final Double getNetPrice() {
        return this.netPrice;
    }

    public final double getOriginalPrice() {
        return this.originalPrice;
    }

    public final List<String> getResultType() {
        return this.resultType;
    }

    public int hashCode() {
        int iHashCode = Double.hashCode(this.originalPrice) * 31;
        Double d = this.netPrice;
        int iHashCode2 = (((((iHashCode + (d == null ? 0 : d.hashCode())) * 31) + this.code.hashCode()) * 31) + this.resultType.hashCode()) * 31;
        Double d2 = this.discountPercentage;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.discountAmount;
        int iHashCode4 = (iHashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Boolean bool = this.maRelated;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "Price(originalPrice=" + this.originalPrice + ", netPrice=" + this.netPrice + ", code=" + this.code + ", resultType=" + this.resultType + ", discountPercentage=" + this.discountPercentage + ", discountAmount=" + this.discountAmount + ", maRelated=" + this.maRelated + ")";
    }
}
