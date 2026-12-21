package p029c1;

import J0.r;
import M0.A;
import M0.C1466a;
import M0.m;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.media3.common.util.GlUtil;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p016b1.h;

/* JADX INFO: compiled from: SceneRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class i implements h, a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f23044i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SurfaceTexture f23045j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f23048m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f23036a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f23037b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f23038c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f23039d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final A<Long> f23040e = new A<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final A<e> f23041f = new A<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f23042g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f23043h = new float[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile int f23046k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f23047l = -1;

    private void f(byte[] bArr, int i10, long j10) {
        byte[] bArr2 = this.f23048m;
        int i11 = this.f23047l;
        this.f23048m = bArr;
        if (i10 == -1) {
            i10 = this.f23046k;
        }
        this.f23047l = i10;
        if (i11 == i10 && Arrays.equals(bArr2, this.f23048m)) {
            return;
        }
        byte[] bArr3 = this.f23048m;
        e eVarA = bArr3 != null ? f.a(bArr3, this.f23047l) : null;
        if (eVarA == null || !g.c(eVarA)) {
            eVarA = e.b(this.f23047l);
        }
        this.f23041f.a(j10, eVarA);
    }

    public void b(float[] fArr, boolean z10) {
        GLES20.glClear(16384);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e10) {
            m.d("SceneRenderer", "Failed to draw a frame", e10);
        }
        if (this.f23036a.compareAndSet(true, false)) {
            ((SurfaceTexture) C1466a.e(this.f23045j)).updateTexImage();
            try {
                GlUtil.b();
            } catch (GlUtil.GlException e11) {
                m.d("SceneRenderer", "Failed to draw a frame", e11);
            }
            if (this.f23037b.compareAndSet(true, false)) {
                GlUtil.k(this.f23042g);
            }
            long timestamp = this.f23045j.getTimestamp();
            Long lG = this.f23040e.g(timestamp);
            if (lG != null) {
                this.f23039d.c(this.f23042g, lG.longValue());
            }
            e eVarJ = this.f23041f.j(timestamp);
            if (eVarJ != null) {
                this.f23038c.d(eVarJ);
            }
        }
        Matrix.multiplyMM(this.f23043h, 0, fArr, 0, this.f23042g, 0);
        this.f23038c.a(this.f23044i, this.f23043h, z10);
    }

    @Override // p029c1.a
    public void c(long j10, float[] fArr) {
        this.f23039d.e(j10, fArr);
    }

    public SurfaceTexture d() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            GlUtil.b();
            this.f23038c.b();
            GlUtil.b();
            this.f23044i = GlUtil.f();
        } catch (GlUtil.GlException e10) {
            m.d("SceneRenderer", "Failed to initialize the renderer", e10);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f23044i);
        this.f23045j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: c1.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f23035a.f23036a.set(true);
            }
        });
        return this.f23045j;
    }

    public void e(int i10) {
        this.f23046k = i10;
    }

    @Override // p029c1.a
    public void k() {
        this.f23040e.c();
        this.f23039d.d();
        this.f23037b.set(true);
    }

    @Override // p016b1.h
    public void m(long j10, long j11, r rVar, MediaFormat mediaFormat) {
        this.f23040e.a(j11, Long.valueOf(j10));
        f(rVar.f3474y, rVar.f3475z, j11);
    }
}
