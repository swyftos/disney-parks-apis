package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C2294s.b;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
abstract class AbstractC2291o<T extends C2294s.b<T>> {
    AbstractC2291o() {
    }

    abstract int a(Map.Entry<?, ?> entry);

    abstract Object b(C2290n c2290n, P p10, int i10);

    abstract C2294s<T> c(Object obj);

    abstract C2294s<T> d(Object obj);

    abstract boolean e(P p10);

    abstract void f(Object obj);

    abstract <UT, UB> UB g(Object obj, e0 e0Var, Object obj2, C2290n c2290n, C2294s<T> c2294s, UB ub2, l0<UT, UB> l0Var) throws IOException;

    abstract void h(e0 e0Var, Object obj, C2290n c2290n, C2294s<T> c2294s) throws IOException;

    abstract void i(AbstractC2283g abstractC2283g, Object obj, C2290n c2290n, C2294s<T> c2294s) throws IOException;

    abstract void j(r0 r0Var, Map.Entry<?, ?> entry) throws IOException;
}
