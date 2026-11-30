package com.disney.wdpro.ma.orion.compose.models.party;

import com.disney.wdpro.ma.jetpack.compose.common.MAImageConfig;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/ProductHeaderData;", "", "productAssetConfig", "Lcom/disney/wdpro/ma/jetpack/compose/common/MAImageConfig;", "titleConfig", "Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "dateConfig", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MAImageConfig;Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;)V", "getProductAssetConfig", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MAImageConfig;", "getTitleConfig", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "getDateConfig", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductHeaderData {
    public static final int $stable = MATextStyleConfig.$stable | MAImageConfig.$stable;

    @NotNull
    private final MATextStyleConfig dateConfig;

    @NotNull
    private final MAImageConfig productAssetConfig;

    @NotNull
    private final MATextStyleConfig titleConfig;

    public ProductHeaderData(@NotNull MAImageConfig mAImageConfig, @NotNull MATextStyleConfig mATextStyleConfig, @NotNull MATextStyleConfig mATextStyleConfig2) {
        Intrinsics.checkNotNullParameter(mAImageConfig, "productAssetConfig");
        Intrinsics.checkNotNullParameter(mATextStyleConfig, "titleConfig");
        Intrinsics.checkNotNullParameter(mATextStyleConfig2, "dateConfig");
        this.productAssetConfig = mAImageConfig;
        this.titleConfig = mATextStyleConfig;
        this.dateConfig = mATextStyleConfig2;
    }

    public static /* synthetic */ ProductHeaderData copy$default(ProductHeaderData productHeaderData, MAImageConfig mAImageConfig, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, int i, Object obj) {
        if ((i & 1) != 0) {
            mAImageConfig = productHeaderData.productAssetConfig;
        }
        if ((i & 2) != 0) {
            mATextStyleConfig = productHeaderData.titleConfig;
        }
        if ((i & 4) != 0) {
            mATextStyleConfig2 = productHeaderData.dateConfig;
        }
        return productHeaderData.copy(mAImageConfig, mATextStyleConfig, mATextStyleConfig2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAImageConfig getProductAssetConfig() {
        return this.productAssetConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MATextStyleConfig getTitleConfig() {
        return this.titleConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MATextStyleConfig getDateConfig() {
        return this.dateConfig;
    }

    @NotNull
    public final ProductHeaderData copy(@NotNull MAImageConfig productAssetConfig, @NotNull MATextStyleConfig titleConfig, @NotNull MATextStyleConfig dateConfig) {
        Intrinsics.checkNotNullParameter(productAssetConfig, "productAssetConfig");
        Intrinsics.checkNotNullParameter(titleConfig, "titleConfig");
        Intrinsics.checkNotNullParameter(dateConfig, "dateConfig");
        return new ProductHeaderData(productAssetConfig, titleConfig, dateConfig);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductHeaderData)) {
            return false;
        }
        ProductHeaderData productHeaderData = (ProductHeaderData) other;
        return Intrinsics.areEqual(this.productAssetConfig, productHeaderData.productAssetConfig) && Intrinsics.areEqual(this.titleConfig, productHeaderData.titleConfig) && Intrinsics.areEqual(this.dateConfig, productHeaderData.dateConfig);
    }

    @NotNull
    public final MATextStyleConfig getDateConfig() {
        return this.dateConfig;
    }

    @NotNull
    public final MAImageConfig getProductAssetConfig() {
        return this.productAssetConfig;
    }

    @NotNull
    public final MATextStyleConfig getTitleConfig() {
        return this.titleConfig;
    }

    public int hashCode() {
        return (((this.productAssetConfig.hashCode() * 31) + this.titleConfig.hashCode()) * 31) + this.dateConfig.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProductHeaderData(productAssetConfig=" + this.productAssetConfig + ", titleConfig=" + this.titleConfig + ", dateConfig=" + this.dateConfig + ")";
    }
}
