package com.disney.wdpro.ma.jetpack.compose.composable;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\nJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\n¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/MAIconConfiguration;", _UrlKt.FRAGMENT_ENCODE_SET, "Lx3/h;", "assetSize", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", "iconSpacing", "<init>", "(FLcom/disney/wdpro/ma/support/assets/MAAssetType;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-D9Ej5fM", "()F", "component1", "component2", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component3-D9Ej5fM", "component3", "copy-De6cCo0", "(FLcom/disney/wdpro/ma/support/assets/MAAssetType;F)Lcom/disney/wdpro/ma/jetpack/compose/composable/MAIconConfiguration;", "copy", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "()Ljava/lang/String;", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "()I", "other", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "(Ljava/lang/Object;)Z", "F", "getAssetSize-D9Ej5fM", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAssetType", "getIconSpacing-D9Ej5fM", "ma-jetpack-compose_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAIconConfiguration {
    public static final int $stable = 8;
    private final float assetSize;

    @NotNull
    private final MAAssetType assetType;
    private final float iconSpacing;

    public /* synthetic */ MAIconConfiguration(float f, MAAssetType mAAssetType, float f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, mAAssetType, f2);
    }

    /* JADX INFO: renamed from: copy-De6cCo0$default, reason: not valid java name */
    public static /* synthetic */ MAIconConfiguration m212copyDe6cCo0$default(MAIconConfiguration mAIconConfiguration, float f, MAAssetType mAAssetType, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = mAIconConfiguration.assetSize;
        }
        if ((i & 2) != 0) {
            mAAssetType = mAIconConfiguration.assetType;
        }
        if ((i & 4) != 0) {
            f2 = mAIconConfiguration.iconSpacing;
        }
        return mAIconConfiguration.m215copyDe6cCo0(f, mAAssetType, f2);
    }

    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name and from getter */
    public final float getAssetSize() {
        return this.assetSize;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    /* JADX INFO: renamed from: component3-D9Ej5fM, reason: not valid java name and from getter */
    public final float getIconSpacing() {
        return this.iconSpacing;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-De6cCo0, reason: not valid java name */
    public final MAIconConfiguration m215copyDe6cCo0(float assetSize, @NotNull MAAssetType assetType, float iconSpacing) {
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        return new MAIconConfiguration(assetSize, assetType, iconSpacing, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAIconConfiguration)) {
            return false;
        }
        MAIconConfiguration mAIconConfiguration = (MAIconConfiguration) other;
        return x3.h.j(this.assetSize, mAIconConfiguration.assetSize) && Intrinsics.areEqual(this.assetType, mAIconConfiguration.assetType) && x3.h.j(this.iconSpacing, mAIconConfiguration.iconSpacing);
    }

    /* JADX INFO: renamed from: getAssetSize-D9Ej5fM, reason: not valid java name */
    public final float m216getAssetSizeD9Ej5fM() {
        return this.assetSize;
    }

    @NotNull
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    /* JADX INFO: renamed from: getIconSpacing-D9Ej5fM, reason: not valid java name */
    public final float m217getIconSpacingD9Ej5fM() {
        return this.iconSpacing;
    }

    public int hashCode() {
        return (((x3.h.k(this.assetSize) * 31) + this.assetType.hashCode()) * 31) + x3.h.k(this.iconSpacing);
    }

    @NotNull
    public String toString() {
        return "MAIconConfiguration(assetSize=" + x3.h.n(this.assetSize) + ", assetType=" + this.assetType + ", iconSpacing=" + x3.h.n(this.iconSpacing) + ")";
    }

    private MAIconConfiguration(float f, MAAssetType mAAssetType, float f2) {
        Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
        this.assetSize = f;
        this.assetType = mAAssetType;
        this.iconSpacing = f2;
    }

    public /* synthetic */ MAIconConfiguration(float f, MAAssetType mAAssetType, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, mAAssetType, (i & 4) != 0 ? MAIconWithTextComposableDefaults.INSTANCE.m218getIconSpacingD9Ej5fM() : f2, null);
    }
}
