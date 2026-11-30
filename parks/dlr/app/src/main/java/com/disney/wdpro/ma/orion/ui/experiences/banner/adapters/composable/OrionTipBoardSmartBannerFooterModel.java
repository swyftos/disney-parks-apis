package com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerFooterModel;", "", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "assetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "messageStyle", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/FooterTextStyle;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/FooterTextStyle;)V", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getMessageStyle", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/FooterTextStyle;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionTipBoardSmartBannerFooterModel {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType assetType;

    @NotNull
    private final TextWithAccessibility message;

    @NotNull
    private final FooterTextStyle messageStyle;

    public OrionTipBoardSmartBannerFooterModel(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @NotNull FooterTextStyle footerTextStyle) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
        Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
        Intrinsics.checkNotNullParameter(footerTextStyle, "messageStyle");
        this.message = textWithAccessibility;
        this.assetType = mAAssetType;
        this.messageStyle = footerTextStyle;
    }

    public static /* synthetic */ OrionTipBoardSmartBannerFooterModel copy$default(OrionTipBoardSmartBannerFooterModel orionTipBoardSmartBannerFooterModel, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, FooterTextStyle footerTextStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionTipBoardSmartBannerFooterModel.message;
        }
        if ((i & 2) != 0) {
            mAAssetType = orionTipBoardSmartBannerFooterModel.assetType;
        }
        if ((i & 4) != 0) {
            footerTextStyle = orionTipBoardSmartBannerFooterModel.messageStyle;
        }
        return orionTipBoardSmartBannerFooterModel.copy(textWithAccessibility, mAAssetType, footerTextStyle);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FooterTextStyle getMessageStyle() {
        return this.messageStyle;
    }

    @NotNull
    public final OrionTipBoardSmartBannerFooterModel copy(@NotNull TextWithAccessibility message, @NotNull MAAssetType assetType, @NotNull FooterTextStyle messageStyle) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(messageStyle, "messageStyle");
        return new OrionTipBoardSmartBannerFooterModel(message, assetType, messageStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionTipBoardSmartBannerFooterModel)) {
            return false;
        }
        OrionTipBoardSmartBannerFooterModel orionTipBoardSmartBannerFooterModel = (OrionTipBoardSmartBannerFooterModel) other;
        return Intrinsics.areEqual(this.message, orionTipBoardSmartBannerFooterModel.message) && Intrinsics.areEqual(this.assetType, orionTipBoardSmartBannerFooterModel.assetType) && Intrinsics.areEqual(this.messageStyle, orionTipBoardSmartBannerFooterModel.messageStyle);
    }

    @NotNull
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    @NotNull
    public final TextWithAccessibility getMessage() {
        return this.message;
    }

    @NotNull
    public final FooterTextStyle getMessageStyle() {
        return this.messageStyle;
    }

    public int hashCode() {
        return (((this.message.hashCode() * 31) + this.assetType.hashCode()) * 31) + this.messageStyle.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionTipBoardSmartBannerFooterModel(message=" + this.message + ", assetType=" + this.assetType + ", messageStyle=" + this.messageStyle + ")";
    }
}
