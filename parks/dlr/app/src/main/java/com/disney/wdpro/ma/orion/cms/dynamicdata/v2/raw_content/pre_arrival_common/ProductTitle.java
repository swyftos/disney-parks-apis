package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J/\u0010\u000f\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/ProductTitle;", "", "multiPass", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/BundleHeadingRawContent;", "singlePass", "<init>", "(Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/BundleHeadingRawContent;)V", "getMultiPass", "()Ljava/util/Map;", "getSinglePass", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/BundleHeadingRawContent;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductTitle {

    @Nullable
    private final Map<String, BundleHeadingRawContent> multiPass;

    @Nullable
    private final BundleHeadingRawContent singlePass;

    public ProductTitle(@Nullable Map<String, BundleHeadingRawContent> map, @Nullable BundleHeadingRawContent bundleHeadingRawContent) {
        this.multiPass = map;
        this.singlePass = bundleHeadingRawContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductTitle copy$default(ProductTitle productTitle, Map map, BundleHeadingRawContent bundleHeadingRawContent, int i, Object obj) {
        if ((i & 1) != 0) {
            map = productTitle.multiPass;
        }
        if ((i & 2) != 0) {
            bundleHeadingRawContent = productTitle.singlePass;
        }
        return productTitle.copy(map, bundleHeadingRawContent);
    }

    @Nullable
    public final Map<String, BundleHeadingRawContent> component1() {
        return this.multiPass;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BundleHeadingRawContent getSinglePass() {
        return this.singlePass;
    }

    @NotNull
    public final ProductTitle copy(@Nullable Map<String, BundleHeadingRawContent> multiPass, @Nullable BundleHeadingRawContent singlePass) {
        return new ProductTitle(multiPass, singlePass);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductTitle)) {
            return false;
        }
        ProductTitle productTitle = (ProductTitle) other;
        return Intrinsics.areEqual(this.multiPass, productTitle.multiPass) && Intrinsics.areEqual(this.singlePass, productTitle.singlePass);
    }

    @Nullable
    public final Map<String, BundleHeadingRawContent> getMultiPass() {
        return this.multiPass;
    }

    @Nullable
    public final BundleHeadingRawContent getSinglePass() {
        return this.singlePass;
    }

    public int hashCode() {
        Map<String, BundleHeadingRawContent> map = this.multiPass;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        BundleHeadingRawContent bundleHeadingRawContent = this.singlePass;
        return iHashCode + (bundleHeadingRawContent != null ? bundleHeadingRawContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductTitle(multiPass=" + this.multiPass + ", singlePass=" + this.singlePass + ")";
    }
}
