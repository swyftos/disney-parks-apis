package com.snap.camerakit.internal;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xo {
    public static final xo c = new xo();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final by5 a = new by5();

    public final f32 a(Class cls) {
        f32 f32VarP;
        Class cls2;
        Charset charset = bh5.a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        f32 f32Var = (f32) this.b.get(cls);
        if (f32Var != null) {
            return f32Var;
        }
        by5 by5Var = this.a;
        by5Var.getClass();
        Class cls3 = uc2.a;
        if (!sm1.class.isAssignableFrom(cls) && (cls2 = uc2.a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        xy5 xy5VarB = by5Var.a.b(cls);
        if ((xy5VarB.d & 2) == 2) {
            if (sm1.class.isAssignableFrom(cls)) {
                f32VarP = new da6(uc2.d, zy0.a, xy5VarB.a);
            } else {
                c43 c43Var = uc2.b;
                yo0 yo0Var = zy0.b;
                if (yo0Var == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                f32VarP = new da6(c43Var, yo0Var, xy5VarB.a);
            }
        } else if (sm1.class.isAssignableFrom(cls)) {
            f32VarP = xy5VarB.d() == me.PROTO2 ? m06.p(xy5VarB, rm2.b, g80.b, uc2.d, zy0.a, pj0.b) : m06.p(xy5VarB, rm2.b, g80.b, uc2.d, null, pj0.b);
        } else if (xy5VarB.d() == me.PROTO2) {
            mc2 mc2Var = rm2.a;
            in inVar = g80.a;
            c43 c43Var2 = uc2.b;
            yo0 yo0Var2 = zy0.b;
            if (yo0Var2 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            f32VarP = m06.p(xy5VarB, mc2Var, inVar, c43Var2, yo0Var2, pj0.a);
        } else {
            f32VarP = m06.p(xy5VarB, rm2.a, g80.a, uc2.c, null, pj0.a);
        }
        f32 f32Var2 = (f32) this.b.putIfAbsent(cls, f32VarP);
        return f32Var2 != null ? f32Var2 : f32VarP;
    }
}
