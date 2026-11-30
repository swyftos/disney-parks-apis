package com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionPurchasedBannerDataConfig;", "", "purchasedContent", "Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionPurchasedBundleBannerContentConfiguration;", "imageAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "backgroundImage", "buttonAssetType", "clickHandler", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionPurchasedBundleBannerContentConfiguration;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lkotlin/jvm/functions/Function0;)V", "getPurchasedContent", "()Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionPurchasedBundleBannerContentConfiguration;", "getImageAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getBackgroundImage", "getButtonAssetType", "getClickHandler", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPurchasedBannerDataConfig {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType backgroundImage;

    @NotNull
    private final MAAssetType buttonAssetType;

    @NotNull
    private final Function0<Unit> clickHandler;

    @NotNull
    private final MAAssetType imageAssetType;

    @NotNull
    private final OrionPurchasedBundleBannerContentConfiguration purchasedContent;

    public OrionPurchasedBannerDataConfig(@NotNull OrionPurchasedBundleBannerContentConfiguration orionPurchasedBundleBannerContentConfiguration, @NotNull MAAssetType mAAssetType, @NotNull MAAssetType mAAssetType2, @NotNull MAAssetType mAAssetType3, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(orionPurchasedBundleBannerContentConfiguration, "purchasedContent");
        Intrinsics.checkNotNullParameter(mAAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(mAAssetType2, "backgroundImage");
        Intrinsics.checkNotNullParameter(mAAssetType3, "buttonAssetType");
        Intrinsics.checkNotNullParameter(function0, "clickHandler");
        this.purchasedContent = orionPurchasedBundleBannerContentConfiguration;
        this.imageAssetType = mAAssetType;
        this.backgroundImage = mAAssetType2;
        this.buttonAssetType = mAAssetType3;
        this.clickHandler = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPurchasedBannerDataConfig copy$default(OrionPurchasedBannerDataConfig orionPurchasedBannerDataConfig, OrionPurchasedBundleBannerContentConfiguration orionPurchasedBundleBannerContentConfiguration, MAAssetType mAAssetType, MAAssetType mAAssetType2, MAAssetType mAAssetType3, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            orionPurchasedBundleBannerContentConfiguration = orionPurchasedBannerDataConfig.purchasedContent;
        }
        if ((i & 2) != 0) {
            mAAssetType = orionPurchasedBannerDataConfig.imageAssetType;
        }
        if ((i & 4) != 0) {
            mAAssetType2 = orionPurchasedBannerDataConfig.backgroundImage;
        }
        if ((i & 8) != 0) {
            mAAssetType3 = orionPurchasedBannerDataConfig.buttonAssetType;
        }
        if ((i & 16) != 0) {
            function0 = orionPurchasedBannerDataConfig.clickHandler;
        }
        Function0 function1 = function0;
        MAAssetType mAAssetType4 = mAAssetType2;
        return orionPurchasedBannerDataConfig.copy(orionPurchasedBundleBannerContentConfiguration, mAAssetType, mAAssetType4, mAAssetType3, function1);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionPurchasedBundleBannerContentConfiguration getPurchasedContent() {
        return this.purchasedContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAAssetType getImageAssetType() {
        return this.imageAssetType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAAssetType getBackgroundImage() {
        return this.backgroundImage;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAAssetType getButtonAssetType() {
        return this.buttonAssetType;
    }

    @NotNull
    public final Function0<Unit> component5() {
        return this.clickHandler;
    }

    @NotNull
    public final OrionPurchasedBannerDataConfig copy(@NotNull OrionPurchasedBundleBannerContentConfiguration purchasedContent, @NotNull MAAssetType imageAssetType, @NotNull MAAssetType backgroundImage, @NotNull MAAssetType buttonAssetType, @NotNull Function0<Unit> clickHandler) {
        Intrinsics.checkNotNullParameter(purchasedContent, "purchasedContent");
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(backgroundImage, "backgroundImage");
        Intrinsics.checkNotNullParameter(buttonAssetType, "buttonAssetType");
        Intrinsics.checkNotNullParameter(clickHandler, "clickHandler");
        return new OrionPurchasedBannerDataConfig(purchasedContent, imageAssetType, backgroundImage, buttonAssetType, clickHandler);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPurchasedBannerDataConfig)) {
            return false;
        }
        OrionPurchasedBannerDataConfig orionPurchasedBannerDataConfig = (OrionPurchasedBannerDataConfig) other;
        return Intrinsics.areEqual(this.purchasedContent, orionPurchasedBannerDataConfig.purchasedContent) && Intrinsics.areEqual(this.imageAssetType, orionPurchasedBannerDataConfig.imageAssetType) && Intrinsics.areEqual(this.backgroundImage, orionPurchasedBannerDataConfig.backgroundImage) && Intrinsics.areEqual(this.buttonAssetType, orionPurchasedBannerDataConfig.buttonAssetType) && Intrinsics.areEqual(this.clickHandler, orionPurchasedBannerDataConfig.clickHandler);
    }

    @NotNull
    public final MAAssetType getBackgroundImage() {
        return this.backgroundImage;
    }

    @NotNull
    public final MAAssetType getButtonAssetType() {
        return this.buttonAssetType;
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
    public final OrionPurchasedBundleBannerContentConfiguration getPurchasedContent() {
        return this.purchasedContent;
    }

    public int hashCode() {
        return (((((((this.purchasedContent.hashCode() * 31) + this.imageAssetType.hashCode()) * 31) + this.backgroundImage.hashCode()) * 31) + this.buttonAssetType.hashCode()) * 31) + this.clickHandler.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPurchasedBannerDataConfig(purchasedContent=" + this.purchasedContent + ", imageAssetType=" + this.imageAssetType + ", backgroundImage=" + this.backgroundImage + ", buttonAssetType=" + this.buttonAssetType + ", clickHandler=" + this.clickHandler + ")";
    }
}
