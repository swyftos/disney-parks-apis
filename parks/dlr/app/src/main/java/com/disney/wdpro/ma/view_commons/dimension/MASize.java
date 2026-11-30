package com.disney.wdpro.ma.view_commons.dimension;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "", "width", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "height", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;)V", "getWidth", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getHeight", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MASize {

    @NotNull
    private final MADimensionSpec height;

    @NotNull
    private final MADimensionSpec width;

    public MASize(@NotNull MADimensionSpec mADimensionSpec, @NotNull MADimensionSpec mADimensionSpec2) {
        Intrinsics.checkNotNullParameter(mADimensionSpec, "width");
        Intrinsics.checkNotNullParameter(mADimensionSpec2, "height");
        this.width = mADimensionSpec;
        this.height = mADimensionSpec2;
    }

    public static /* synthetic */ MASize copy$default(MASize mASize, MADimensionSpec mADimensionSpec, MADimensionSpec mADimensionSpec2, int i, Object obj) {
        if ((i & 1) != 0) {
            mADimensionSpec = mASize.width;
        }
        if ((i & 2) != 0) {
            mADimensionSpec2 = mASize.height;
        }
        return mASize.copy(mADimensionSpec, mADimensionSpec2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MADimensionSpec getWidth() {
        return this.width;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MADimensionSpec getHeight() {
        return this.height;
    }

    @NotNull
    public final MASize copy(@NotNull MADimensionSpec width, @NotNull MADimensionSpec height) {
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        return new MASize(width, height);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MASize)) {
            return false;
        }
        MASize mASize = (MASize) other;
        return Intrinsics.areEqual(this.width, mASize.width) && Intrinsics.areEqual(this.height, mASize.height);
    }

    @NotNull
    public final MADimensionSpec getHeight() {
        return this.height;
    }

    @NotNull
    public final MADimensionSpec getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (this.width.hashCode() * 31) + this.height.hashCode();
    }

    @NotNull
    public String toString() {
        return "MASize(width=" + this.width + ", height=" + this.height + ")";
    }
}
