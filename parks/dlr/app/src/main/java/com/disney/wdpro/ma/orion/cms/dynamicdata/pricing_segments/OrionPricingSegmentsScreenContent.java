package com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0003J#\u0010\u000b\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentsScreenContent;", "", "product", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentProductType;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentScreenContent;", "<init>", "(Ljava/util/Map;)V", "getProduct", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPricingSegmentsScreenContent {

    @Nullable
    private final Map<OrionPricingSegmentProductType, OrionPricingSegmentScreenContent> product;

    public OrionPricingSegmentsScreenContent(@Nullable Map<OrionPricingSegmentProductType, OrionPricingSegmentScreenContent> map) {
        this.product = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPricingSegmentsScreenContent copy$default(OrionPricingSegmentsScreenContent orionPricingSegmentsScreenContent, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = orionPricingSegmentsScreenContent.product;
        }
        return orionPricingSegmentsScreenContent.copy(map);
    }

    @Nullable
    public final Map<OrionPricingSegmentProductType, OrionPricingSegmentScreenContent> component1() {
        return this.product;
    }

    @NotNull
    public final OrionPricingSegmentsScreenContent copy(@Nullable Map<OrionPricingSegmentProductType, OrionPricingSegmentScreenContent> product) {
        return new OrionPricingSegmentsScreenContent(product);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrionPricingSegmentsScreenContent) && Intrinsics.areEqual(this.product, ((OrionPricingSegmentsScreenContent) other).product);
    }

    @Nullable
    public final Map<OrionPricingSegmentProductType, OrionPricingSegmentScreenContent> getProduct() {
        return this.product;
    }

    public int hashCode() {
        Map<OrionPricingSegmentProductType, OrionPricingSegmentScreenContent> map = this.product;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPricingSegmentsScreenContent(product=" + this.product + ")";
    }
}
