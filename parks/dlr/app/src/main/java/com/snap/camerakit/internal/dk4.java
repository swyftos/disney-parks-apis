package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dk4 {
    public final dx3 a;
    public final Map b;
    public final Map c;
    public final ur5 d;
    public final Object e;
    public final Map f;

    public dk4(dx3 dx3Var, HashMap map, HashMap map2, ur5 ur5Var, Object obj, Map map3) {
        this.a = dx3Var;
        this.b = Collections.unmodifiableMap(new HashMap(map));
        this.c = Collections.unmodifiableMap(new HashMap(map2));
        this.d = ur5Var;
        this.e = obj;
        this.f = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
    }

    public static dk4 b(Map map, boolean z, int i, int i2, Object obj) {
        ur5 ur5Var;
        boolean z2;
        Map mapF;
        if (!z || map == null || (mapF = l30.f("retryThrottling", map)) == null) {
            ur5Var = null;
        } else {
            float fFloatValue = l30.d("maxTokens", mapF).floatValue();
            float fFloatValue2 = l30.d("tokenRatio", mapF).floatValue();
            gt0.f("maxToken should be greater than zero", fFloatValue > 0.0f);
            gt0.f("tokenRatio should be greater than zero", fFloatValue2 > 0.0f);
            ur5Var = new ur5(fFloatValue, fFloatValue2);
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Map mapF2 = map == null ? null : l30.f("healthCheckConfig", map);
        List<Map> listC = l30.c("methodConfig", map);
        if (listC == null) {
            listC = null;
        } else {
            for (int i3 = 0; i3 < listC.size(); i3++) {
                if (!(listC.get(i3) instanceof Map)) {
                    throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", listC.get(i3), Integer.valueOf(i3), listC));
                }
            }
        }
        if (listC == null) {
            return new dk4(null, map2, map3, ur5Var, obj, mapF2);
        }
        dx3 dx3Var = null;
        for (Map map4 : listC) {
            dx3 dx3Var2 = new dx3(map4, z, i, i2);
            List<Map> listC2 = l30.c("name", map4);
            if (listC2 == null) {
                listC2 = null;
                z2 = true;
            } else {
                z2 = true;
                for (int i4 = 0; i4 < listC2.size(); i4++) {
                    if (!(listC2.get(i4) instanceof Map)) {
                        throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", listC2.get(i4), Integer.valueOf(i4), listC2));
                    }
                }
            }
            if (listC2 != null && !listC2.isEmpty()) {
                for (Map map5 : listC2) {
                    String strG = l30.g("service", map5);
                    String strG2 = l30.g("method", map5);
                    if (wc1.a(strG)) {
                        gt0.e(strG2, "missing service name for method %s", wc1.a(strG2));
                        gt0.e(map, "Duplicate default method config in service config %s", dx3Var == null ? z2 : false);
                        dx3Var = dx3Var2;
                    } else if (wc1.a(strG2)) {
                        gt0.e(strG, "Duplicate service %s", !map3.containsKey(strG));
                        map3.put(strG, dx3Var2);
                    } else {
                        String strB = rp3.b(strG, strG2);
                        gt0.e(strB, "Duplicate method name %s", !map2.containsKey(strB));
                        map2.put(strB, dx3Var2);
                    }
                }
            }
        }
        return new dk4(dx3Var, map2, map3, ur5Var, obj, mapF2);
    }

    public final w74 a() {
        if (this.c.isEmpty() && this.b.isEmpty() && this.a == null) {
            return null;
        }
        return new w74(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dk4.class == obj.getClass()) {
            dk4 dk4Var = (dk4) obj;
            if (ur3.a(this.a, dk4Var.a) && ur3.a(this.b, dk4Var.b) && ur3.a(this.c, dk4Var.c) && ur3.a(this.d, dk4Var.d) && ur3.a(this.e, dk4Var.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return new lx0(dk4.class.getSimpleName()).a(this.a, "defaultMethodConfig").a(this.b, "serviceMethodMap").a(this.c, "serviceMap").a(this.d, "retryThrottling").a(this.e, "loadBalancingConfig").toString();
    }
}
