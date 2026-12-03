package androidx.camera.core.impl;

import java.util.concurrent.Executor;
import p098u.G;
import p098u.L;

/* JADX INFO: compiled from: ImageCaptureConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o implements D<G>, q, B.f {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final k.a<Integer> f7504J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final k.a<Integer> f7505K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final k.a<p112x.G> f7506L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final k.a<Integer> f7507M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final k.a<Integer> f7508N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final k.a<Integer> f7509O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final k.a<L> f7510P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final k.a<Boolean> f7511Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final k.a<Integer> f7512R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final k.a<Integer> f7513S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final k.a<G.i> f7514T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final k.a<J.c> f7515U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final k.a<Boolean> f7516V;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final t f7517I;

    static {
        Class cls = Integer.TYPE;
        f7504J = k.a.a("camerax.core.imageCapture.captureMode", cls);
        f7505K = k.a.a("camerax.core.imageCapture.flashMode", cls);
        f7506L = k.a.a("camerax.core.imageCapture.captureBundle", p112x.G.class);
        f7507M = k.a.a("camerax.core.imageCapture.bufferFormat", Integer.class);
        f7508N = k.a.a("camerax.core.imageCapture.outputFormat", Integer.class);
        f7509O = k.a.a("camerax.core.imageCapture.maxCaptureStages", Integer.class);
        f7510P = k.a.a("camerax.core.imageCapture.imageReaderProxyProvider", L.class);
        f7511Q = k.a.a("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
        f7512R = k.a.a("camerax.core.imageCapture.flashType", cls);
        f7513S = k.a.a("camerax.core.imageCapture.jpegCompressionQuality", cls);
        f7514T = k.a.a("camerax.core.imageCapture.screenFlash", G.i.class);
        f7515U = k.a.a("camerax.core.useCase.postviewResolutionSelector", J.c.class);
        f7516V = k.a.a("camerax.core.useCase.isPostviewEnabled", Boolean.class);
    }

    public o(t tVar) {
        this.f7517I = tVar;
    }

    public p112x.G Y(p112x.G g5) {
        return (p112x.G) g(f7506L, g5);
    }

    public int Z() {
        return ((Integer) a(f7504J)).intValue();
    }

    public int a0(int i5) {
        return ((Integer) g(f7505K, Integer.valueOf(i5))).intValue();
    }

    public int b0(int i5) {
        return ((Integer) g(f7512R, Integer.valueOf(i5))).intValue();
    }

    public L c0() {
        return (L) g(f7510P, null);
    }

    public Executor d0(Executor executor) {
        return (Executor) g(B.f.f138a, executor);
    }

    public G.i e0() {
        return (G.i) g(f7514T, null);
    }

    public boolean f0() {
        return b(f7504J);
    }

    @Override // androidx.camera.core.impl.v
    public k m() {
        return this.f7517I;
    }

    @Override // androidx.camera.core.impl.p
    public int n() {
        return ((Integer) a(p.f7518l)).intValue();
    }
}
