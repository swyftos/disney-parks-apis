package com.google.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class e1 implements d1 {
    e1() {
    }

    private static <K, V> int i(int i, Object obj, Object obj2) {
        int iW = 0;
        if (obj == null) {
            return 0;
        }
        Map<K, V> mapL = ((a1) obj).l();
        y0 y0Var = (y0) obj2;
        if (mapL.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : mapL.entrySet()) {
            iW += m.W(i) + m.E(z0.b(y0Var.o(), entry.getKey(), entry.getValue()));
        }
        return iW;
    }

    private static <K, V> Object j(Object obj, Object obj2) {
        a1 a1Var = (a1) obj;
        a1<K, V> a1Var2 = (a1) obj2;
        if (!a1Var.n()) {
            a1Var.j();
        }
        a1Var.p(a1Var2);
        return a1Var;
    }

    @Override // com.google.protobuf.d1
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // com.google.protobuf.d1
    public z0.b<?, ?> b(Object obj) {
        return ((y0) obj).o();
    }

    @Override // com.google.protobuf.d1
    public Object c(Object obj) {
        ((a1) obj).o();
        return obj;
    }

    @Override // com.google.protobuf.d1
    public int d(int i, Object obj, Object obj2) {
        return i(i, obj, obj2);
    }

    @Override // com.google.protobuf.d1
    public Map<?, ?> e(Object obj) {
        return ((a1) obj).m();
    }

    @Override // com.google.protobuf.d1
    public Object f(Object obj) {
        return a1.q((y0) obj);
    }

    @Override // com.google.protobuf.d1
    public Map<?, ?> g(Object obj) {
        return ((a1) obj).l();
    }

    @Override // com.google.protobuf.d1
    public boolean h(Object obj) {
        return !((a1) obj).n();
    }
}
