package com.snap.camerakit.internal;

import android.graphics.SurfaceTexture;
import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;
import java.io.Closeable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y73 extends ImageProcessor.Input.a {
    public final SurfaceTexture c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;
    public final Callable h;
    public final Callable i;
    public final AtomicBoolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y73(SurfaceTexture surfaceTexture, int i, int i2, int i3, boolean z, Callable callable, Callable callable2) {
        super(surfaceTexture);
        vc0.j(surfaceTexture, "surfaceTexture");
        vc0.j(callable, "horizontalFieldOfView");
        vc0.j(callable2, "verticalFieldOfView");
        this.c = surfaceTexture;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = z;
        this.h = callable;
        this.i = callable2;
        this.j = new AtomicBoolean(false);
    }

    public static final void d(Consumer consumer, y73 y73Var, SurfaceTexture surfaceTexture) {
        vc0.j(consumer, "$onFrameAvailable");
        vc0.j(y73Var, "this$0");
        consumer.accept(y73Var);
    }

    public static final void e(y73 y73Var) {
        vc0.j(y73Var, "this$0");
        if (y73Var.j.compareAndSet(true, false)) {
            y73Var.c.setOnFrameAvailableListener(null);
        }
    }

    public final Closeable a(final Consumer consumer) {
        vc0.j(consumer, "onFrameAvailable");
        if (!this.j.compareAndSet(false, true)) {
            throw new IllegalStateException("This input does not support multiple concurrent onFrameAvailable subscribers");
        }
        this.c.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.snap.camerakit.internal.q73
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
                y73.d(consumer, this, surfaceTexture);
            }
        });
        return new Closeable() { // from class: com.snap.camerakit.internal.r73
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                y73.e(this.a);
            }
        };
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.snap.camerakit.ImageProcessor$b$a */
    public final void b(int i) throws ImageProcessor.b.a {
        if (this.c.isReleased()) {
            throw new ImageProcessor.b.a("Cannot perform attachToGLContext, was SurfaceTexture released prematurely?", (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        try {
            this.c.attachToGLContext(i);
        } catch (RuntimeException e) {
            throw new ImageProcessor.b.a("Failure while calling attachToGLContext, is SurfaceTexture released?", e);
        }
    }

    public final boolean c() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y73)) {
            return false;
        }
        y73 y73Var = (y73) obj;
        return vc0.f(this.c, y73Var.c) && this.d == y73Var.d && this.e == y73Var.e && this.f == y73Var.f && this.g == y73Var.g && vc0.f(this.h, y73Var.h) && vc0.f(this.i, y73Var.i);
    }

    public final int getHeight() {
        return this.e;
    }

    public final int getRotationDegrees() {
        return this.f;
    }

    public final int getWidth() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final int hashCode() {
        int iA = xn2.a(this.f, xn2.a(this.e, xn2.a(this.d, this.c.hashCode() * 31, 31), 31), 31);
        boolean z = this.g;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return this.i.hashCode() + ((this.h.hashCode() + ((iA + r2) * 31)) * 31);
    }

    public final ImageProcessor.Input.Frame readFrame() throws Exception {
        ob6 ob6Var = (ob6) lr.a.acquire();
        if (ob6Var == null) {
            ob6Var = new ob6();
        }
        if (this.j.get() && !this.c.isReleased()) {
            try {
                this.c.updateTexImage();
                this.c.getTransformMatrix(ob6Var.a);
            } catch (RuntimeException e) {
                fu0.a.d("AndroidSurfaceTextureInput", e, "Failure while updating Frame from SurfaceTexture", new Object[0]);
            }
        }
        Object objCall = this.h.call();
        vc0.i(objCall, "horizontalFieldOfView.call()");
        ob6Var.b = ((Number) objCall).floatValue();
        Object objCall2 = this.i.call();
        vc0.i(objCall2, "verticalFieldOfView.call()");
        ob6Var.c = ((Number) objCall2).floatValue();
        ob6Var.d = this.c.getTimestamp();
        return ob6Var;
    }

    public final String toString() {
        return "Input.BackedBySurfaceTexture(surfaceTexture=" + this.c + ",width=" + this.d + ", height=" + this.e + ", rotationDegrees=" + this.f + ", facingFront=" + this.g + ", horizontalFieldOfView=" + this.h + ",verticalFieldOfView=" + this.i + ')';
    }
}
