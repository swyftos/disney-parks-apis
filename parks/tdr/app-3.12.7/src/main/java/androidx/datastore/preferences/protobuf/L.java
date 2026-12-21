package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: compiled from: MapFieldSchemaLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class L implements K {
    L() {
    }

    private static <K, V> int i(int i10, Object obj, Object obj2) {
        J j10 = (J) obj;
        I i11 = (I) obj2;
        int iA = 0;
        if (j10.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : j10.entrySet()) {
            iA += i11.a(i10, entry.getKey(), entry.getValue());
        }
        return iA;
    }

    private static <K, V> J<K, V> j(Object obj, Object obj2) {
        J<K, V> jQ = (J) obj;
        J<K, V> j10 = (J) obj2;
        if (!j10.isEmpty()) {
            if (!jQ.m()) {
                jQ = jQ.q();
            }
            jQ.p(j10);
        }
        return jQ;
    }

    @Override // androidx.datastore.preferences.protobuf.K
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.K
    public I.a<?, ?> b(Object obj) {
        return ((I) obj).c();
    }

    @Override // androidx.datastore.preferences.protobuf.K
    public Map<?, ?> c(Object obj) {
        return (J) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.K
    public Object d(Object obj) {
        return J.f().q();
    }

    @Override // androidx.datastore.preferences.protobuf.K
    public Map<?, ?> e(Object obj) {
        return (J) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.K
    public Object f(Object obj) {
        ((J) obj).o();
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.K
    public int g(int i10, Object obj, Object obj2) {
        return i(i10, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.K
    public boolean h(Object obj) {
        return !((J) obj).m();
    }
}
