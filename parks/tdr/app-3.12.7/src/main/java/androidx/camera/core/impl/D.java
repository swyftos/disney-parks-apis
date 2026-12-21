package androidx.camera.core.impl;

import android.util.Range;
import p261u.InterfaceC5152y;
import p261u.o0;

/* JADX INFO: compiled from: UseCaseConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface D<T extends o0> extends B.k<T>, p {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final k.a<Integer> f16741B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final k.a<Range<Integer>> f16742C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final k.a<Boolean> f16743D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final k.a<Boolean> f16744E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final k.a<E.b> f16745F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final k.a<Integer> f16746G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final k.a<Integer> f16747H;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final k.a<w> f16748x = k.a.a("camerax.core.useCase.defaultSessionConfig", w.class);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final k.a<i> f16749y = k.a.a("camerax.core.useCase.defaultCaptureConfig", i.class);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final k.a<w.e> f16750z = k.a.a("camerax.core.useCase.sessionConfigUnpacker", w.e.class);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final k.a<i.b> f16740A = k.a.a("camerax.core.useCase.captureConfigUnpacker", i.b.class);

    /* JADX INFO: compiled from: UseCaseConfig.java */
    public interface a<T extends o0, C extends D<T>, B> extends InterfaceC5152y<T> {
        C b();
    }

    static {
        Class cls = Integer.TYPE;
        f16741B = k.a.a("camerax.core.useCase.surfaceOccupancyPriority", cls);
        f16742C = k.a.a("camerax.core.useCase.targetFrameRate", Range.class);
        Class cls2 = Boolean.TYPE;
        f16743D = k.a.a("camerax.core.useCase.zslDisabled", cls2);
        f16744E = k.a.a("camerax.core.useCase.highResolutionDisabled", cls2);
        f16745F = k.a.a("camerax.core.useCase.captureType", E.b.class);
        f16746G = k.a.a("camerax.core.useCase.previewStabilizationMode", cls);
        f16747H = k.a.a("camerax.core.useCase.videoStabilizationMode", cls);
    }

    default int D(int i10) {
        return ((Integer) g(f16741B, Integer.valueOf(i10))).intValue();
    }

    default int F() {
        return ((Integer) g(f16746G, 0)).intValue();
    }

    default w L() {
        return (w) a(f16748x);
    }

    default boolean M(boolean z10) {
        return ((Boolean) g(f16743D, Boolean.valueOf(z10))).booleanValue();
    }

    default E.b P() {
        return (E.b) a(f16745F);
    }

    default boolean U(boolean z10) {
        return ((Boolean) g(f16744E, Boolean.valueOf(z10))).booleanValue();
    }

    default w.e W(w.e eVar) {
        return (w.e) g(f16750z, eVar);
    }

    default w o(w wVar) {
        return (w) g(f16748x, wVar);
    }

    default i.b q(i.b bVar) {
        return (i.b) g(f16740A, bVar);
    }

    default i s(i iVar) {
        return (i) g(f16749y, iVar);
    }

    default int x() {
        return ((Integer) g(f16747H, 0)).intValue();
    }

    default Range<Integer> z(Range<Integer> range) {
        return (Range) g(f16742C, range);
    }
}
