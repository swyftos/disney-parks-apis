package com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRNotPurchasedBannerDataConfig;", "", "notPurchasedContent", "Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRNotPurchasedBundleBannerContentConfiguration;", "imageAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "rightImageAssetType", "clickHandler", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRNotPurchasedBundleBannerContentConfiguration;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lkotlin/jvm/functions/Function0;)V", "getNotPurchasedContent", "()Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRNotPurchasedBundleBannerContentConfiguration;", "getImageAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getRightImageAssetType", "getClickHandler", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionDLRNotPurchasedBannerDataConfig {
    public static final int $stable = 8;

    @NotNull
    private final Function0<Unit> clickHandler;

    @NotNull
    private final MAAssetType imageAssetType;

    @NotNull
    private final OrionDLRNotPurchasedBundleBannerContentConfiguration notPurchasedContent;

    @NotNull
    private final MAAssetType rightImageAssetType;

    public OrionDLRNotPurchasedBannerDataConfig(@NotNull OrionDLRNotPurchasedBundleBannerContentConfiguration orionDLRNotPurchasedBundleBannerContentConfiguration, @NotNull MAAssetType mAAssetType, @NotNull MAAssetType mAAssetType2, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(orionDLRNotPurchasedBundleBannerContentConfiguration, "notPurchasedContent");
        Intrinsics.checkNotNullParameter(mAAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(mAAssetType2, "rightImageAssetType");
        Intrinsics.checkNotNullParameter(function0, "clickHandler");
        this.notPurchasedContent = orionDLRNotPurchasedBundleBannerContentConfiguration;
        this.imageAssetType = mAAssetType;
        this.rightImageAssetType = mAAssetType2;
        this.clickHandler = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionDLRNotPurchasedBannerDataConfig copy$default(OrionDLRNotPurchasedBannerDataConfig orionDLRNotPurchasedBannerDataConfig, OrionDLRNotPurchasedBundleBannerContentConfiguration orionDLRNotPurchasedBundleBannerContentConfiguration, MAAssetType mAAssetType, MAAssetType mAAssetType2, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            orionDLRNotPurchasedBundleBannerContentConfiguration = orionDLRNotPurchasedBannerDataConfig.notPurchasedContent;
        }
        if ((i & 2) != 0) {
            mAAssetType = orionDLRNotPurchasedBannerDataConfig.imageAssetType;
        }
        if ((i & 4) != 0) {
            mAAssetType2 = orionDLRNotPurchasedBannerDataConfig.rightImageAssetType;
        }
        if ((i & 8) != 0) {
            function0 = orionDLRNotPurchasedBannerDataConfig.clickHandler;
        }
        return orionDLRNotPurchasedBannerDataConfig.copy(orionDLRNotPurchasedBundleBannerContentConfiguration, mAAssetType, mAAssetType2, function0);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionDLRNotPurchasedBundleBannerContentConfiguration getNotPurchasedContent() {
        return this.notPurchasedContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAAssetType getImageAssetType() {
        return this.imageAssetType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAAssetType getRightImageAssetType() {
        return this.rightImageAssetType;
    }

    @NotNull
    public final Function0<Unit> component4() {
        return this.clickHandler;
    }

    @NotNull
    public final OrionDLRNotPurchasedBannerDataConfig copy(@NotNull OrionDLRNotPurchasedBundleBannerContentConfiguration notPurchasedContent, @NotNull MAAssetType imageAssetType, @NotNull MAAssetType rightImageAssetType, @NotNull Function0<Unit> clickHandler) {
        Intrinsics.checkNotNullParameter(notPurchasedContent, "notPurchasedContent");
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(rightImageAssetType, "rightImageAssetType");
        Intrinsics.checkNotNullParameter(clickHandler, "clickHandler");
        return new OrionDLRNotPurchasedBannerDataConfig(notPurchasedContent, imageAssetType, rightImageAssetType, clickHandler);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionDLRNotPurchasedBannerDataConfig)) {
            return false;
        }
        OrionDLRNotPurchasedBannerDataConfig orionDLRNotPurchasedBannerDataConfig = (OrionDLRNotPurchasedBannerDataConfig) other;
        return Intrinsics.areEqual(this.notPurchasedContent, orionDLRNotPurchasedBannerDataConfig.notPurchasedContent) && Intrinsics.areEqual(this.imageAssetType, orionDLRNotPurchasedBannerDataConfig.imageAssetType) && Intrinsics.areEqual(this.rightImageAssetType, orionDLRNotPurchasedBannerDataConfig.rightImageAssetType) && Intrinsics.areEqual(this.clickHandler, orionDLRNotPurchasedBannerDataConfig.clickHandler);
    }

    @NotNull
    public final Function0<Unit> getClickHandler() {
        return this.clickHandler;
    }

    @NotNull
    public final MAAssetType getImageAssetType() {
        return this.imageAssetType;
    }

    @NotNull
    public final OrionDLRNotPurchasedBundleBannerContentConfiguration getNotPurchasedContent() {
        return this.notPurchasedContent;
    }

    @NotNull
    public final MAAssetType getRightImageAssetType() {
        return this.rightImageAssetType;
    }

    public int hashCode() {
        return (((((this.notPurchasedContent.hashCode() * 31) + this.imageAssetType.hashCode()) * 31) + this.rightImageAssetType.hashCode()) * 31) + this.clickHandler.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionDLRNotPurchasedBannerDataConfig(notPurchasedContent=" + this.notPurchasedContent + ", imageAssetType=" + this.imageAssetType + ", rightImageAssetType=" + this.rightImageAssetType + ", clickHandler=" + this.clickHandler + ")";
    }
}
