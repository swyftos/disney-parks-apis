package com.snap.camerakit.internal;

import java.io.IOException;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class to3 extends va0 {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public to3(Class cls) {
        try {
            for (Field field : cls.getDeclaredFields()) {
                if (field.isEnumConstant()) {
                    AccessController.doPrivileged(new xd3(field));
                    Enum r4 = (Enum) field.get(null);
                    String strName = r4.name();
                    ip0 ip0Var = (ip0) field.getAnnotation(ip0.class);
                    if (ip0Var != null) {
                        strName = ip0Var.value();
                        for (String str : ip0Var.alternate()) {
                            this.a.put(str, r4);
                        }
                    }
                    this.a.put(strName, r4);
                    this.b.put(r4, strName);
                }
            }
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() != u16.NULL) {
            return (Enum) this.a.get(yx4Var.b());
        }
        yx4Var.J0();
        return null;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        Enum r2 = (Enum) obj;
        jd0Var.H(r2 == null ? null : (String) this.b.get(r2));
    }
}
