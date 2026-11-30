package com.google.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
class m0 implements l0 {
    m0() {
    }

    private static <K, V> int i(int i, Object obj, Object obj2) {
        k0 k0Var = (k0) obj;
        j0 j0Var = (j0) obj2;
        int iA = 0;
        if (k0Var.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : k0Var.entrySet()) {
            iA += j0Var.a(i, entry.getKey(), entry.getValue());
        }
        return iA;
    }

    private static <K, V> k0<K, V> j(Object obj, Object obj2) {
        k0<K, V> k0VarP = (k0) obj;
        k0<K, V> k0Var = (k0) obj2;
        if (!k0Var.isEmpty()) {
            if (!k0VarP.m()) {
                k0VarP = k0VarP.p();
            }
            k0VarP.o(k0Var);
        }
        return k0VarP;
    }

    @Override // com.google.protobuf.l0
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // com.google.protobuf.l0
    public j0.a<?, ?> b(Object obj) {
        return ((j0) obj).c();
    }

    @Override // com.google.protobuf.l0
    public Object c(Object obj) {
        ((k0) obj).n();
        return obj;
    }

    @Override // com.google.protobuf.l0
    public int d(int i, Object obj, Object obj2) {
        return i(i, obj, obj2);
    }

    @Override // com.google.protobuf.l0
    public Map<?, ?> e(Object obj) {
        return (k0) obj;
    }

    @Override // com.google.protobuf.l0
    public Object f(Object obj) {
        return k0.h().p();
    }

    @Override // com.google.protobuf.l0
    public Map<?, ?> g(Object obj) {
        return (k0) obj;
    }

    @Override // com.google.protobuf.l0
    public boolean h(Object obj) {
        return !((k0) obj).m();
    }
}
