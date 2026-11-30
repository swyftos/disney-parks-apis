package com.snap.camerakit;

import android.graphics.SurfaceTexture;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aX\u0010\u000e\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/snap/camerakit/ImageProcessor$Input$c;", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "", "width", "height", "rotationDegrees", "", "facingFront", "Ljava/util/concurrent/Callable;", "", "horizontalFieldOfView", "verticalFieldOfView", "Lcom/snap/camerakit/ImageProcessor$Input;", "a", "(Lcom/snap/camerakit/ImageProcessor$Input$c;Landroid/graphics/SurfaceTexture;IIIZLjava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)Lcom/snap/camerakit/ImageProcessor$Input;", "camera-kit-kotlin_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class b {
    @NotNull
    public static final ImageProcessor.Input a(@NotNull ImageProcessor.Input.Companion companion, @NotNull SurfaceTexture surfaceTexture, int i, int i2, int i3, boolean z, @NotNull Callable<Float> callable, @NotNull Callable<Float> callable2) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        Intrinsics.checkNotNullParameter(callable, "horizontalFieldOfView");
        Intrinsics.checkNotNullParameter(callable2, "verticalFieldOfView");
        return dk0.b.c(surfaceTexture, i, i2, i3, z, callable, callable2);
    }
}
