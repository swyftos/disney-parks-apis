package androidx.media3.exoplayer.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.google.common.base.s;
import h6.k0;
import h6.o;
import h7.t;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class g implements t, i7.a {
    private int i;
    private SurfaceTexture j;
    private byte[] m;
    private final AtomicBoolean a = new AtomicBoolean();
    private final AtomicBoolean b = new AtomicBoolean(true);
    private final e c = new e();
    private final a d = new a();
    private final k0<Long> e = new k0<>();
    private final k0<c> f = new k0<>();
    private final float[] g = new float[16];
    private final float[] h = new float[16];
    private volatile int k = 0;
    private int l = -1;

    private void f(byte[] bArr, int i, long j) {
        byte[] bArr2 = this.m;
        int i2 = this.l;
        this.m = bArr;
        if (i == -1) {
            i = this.k;
        }
        this.l = i;
        if (i2 == i && Arrays.equals(bArr2, this.m)) {
            return;
        }
        byte[] bArr3 = this.m;
        c cVarA = bArr3 != null ? d.a(bArr3, this.l) : null;
        if (cVarA == null || !e.c(cVarA)) {
            cVarA = c.b(this.l);
        }
        this.f.a(j, cVarA);
    }

    public void b(float[] fArr, boolean z) {
        GLES20.glClear(16384);
        try {
            o.b();
        } catch (o.a e) {
            h6.t.d("SceneRenderer", "Failed to draw a frame", e);
        }
        if (this.a.compareAndSet(true, false)) {
            ((SurfaceTexture) s.s(this.j)).updateTexImage();
            try {
                o.b();
            } catch (o.a e2) {
                h6.t.d("SceneRenderer", "Failed to draw a frame", e2);
            }
            if (this.b.compareAndSet(true, false)) {
                o.o(this.g);
            }
            long timestamp = this.j.getTimestamp();
            Long lG = this.e.g(timestamp);
            if (lG != null) {
                this.d.c(this.g, lG.longValue());
            }
            c cVarJ = this.f.j(timestamp);
            if (cVarJ != null) {
                this.c.d(cVarJ);
            }
        }
        Matrix.multiplyMM(this.h, 0, fArr, 0, this.g, 0);
        this.c.a(this.i, this.h, z);
    }

    @Override // h7.t
    public void c(long j, long j2, androidx.media3.common.a aVar, MediaFormat mediaFormat) {
        this.e.a(j2, Long.valueOf(j));
        f(aVar.C, aVar.D, j2);
    }

    public SurfaceTexture d() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            o.b();
            this.c.b();
            o.b();
            this.i = o.f();
        } catch (o.a e) {
            h6.t.d("SceneRenderer", "Failed to initialize the renderer", e);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.i);
        this.j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: androidx.media3.exoplayer.video.spherical.f
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.a.a.set(true);
            }
        });
        return this.j;
    }

    public void e(int i) {
        this.k = i;
    }

    @Override // i7.a
    public void onCameraMotion(long j, float[] fArr) {
        this.d.e(j, fArr);
    }

    @Override // i7.a
    public void onCameraMotionReset() {
        this.e.c();
        this.d.d();
        this.b.set(true);
    }
}
