package com.disney.wdpro.photopasslib.ui.compose.widget;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/compose/widget/ZoomTarget;", "", "scale", "", "offsetX", "offsetY", "<init>", "(FFF)V", "getScale", "()F", "getOffsetX", "getOffsetY", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ZoomTarget {
    public static final int $stable = 0;
    private final float offsetX;
    private final float offsetY;
    private final float scale;

    public ZoomTarget(float f, float f2, float f3) {
        this.scale = f;
        this.offsetX = f2;
        this.offsetY = f3;
    }

    public static /* synthetic */ ZoomTarget copy$default(ZoomTarget zoomTarget, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            f = zoomTarget.scale;
        }
        if ((i & 2) != 0) {
            f2 = zoomTarget.offsetX;
        }
        if ((i & 4) != 0) {
            f3 = zoomTarget.offsetY;
        }
        return zoomTarget.copy(f, f2, f3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getOffsetX() {
        return this.offsetX;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getOffsetY() {
        return this.offsetY;
    }

    @NotNull
    public final ZoomTarget copy(float scale, float offsetX, float offsetY) {
        return new ZoomTarget(scale, offsetX, offsetY);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZoomTarget)) {
            return false;
        }
        ZoomTarget zoomTarget = (ZoomTarget) other;
        return Float.compare(this.scale, zoomTarget.scale) == 0 && Float.compare(this.offsetX, zoomTarget.offsetX) == 0 && Float.compare(this.offsetY, zoomTarget.offsetY) == 0;
    }

    public final float getOffsetX() {
        return this.offsetX;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    public final float getScale() {
        return this.scale;
    }

    public int hashCode() {
        return (((Float.hashCode(this.scale) * 31) + Float.hashCode(this.offsetX)) * 31) + Float.hashCode(this.offsetY);
    }

    @NotNull
    public String toString() {
        return "ZoomTarget(scale=" + this.scale + ", offsetX=" + this.offsetX + ", offsetY=" + this.offsetY + ")";
    }
}
