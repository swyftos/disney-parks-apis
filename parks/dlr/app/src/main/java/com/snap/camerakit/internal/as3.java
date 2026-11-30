package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class as3 implements d34 {
    public final sz1 a;
    public final bi5 b;

    public as3(sz1 sz1Var, bi5 bi5Var) {
        this.a = sz1Var;
        this.b = bi5Var;
    }

    @Override // com.snap.camerakit.internal.d34
    public final Object a(bi5 bi5Var) {
        boolean zIsInstance;
        String str;
        int iB;
        String canonicalName = null;
        if (!this.b.equals(bi5Var)) {
            return null;
        }
        Object obj = this.a;
        Class clsA = bi5Var.a;
        vc0.j(clsA, "jClass");
        Map map = bi5.b;
        vc0.g(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(clsA);
        if (num != null) {
            int iIntValue = num.intValue();
            zIsInstance = false;
            if (obj instanceof g64) {
                if (obj instanceof uc) {
                    iB = ((uc) obj).b();
                } else if (obj instanceof hc) {
                    iB = 0;
                } else if (obj instanceof hx) {
                    iB = 1;
                } else if (obj instanceof fv3) {
                    iB = 2;
                } else if (obj instanceof hi4) {
                    iB = 3;
                } else {
                    iB = obj instanceof j25 ? 4 : -1;
                }
                if (iB == iIntValue) {
                    zIsInstance = true;
                }
            }
        } else {
            if (clsA.isPrimitive()) {
                clsA = u71.a(ez1.b(clsA));
            }
            zIsInstance = clsA.isInstance(obj);
        }
        if (zIsInstance) {
            return obj;
        }
        StringBuilder sb = new StringBuilder("Value cannot be cast to ");
        Class cls = bi5Var.a;
        vc0.j(cls, "jClass");
        if (!cls.isAnonymousClass() && !cls.isLocalClass()) {
            if (cls.isArray()) {
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (str = (String) bi5.c.get(componentType.getName())) != null) {
                    canonicalName = str.concat("Array");
                }
                if (canonicalName == null) {
                    canonicalName = "kotlin.Array";
                }
            } else {
                canonicalName = (String) bi5.c.get(cls.getName());
                if (canonicalName == null) {
                    canonicalName = cls.getCanonicalName();
                }
            }
        }
        sb.append(canonicalName);
        throw new ClassCastException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof as3)) {
            return false;
        }
        as3 as3Var = (as3) obj;
        return this.a.equals(as3Var.a) && this.b.equals(as3Var.b);
    }

    public final int hashCode() {
        return u71.a(this.b).hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Single(value=" + this.a + ", kclass=" + this.b + ')';
    }
}
