package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class g0 implements f0 {
    g0() {
    }

    static <E> z.f<E> d(Object obj, long j6) {
        return (z.f) q1.z(obj, j6);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public <E> void a(Object obj, Object obj2, long j6) {
        z.f fVarD = d(obj, j6);
        z.f fVarD2 = d(obj2, j6);
        int size = fVarD.size();
        int size2 = fVarD2.size();
        if (size > 0 && size2 > 0) {
            if (!fVarD.isModifiable()) {
                fVarD = fVarD.b(size2 + size);
            }
            fVarD.addAll(fVarD2);
        }
        if (size > 0) {
            fVarD2 = fVarD;
        }
        q1.O(obj, j6, fVarD2);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public void b(Object obj, long j6) {
        d(obj, j6).n();
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public <L> List<L> c(Object obj, long j6) {
        z.f fVarD = d(obj, j6);
        if (fVarD.isModifiable()) {
            return fVarD;
        }
        int size = fVarD.size();
        z.f fVarB = fVarD.b(size == 0 ? 10 : size * 2);
        q1.O(obj, j6, fVarB);
        return fVarB;
    }
}
