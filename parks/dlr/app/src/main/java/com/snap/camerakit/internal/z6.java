package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z6 implements n3 {
    public static final z6 a = new z6();

    @Override // com.snap.camerakit.internal.n3
    public final Object a(Object obj, Object obj2) {
        hg5 hg5Var = (hg5) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        vc0.j(hg5Var, "lifecycle");
        return Boolean.valueOf((hg5Var instanceof mm4) && !zBooleanValue);
    }
}
