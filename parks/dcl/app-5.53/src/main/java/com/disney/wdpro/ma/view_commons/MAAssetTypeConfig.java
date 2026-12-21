package com.disney.wdpro.ma.view_commons;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAAssetTypeConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/MAAssetTypeConfig;", "", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionSpecTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "size", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Lcom/disney/wdpro/ma/view_commons/dimension/MASize;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "getDimensionSpecTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "getSize", "()Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MAAssetTypeConfig {
    private final MAAssetType asset;
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionSpecTransformer;
    private final MAAssetTypeRendererFactory rendererFactory;
    private final MASize size;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAAssetTypeConfig)) {
            return false;
        }
        MAAssetTypeConfig mAAssetTypeConfig = (MAAssetTypeConfig) other;
        return Intrinsics.areEqual(this.rendererFactory, mAAssetTypeConfig.rendererFactory) && Intrinsics.areEqual(this.dimensionSpecTransformer, mAAssetTypeConfig.dimensionSpecTransformer) && Intrinsics.areEqual(this.size, mAAssetTypeConfig.size) && Intrinsics.areEqual(this.asset, mAAssetTypeConfig.asset);
    }

    public int hashCode() {
        return (((((this.rendererFactory.hashCode() * 31) + this.dimensionSpecTransformer.hashCode()) * 31) + this.size.hashCode()) * 31) + this.asset.hashCode();
    }

    public String toString() {
        return "MAAssetTypeConfig(rendererFactory=" + this.rendererFactory + ", dimensionSpecTransformer=" + this.dimensionSpecTransformer + ", size=" + this.size + ", asset=" + this.asset + ")";
    }

    public MAAssetTypeConfig(MAAssetTypeRendererFactory rendererFactory, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionSpecTransformer, MASize size, MAAssetType asset) {
        Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(dimensionSpecTransformer, "dimensionSpecTransformer");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(asset, "asset");
        this.rendererFactory = rendererFactory;
        this.dimensionSpecTransformer = dimensionSpecTransformer;
        this.size = size;
        this.asset = asset;
    }

    public final MAAssetTypeRendererFactory getRendererFactory() {
        return this.rendererFactory;
    }

    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getDimensionSpecTransformer() {
        return this.dimensionSpecTransformer;
    }

    public final MASize getSize() {
        return this.size;
    }

    public final MAAssetType getAsset() {
        return this.asset;
    }
}
