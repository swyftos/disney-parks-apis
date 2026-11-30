package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ns2 extends va0 {
    public final hv0 a;
    public final hv0 b;
    public final to0 c;
    public final /* synthetic */ k23 d;

    public ns2(k23 k23Var, rk4 rk4Var, Type type, va0 va0Var, Type type2, va0 va0Var2, to0 to0Var) {
        this.d = k23Var;
        this.a = new hv0(rk4Var, va0Var, type);
        this.b = new hv0(rk4Var, va0Var2, type2);
        this.c = to0Var;
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        u16 u16VarQ = yx4Var.q();
        if (u16VarQ == u16.NULL) {
            yx4Var.J0();
            return null;
        }
        Map map = (Map) this.c.a();
        if (u16VarQ == u16.BEGIN_ARRAY) {
            yx4Var.P();
            while (yx4Var.n0()) {
                yx4Var.P();
                Object objA = this.a.b.a(yx4Var);
                if (map.put(objA, this.b.b.a(yx4Var)) != null) {
                    throw new sr5("duplicate key: " + objA);
                }
                yx4Var.d0();
            }
            yx4Var.d0();
            return map;
        }
        yx4Var.Y();
        while (yx4Var.n0()) {
            zn4.a.getClass();
            int iC0 = yx4Var.h;
            if (iC0 == 0) {
                iC0 = yx4Var.c0();
            }
            if (iC0 == 13) {
                yx4Var.h = 9;
            } else if (iC0 == 12) {
                yx4Var.h = 8;
            } else {
                if (iC0 != 14) {
                    throw new IllegalStateException("Expected a name but was " + yx4Var.q() + yx4Var.o0());
                }
                yx4Var.h = 10;
            }
            Object objA2 = this.a.b.a(yx4Var);
            if (map.put(objA2, this.b.b.a(yx4Var)) != null) {
                throw new sr5("duplicate key: " + objA2);
            }
        }
        yx4Var.j0();
        return map;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        String string;
        Map map = (Map) obj;
        if (map == null) {
            jd0Var.W();
            return;
        }
        if (!this.d.b) {
            jd0Var.O();
            for (Map.Entry entry : map.entrySet()) {
                jd0Var.w(String.valueOf(entry.getKey()));
                this.b.b(jd0Var, entry.getValue());
            }
            jd0Var.Q();
            return;
        }
        ArrayList arrayList = new ArrayList(map.size());
        ArrayList arrayList2 = new ArrayList(map.size());
        int i = 0;
        boolean z = false;
        for (Map.Entry entry2 : map.entrySet()) {
            hv0 hv0Var = this.a;
            Object key = entry2.getKey();
            try {
                g8 g8Var = new g8();
                hv0Var.b(g8Var, key);
                if (!g8Var.k.isEmpty()) {
                    throw new IllegalStateException("Expected one JSON element but was " + g8Var.k);
                }
                rb2 rb2Var = g8Var.m;
                arrayList.add(rb2Var);
                arrayList2.add(entry2.getValue());
                rb2Var.getClass();
                z |= (rb2Var instanceof r12) || (rb2Var instanceof w53);
            } catch (IOException e) {
                throw new rl2(e);
            }
        }
        if (z) {
            jd0Var.K();
            int size = arrayList.size();
            while (i < size) {
                jd0Var.K();
                rb2 rb2Var2 = (rb2) arrayList.get(i);
                mq mqVar = yy3.a;
                e96.c(jd0Var, rb2Var2);
                this.b.b(jd0Var, arrayList2.get(i));
                jd0Var.P();
                i++;
            }
            jd0Var.P();
            return;
        }
        jd0Var.O();
        int size2 = arrayList.size();
        while (i < size2) {
            rb2 rb2Var3 = (rb2) arrayList.get(i);
            rb2Var3.getClass();
            boolean z2 = rb2Var3 instanceof sb4;
            if (z2) {
                if (!z2) {
                    throw new IllegalStateException("Not a JSON Primitive: " + rb2Var3);
                }
                sb4 sb4Var = (sb4) rb2Var3;
                Serializable serializable = sb4Var.a;
                if (serializable instanceof Number) {
                    string = String.valueOf(sb4Var.a());
                } else if (serializable instanceof Boolean) {
                    string = Boolean.toString(((Boolean) serializable).booleanValue());
                } else {
                    if (!(serializable instanceof String)) {
                        throw new AssertionError();
                    }
                    string = serializable instanceof Number ? sb4Var.a().toString() : serializable instanceof Boolean ? ((Boolean) serializable).toString() : (String) serializable;
                }
            } else {
                if (!(rb2Var3 instanceof bw2)) {
                    throw new AssertionError();
                }
                string = "null";
            }
            jd0Var.w(string);
            this.b.b(jd0Var, arrayList2.get(i));
            i++;
        }
        jd0Var.Q();
    }
}
