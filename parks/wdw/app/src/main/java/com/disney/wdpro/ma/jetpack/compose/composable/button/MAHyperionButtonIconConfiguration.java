package com.disney.wdpro.ma.jetpack.compose.composable.button;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b!\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonIconConfiguration;", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", _UrlKt.FRAGMENT_ENCODE_SET, "iconSize", "Lx3/h;", "iconSpacing", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component2", "()F", "component3-D9Ej5fM", "component3", "copy-wH6b6FI", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;FF)Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonIconConfiguration;", "copy", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "()Ljava/lang/String;", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "()I", "other", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAssetType", "F", "getIconSize", "getIconSpacing-D9Ej5fM", "ma-jetpack-compose_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAHyperionButtonIconConfiguration {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType assetType;
    private final float iconSize;
    private final float iconSpacing;

    public /* synthetic */ MAHyperionButtonIconConfiguration(MAAssetType mAAssetType, float f, float f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(mAAssetType, f, f2);
    }

    /* JADX INFO: renamed from: copy-wH6b6FI$default, reason: not valid java name */
    public static /* synthetic */ MAHyperionButtonIconConfiguration m230copywH6b6FI$default(MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration, MAAssetType mAAssetType, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = mAHyperionButtonIconConfiguration.assetType;
        }
        if ((i & 2) != 0) {
            f = mAHyperionButtonIconConfiguration.iconSize;
        }
        if ((i & 4) != 0) {
            f2 = mAHyperionButtonIconConfiguration.iconSpacing;
        }
        return mAHyperionButtonIconConfiguration.m232copywH6b6FI(mAAssetType, f, f2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getIconSize() {
        return this.iconSize;
    }

    /* JADX INFO: renamed from: component3-D9Ej5fM, reason: not valid java name and from getter */
    public final float getIconSpacing() {
        return this.iconSpacing;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-wH6b6FI, reason: not valid java name */
    public final MAHyperionButtonIconConfiguration m232copywH6b6FI(@NotNull MAAssetType assetType, float iconSize, float iconSpacing) {
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        return new MAHyperionButtonIconConfiguration(assetType, iconSize, iconSpacing, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAHyperionButtonIconConfiguration)) {
            return false;
        }
        MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration = (MAHyperionButtonIconConfiguration) other;
        return Intrinsics.areEqual(this.assetType, mAHyperionButtonIconConfiguration.assetType) && Float.compare(this.iconSize, mAHyperionButtonIconConfiguration.iconSize) == 0 && x3.h.j(this.iconSpacing, mAHyperionButtonIconConfiguration.iconSpacing);
    }

    @NotNull
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    public final float getIconSize() {
        return this.iconSize;
    }

    /* JADX INFO: renamed from: getIconSpacing-D9Ej5fM, reason: not valid java name */
    public final float m233getIconSpacingD9Ej5fM() {
        return this.iconSpacing;
    }

    public int hashCode() {
        return (((this.assetType.hashCode() * 31) + Float.hashCode(this.iconSize)) * 31) + x3.h.k(this.iconSpacing);
    }

    @NotNull
    public String toString() {
        return "MAHyperionButtonIconConfiguration(assetType=" + this.assetType + ", iconSize=" + this.iconSize + ", iconSpacing=" + x3.h.n(this.iconSpacing) + ")";
    }

    private MAHyperionButtonIconConfiguration(MAAssetType mAAssetType, float f, float f2) {
        Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
        this.assetType = mAAssetType;
        this.iconSize = f;
        this.iconSpacing = f2;
    }

    public /* synthetic */ MAHyperionButtonIconConfiguration(MAAssetType mAAssetType, float f, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mAAssetType, f, (i & 4) != 0 ? MAHyperionButtonComposableDefaults.INSTANCE.m225getIconSpacingD9Ej5fM() : f2, null);
    }
}
