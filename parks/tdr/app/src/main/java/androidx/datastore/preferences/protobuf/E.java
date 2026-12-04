package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: compiled from: ListFieldSchemaLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class E implements D {
    E() {
    }

    static <E> C0827y.i<E> d(Object obj, long j5) {
        return (C0827y.i) o0.z(obj, j5);
    }

    @Override // androidx.datastore.preferences.protobuf.D
    public void a(Object obj, long j5) {
        d(obj, j5).o();
    }

    @Override // androidx.datastore.preferences.protobuf.D
    public <E> void b(Object obj, Object obj2, long j5) {
        C0827y.i iVarD = d(obj, j5);
        C0827y.i iVarD2 = d(obj2, j5);
        int size = iVarD.size();
        int size2 = iVarD2.size();
        if (size > 0 && size2 > 0) {
            if (!iVarD.B()) {
                iVarD = iVarD.H(size2 + size);
            }
            iVarD.addAll(iVarD2);
        }
        if (size > 0) {
            iVarD2 = iVarD;
        }
        o0.O(obj, j5, iVarD2);
    }

    @Override // androidx.datastore.preferences.protobuf.D
    public <L> List<L> c(Object obj, long j5) {
        C0827y.i iVarD = d(obj, j5);
        if (iVarD.B()) {
            return iVarD;
        }
        int size = iVarD.size();
        C0827y.i iVarH = iVarD.H(size == 0 ? 10 : size * 2);
        o0.O(obj, j5, iVarH);
        return iVarH;
    }
}
