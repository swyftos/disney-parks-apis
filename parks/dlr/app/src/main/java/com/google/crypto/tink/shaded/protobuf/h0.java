package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
final class h0 implements g0 {
    h0() {
    }

    static <E> a0.i<E> d(Object obj, long j) {
        return (a0.i) q1.C(obj, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g0
    public <E> void a(Object obj, Object obj2, long j) {
        a0.i iVarD = d(obj, j);
        a0.i iVarD2 = d(obj2, j);
        int size = iVarD.size();
        int size2 = iVarD2.size();
        if (size > 0 && size2 > 0) {
            if (!iVarD.isModifiable()) {
                iVarD = iVarD.b(size2 + size);
            }
            iVarD.addAll(iVarD2);
        }
        if (size > 0) {
            iVarD2 = iVarD;
        }
        q1.R(obj, j, iVarD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g0
    public void b(Object obj, long j) {
        d(obj, j).n();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g0
    public <L> List<L> c(Object obj, long j) {
        a0.i iVarD = d(obj, j);
        if (iVarD.isModifiable()) {
            return iVarD;
        }
        int size = iVarD.size();
        a0.i iVarB = iVarD.b(size == 0 ? 10 : size * 2);
        q1.R(obj, j, iVarB);
        return iVarB;
    }
}
