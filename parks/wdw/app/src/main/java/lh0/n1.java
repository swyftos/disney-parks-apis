package lh0;

import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.Display;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.WindowManager;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class n1 implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, c5 {
    public final q4 a;
    public final x4 b;
    public final u1 c;
    public int d = 0;
    public int e = 0;
    public SurfaceHolder f = null;
    public SurfaceTexture g = null;

    public n1(q4 q4Var, x4 x4Var, u1 u1Var) {
        this.a = q4Var;
        this.b = x4Var;
        this.c = u1Var;
    }

    @Override // lh0.c5
    public final SurfaceHolder.Callback a() {
        return this;
    }

    @Override // lh0.c5
    public final TextureView.SurfaceTextureListener b() {
        return this;
    }

    public final /* synthetic */ void c(SurfaceTexture surfaceTexture, int i, int i2) {
        this.g = surfaceTexture;
        this.d = i;
        this.e = i2;
        this.c.a();
    }

    public final /* synthetic */ void d() {
        if (this.g != null) {
            com.microblink.blinkcard.util.b.g(this, "Releasing SurfaceTexture", new Object[0]);
            this.g.release();
            this.g = null;
        }
    }

    public final /* synthetic */ void e(SurfaceTexture surfaceTexture, int i, int i2) {
        this.g = surfaceTexture;
        this.d = i;
        this.e = i2;
        this.c.a();
    }

    public final void f(Camera camera) throws IOException {
        SurfaceHolder surfaceHolder = this.f;
        if (surfaceHolder != null) {
            camera.setPreviewDisplay(surfaceHolder);
        } else {
            camera.setPreviewTexture(this.g);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(final SurfaceTexture surfaceTexture, final int i, final int i2) {
        com.microblink.blinkcard.util.b.g(this, "SurfaceTexture has become available (size: {}x{})", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.c.a.f) {
            return;
        }
        this.b.b(new Runnable() { // from class: lh0.k1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e(surfaceTexture, i, i2);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        com.microblink.blinkcard.util.b.g(this, "SurfaceTexture is about to be destroyed", new Object[0]);
        x4 x4Var = this.b;
        if (x4Var != null) {
            x4Var.b(new Runnable() { // from class: lh0.l1
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d();
                }
            });
            return false;
        }
        com.microblink.blinkcard.util.b.g(this, "Immediately releasing SurfaceTexture", new Object[0]);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(final SurfaceTexture surfaceTexture, final int i, final int i2) {
        com.microblink.blinkcard.util.b.g(this, "SurfaceTexture has changed size (new size: {}x{})", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.c.a.f) {
            return;
        }
        this.b.b(new Runnable() { // from class: lh0.m1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c(surfaceTexture, i, i2);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        com.microblink.blinkcard.util.b.a(this, "Surface changed to size: {}x{}, format: {}", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i));
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        com.microblink.blinkcard.util.b.g(this, "Surface has been created!", new Object[0]);
        Display defaultDisplay = ((WindowManager) this.a.b.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        int i = point.x;
        int i2 = point.y;
        this.f = surfaceHolder;
        this.d = i;
        this.e = i2;
        this.c.a();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        com.microblink.blinkcard.util.b.g(this, "Surface is being destroyed", new Object[0]);
        if (this.f != null) {
            com.microblink.blinkcard.util.b.g(this, "Removing callback from surface holder", new Object[0]);
            this.f.removeCallback(this);
            this.f = null;
        }
    }
}
