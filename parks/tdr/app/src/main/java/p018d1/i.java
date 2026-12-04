package p018d1;

import K0.r;
import N0.A;
import N0.C0574a;
import N0.m;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.media3.common.util.GlUtil;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p013c1.h;

/* JADX INFO: compiled from: SceneRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class i implements h, a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16832i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SurfaceTexture f16833j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f16836m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f16824a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f16825b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f16826c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f16827d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final A<Long> f16828e = new A<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final A<e> f16829f = new A<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f16830g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f16831h = new float[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile int f16834k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f16835l = -1;

    private void f(byte[] bArr, int i5, long j5) {
        byte[] bArr2 = this.f16836m;
        int i6 = this.f16835l;
        this.f16836m = bArr;
        if (i5 == -1) {
            i5 = this.f16834k;
        }
        this.f16835l = i5;
        if (i6 == i5 && Arrays.equals(bArr2, this.f16836m)) {
            return;
        }
        byte[] bArr3 = this.f16836m;
        e eVarA = bArr3 != null ? f.a(bArr3, this.f16835l) : null;
        if (eVarA == null || !g.c(eVarA)) {
            eVarA = e.b(this.f16835l);
        }
        this.f16829f.a(j5, eVarA);
    }

    @Override // p013c1.h
    public void b(long j5, long j6, r rVar, MediaFormat mediaFormat) {
        this.f16828e.a(j6, Long.valueOf(j5));
        f(rVar.f1919y, rVar.f1920z, j6);
    }

    public void c(float[] fArr, boolean z4) {
        GLES20.glClear(16384);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e5) {
            m.d("SceneRenderer", "Failed to draw a frame", e5);
        }
        if (this.f16824a.compareAndSet(true, false)) {
            ((SurfaceTexture) C0574a.e(this.f16833j)).updateTexImage();
            try {
                GlUtil.b();
            } catch (GlUtil.GlException e6) {
                m.d("SceneRenderer", "Failed to draw a frame", e6);
            }
            if (this.f16825b.compareAndSet(true, false)) {
                GlUtil.k(this.f16830g);
            }
            long timestamp = this.f16833j.getTimestamp();
            Long lG = this.f16828e.g(timestamp);
            if (lG != null) {
                this.f16827d.c(this.f16830g, lG.longValue());
            }
            e eVarJ = this.f16829f.j(timestamp);
            if (eVarJ != null) {
                this.f16826c.d(eVarJ);
            }
        }
        Matrix.multiplyMM(this.f16831h, 0, fArr, 0, this.f16830g, 0);
        this.f16826c.a(this.f16832i, this.f16831h, z4);
    }

    public SurfaceTexture d() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            GlUtil.b();
            this.f16826c.b();
            GlUtil.b();
            this.f16832i = GlUtil.f();
        } catch (GlUtil.GlException e5) {
            m.d("SceneRenderer", "Failed to initialize the renderer", e5);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f16832i);
        this.f16833j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: d1.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f16823a.f16824a.set(true);
            }
        });
        return this.f16833j;
    }

    public void e(int i5) {
        this.f16834k = i5;
    }

    @Override // p018d1.a
    public void k(long j5, float[] fArr) {
        this.f16827d.e(j5, fArr);
    }

    @Override // p018d1.a
    public void n() {
        this.f16828e.c();
        this.f16827d.d();
        this.f16825b.set(true);
    }
}
