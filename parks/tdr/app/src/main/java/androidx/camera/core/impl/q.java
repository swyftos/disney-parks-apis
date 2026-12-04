package androidx.camera.core.impl;

import android.util.Pair;
import android.util.Size;
import java.util.ArrayList;
import java.util.List;
import p098u.C1380a;

/* JADX INFO: compiled from: ImageOutputConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface q extends v {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final k.a<Integer> f7520n = k.a.a("camerax.core.imageOutput.targetAspectRatio", C1380a.class);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final k.a<Integer> f7521o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final k.a<Integer> f7522p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final k.a<Integer> f7523q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final k.a<Size> f7524r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final k.a<Size> f7525s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final k.a<Size> f7526t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final k.a<List<Pair<Integer, Size[]>>> f7527u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final k.a<J.c> f7528v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final k.a<List<Size>> f7529w;

    static {
        Class cls = Integer.TYPE;
        f7521o = k.a.a("camerax.core.imageOutput.targetRotation", cls);
        f7522p = k.a.a("camerax.core.imageOutput.appTargetRotation", cls);
        f7523q = k.a.a("camerax.core.imageOutput.mirrorMode", cls);
        f7524r = k.a.a("camerax.core.imageOutput.targetResolution", Size.class);
        f7525s = k.a.a("camerax.core.imageOutput.defaultResolution", Size.class);
        f7526t = k.a.a("camerax.core.imageOutput.maxResolution", Size.class);
        f7527u = k.a.a("camerax.core.imageOutput.supportedResolutions", List.class);
        f7528v = k.a.a("camerax.core.imageOutput.resolutionSelector", J.c.class);
        f7529w = k.a.a("camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    static void w(q qVar) {
        boolean zB = qVar.B();
        boolean z4 = qVar.O(null) != null;
        if (zB && z4) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (qVar.y(null) != null) {
            if (zB || z4) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default boolean B() {
        return b(f7520n);
    }

    default int E() {
        return ((Integer) a(f7520n)).intValue();
    }

    default int G(int i5) {
        return ((Integer) g(f7521o, Integer.valueOf(i5))).intValue();
    }

    default List<Size> J(List<Size> list) {
        List list2 = (List) g(f7529w, list);
        if (list2 != null) {
            return new ArrayList(list2);
        }
        return null;
    }

    default Size K(Size size) {
        return (Size) g(f7525s, size);
    }

    default Size O(Size size) {
        return (Size) g(f7524r, size);
    }

    default int X(int i5) {
        return ((Integer) g(f7523q, Integer.valueOf(i5))).intValue();
    }

    default Size i(Size size) {
        return (Size) g(f7526t, size);
    }

    default List<Pair<Integer, Size[]>> k(List<Pair<Integer, Size[]>> list) {
        return (List) g(f7527u, list);
    }

    default J.c l() {
        return (J.c) a(f7528v);
    }

    default int t(int i5) {
        return ((Integer) g(f7522p, Integer.valueOf(i5))).intValue();
    }

    default J.c y(J.c cVar) {
        return (J.c) g(f7528v, cVar);
    }
}
