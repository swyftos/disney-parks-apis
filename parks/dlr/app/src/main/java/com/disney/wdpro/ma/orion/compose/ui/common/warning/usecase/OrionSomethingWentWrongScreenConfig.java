package com.disney.wdpro.ma.orion.compose.ui.common.warning.usecase;

import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningMessageIconKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/usecase/OrionSomethingWentWrongScreenConfig;", "", "messageTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "messageDescription", "linkText", "imageAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getMessageTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMessageDescription", "getLinkText", "getImageAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionSomethingWentWrongScreenConfig {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType imageAsset;

    @NotNull
    private final TextWithAccessibility linkText;

    @NotNull
    private final TextWithAccessibility messageDescription;

    @NotNull
    private final TextWithAccessibility messageTitle;

    public OrionSomethingWentWrongScreenConfig(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull MAAssetType mAAssetType) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "messageTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "messageDescription");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "linkText");
        Intrinsics.checkNotNullParameter(mAAssetType, "imageAsset");
        this.messageTitle = textWithAccessibility;
        this.messageDescription = textWithAccessibility2;
        this.linkText = textWithAccessibility3;
        this.imageAsset = mAAssetType;
    }

    public static /* synthetic */ OrionSomethingWentWrongScreenConfig copy$default(OrionSomethingWentWrongScreenConfig orionSomethingWentWrongScreenConfig, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, MAAssetType mAAssetType, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionSomethingWentWrongScreenConfig.messageTitle;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionSomethingWentWrongScreenConfig.messageDescription;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = orionSomethingWentWrongScreenConfig.linkText;
        }
        if ((i & 8) != 0) {
            mAAssetType = orionSomethingWentWrongScreenConfig.imageAsset;
        }
        return orionSomethingWentWrongScreenConfig.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, mAAssetType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getMessageTitle() {
        return this.messageTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getMessageDescription() {
        return this.messageDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getLinkText() {
        return this.linkText;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAAssetType getImageAsset() {
        return this.imageAsset;
    }

    @NotNull
    public final OrionSomethingWentWrongScreenConfig copy(@NotNull TextWithAccessibility messageTitle, @NotNull TextWithAccessibility messageDescription, @NotNull TextWithAccessibility linkText, @NotNull MAAssetType imageAsset) {
        Intrinsics.checkNotNullParameter(messageTitle, "messageTitle");
        Intrinsics.checkNotNullParameter(messageDescription, "messageDescription");
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(imageAsset, "imageAsset");
        return new OrionSomethingWentWrongScreenConfig(messageTitle, messageDescription, linkText, imageAsset);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionSomethingWentWrongScreenConfig)) {
            return false;
        }
        OrionSomethingWentWrongScreenConfig orionSomethingWentWrongScreenConfig = (OrionSomethingWentWrongScreenConfig) other;
        return Intrinsics.areEqual(this.messageTitle, orionSomethingWentWrongScreenConfig.messageTitle) && Intrinsics.areEqual(this.messageDescription, orionSomethingWentWrongScreenConfig.messageDescription) && Intrinsics.areEqual(this.linkText, orionSomethingWentWrongScreenConfig.linkText) && Intrinsics.areEqual(this.imageAsset, orionSomethingWentWrongScreenConfig.imageAsset);
    }

    @NotNull
    public final MAAssetType getImageAsset() {
        return this.imageAsset;
    }

    @NotNull
    public final TextWithAccessibility getLinkText() {
        return this.linkText;
    }

    @NotNull
    public final TextWithAccessibility getMessageDescription() {
        return this.messageDescription;
    }

    @NotNull
    public final TextWithAccessibility getMessageTitle() {
        return this.messageTitle;
    }

    public int hashCode() {
        return (((((this.messageTitle.hashCode() * 31) + this.messageDescription.hashCode()) * 31) + this.linkText.hashCode()) * 31) + this.imageAsset.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionSomethingWentWrongScreenConfig(messageTitle=" + this.messageTitle + ", messageDescription=" + this.messageDescription + ", linkText=" + this.linkText + ", imageAsset=" + this.imageAsset + ")";
    }

    public /* synthetic */ OrionSomethingWentWrongScreenConfig(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, MAAssetType mAAssetType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, (i & 8) != 0 ? new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(OrionWarningMessageIconKt.ORION_WARNING_ICON, 16.8269f, new MAColorType.MAResourceColor(R.color.hyperion_violet_900)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null) : mAAssetType);
    }
}
