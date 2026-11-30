package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qy0 implements pq2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ y95 b;
    public final /* synthetic */ v36 c;

    public qy0(String str, y95 y95Var, v36 v36Var) {
        this.a = str;
        this.b = y95Var;
        this.c = v36Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object obj2;
        Map map = (Map) obj;
        vc0.j(map, "keyValues");
        String name = this.a;
        if (name == null) {
            name = this.b.getName();
        }
        Object obj3 = map.get(name);
        if (obj3 != null) {
            try {
                bi5 bi5VarB = ez1.b(String.class);
                if (bi5VarB.equals(ez1.b(Boolean.TYPE))) {
                    obj2 = (Boolean) obj3;
                } else if (bi5VarB.equals(ez1.b(Integer.class))) {
                    obj2 = (Integer) obj3;
                } else if (bi5VarB.equals(ez1.b(Long.TYPE))) {
                    obj2 = (Long) obj3;
                } else if (bi5VarB.equals(ez1.b(Float.TYPE))) {
                    obj2 = (Float) obj3;
                } else if (bi5VarB.equals(ez1.b(Double.TYPE))) {
                    obj2 = (Double) obj3;
                } else if (bi5VarB.equals(ez1.b(String.class))) {
                    obj2 = (String) obj3;
                } else {
                    if (!bi5VarB.equals(ez1.b(byte[].class))) {
                        throw new IllegalArgumentException("Unsupported input type: [" + ez1.b(String.class) + ']');
                    }
                    obj2 = (byte[]) obj3;
                }
            } catch (ClassCastException e) {
                throw new IllegalStateException("Unexpected type for value [" + obj3 + "] of expected type [" + ez1.b(String.class) + ']', e);
            }
        } else {
            obj2 = null;
        }
        String str = (String) obj2;
        if (str != null) {
            fu0.a.a("CofConfigurationRepository", "Found value [" + ((Object) str) + "] for [" + this.b + ']', new Object[0]);
            return bd4.j0(str);
        }
        v36 v36Var = this.c;
        if (vc0.f(v36Var, vt5.a)) {
            return lt5.a;
        }
        if (!vc0.f(v36Var, yj5.a)) {
            throw new vh3();
        }
        Object obj4 = this.b.b().b;
        if (obj4 != null) {
            return bd4.j0((String) obj4);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }
}
