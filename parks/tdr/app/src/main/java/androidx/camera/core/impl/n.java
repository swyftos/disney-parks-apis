package androidx.camera.core.impl;

import p098u.L;

/* JADX INFO: compiled from: ImageAnalysisConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n implements D<androidx.camera.core.f>, q, B.l {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final k.a<Integer> f7497J = k.a.a("camerax.core.imageAnalysis.backpressureStrategy", androidx.camera.core.f.b.class);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final k.a<Integer> f7498K = k.a.a("camerax.core.imageAnalysis.imageQueueDepth", Integer.TYPE);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final k.a<L> f7499L = k.a.a("camerax.core.imageAnalysis.imageReaderProxyProvider", L.class);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final k.a<Integer> f7500M = k.a.a("camerax.core.imageAnalysis.outputImageFormat", androidx.camera.core.f.e.class);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final k.a<Boolean> f7501N = k.a.a("camerax.core.imageAnalysis.onePixelShiftEnabled", Boolean.class);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final k.a<Boolean> f7502O = k.a.a("camerax.core.imageAnalysis.outputImageRotationEnabled", Boolean.class);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final t f7503I;

    public n(t tVar) {
        this.f7503I = tVar;
    }

    public int Y(int i5) {
        return ((Integer) g(f7497J, Integer.valueOf(i5))).intValue();
    }

    public int Z(int i5) {
        return ((Integer) g(f7498K, Integer.valueOf(i5))).intValue();
    }

    public L a0() {
        return (L) g(f7499L, null);
    }

    public Boolean b0(Boolean bool) {
        return (Boolean) g(f7501N, bool);
    }

    public int c0(int i5) {
        return ((Integer) g(f7500M, Integer.valueOf(i5))).intValue();
    }

    public Boolean d0(Boolean bool) {
        return (Boolean) g(f7502O, bool);
    }

    @Override // androidx.camera.core.impl.v
    public k m() {
        return this.f7503I;
    }

    @Override // androidx.camera.core.impl.p
    public int n() {
        return 35;
    }
}
