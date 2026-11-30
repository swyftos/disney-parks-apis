package com.snap.camerakit.internal;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hv0 extends va0 {
    public final rk4 a;
    public final va0 b;
    public final Type c;

    public hv0(rk4 rk4Var, va0 va0Var, Type type) {
        this.a = rk4Var;
        this.b = va0Var;
        this.c = type;
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) {
        return this.b.a(yx4Var);
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) {
        va0 va0VarA = this.b;
        Type type = this.c;
        if (obj != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = obj.getClass();
        }
        if (type != this.c) {
            va0VarA = this.a.a(new np5(type));
            if (va0VarA instanceof nd3) {
                va0 va0Var = this.b;
                if (!(va0Var instanceof nd3)) {
                    va0VarA = va0Var;
                }
            }
        }
        va0VarA.b(jd0Var, obj);
    }
}
