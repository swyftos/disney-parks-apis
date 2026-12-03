package androidx.camera.core.impl;

import android.util.Range;
import p098u.InterfaceC1403y;
import p098u.o0;

/* JADX INFO: compiled from: UseCaseConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface D<T extends o0> extends B.k<T>, p {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final k.a<Integer> f7389B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final k.a<Range<Integer>> f7390C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final k.a<Boolean> f7391D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final k.a<Boolean> f7392E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final k.a<E.b> f7393F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final k.a<Integer> f7394G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final k.a<Integer> f7395H;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final k.a<w> f7396x = k.a.a("camerax.core.useCase.defaultSessionConfig", w.class);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final k.a<i> f7397y = k.a.a("camerax.core.useCase.defaultCaptureConfig", i.class);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final k.a<w.e> f7398z = k.a.a("camerax.core.useCase.sessionConfigUnpacker", w.e.class);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final k.a<i.b> f7388A = k.a.a("camerax.core.useCase.captureConfigUnpacker", i.b.class);

    /* JADX INFO: compiled from: UseCaseConfig.java */
    public interface a<T extends o0, C extends D<T>, B> extends InterfaceC1403y<T> {
        C b();
    }

    static {
        Class cls = Integer.TYPE;
        f7389B = k.a.a("camerax.core.useCase.surfaceOccupancyPriority", cls);
        f7390C = k.a.a("camerax.core.useCase.targetFrameRate", Range.class);
        Class cls2 = Boolean.TYPE;
        f7391D = k.a.a("camerax.core.useCase.zslDisabled", cls2);
        f7392E = k.a.a("camerax.core.useCase.highResolutionDisabled", cls2);
        f7393F = k.a.a("camerax.core.useCase.captureType", E.b.class);
        f7394G = k.a.a("camerax.core.useCase.previewStabilizationMode", cls);
        f7395H = k.a.a("camerax.core.useCase.videoStabilizationMode", cls);
    }

    default int D(int i5) {
        return ((Integer) g(f7389B, Integer.valueOf(i5))).intValue();
    }

    default int F() {
        return ((Integer) g(f7394G, 0)).intValue();
    }

    default w L() {
        return (w) a(f7396x);
    }

    default boolean M(boolean z4) {
        return ((Boolean) g(f7391D, Boolean.valueOf(z4))).booleanValue();
    }

    default E.b P() {
        return (E.b) a(f7393F);
    }

    default boolean U(boolean z4) {
        return ((Boolean) g(f7392E, Boolean.valueOf(z4))).booleanValue();
    }

    default w.e W(w.e eVar) {
        return (w.e) g(f7398z, eVar);
    }

    default w o(w wVar) {
        return (w) g(f7396x, wVar);
    }

    default i.b q(i.b bVar) {
        return (i.b) g(f7388A, bVar);
    }

    default i s(i iVar) {
        return (i) g(f7397y, iVar);
    }

    default int x() {
        return ((Integer) g(f7395H, 0)).intValue();
    }

    default Range<Integer> z(Range<Integer> range) {
        return (Range) g(f7390C, range);
    }
}
