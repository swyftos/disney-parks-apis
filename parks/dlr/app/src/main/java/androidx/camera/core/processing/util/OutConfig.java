package androidx.camera.core.processing.util;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.utils.TransformUtils;
import androidx.camera.core.processing.SurfaceEdge;
import java.util.UUID;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class OutConfig {
    public static OutConfig of(SurfaceEdge surfaceEdge) {
        return of(surfaceEdge.getTargets(), surfaceEdge.getFormat(), surfaceEdge.getCropRect(), TransformUtils.getRotatedSize(surfaceEdge.getCropRect(), surfaceEdge.getRotationDegrees()), surfaceEdge.getRotationDegrees(), surfaceEdge.isMirroring());
    }

    public abstract Rect getCropRect();

    public abstract int getFormat();

    public abstract int getRotationDegrees();

    public abstract Size getSize();

    public abstract int getTargets();

    abstract UUID getUuid();

    public abstract boolean isMirroring();

    public abstract boolean shouldRespectInputCropRect();

    public static OutConfig of(int i6, int i7, Rect rect, Size size, int i8, boolean z5) {
        return of(i6, i7, rect, size, i8, z5, false);
    }

    public static OutConfig of(int i6, int i7, Rect rect, Size size, int i8, boolean z5, boolean z6) {
        return new AutoValue_OutConfig(UUID.randomUUID(), i6, i7, rect, size, i8, z5, z6);
    }
}
