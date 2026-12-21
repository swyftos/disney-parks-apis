package androidx.camera.core.impl;

import p300x.Q;
import p300x.q0;

/* JADX INFO: compiled from: CameraConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface f extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k.a<E> f16806e = k.a.a("camerax.core.camera.useCaseConfigFactory", E.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k.a<Q> f16807f = k.a.a("camerax.core.camera.compatibilityId", Q.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k.a<Integer> f16808g = k.a.a("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k.a<q0> f16809h = k.a.a("camerax.core.camera.SessionProcessor", q0.class);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k.a<Boolean> f16810i = k.a.a("camerax.core.camera.isZslDisabled", Boolean.class);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k.a<Boolean> f16811j = k.a.a("camerax.core.camera.isPostviewSupported", Boolean.class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k.a<Boolean> f16812k = k.a.a("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class);

    default q0 A(q0 q0Var) {
        return (q0) g(f16809h, q0Var);
    }

    default boolean N() {
        return ((Boolean) g(f16811j, Boolean.FALSE)).booleanValue();
    }

    Q S();

    default boolean T() {
        return ((Boolean) g(f16812k, Boolean.FALSE)).booleanValue();
    }

    default E j() {
        return (E) g(f16806e, E.f16766a);
    }

    default int v() {
        return ((Integer) g(f16808g, 0)).intValue();
    }
}
