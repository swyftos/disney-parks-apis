package com.disney.wdpro.ma.view_commons;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/MAAssetTypeConfig;", "", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "dimensionSpecTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "size", "Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Lcom/disney/wdpro/ma/view_commons/dimension/MASize;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getDimensionSpecTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "getSize", "()Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAAssetTypeConfig {

    @NotNull
    private final MAAssetType asset;

    @NotNull
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionSpecTransformer;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @NotNull
    private final MASize size;

    public MAAssetTypeConfig(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, @NotNull MASize mASize, @NotNull MAAssetType mAAssetType) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionSpecTransformer");
        Intrinsics.checkNotNullParameter(mASize, "size");
        Intrinsics.checkNotNullParameter(mAAssetType, "asset");
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.dimensionSpecTransformer = mADimensionSpecTransformer;
        this.size = mASize;
        this.asset = mAAssetType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAAssetTypeConfig copy$default(MAAssetTypeConfig mAAssetTypeConfig, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MADimensionSpecTransformer mADimensionSpecTransformer, MASize mASize, MAAssetType mAAssetType, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetTypeRendererFactory = mAAssetTypeConfig.rendererFactory;
        }
        if ((i & 2) != 0) {
            mADimensionSpecTransformer = mAAssetTypeConfig.dimensionSpecTransformer;
        }
        if ((i & 4) != 0) {
            mASize = mAAssetTypeConfig.size;
        }
        if ((i & 8) != 0) {
            mAAssetType = mAAssetTypeConfig.asset;
        }
        return mAAssetTypeConfig.copy(mAAssetTypeRendererFactory, mADimensionSpecTransformer, mASize, mAAssetType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetTypeRendererFactory getRendererFactory() {
        return this.rendererFactory;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> component2() {
        return this.dimensionSpecTransformer;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MASize getSize() {
        return this.size;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAAssetType getAsset() {
        return this.asset;
    }

    @NotNull
    public final MAAssetTypeConfig copy(@NotNull MAAssetTypeRendererFactory rendererFactory, @NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionSpecTransformer, @NotNull MASize size, @NotNull MAAssetType asset) {
        Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(dimensionSpecTransformer, "dimensionSpecTransformer");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(asset, "asset");
        return new MAAssetTypeConfig(rendererFactory, dimensionSpecTransformer, size, asset);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAAssetTypeConfig)) {
            return false;
        }
        MAAssetTypeConfig mAAssetTypeConfig = (MAAssetTypeConfig) other;
        return Intrinsics.areEqual(this.rendererFactory, mAAssetTypeConfig.rendererFactory) && Intrinsics.areEqual(this.dimensionSpecTransformer, mAAssetTypeConfig.dimensionSpecTransformer) && Intrinsics.areEqual(this.size, mAAssetTypeConfig.size) && Intrinsics.areEqual(this.asset, mAAssetTypeConfig.asset);
    }

    @NotNull
    public final MAAssetType getAsset() {
        return this.asset;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getDimensionSpecTransformer() {
        return this.dimensionSpecTransformer;
    }

    @NotNull
    public final MAAssetTypeRendererFactory getRendererFactory() {
        return this.rendererFactory;
    }

    @NotNull
    public final MASize getSize() {
        return this.size;
    }

    public int hashCode() {
        return (((((this.rendererFactory.hashCode() * 31) + this.dimensionSpecTransformer.hashCode()) * 31) + this.size.hashCode()) * 31) + this.asset.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAAssetTypeConfig(rendererFactory=" + this.rendererFactory + ", dimensionSpecTransformer=" + this.dimensionSpecTransformer + ", size=" + this.size + ", asset=" + this.asset + ")";
    }
}
