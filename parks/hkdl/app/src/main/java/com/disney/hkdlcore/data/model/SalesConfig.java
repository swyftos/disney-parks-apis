package com.disney.hkdlcore.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u0013\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fHÆ\u0003J^\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0005HÖ\u0001J\t\u0010'\u001a\u00020\bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/disney/hkdlcore/data/model/SalesConfig;", C4Constants.LogDomain.DEFAULT, "allowOffer", C4Constants.LogDomain.DEFAULT, "minQtyAllowedPerOrder", C4Constants.LogDomain.DEFAULT, "maxQtyAllowedPerOrder", "orderFlow", C4Constants.LogDomain.DEFAULT, "orderOptions", "Lcom/disney/hkdlcore/data/model/OrderOptions;", "recommendedProductIds", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/disney/hkdlcore/data/model/OrderOptions;Ljava/util/List;)V", "getAllowOffer", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMinQtyAllowedPerOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxQtyAllowedPerOrder", "getOrderFlow", "()Ljava/lang/String;", "getOrderOptions", "()Lcom/disney/hkdlcore/data/model/OrderOptions;", "getRecommendedProductIds", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/disney/hkdlcore/data/model/OrderOptions;Ljava/util/List;)Lcom/disney/hkdlcore/data/model/SalesConfig;", "equals", "other", "hashCode", "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class SalesConfig {
    public static final int $stable = 8;
    private final Boolean allowOffer;
    private final Integer maxQtyAllowedPerOrder;
    private final Integer minQtyAllowedPerOrder;
    private final String orderFlow;
    private final OrderOptions orderOptions;
    private final List<String> recommendedProductIds;

    public SalesConfig() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SalesConfig copy$default(SalesConfig salesConfig, Boolean bool, Integer num, Integer num2, String str, OrderOptions orderOptions, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = salesConfig.allowOffer;
        }
        if ((i & 2) != 0) {
            num = salesConfig.minQtyAllowedPerOrder;
        }
        if ((i & 4) != 0) {
            num2 = salesConfig.maxQtyAllowedPerOrder;
        }
        if ((i & 8) != 0) {
            str = salesConfig.orderFlow;
        }
        if ((i & 16) != 0) {
            orderOptions = salesConfig.orderOptions;
        }
        if ((i & 32) != 0) {
            list = salesConfig.recommendedProductIds;
        }
        OrderOptions orderOptions2 = orderOptions;
        List list2 = list;
        return salesConfig.copy(bool, num, num2, str, orderOptions2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAllowOffer() {
        return this.allowOffer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMinQtyAllowedPerOrder() {
        return this.minQtyAllowedPerOrder;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMaxQtyAllowedPerOrder() {
        return this.maxQtyAllowedPerOrder;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOrderFlow() {
        return this.orderFlow;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrderOptions getOrderOptions() {
        return this.orderOptions;
    }

    public final List<String> component6() {
        return this.recommendedProductIds;
    }

    public final SalesConfig copy(Boolean allowOffer, Integer minQtyAllowedPerOrder, Integer maxQtyAllowedPerOrder, String orderFlow, OrderOptions orderOptions, List<String> recommendedProductIds) {
        return new SalesConfig(allowOffer, minQtyAllowedPerOrder, maxQtyAllowedPerOrder, orderFlow, orderOptions, recommendedProductIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SalesConfig)) {
            return false;
        }
        SalesConfig salesConfig = (SalesConfig) other;
        return Intrinsics.areEqual(this.allowOffer, salesConfig.allowOffer) && Intrinsics.areEqual(this.minQtyAllowedPerOrder, salesConfig.minQtyAllowedPerOrder) && Intrinsics.areEqual(this.maxQtyAllowedPerOrder, salesConfig.maxQtyAllowedPerOrder) && Intrinsics.areEqual(this.orderFlow, salesConfig.orderFlow) && Intrinsics.areEqual(this.orderOptions, salesConfig.orderOptions) && Intrinsics.areEqual(this.recommendedProductIds, salesConfig.recommendedProductIds);
    }

    public final Boolean getAllowOffer() {
        return this.allowOffer;
    }

    public final Integer getMaxQtyAllowedPerOrder() {
        return this.maxQtyAllowedPerOrder;
    }

    public final Integer getMinQtyAllowedPerOrder() {
        return this.minQtyAllowedPerOrder;
    }

    public final String getOrderFlow() {
        return this.orderFlow;
    }

    public final OrderOptions getOrderOptions() {
        return this.orderOptions;
    }

    public final List<String> getRecommendedProductIds() {
        return this.recommendedProductIds;
    }

    public int hashCode() {
        Boolean bool = this.allowOffer;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.minQtyAllowedPerOrder;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxQtyAllowedPerOrder;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.orderFlow;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        OrderOptions orderOptions = this.orderOptions;
        int iHashCode5 = (iHashCode4 + (orderOptions == null ? 0 : orderOptions.hashCode())) * 31;
        List<String> list = this.recommendedProductIds;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "SalesConfig(allowOffer=" + this.allowOffer + ", minQtyAllowedPerOrder=" + this.minQtyAllowedPerOrder + ", maxQtyAllowedPerOrder=" + this.maxQtyAllowedPerOrder + ", orderFlow=" + this.orderFlow + ", orderOptions=" + this.orderOptions + ", recommendedProductIds=" + this.recommendedProductIds + ")";
    }

    public SalesConfig(Boolean bool, Integer num, Integer num2, String str, OrderOptions orderOptions, List<String> list) {
        this.allowOffer = bool;
        this.minQtyAllowedPerOrder = num;
        this.maxQtyAllowedPerOrder = num2;
        this.orderFlow = str;
        this.orderOptions = orderOptions;
        this.recommendedProductIds = list;
    }

    public /* synthetic */ SalesConfig(Boolean bool, Integer num, Integer num2, String str, OrderOptions orderOptions, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : orderOptions, (i & 32) != 0 ? null : list);
    }
}
