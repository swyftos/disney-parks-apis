package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class de0 implements pq2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ y95 b;
    public final /* synthetic */ v36 c;

    public de0(String str, y95 y95Var, v36 v36Var) {
        this.a = str;
        this.b = y95Var;
        this.c = v36Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object objValueOf;
        Map map = (Map) obj;
        vc0.j(map, "keyValues");
        String name = this.a;
        if (name == null) {
            name = this.b.getName();
        }
        Object obj2 = map.get(name);
        if (obj2 != null) {
            try {
                bi5 bi5VarB = ez1.b(Integer.class);
                if (bi5VarB.equals(ez1.b(Boolean.TYPE))) {
                    objValueOf = (Boolean) obj2;
                } else if (bi5VarB.equals(ez1.b(Integer.class))) {
                    objValueOf = (Integer) obj2;
                } else if (bi5VarB.equals(ez1.b(Long.TYPE))) {
                    objValueOf = (Long) obj2;
                } else if (bi5VarB.equals(ez1.b(Float.TYPE))) {
                    objValueOf = (Float) obj2;
                } else if (bi5VarB.equals(ez1.b(Double.TYPE))) {
                    objValueOf = (Double) obj2;
                } else if (bi5VarB.equals(ez1.b(String.class))) {
                    objValueOf = (String) obj2;
                } else {
                    if (!bi5VarB.equals(ez1.b(byte[].class))) {
                        throw new IllegalArgumentException("Unsupported input type: [" + ez1.b(Integer.class) + ']');
                    }
                    objValueOf = (byte[]) obj2;
                }
            } catch (ClassCastException e) {
                if (obj2 instanceof Long) {
                    Number number = (Number) obj2;
                    long jLongValue = number.longValue();
                    if (-2147483648L <= jLongValue && jLongValue < 2147483648L) {
                        fu0.a.f("CofConfigurationRepository", "Unexpected type for value [" + obj2 + "] of expected type [" + ez1.b(Integer.class) + ']', new Object[0]);
                        objValueOf = Integer.valueOf((int) number.longValue());
                    }
                }
                throw new IllegalStateException("Unexpected type for value [" + obj2 + "] of expected type [" + ez1.b(Integer.class) + ']', e);
            }
        } else {
            objValueOf = null;
        }
        Integer num = (Integer) objValueOf;
        if (num != null) {
            fu0.a.a("CofConfigurationRepository", "Found value [" + num + "] for [" + this.b + ']', new Object[0]);
            return bd4.j0(num);
        }
        v36 v36Var = this.c;
        if (vc0.f(v36Var, vt5.a)) {
            return lt5.a;
        }
        if (!vc0.f(v36Var, yj5.a)) {
            throw new vh3();
        }
        Object obj3 = this.b.b().b;
        if (obj3 != null) {
            return bd4.j0((Integer) obj3);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }
}
