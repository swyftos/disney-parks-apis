package dk0;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.internal.bn3;
import com.snap.camerakit.internal.dy2;
import com.snap.camerakit.internal.g81;
import com.snap.camerakit.internal.ki1;
import com.snap.camerakit.internal.lr;
import com.snap.camerakit.internal.ss3;
import com.snap.camerakit.internal.ue5;
import com.snap.camerakit.internal.vc0;
import com.snap.camerakit.internal.x6;
import com.snap.camerakit.internal.y73;
import com.snap.camerakit.internal.z30;
import java.io.Closeable;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aC\u0010\u001b\u001a\u0004\u0018\u00010\u001a\"\b\b\u0000\u0010\u0019*\u00020\u0018*\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001ak\u0010'\u001a\u0004\u0018\u00010\u001a\"\b\b\u0000\u0010\u0019*\u00020\u0018*\u00028\u00002\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\u00062\b\b\u0002\u0010%\u001a\u00020\u00062\b\b\u0002\u0010&\u001a\u00020\u0006H\u0007¢\u0006\u0004\b'\u0010(\u001a5\u0010/\u001a\u00020.\"\b\b\u0000\u0010\u0019*\u00020\u0018*\u00028\u00002\u0006\u0010*\u001a\u00020)2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+H\u0007¢\u0006\u0004\b/\u00100¨\u00061"}, d2 = {"Landroid/graphics/SurfaceTexture;", "surfaceTexture", "", "width", "height", "rotationDegrees", "", "facingFront", "Ljava/util/concurrent/Callable;", "", "horizontalFieldOfView", "verticalFieldOfView", "Lcom/snap/camerakit/ImageProcessor$Input;", "c", "(Landroid/graphics/SurfaceTexture;IIIZLjava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)Lcom/snap/camerakit/ImageProcessor$Input;", "Lcom/snap/camerakit/ImageProcessor$c$f;", "purpose", "Lcom/snap/camerakit/ImageProcessor$c;", "d", "(Landroid/graphics/SurfaceTexture;Lcom/snap/camerakit/ImageProcessor$c$f;I)Lcom/snap/camerakit/ImageProcessor$c;", "Landroid/view/Surface;", "surface", "e", "(Landroid/view/Surface;Lcom/snap/camerakit/ImageProcessor$c$f;I)Lcom/snap/camerakit/ImageProcessor$c;", "Lcom/snap/camerakit/ImageProcessor;", "P", "Landroid/graphics/Bitmap;", "i", "(Lcom/snap/camerakit/ImageProcessor;IIILcom/snap/camerakit/ImageProcessor$c$f;)Landroid/graphics/Bitmap;", "connectedInput", "bitmap", "outputRotationDegrees", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "timeoutUnit", "mirrorHorizontally", "mirrorVertically", "allowDownscaling", "g", "(Lcom/snap/camerakit/ImageProcessor;Lcom/snap/camerakit/ImageProcessor$Input;Landroid/graphics/Bitmap;IJLjava/util/concurrent/TimeUnit;ZZZ)Landroid/graphics/Bitmap;", "Landroid/view/TextureView;", "textureView", "", "Lcom/snap/camerakit/ImageProcessor$c$e;", "outputOptions", "Ljava/io/Closeable;", "a", "(Lcom/snap/camerakit/ImageProcessor;Landroid/view/TextureView;Ljava/util/Set;)Ljava/io/Closeable;", "camera-kit-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class b {
    public static final <P extends ImageProcessor> Closeable a(P p, TextureView textureView, Set<? extends ImageProcessor.c.e> set) {
        vc0.j(p, "<this>");
        vc0.j(textureView, "textureView");
        vc0.j(set, "outputOptions");
        bn3 bn3Var = new bn3(p, textureView, set);
        Closeable closeable = ki1.a;
        return new g81(bn3Var, new z30("ImageProcessor#connectOutput", "close", false));
    }

    public static /* synthetic */ Closeable b(ImageProcessor imageProcessor, TextureView textureView, Set set, int i, Object obj) {
        if ((i & 2) != 0) {
            set = Collections.EMPTY_SET;
            vc0.i(set, "emptySet()");
        }
        return a(imageProcessor, textureView, set);
    }

    public static final ImageProcessor.Input c(SurfaceTexture surfaceTexture, int i, int i2, int i3, boolean z, Callable<Float> callable, Callable<Float> callable2) {
        vc0.j(surfaceTexture, "surfaceTexture");
        vc0.j(callable, "horizontalFieldOfView");
        vc0.j(callable2, "verticalFieldOfView");
        if (i <= 0) {
            throw new IllegalArgumentException(ue5.a(i, "Expected width to be greater than 0 but got: ").toString());
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException(ue5.a(i2, "Expected height to be greater than 0 but got: ").toString());
        }
        if (i3 >= 0) {
            return new y73(surfaceTexture, i, i2, i3, z, callable, callable2);
        }
        throw new IllegalArgumentException(ue5.a(i3, "Expected rotationDegrees to be equal or greater than 0 but got: ").toString());
    }

    public static final ImageProcessor.c d(SurfaceTexture surfaceTexture, ImageProcessor.c.f fVar, int i) {
        vc0.j(surfaceTexture, "surfaceTexture");
        vc0.j(fVar, "purpose");
        return new ss3(surfaceTexture, fVar, i);
    }

    public static final ImageProcessor.c e(Surface surface, ImageProcessor.c.f fVar, int i) {
        vc0.j(surface, "surface");
        vc0.j(fVar, "purpose");
        return new dy2(surface, fVar, i);
    }

    public static /* synthetic */ ImageProcessor.c f(SurfaceTexture surfaceTexture, ImageProcessor.c.f fVar, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            fVar = ImageProcessor.c.f.PREVIEW;
        }
        if ((i2 & 4) != 0) {
            i = Integer.MIN_VALUE;
        }
        return d(surfaceTexture, fVar, i);
    }

    public static final <P extends ImageProcessor> Bitmap g(P p, ImageProcessor.Input input, Bitmap bitmap, int i, long j, TimeUnit timeUnit, boolean z, boolean z2, boolean z3) {
        vc0.j(p, "<this>");
        vc0.j(input, "connectedInput");
        vc0.j(bitmap, "bitmap");
        vc0.j(timeUnit, "timeoutUnit");
        return lr.c(p, input, z, z2, z3, i, j, timeUnit, new x6(bitmap));
    }

    public static /* synthetic */ Bitmap h(ImageProcessor imageProcessor, ImageProcessor.Input input, Bitmap bitmap, int i, long j, TimeUnit timeUnit, boolean z, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            j = 10;
        }
        if ((i2 & 16) != 0) {
            timeUnit = TimeUnit.SECONDS;
        }
        if ((i2 & 32) != 0) {
            z = false;
        }
        if ((i2 & 64) != 0) {
            z2 = false;
        }
        if ((i2 & 128) != 0) {
            z3 = true;
        }
        return g(imageProcessor, input, bitmap, i, j, timeUnit, z, z2, z3);
    }

    public static final <P extends ImageProcessor> Bitmap i(P p, int i, int i2, int i3, ImageProcessor.c.f fVar) {
        vc0.j(p, "<this>");
        vc0.j(fVar, "purpose");
        if (i <= 0) {
            throw new IllegalArgumentException(ue5.a(i, "Expected width to be greater than 0 but got: ").toString());
        }
        if (i2 > 0) {
            return lr.b(p, i, i2, i3, fVar);
        }
        throw new IllegalArgumentException(ue5.a(i2, "Expected height to be greater than 0 but got: ").toString());
    }

    public static /* synthetic */ Bitmap j(ImageProcessor imageProcessor, int i, int i2, int i3, ImageProcessor.c.f fVar, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = Integer.MIN_VALUE;
        }
        if ((i4 & 8) != 0) {
            fVar = ImageProcessor.c.f.SNAPSHOT;
        }
        return i(imageProcessor, i, i2, i3, fVar);
    }
}
