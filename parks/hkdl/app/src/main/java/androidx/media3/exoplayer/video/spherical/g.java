package androidx.media3.exoplayer.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import c7.t;
import com.google.common.base.p;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import z5.n0;
import z5.q;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class g implements t, d7.a {
    private int i;
    private SurfaceTexture j;
    private byte[] m;
    private final AtomicBoolean a = new AtomicBoolean();
    private final AtomicBoolean b = new AtomicBoolean(true);
    private final e c = new e();
    private final a d = new a();
    private final n0<Long> e = new n0<>();
    private final n0<c> f = new n0<>();
    private final float[] g = new float[16];
    private final float[] h = new float[16];
    private volatile int k = 0;
    private int l = -1;

    private void g(byte[] bArr, int i, long j) {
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

    @Override // d7.a
    public void a(long j, float[] fArr) {
        this.d.e(j, fArr);
    }

    @Override // d7.a
    public void b() {
        this.e.c();
        this.d.d();
        this.b.set(true);
    }

    public void d(float[] fArr, boolean z) {
        GLES20.glClear(16384);
        try {
            q.b();
        } catch (q.a e) {
            v.d("SceneRenderer", "Failed to draw a frame", e);
        }
        if (this.a.compareAndSet(true, false)) {
            ((SurfaceTexture) p.s(this.j)).updateTexImage();
            try {
                q.b();
            } catch (q.a e2) {
                v.d("SceneRenderer", "Failed to draw a frame", e2);
            }
            if (this.b.compareAndSet(true, false)) {
                q.o(this.g);
            }
            long timestamp = this.j.getTimestamp();
            Long l = (Long) this.e.g(timestamp);
            if (l != null) {
                this.d.c(this.g, l.longValue());
            }
            c cVar = (c) this.f.j(timestamp);
            if (cVar != null) {
                this.c.d(cVar);
            }
        }
        Matrix.multiplyMM(this.h, 0, fArr, 0, this.g, 0);
        this.c.a(this.i, this.h, z);
    }

    public SurfaceTexture e() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            q.b();
            this.c.b();
            q.b();
            this.i = q.f();
        } catch (q.a e) {
            v.d("SceneRenderer", "Failed to initialize the renderer", e);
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

    public void f(int i) {
        this.k = i;
    }

    @Override // c7.t
    public void onVideoFrameAboutToBeRendered(long j, long j2, androidx.media3.common.a aVar, MediaFormat mediaFormat) {
        this.e.a(j2, Long.valueOf(j));
        g(aVar.C, aVar.D, j2);
    }
}
