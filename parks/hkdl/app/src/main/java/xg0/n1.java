package xg0;

import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.Display;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.WindowManager;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class n1 implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, b5 {
    public final p4 a;
    public final w4 b;
    public final u1 c;
    public int d = 0;
    public int e = 0;
    public SurfaceHolder f = null;
    public SurfaceTexture g = null;

    public n1(p4 p4Var, w4 w4Var, u1 u1Var) {
        this.a = p4Var;
        this.b = w4Var;
        this.c = u1Var;
    }

    @Override // xg0.b5
    public final SurfaceHolder.Callback a() {
        return this;
    }

    @Override // xg0.b5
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
            zg0.e.g(this, "Releasing SurfaceTexture", new Object[0]);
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
        zg0.e.g(this, "SurfaceTexture has become available (size: {}x{})", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.c.a.f) {
            return;
        }
        this.b.b(new Runnable() { // from class: xg0.k1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e(surfaceTexture, i, i2);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zg0.e.g(this, "SurfaceTexture is about to be destroyed", new Object[0]);
        w4 w4Var = this.b;
        if (w4Var != null) {
            w4Var.b(new Runnable() { // from class: xg0.l1
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d();
                }
            });
            return false;
        }
        zg0.e.g(this, "Immediately releasing SurfaceTexture", new Object[0]);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(final SurfaceTexture surfaceTexture, final int i, final int i2) {
        zg0.e.g(this, "SurfaceTexture has changed size (new size: {}x{})", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.c.a.f) {
            return;
        }
        this.b.b(new Runnable() { // from class: xg0.m1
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
        zg0.e.a(this, "Surface changed to size: {}x{}, format: {}", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i));
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        zg0.e.g(this, "Surface has been created!", new Object[0]);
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
        zg0.e.g(this, "Surface is being destroyed", new Object[0]);
        if (this.f != null) {
            zg0.e.g(this, "Removing callback from surface holder", new Object[0]);
            this.f.removeCallback(this);
            this.f = null;
        }
    }
}
