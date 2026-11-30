package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003JJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006 "}, d2 = {"Lcom/disney/wdpro/recommender/services/model/MobileOrder;", "Ljava/io/Serializable;", "earlyGracePeriod", "", "lateGracePeriod", "orderVisibleUntil", "", "orderState", "ctaText", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEarlyGracePeriod", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLateGracePeriod", "getOrderVisibleUntil", "()Ljava/lang/String;", "getOrderState", "getCtaText", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/MobileOrder;", "equals", "", "other", "", "hashCode", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class MobileOrder implements Serializable {

    @Nullable
    private final String ctaText;

    @Nullable
    private final Integer earlyGracePeriod;

    @Nullable
    private final Integer lateGracePeriod;

    @Nullable
    private final String orderState;

    @Nullable
    private final String orderVisibleUntil;

    public MobileOrder() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ MobileOrder copy$default(MobileOrder mobileOrder, Integer num, Integer num2, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = mobileOrder.earlyGracePeriod;
        }
        if ((i & 2) != 0) {
            num2 = mobileOrder.lateGracePeriod;
        }
        if ((i & 4) != 0) {
            str = mobileOrder.orderVisibleUntil;
        }
        if ((i & 8) != 0) {
            str2 = mobileOrder.orderState;
        }
        if ((i & 16) != 0) {
            str3 = mobileOrder.ctaText;
        }
        String str4 = str3;
        String str5 = str;
        return mobileOrder.copy(num, num2, str5, str2, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getEarlyGracePeriod() {
        return this.earlyGracePeriod;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getLateGracePeriod() {
        return this.lateGracePeriod;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderVisibleUntil() {
        return this.orderVisibleUntil;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOrderState() {
        return this.orderState;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    @NotNull
    public final MobileOrder copy(@Nullable Integer earlyGracePeriod, @Nullable Integer lateGracePeriod, @Nullable String orderVisibleUntil, @Nullable String orderState, @Nullable String ctaText) {
        return new MobileOrder(earlyGracePeriod, lateGracePeriod, orderVisibleUntil, orderState, ctaText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrder)) {
            return false;
        }
        MobileOrder mobileOrder = (MobileOrder) other;
        return Intrinsics.areEqual(this.earlyGracePeriod, mobileOrder.earlyGracePeriod) && Intrinsics.areEqual(this.lateGracePeriod, mobileOrder.lateGracePeriod) && Intrinsics.areEqual(this.orderVisibleUntil, mobileOrder.orderVisibleUntil) && Intrinsics.areEqual(this.orderState, mobileOrder.orderState) && Intrinsics.areEqual(this.ctaText, mobileOrder.ctaText);
    }

    @Nullable
    public final String getCtaText() {
        return this.ctaText;
    }

    @Nullable
    public final Integer getEarlyGracePeriod() {
        return this.earlyGracePeriod;
    }

    @Nullable
    public final Integer getLateGracePeriod() {
        return this.lateGracePeriod;
    }

    @Nullable
    public final String getOrderState() {
        return this.orderState;
    }

    @Nullable
    public final String getOrderVisibleUntil() {
        return this.orderVisibleUntil;
    }

    public int hashCode() {
        Integer num = this.earlyGracePeriod;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.lateGracePeriod;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.orderVisibleUntil;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.orderState;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ctaText;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MobileOrder(earlyGracePeriod=" + this.earlyGracePeriod + ", lateGracePeriod=" + this.lateGracePeriod + ", orderVisibleUntil=" + this.orderVisibleUntil + ", orderState=" + this.orderState + ", ctaText=" + this.ctaText + ")";
    }

    public MobileOrder(@Nullable Integer num, @Nullable Integer num2, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.earlyGracePeriod = num;
        this.lateGracePeriod = num2;
        this.orderVisibleUntil = str;
        this.orderState = str2;
        this.ctaText = str3;
    }

    public /* synthetic */ MobileOrder(Integer num, Integer num2, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3);
    }
}
