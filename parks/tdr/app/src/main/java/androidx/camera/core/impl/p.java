package androidx.camera.core.impl;

import p098u.C1402x;

/* JADX INFO: compiled from: ImageInputConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface p extends v {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k.a<Integer> f7518l = k.a.a("camerax.core.imageInput.inputFormat", Integer.TYPE);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k.a<C1402x> f7519m = k.a.a("camerax.core.imageInput.inputDynamicRange", C1402x.class);

    default C1402x I() {
        return (C1402x) p062m0.h.g((C1402x) g(f7519m, C1402x.f20153c));
    }

    default int n() {
        return ((Integer) a(f7518l)).intValue();
    }
}
