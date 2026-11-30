package com.disney.wdpro.eservices_ui.dine_plans.data.dto;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0097\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0000H\u0096\u0002J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0010HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/Coupon;", "Ljava/io/Serializable;", "", "couponDescription", "", "couponCode", "transactionType", "count", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCouponDescription", "()Ljava/lang/String;", "getCouponCode", "getTransactionType", "getCount", "compareTo", "", "other", "component1", "component2", "component3", "component4", "copy", "equals", "", "", "hashCode", "toString", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class Coupon implements Serializable, Comparable<Coupon> {

    @Nullable
    private final String count;

    @Nullable
    private final String couponCode;

    @Nullable
    private final String couponDescription;

    @Nullable
    private final String transactionType;

    public Coupon() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ Coupon copy$default(Coupon coupon, String str, String str2, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = coupon.getCouponDescription();
        }
        if ((i & 2) != 0) {
            str2 = coupon.getCouponCode();
        }
        if ((i & 4) != 0) {
            str3 = coupon.getTransactionType();
        }
        if ((i & 8) != 0) {
            str4 = coupon.getCount();
        }
        return coupon.copy(str, str2, str3, str4);
    }

    @Nullable
    public final String component1() {
        return getCouponDescription();
    }

    @Nullable
    public final String component2() {
        return getCouponCode();
    }

    @Nullable
    public final String component3() {
        return getTransactionType();
    }

    @Nullable
    public final String component4() {
        return getCount();
    }

    @NotNull
    public final Coupon copy(@Nullable String couponDescription, @Nullable String couponCode, @Nullable String transactionType, @Nullable String count) {
        return new Coupon(couponDescription, couponCode, transactionType, count);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Coupon)) {
            return false;
        }
        Coupon coupon = (Coupon) other;
        return Intrinsics.areEqual(getCouponDescription(), coupon.getCouponDescription()) && Intrinsics.areEqual(getCouponCode(), coupon.getCouponCode()) && Intrinsics.areEqual(getTransactionType(), coupon.getTransactionType()) && Intrinsics.areEqual(getCount(), coupon.getCount());
    }

    @Nullable
    public String getCount() {
        return this.count;
    }

    @Nullable
    public String getCouponCode() {
        return this.couponCode;
    }

    @Nullable
    public String getCouponDescription() {
        return this.couponDescription;
    }

    @Nullable
    public String getTransactionType() {
        return this.transactionType;
    }

    public int hashCode() {
        return ((((((getCouponDescription() == null ? 0 : getCouponDescription().hashCode()) * 31) + (getCouponCode() == null ? 0 : getCouponCode().hashCode())) * 31) + (getTransactionType() == null ? 0 : getTransactionType().hashCode())) * 31) + (getCount() != null ? getCount().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Coupon(couponDescription=" + getCouponDescription() + ", couponCode=" + getCouponCode() + ", transactionType=" + getTransactionType() + ", count=" + getCount() + ")";
    }

    public Coupon(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.couponDescription = str;
        this.couponCode = str2;
        this.transactionType = str3;
        this.count = str4;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Coupon other) {
        Intrinsics.checkNotNullParameter(other, "other");
        String couponCode = getCouponCode();
        Intrinsics.checkNotNull(couponCode);
        String couponCode2 = other.getCouponCode();
        Intrinsics.checkNotNull(couponCode2);
        return couponCode.compareTo(couponCode2);
    }

    public /* synthetic */ Coupon(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }
}
