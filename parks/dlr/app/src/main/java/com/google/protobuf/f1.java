package com.google.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class f1 implements d1 {
    f1() {
    }

    private static <K, V> int i(int i, Object obj, Object obj2) {
        b1 b1Var = (b1) obj;
        z0 z0Var = (z0) obj2;
        int iA = 0;
        if (b1Var.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : b1Var.entrySet()) {
            iA += z0Var.a(i, entry.getKey(), entry.getValue());
        }
        return iA;
    }

    private static <K, V> b1<K, V> j(Object obj, Object obj2) {
        b1<K, V> b1VarR = (b1) obj;
        b1<K, V> b1Var = (b1) obj2;
        if (!b1Var.isEmpty()) {
            if (!b1VarR.n()) {
                b1VarR = b1VarR.r();
            }
            b1VarR.p(b1Var);
        }
        return b1VarR;
    }

    @Override // com.google.protobuf.d1
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // com.google.protobuf.d1
    public z0.b<?, ?> b(Object obj) {
        return ((z0) obj).c();
    }

    @Override // com.google.protobuf.d1
    public Object c(Object obj) {
        ((b1) obj).o();
        return obj;
    }

    @Override // com.google.protobuf.d1
    public int d(int i, Object obj, Object obj2) {
        return i(i, obj, obj2);
    }

    @Override // com.google.protobuf.d1
    public Map<?, ?> e(Object obj) {
        return (b1) obj;
    }

    @Override // com.google.protobuf.d1
    public Object f(Object obj) {
        return b1.i().r();
    }

    @Override // com.google.protobuf.d1
    public Map<?, ?> g(Object obj) {
        return (b1) obj;
    }

    @Override // com.google.protobuf.d1
    public boolean h(Object obj) {
        return !((b1) obj).n();
    }
}
