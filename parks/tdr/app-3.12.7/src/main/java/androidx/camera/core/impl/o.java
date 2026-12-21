package androidx.camera.core.impl;

import java.util.concurrent.Executor;
import p261u.G;
import p261u.L;

/* JADX INFO: compiled from: ImageCaptureConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o implements D<G>, q, B.f {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final k.a<Integer> f16856J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final k.a<Integer> f16857K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final k.a<p300x.G> f16858L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final k.a<Integer> f16859M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final k.a<Integer> f16860N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final k.a<Integer> f16861O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final k.a<L> f16862P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final k.a<Boolean> f16863Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final k.a<Integer> f16864R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final k.a<Integer> f16865S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final k.a<G.i> f16866T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final k.a<J.c> f16867U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final k.a<Boolean> f16868V;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final t f16869I;

    static {
        Class cls = Integer.TYPE;
        f16856J = k.a.a("camerax.core.imageCapture.captureMode", cls);
        f16857K = k.a.a("camerax.core.imageCapture.flashMode", cls);
        f16858L = k.a.a("camerax.core.imageCapture.captureBundle", p300x.G.class);
        f16859M = k.a.a("camerax.core.imageCapture.bufferFormat", Integer.class);
        f16860N = k.a.a("camerax.core.imageCapture.outputFormat", Integer.class);
        f16861O = k.a.a("camerax.core.imageCapture.maxCaptureStages", Integer.class);
        f16862P = k.a.a("camerax.core.imageCapture.imageReaderProxyProvider", L.class);
        f16863Q = k.a.a("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
        f16864R = k.a.a("camerax.core.imageCapture.flashType", cls);
        f16865S = k.a.a("camerax.core.imageCapture.jpegCompressionQuality", cls);
        f16866T = k.a.a("camerax.core.imageCapture.screenFlash", G.i.class);
        f16867U = k.a.a("camerax.core.useCase.postviewResolutionSelector", J.c.class);
        f16868V = k.a.a("camerax.core.useCase.isPostviewEnabled", Boolean.class);
    }

    public o(t tVar) {
        this.f16869I = tVar;
    }

    public p300x.G Y(p300x.G g10) {
        return (p300x.G) g(f16858L, g10);
    }

    public int Z() {
        return ((Integer) a(f16856J)).intValue();
    }

    public int a0(int i10) {
        return ((Integer) g(f16857K, Integer.valueOf(i10))).intValue();
    }

    public int b0(int i10) {
        return ((Integer) g(f16864R, Integer.valueOf(i10))).intValue();
    }

    public L c0() {
        return (L) g(f16862P, null);
    }

    public Executor d0(Executor executor) {
        return (Executor) g(B.f.f412a, executor);
    }

    public G.i e0() {
        return (G.i) g(f16866T, null);
    }

    public boolean f0() {
        return b(f16856J);
    }

    @Override // androidx.camera.core.impl.v
    public k m() {
        return this.f16869I;
    }

    @Override // androidx.camera.core.impl.p
    public int n() {
        return ((Integer) a(p.f16870l)).intValue();
    }
}
