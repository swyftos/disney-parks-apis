package androidx.camera.core.impl;

import p112x.Q;
import p112x.q0;

/* JADX INFO: compiled from: CameraConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface f extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k.a<E> f7454e = k.a.a("camerax.core.camera.useCaseConfigFactory", E.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k.a<Q> f7455f = k.a.a("camerax.core.camera.compatibilityId", Q.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k.a<Integer> f7456g = k.a.a("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k.a<q0> f7457h = k.a.a("camerax.core.camera.SessionProcessor", q0.class);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k.a<Boolean> f7458i = k.a.a("camerax.core.camera.isZslDisabled", Boolean.class);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k.a<Boolean> f7459j = k.a.a("camerax.core.camera.isPostviewSupported", Boolean.class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k.a<Boolean> f7460k = k.a.a("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class);

    default q0 A(q0 q0Var) {
        return (q0) g(f7457h, q0Var);
    }

    default boolean N() {
        return ((Boolean) g(f7459j, Boolean.FALSE)).booleanValue();
    }

    Q S();

    default boolean T() {
        return ((Boolean) g(f7460k, Boolean.FALSE)).booleanValue();
    }

    default E j() {
        return (E) g(f7454e, E.f7414a);
    }

    default int v() {
        return ((Integer) g(f7456g, 0)).intValue();
    }
}
