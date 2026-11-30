package com.snap.camerakit.internal;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ug5 implements lk {
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public ug5(Map map) {
        yc5 yc5Var;
        Object objPutIfAbsent;
        if (map.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            y95 y95Var = (y95) entry.getKey();
            Object value = entry.getValue();
            Class<?> cls = value.getClass();
            wm4 wm4Var = new wm4(cls, y95Var);
            Class cls2 = Boolean.TYPE;
            if (!(cls.equals(cls2) ? true : cls.equals(Boolean.class))) {
                if (!(cls.equals(Integer.class) ? true : cls.equals(Integer.class))) {
                    Class cls3 = Long.TYPE;
                    if (!(cls.equals(cls3) ? true : cls.equals(Long.class))) {
                        Class cls4 = Float.TYPE;
                        if (!(cls.equals(cls4) ? true : cls.equals(Float.class))) {
                            Class cls5 = Double.TYPE;
                            if (!(cls.equals(cls5) ? true : cls.equals(Double.class))) {
                                if (!(cls.equals(String.class) ? true : cls.equals(String.class))) {
                                    if (!(cls.equals(byte[].class) ? true : cls.equals(Byte[].class))) {
                                        throw new IllegalArgumentException("Unsupported input type: [" + cls + ']');
                                    }
                                    if (!vc0.f(y95Var.b().a, byte[].class)) {
                                        throw new IllegalArgumentException(wm4Var.a().toString());
                                    }
                                } else if (!vc0.f(y95Var.b().a, String.class)) {
                                    throw new IllegalArgumentException(wm4Var.a().toString());
                                }
                            } else if (!vc0.f(y95Var.b().a, cls5)) {
                                throw new IllegalArgumentException(wm4Var.a().toString());
                            }
                        } else if (!vc0.f(y95Var.b().a, cls4)) {
                            throw new IllegalArgumentException(wm4Var.a().toString());
                        }
                    } else if (!vc0.f(y95Var.b().a, cls3)) {
                        throw new IllegalArgumentException(wm4Var.a().toString());
                    }
                } else if (!vc0.f(y95Var.b().a, Integer.TYPE)) {
                    throw new IllegalArgumentException(wm4Var.a().toString());
                }
            } else if (!vc0.f(y95Var.b().a, cls2)) {
                throw new IllegalArgumentException(wm4Var.a().toString());
            }
            synchronized (this.a) {
                try {
                    ConcurrentHashMap concurrentHashMap = this.a;
                    Object objA0 = concurrentHashMap.get(y95Var);
                    if (objA0 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(y95Var, (objA0 = yc5.A0(y95Var.b().b)))) != null) {
                        objA0 = objPutIfAbsent;
                    }
                    yc5Var = (yc5) objA0;
                } catch (Throwable th) {
                    throw th;
                }
            }
            yc5Var.a(value);
        }
    }

    public static final yc5 b(ug5 ug5Var, y95 y95Var) {
        yc5 yc5VarA0;
        synchronized (ug5Var.a) {
            yc5VarA0 = (yc5) ug5Var.a.get(y95Var);
            if (yc5VarA0 == null) {
                yc5VarA0 = yc5.A0(y95Var.b().b);
            }
        }
        return yc5VarA0;
    }

    public static final yc5 c(ug5 ug5Var, y95 y95Var) {
        yc5 yc5Var;
        synchronized (ug5Var.a) {
            yc5Var = (yc5) ug5Var.a.get(y95Var);
        }
        return yc5Var;
    }

    @Override // com.snap.camerakit.internal.lk
    public final q0 a(v36 v36Var) {
        vc0.j(v36Var, "fallbackPolicy");
        return new tw4(v36Var, this);
    }

    @Override // com.snap.camerakit.internal.lk
    public final ha read() {
        return new u65(this);
    }
}
