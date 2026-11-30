package com.disney.wdpro.eservices_ui.dine_plans.data.dto;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0097\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0000H\u0096\u0002J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003JI\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0016\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0007HÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0014\u0010\t\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\n\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011¨\u0006#"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/Entitlement;", "Ljava/io/Serializable;", "", "couponDescription", "", "couponCode", "expired", "", "available", "issued", "redeemed", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIII)V", "getCouponDescription", "()Ljava/lang/String;", "getCouponCode", "getExpired", "()I", "getAvailable", "getIssued", "getRedeemed", "compareTo", "other", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "", "hashCode", "toString", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class Entitlement implements Serializable, Comparable<Entitlement> {
    private final int available;

    @Nullable
    private final String couponCode;

    @Nullable
    private final String couponDescription;
    private final int expired;
    private final int issued;
    private final int redeemed;

    public Entitlement() {
        this(null, null, 0, 0, 0, 0, 63, null);
    }

    public static /* synthetic */ Entitlement copy$default(Entitlement entitlement, String str, String str2, int i, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i5 & 1) != 0) {
            str = entitlement.getCouponDescription();
        }
        if ((i5 & 2) != 0) {
            str2 = entitlement.getCouponCode();
        }
        if ((i5 & 4) != 0) {
            i = entitlement.getExpired();
        }
        if ((i5 & 8) != 0) {
            i2 = entitlement.getAvailable();
        }
        if ((i5 & 16) != 0) {
            i3 = entitlement.getIssued();
        }
        if ((i5 & 32) != 0) {
            i4 = entitlement.getRedeemed();
        }
        int i6 = i3;
        int i7 = i4;
        return entitlement.copy(str, str2, i, i2, i6, i7);
    }

    @Nullable
    public final String component1() {
        return getCouponDescription();
    }

    @Nullable
    public final String component2() {
        return getCouponCode();
    }

    public final int component3() {
        return getExpired();
    }

    public final int component4() {
        return getAvailable();
    }

    public final int component5() {
        return getIssued();
    }

    public final int component6() {
        return getRedeemed();
    }

    @NotNull
    public final Entitlement copy(@Nullable String couponDescription, @Nullable String couponCode, int expired, int available, int issued, int redeemed) {
        return new Entitlement(couponDescription, couponCode, expired, available, issued, redeemed);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Entitlement)) {
            return false;
        }
        Entitlement entitlement = (Entitlement) other;
        return Intrinsics.areEqual(getCouponDescription(), entitlement.getCouponDescription()) && Intrinsics.areEqual(getCouponCode(), entitlement.getCouponCode()) && getExpired() == entitlement.getExpired() && getAvailable() == entitlement.getAvailable() && getIssued() == entitlement.getIssued() && getRedeemed() == entitlement.getRedeemed();
    }

    public int getAvailable() {
        return this.available;
    }

    @Nullable
    public String getCouponCode() {
        return this.couponCode;
    }

    @Nullable
    public String getCouponDescription() {
        return this.couponDescription;
    }

    public int getExpired() {
        return this.expired;
    }

    public int getIssued() {
        return this.issued;
    }

    public int getRedeemed() {
        return this.redeemed;
    }

    public int hashCode() {
        return ((((((((((getCouponDescription() == null ? 0 : getCouponDescription().hashCode()) * 31) + (getCouponCode() != null ? getCouponCode().hashCode() : 0)) * 31) + Integer.hashCode(getExpired())) * 31) + Integer.hashCode(getAvailable())) * 31) + Integer.hashCode(getIssued())) * 31) + Integer.hashCode(getRedeemed());
    }

    @NotNull
    public String toString() {
        return "Entitlement(couponDescription=" + getCouponDescription() + ", couponCode=" + getCouponCode() + ", expired=" + getExpired() + ", available=" + getAvailable() + ", issued=" + getIssued() + ", redeemed=" + getRedeemed() + ")";
    }

    public Entitlement(@Nullable String str, @Nullable String str2, int i, int i2, int i3, int i4) {
        this.couponDescription = str;
        this.couponCode = str2;
        this.expired = i;
        this.available = i2;
        this.issued = i3;
        this.redeemed = i4;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Entitlement other) {
        Intrinsics.checkNotNullParameter(other, "other");
        String couponCode = getCouponCode();
        Intrinsics.checkNotNull(couponCode);
        String couponCode2 = other.getCouponCode();
        Intrinsics.checkNotNull(couponCode2);
        return couponCode.compareTo(couponCode2);
    }

    public /* synthetic */ Entitlement(String str, String str2, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? null : str, (i5 & 2) != 0 ? null : str2, (i5 & 4) != 0 ? 0 : i, (i5 & 8) != 0 ? 0 : i2, (i5 & 16) != 0 ? 0 : i3, (i5 & 32) != 0 ? 0 : i4);
    }
}
