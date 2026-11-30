package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v5 implements tk0 {
    @Override // com.snap.camerakit.internal.tk0
    public final va0 a(rk4 rk4Var, np5 np5Var) {
        Class superclass = np5Var.a;
        if (!Enum.class.isAssignableFrom(superclass) || superclass == Enum.class) {
            return null;
        }
        if (!superclass.isEnum()) {
            superclass = superclass.getSuperclass();
        }
        return new to3(superclass);
    }
}
