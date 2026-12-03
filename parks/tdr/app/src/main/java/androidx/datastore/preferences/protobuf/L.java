package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: compiled from: MapFieldSchemaLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class L implements K {
    L() {
    }

    private static <K, V> int i(int i5, Object obj, Object obj2) {
        J j5 = (J) obj;
        I i6 = (I) obj2;
        int iA = 0;
        if (j5.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : j5.entrySet()) {
            iA += i6.a(i5, entry.getKey(), entry.getValue());
        }
        return iA;
    }

    private static <K, V> J<K, V> j(Object obj, Object obj2) {
        J<K, V> jQ = (J) obj;
        J<K, V> j5 = (J) obj2;
        if (!j5.isEmpty()) {
            if (!jQ.n()) {
                jQ = jQ.q();
            }
            jQ.p(j5);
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
    public int g(int i5, Object obj, Object obj2) {
        return i(i5, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.K
    public boolean h(Object obj) {
        return !((J) obj).n();
    }
}
