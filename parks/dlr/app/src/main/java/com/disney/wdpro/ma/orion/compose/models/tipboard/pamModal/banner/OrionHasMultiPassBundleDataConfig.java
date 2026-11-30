package com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionHasMultiPassBundleDataConfig;", "", "multiPassContent", "Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionHasMultiPassBundleContentConfiguration;", "rightImageAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "clickHandler", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionHasMultiPassBundleContentConfiguration;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lkotlin/jvm/functions/Function0;)V", "getMultiPassContent", "()Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionHasMultiPassBundleContentConfiguration;", "getRightImageAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getClickHandler", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionHasMultiPassBundleDataConfig {
    public static final int $stable = 8;

    @NotNull
    private final Function0<Unit> clickHandler;

    @NotNull
    private final OrionHasMultiPassBundleContentConfiguration multiPassContent;

    @NotNull
    private final MAAssetType rightImageAssetType;

    public OrionHasMultiPassBundleDataConfig(@NotNull OrionHasMultiPassBundleContentConfiguration orionHasMultiPassBundleContentConfiguration, @NotNull MAAssetType mAAssetType, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(orionHasMultiPassBundleContentConfiguration, "multiPassContent");
        Intrinsics.checkNotNullParameter(mAAssetType, "rightImageAssetType");
        Intrinsics.checkNotNullParameter(function0, "clickHandler");
        this.multiPassContent = orionHasMultiPassBundleContentConfiguration;
        this.rightImageAssetType = mAAssetType;
        this.clickHandler = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionHasMultiPassBundleDataConfig copy$default(OrionHasMultiPassBundleDataConfig orionHasMultiPassBundleDataConfig, OrionHasMultiPassBundleContentConfiguration orionHasMultiPassBundleContentConfiguration, MAAssetType mAAssetType, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            orionHasMultiPassBundleContentConfiguration = orionHasMultiPassBundleDataConfig.multiPassContent;
        }
        if ((i & 2) != 0) {
            mAAssetType = orionHasMultiPassBundleDataConfig.rightImageAssetType;
        }
        if ((i & 4) != 0) {
            function0 = orionHasMultiPassBundleDataConfig.clickHandler;
        }
        return orionHasMultiPassBundleDataConfig.copy(orionHasMultiPassBundleContentConfiguration, mAAssetType, function0);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionHasMultiPassBundleContentConfiguration getMultiPassContent() {
        return this.multiPassContent;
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
    public final OrionHasMultiPassBundleDataConfig copy(@NotNull OrionHasMultiPassBundleContentConfiguration multiPassContent, @NotNull MAAssetType rightImageAssetType, @NotNull Function0<Unit> clickHandler) {
        Intrinsics.checkNotNullParameter(multiPassContent, "multiPassContent");
        Intrinsics.checkNotNullParameter(rightImageAssetType, "rightImageAssetType");
        Intrinsics.checkNotNullParameter(clickHandler, "clickHandler");
        return new OrionHasMultiPassBundleDataConfig(multiPassContent, rightImageAssetType, clickHandler);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionHasMultiPassBundleDataConfig)) {
            return false;
        }
        OrionHasMultiPassBundleDataConfig orionHasMultiPassBundleDataConfig = (OrionHasMultiPassBundleDataConfig) other;
        return Intrinsics.areEqual(this.multiPassContent, orionHasMultiPassBundleDataConfig.multiPassContent) && Intrinsics.areEqual(this.rightImageAssetType, orionHasMultiPassBundleDataConfig.rightImageAssetType) && Intrinsics.areEqual(this.clickHandler, orionHasMultiPassBundleDataConfig.clickHandler);
    }

    @NotNull
    public final Function0<Unit> getClickHandler() {
        return this.clickHandler;
    }

    @NotNull
    public final OrionHasMultiPassBundleContentConfiguration getMultiPassContent() {
        return this.multiPassContent;
    }

    @NotNull
    public final MAAssetType getRightImageAssetType() {
        return this.rightImageAssetType;
    }

    public int hashCode() {
        return (((this.multiPassContent.hashCode() * 31) + this.rightImageAssetType.hashCode()) * 31) + this.clickHandler.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionHasMultiPassBundleDataConfig(multiPassContent=" + this.multiPassContent + ", rightImageAssetType=" + this.rightImageAssetType + ", clickHandler=" + this.clickHandler + ")";
    }
}
