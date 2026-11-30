package com.disney.wdpro.ma.support.list_ui.adapter.config;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Deprecated(message = "Use ma-view-commons MAAssetTypeConfig which is more flexible and uses MA classes", replaceWith = @ReplaceWith(expression = "MAAssetTypeConfig", imports = {"com.disney.wdpro.ma.view_commons.MAAssetTypeConfig"}))
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "", "imageAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "imageSizeDp", "", "visibility", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;II)V", "getImageAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getImageSizeDp", "()I", "getVisibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAImageConfig {

    @NotNull
    private final MAAssetType imageAssetType;
    private final int imageSizeDp;
    private final int visibility;

    public MAImageConfig(@NotNull MAAssetType mAAssetType, int i, int i2) {
        Intrinsics.checkNotNullParameter(mAAssetType, "imageAssetType");
        this.imageAssetType = mAAssetType;
        this.imageSizeDp = i;
        this.visibility = i2;
    }

    public static /* synthetic */ MAImageConfig copy$default(MAImageConfig mAImageConfig, MAAssetType mAAssetType, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            mAAssetType = mAImageConfig.imageAssetType;
        }
        if ((i3 & 2) != 0) {
            i = mAImageConfig.imageSizeDp;
        }
        if ((i3 & 4) != 0) {
            i2 = mAImageConfig.visibility;
        }
        return mAImageConfig.copy(mAAssetType, i, i2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getImageAssetType() {
        return this.imageAssetType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getImageSizeDp() {
        return this.imageSizeDp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getVisibility() {
        return this.visibility;
    }

    @NotNull
    public final MAImageConfig copy(@NotNull MAAssetType imageAssetType, int imageSizeDp, int visibility) {
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        return new MAImageConfig(imageAssetType, imageSizeDp, visibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAImageConfig)) {
            return false;
        }
        MAImageConfig mAImageConfig = (MAImageConfig) other;
        return Intrinsics.areEqual(this.imageAssetType, mAImageConfig.imageAssetType) && this.imageSizeDp == mAImageConfig.imageSizeDp && this.visibility == mAImageConfig.visibility;
    }

    @NotNull
    public final MAAssetType getImageAssetType() {
        return this.imageAssetType;
    }

    public final int getImageSizeDp() {
        return this.imageSizeDp;
    }

    public final int getVisibility() {
        return this.visibility;
    }

    public int hashCode() {
        return (((this.imageAssetType.hashCode() * 31) + Integer.hashCode(this.imageSizeDp)) * 31) + Integer.hashCode(this.visibility);
    }

    @NotNull
    public String toString() {
        return "MAImageConfig(imageAssetType=" + this.imageAssetType + ", imageSizeDp=" + this.imageSizeDp + ", visibility=" + this.visibility + ")";
    }

    public /* synthetic */ MAImageConfig(MAAssetType mAAssetType, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(mAAssetType, i, (i3 & 4) != 0 ? 0 : i2);
    }
}
