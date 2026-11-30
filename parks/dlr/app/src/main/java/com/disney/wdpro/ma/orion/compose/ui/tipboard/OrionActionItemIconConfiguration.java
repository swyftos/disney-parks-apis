package com.disney.wdpro.ma.orion.compose.ui.tipboard;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemIconConfiguration;", "", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "pressedStateIcon", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getPressedStateIcon", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionActionItemIconConfiguration {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType icon;

    @NotNull
    private final MAAssetType pressedStateIcon;

    public OrionActionItemIconConfiguration(@NotNull MAAssetType mAAssetType, @NotNull MAAssetType mAAssetType2) {
        Intrinsics.checkNotNullParameter(mAAssetType, "icon");
        Intrinsics.checkNotNullParameter(mAAssetType2, "pressedStateIcon");
        this.icon = mAAssetType;
        this.pressedStateIcon = mAAssetType2;
    }

    public static /* synthetic */ OrionActionItemIconConfiguration copy$default(OrionActionItemIconConfiguration orionActionItemIconConfiguration, MAAssetType mAAssetType, MAAssetType mAAssetType2, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = orionActionItemIconConfiguration.icon;
        }
        if ((i & 2) != 0) {
            mAAssetType2 = orionActionItemIconConfiguration.pressedStateIcon;
        }
        return orionActionItemIconConfiguration.copy(mAAssetType, mAAssetType2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAAssetType getPressedStateIcon() {
        return this.pressedStateIcon;
    }

    @NotNull
    public final OrionActionItemIconConfiguration copy(@NotNull MAAssetType icon, @NotNull MAAssetType pressedStateIcon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(pressedStateIcon, "pressedStateIcon");
        return new OrionActionItemIconConfiguration(icon, pressedStateIcon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionActionItemIconConfiguration)) {
            return false;
        }
        OrionActionItemIconConfiguration orionActionItemIconConfiguration = (OrionActionItemIconConfiguration) other;
        return Intrinsics.areEqual(this.icon, orionActionItemIconConfiguration.icon) && Intrinsics.areEqual(this.pressedStateIcon, orionActionItemIconConfiguration.pressedStateIcon);
    }

    @NotNull
    public final MAAssetType getIcon() {
        return this.icon;
    }

    @NotNull
    public final MAAssetType getPressedStateIcon() {
        return this.pressedStateIcon;
    }

    public int hashCode() {
        return (this.icon.hashCode() * 31) + this.pressedStateIcon.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionActionItemIconConfiguration(icon=" + this.icon + ", pressedStateIcon=" + this.pressedStateIcon + ")";
    }
}
