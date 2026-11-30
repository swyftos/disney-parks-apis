package com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRHasPremiumBundleDataConfig;", "", "premiumContent", "Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRHasPremiumBundleContentConfiguration;", "rightImageAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "clickHandler", "Lkotlin/Function0;", "", "backgroundImage", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRHasPremiumBundleContentConfiguration;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getPremiumContent", "()Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRHasPremiumBundleContentConfiguration;", "getRightImageAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getClickHandler", "()Lkotlin/jvm/functions/Function0;", "getBackgroundImage", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionDLRHasPremiumBundleDataConfig {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType backgroundImage;

    @NotNull
    private final Function0<Unit> clickHandler;

    @NotNull
    private final OrionDLRHasPremiumBundleContentConfiguration premiumContent;

    @NotNull
    private final MAAssetType rightImageAssetType;

    public OrionDLRHasPremiumBundleDataConfig(@NotNull OrionDLRHasPremiumBundleContentConfiguration orionDLRHasPremiumBundleContentConfiguration, @NotNull MAAssetType mAAssetType, @NotNull Function0<Unit> function0, @NotNull MAAssetType mAAssetType2) {
        Intrinsics.checkNotNullParameter(orionDLRHasPremiumBundleContentConfiguration, "premiumContent");
        Intrinsics.checkNotNullParameter(mAAssetType, "rightImageAssetType");
        Intrinsics.checkNotNullParameter(function0, "clickHandler");
        Intrinsics.checkNotNullParameter(mAAssetType2, "backgroundImage");
        this.premiumContent = orionDLRHasPremiumBundleContentConfiguration;
        this.rightImageAssetType = mAAssetType;
        this.clickHandler = function0;
        this.backgroundImage = mAAssetType2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionDLRHasPremiumBundleDataConfig copy$default(OrionDLRHasPremiumBundleDataConfig orionDLRHasPremiumBundleDataConfig, OrionDLRHasPremiumBundleContentConfiguration orionDLRHasPremiumBundleContentConfiguration, MAAssetType mAAssetType, Function0 function0, MAAssetType mAAssetType2, int i, Object obj) {
        if ((i & 1) != 0) {
            orionDLRHasPremiumBundleContentConfiguration = orionDLRHasPremiumBundleDataConfig.premiumContent;
        }
        if ((i & 2) != 0) {
            mAAssetType = orionDLRHasPremiumBundleDataConfig.rightImageAssetType;
        }
        if ((i & 4) != 0) {
            function0 = orionDLRHasPremiumBundleDataConfig.clickHandler;
        }
        if ((i & 8) != 0) {
            mAAssetType2 = orionDLRHasPremiumBundleDataConfig.backgroundImage;
        }
        return orionDLRHasPremiumBundleDataConfig.copy(orionDLRHasPremiumBundleContentConfiguration, mAAssetType, function0, mAAssetType2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionDLRHasPremiumBundleContentConfiguration getPremiumContent() {
        return this.premiumContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAAssetType getRightImageAssetType() {
        return this.rightImageAssetType;
    }

    @NotNull
    public final Function0<Unit> component3() {
        return this.clickHandler;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAAssetType getBackgroundImage() {
        return this.backgroundImage;
    }

    @NotNull
    public final OrionDLRHasPremiumBundleDataConfig copy(@NotNull OrionDLRHasPremiumBundleContentConfiguration premiumContent, @NotNull MAAssetType rightImageAssetType, @NotNull Function0<Unit> clickHandler, @NotNull MAAssetType backgroundImage) {
        Intrinsics.checkNotNullParameter(premiumContent, "premiumContent");
        Intrinsics.checkNotNullParameter(rightImageAssetType, "rightImageAssetType");
        Intrinsics.checkNotNullParameter(clickHandler, "clickHandler");
        Intrinsics.checkNotNullParameter(backgroundImage, "backgroundImage");
        return new OrionDLRHasPremiumBundleDataConfig(premiumContent, rightImageAssetType, clickHandler, backgroundImage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionDLRHasPremiumBundleDataConfig)) {
            return false;
        }
        OrionDLRHasPremiumBundleDataConfig orionDLRHasPremiumBundleDataConfig = (OrionDLRHasPremiumBundleDataConfig) other;
        return Intrinsics.areEqual(this.premiumContent, orionDLRHasPremiumBundleDataConfig.premiumContent) && Intrinsics.areEqual(this.rightImageAssetType, orionDLRHasPremiumBundleDataConfig.rightImageAssetType) && Intrinsics.areEqual(this.clickHandler, orionDLRHasPremiumBundleDataConfig.clickHandler) && Intrinsics.areEqual(this.backgroundImage, orionDLRHasPremiumBundleDataConfig.backgroundImage);
    }

    @NotNull
    public final MAAssetType getBackgroundImage() {
        return this.backgroundImage;
    }

    @NotNull
    public final Function0<Unit> getClickHandler() {
        return this.clickHandler;
    }

    @NotNull
    public final OrionDLRHasPremiumBundleContentConfiguration getPremiumContent() {
        return this.premiumContent;
    }

    @NotNull
    public final MAAssetType getRightImageAssetType() {
        return this.rightImageAssetType;
    }

    public int hashCode() {
        return (((((this.premiumContent.hashCode() * 31) + this.rightImageAssetType.hashCode()) * 31) + this.clickHandler.hashCode()) * 31) + this.backgroundImage.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionDLRHasPremiumBundleDataConfig(premiumContent=" + this.premiumContent + ", rightImageAssetType=" + this.rightImageAssetType + ", clickHandler=" + this.clickHandler + ", backgroundImage=" + this.backgroundImage + ")";
    }
}
