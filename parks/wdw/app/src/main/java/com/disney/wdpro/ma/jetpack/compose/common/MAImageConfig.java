package com.disney.wdpro.ma.jetpack.compose.common;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010\u0014¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/common/MAImageConfig;", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "imageAssetType", "Lx3/h;", "imageSize", _UrlKt.FRAGMENT_ENCODE_SET, "visibility", "Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "padding", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;FZLcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component2-D9Ej5fM", "()F", "component2", "component3", "()Z", "component4", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "copy-ziNgDLE", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;FZLcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;)Lcom/disney/wdpro/ma/jetpack/compose/common/MAImageConfig;", "copy", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "()Ljava/lang/String;", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getImageAssetType", "F", "getImageSize-D9Ej5fM", "Z", "getVisibility", "Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "getPadding", "ma-jetpack-compose_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAImageConfig {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType imageAssetType;
    private final float imageSize;

    @NotNull
    private final MAPadding padding;
    private final boolean visibility;

    public /* synthetic */ MAImageConfig(MAAssetType mAAssetType, float f, boolean z, MAPadding mAPadding, DefaultConstructorMarker defaultConstructorMarker) {
        this(mAAssetType, f, z, mAPadding);
    }

    /* JADX INFO: renamed from: copy-ziNgDLE$default, reason: not valid java name */
    public static /* synthetic */ MAImageConfig m194copyziNgDLE$default(MAImageConfig mAImageConfig, MAAssetType mAAssetType, float f, boolean z, MAPadding mAPadding, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = mAImageConfig.imageAssetType;
        }
        if ((i & 2) != 0) {
            f = mAImageConfig.imageSize;
        }
        if ((i & 4) != 0) {
            z = mAImageConfig.visibility;
        }
        if ((i & 8) != 0) {
            mAPadding = mAImageConfig.padding;
        }
        return mAImageConfig.m196copyziNgDLE(mAAssetType, f, z, mAPadding);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getImageAssetType() {
        return this.imageAssetType;
    }

    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name and from getter */
    public final float getImageSize() {
        return this.imageSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getVisibility() {
        return this.visibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAPadding getPadding() {
        return this.padding;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-ziNgDLE, reason: not valid java name */
    public final MAImageConfig m196copyziNgDLE(@NotNull MAAssetType imageAssetType, float imageSize, boolean visibility, @NotNull MAPadding padding) {
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(padding, "padding");
        return new MAImageConfig(imageAssetType, imageSize, visibility, padding, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAImageConfig)) {
            return false;
        }
        MAImageConfig mAImageConfig = (MAImageConfig) other;
        return Intrinsics.areEqual(this.imageAssetType, mAImageConfig.imageAssetType) && h.j(this.imageSize, mAImageConfig.imageSize) && this.visibility == mAImageConfig.visibility && Intrinsics.areEqual(this.padding, mAImageConfig.padding);
    }

    @NotNull
    public final MAAssetType getImageAssetType() {
        return this.imageAssetType;
    }

    /* JADX INFO: renamed from: getImageSize-D9Ej5fM, reason: not valid java name */
    public final float m197getImageSizeD9Ej5fM() {
        return this.imageSize;
    }

    @NotNull
    public final MAPadding getPadding() {
        return this.padding;
    }

    public final boolean getVisibility() {
        return this.visibility;
    }

    public int hashCode() {
        return (((((this.imageAssetType.hashCode() * 31) + h.k(this.imageSize)) * 31) + Boolean.hashCode(this.visibility)) * 31) + this.padding.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAImageConfig(imageAssetType=" + this.imageAssetType + ", imageSize=" + h.n(this.imageSize) + ", visibility=" + this.visibility + ", padding=" + this.padding + ")";
    }

    private MAImageConfig(MAAssetType mAAssetType, float f, boolean z, MAPadding mAPadding) {
        Intrinsics.checkNotNullParameter(mAAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(mAPadding, "padding");
        this.imageAssetType = mAAssetType;
        this.imageSize = f;
        this.visibility = z;
        this.padding = mAPadding;
    }

    public /* synthetic */ MAImageConfig(MAAssetType mAAssetType, float f, boolean z, MAPadding mAPadding, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mAAssetType, f, (i & 4) != 0 ? true : z, (i & 8) != 0 ? new MAPadding(0.0f, 0.0f, 0.0f, 0.0f, 15, null) : mAPadding, null);
    }
}
