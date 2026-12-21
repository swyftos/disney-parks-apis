package androidx.camera.core.impl;

import p261u.L;

/* JADX INFO: compiled from: ImageAnalysisConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class n implements D<androidx.camera.core.f>, q, B.l {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final k.a<Integer> f16849J = k.a.a("camerax.core.imageAnalysis.backpressureStrategy", androidx.camera.core.f.b.class);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final k.a<Integer> f16850K = k.a.a("camerax.core.imageAnalysis.imageQueueDepth", Integer.TYPE);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final k.a<L> f16851L = k.a.a("camerax.core.imageAnalysis.imageReaderProxyProvider", L.class);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final k.a<Integer> f16852M = k.a.a("camerax.core.imageAnalysis.outputImageFormat", androidx.camera.core.f.e.class);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final k.a<Boolean> f16853N = k.a.a("camerax.core.imageAnalysis.onePixelShiftEnabled", Boolean.class);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final k.a<Boolean> f16854O = k.a.a("camerax.core.imageAnalysis.outputImageRotationEnabled", Boolean.class);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final t f16855I;

    public n(t tVar) {
        this.f16855I = tVar;
    }

    public int Y(int i10) {
        return ((Integer) g(f16849J, Integer.valueOf(i10))).intValue();
    }

    public int Z(int i10) {
        return ((Integer) g(f16850K, Integer.valueOf(i10))).intValue();
    }

    public L a0() {
        return (L) g(f16851L, null);
    }

    public Boolean b0(Boolean bool) {
        return (Boolean) g(f16853N, bool);
    }

    public int c0(int i10) {
        return ((Integer) g(f16852M, Integer.valueOf(i10))).intValue();
    }

    public Boolean d0(Boolean bool) {
        return (Boolean) g(f16854O, bool);
    }

    @Override // androidx.camera.core.impl.v
    public k m() {
        return this.f16855I;
    }

    @Override // androidx.camera.core.impl.p
    public int n() {
        return 35;
    }
}
