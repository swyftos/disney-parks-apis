package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: compiled from: ListFieldSchemaLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class E implements D {
    E() {
    }

    static <E> C2300y.i<E> d(Object obj, long j10) {
        return (C2300y.i) o0.z(obj, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.D
    public void a(Object obj, long j10) {
        d(obj, j10).o();
    }

    @Override // androidx.datastore.preferences.protobuf.D
    public <E> void b(Object obj, Object obj2, long j10) {
        C2300y.i iVarD = d(obj, j10);
        C2300y.i iVarD2 = d(obj2, j10);
        int size = iVarD.size();
        int size2 = iVarD2.size();
        if (size > 0 && size2 > 0) {
            if (!iVarD.A()) {
                iVarD = iVarD.F(size2 + size);
            }
            iVarD.addAll(iVarD2);
        }
        if (size > 0) {
            iVarD2 = iVarD;
        }
        o0.O(obj, j10, iVarD2);
    }

    @Override // androidx.datastore.preferences.protobuf.D
    public <L> List<L> c(Object obj, long j10) {
        C2300y.i iVarD = d(obj, j10);
        if (iVarD.A()) {
            return iVarD;
        }
        int size = iVarD.size();
        C2300y.i iVarF = iVarD.F(size == 0 ? 10 : size * 2);
        o0.O(obj, j10, iVarF);
        return iVarF;
    }
}
