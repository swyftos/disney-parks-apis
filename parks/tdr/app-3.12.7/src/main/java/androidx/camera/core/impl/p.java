package androidx.camera.core.impl;

import p261u.C5151x;

/* JADX INFO: compiled from: ImageInputConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface p extends v {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k.a<Integer> f16870l = k.a.a("camerax.core.imageInput.inputFormat", Integer.TYPE);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k.a<C5151x> f16871m = k.a.a("camerax.core.imageInput.inputDynamicRange", C5151x.class);

    default C5151x I() {
        return (C5151x) p146l0.h.g((C5151x) g(f16871m, C5151x.f54834c));
    }

    default int n() {
        return ((Integer) a(f16870l)).intValue();
    }
}
