package androidx.camera.core.impl;

import android.util.Pair;
import android.util.Size;
import java.util.ArrayList;
import java.util.List;
import p261u.C5129a;

/* JADX INFO: compiled from: ImageOutputConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface q extends v {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final k.a<Integer> f16872n = k.a.a("camerax.core.imageOutput.targetAspectRatio", C5129a.class);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final k.a<Integer> f16873o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final k.a<Integer> f16874p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final k.a<Integer> f16875q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final k.a<Size> f16876r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final k.a<Size> f16877s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final k.a<Size> f16878t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final k.a<List<Pair<Integer, Size[]>>> f16879u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final k.a<J.c> f16880v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final k.a<List<Size>> f16881w;

    static {
        Class cls = Integer.TYPE;
        f16873o = k.a.a("camerax.core.imageOutput.targetRotation", cls);
        f16874p = k.a.a("camerax.core.imageOutput.appTargetRotation", cls);
        f16875q = k.a.a("camerax.core.imageOutput.mirrorMode", cls);
        f16876r = k.a.a("camerax.core.imageOutput.targetResolution", Size.class);
        f16877s = k.a.a("camerax.core.imageOutput.defaultResolution", Size.class);
        f16878t = k.a.a("camerax.core.imageOutput.maxResolution", Size.class);
        f16879u = k.a.a("camerax.core.imageOutput.supportedResolutions", List.class);
        f16880v = k.a.a("camerax.core.imageOutput.resolutionSelector", J.c.class);
        f16881w = k.a.a("camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    static void w(q qVar) {
        boolean zB = qVar.B();
        boolean z10 = qVar.O(null) != null;
        if (zB && z10) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (qVar.y(null) != null) {
            if (zB || z10) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default boolean B() {
        return b(f16872n);
    }

    default int E() {
        return ((Integer) a(f16872n)).intValue();
    }

    default int G(int i10) {
        return ((Integer) g(f16873o, Integer.valueOf(i10))).intValue();
    }

    default List<Size> J(List<Size> list) {
        List list2 = (List) g(f16881w, list);
        if (list2 != null) {
            return new ArrayList(list2);
        }
        return null;
    }

    default Size K(Size size) {
        return (Size) g(f16877s, size);
    }

    default Size O(Size size) {
        return (Size) g(f16876r, size);
    }

    default int X(int i10) {
        return ((Integer) g(f16875q, Integer.valueOf(i10))).intValue();
    }

    default Size i(Size size) {
        return (Size) g(f16878t, size);
    }

    default List<Pair<Integer, Size[]>> k(List<Pair<Integer, Size[]>> list) {
        return (List) g(f16879u, list);
    }

    default J.c l() {
        return (J.c) a(f16880v);
    }

    default int t(int i10) {
        return ((Integer) g(f16874p, Integer.valueOf(i10))).intValue();
    }

    default J.c y(J.c cVar) {
        return (J.c) g(f16880v, cVar);
    }
}
