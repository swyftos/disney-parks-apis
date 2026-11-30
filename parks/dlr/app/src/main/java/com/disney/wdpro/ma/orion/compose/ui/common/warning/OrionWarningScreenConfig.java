package com.disney.wdpro.ma.orion.compose.ui.common.warning;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/OrionWarningScreenConfig;", "", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "messageTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "messageDescription", "link", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getMessageTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMessageDescription", "getLink", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionWarningScreenConfig {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType icon;

    @NotNull
    private final TextWithAccessibility link;

    @NotNull
    private final TextWithAccessibility messageDescription;

    @NotNull
    private final TextWithAccessibility messageTitle;

    public OrionWarningScreenConfig(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
        Intrinsics.checkNotNullParameter(mAAssetType, "icon");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "messageTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "messageDescription");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "link");
        this.icon = mAAssetType;
        this.messageTitle = textWithAccessibility;
        this.messageDescription = textWithAccessibility2;
        this.link = textWithAccessibility3;
    }

    public static /* synthetic */ OrionWarningScreenConfig copy$default(OrionWarningScreenConfig orionWarningScreenConfig, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = orionWarningScreenConfig.icon;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = orionWarningScreenConfig.messageTitle;
        }
        if ((i & 4) != 0) {
            textWithAccessibility2 = orionWarningScreenConfig.messageDescription;
        }
        if ((i & 8) != 0) {
            textWithAccessibility3 = orionWarningScreenConfig.link;
        }
        return orionWarningScreenConfig.copy(mAAssetType, textWithAccessibility, textWithAccessibility2, textWithAccessibility3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getMessageTitle() {
        return this.messageTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getMessageDescription() {
        return this.messageDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getLink() {
        return this.link;
    }

    @NotNull
    public final OrionWarningScreenConfig copy(@NotNull MAAssetType icon, @NotNull TextWithAccessibility messageTitle, @NotNull TextWithAccessibility messageDescription, @NotNull TextWithAccessibility link) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(messageTitle, "messageTitle");
        Intrinsics.checkNotNullParameter(messageDescription, "messageDescription");
        Intrinsics.checkNotNullParameter(link, "link");
        return new OrionWarningScreenConfig(icon, messageTitle, messageDescription, link);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionWarningScreenConfig)) {
            return false;
        }
        OrionWarningScreenConfig orionWarningScreenConfig = (OrionWarningScreenConfig) other;
        return Intrinsics.areEqual(this.icon, orionWarningScreenConfig.icon) && Intrinsics.areEqual(this.messageTitle, orionWarningScreenConfig.messageTitle) && Intrinsics.areEqual(this.messageDescription, orionWarningScreenConfig.messageDescription) && Intrinsics.areEqual(this.link, orionWarningScreenConfig.link);
    }

    @NotNull
    public final MAAssetType getIcon() {
        return this.icon;
    }

    @NotNull
    public final TextWithAccessibility getLink() {
        return this.link;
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
        return (((((this.icon.hashCode() * 31) + this.messageTitle.hashCode()) * 31) + this.messageDescription.hashCode()) * 31) + this.link.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionWarningScreenConfig(icon=" + this.icon + ", messageTitle=" + this.messageTitle + ", messageDescription=" + this.messageDescription + ", link=" + this.link + ")";
    }
}
