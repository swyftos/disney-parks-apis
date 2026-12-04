package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C0821s.b;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
abstract class AbstractC0818o<T extends C0821s.b<T>> {
    AbstractC0818o() {
    }

    abstract int a(Map.Entry<?, ?> entry);

    abstract Object b(C0817n c0817n, P p5, int i5);

    abstract C0821s<T> c(Object obj);

    abstract C0821s<T> d(Object obj);

    abstract boolean e(P p5);

    abstract void f(Object obj);

    abstract <UT, UB> UB g(Object obj, e0 e0Var, Object obj2, C0817n c0817n, C0821s<T> c0821s, UB ub, l0<UT, UB> l0Var) throws IOException;

    abstract void h(e0 e0Var, Object obj, C0817n c0817n, C0821s<T> c0821s) throws IOException;

    abstract void i(AbstractC0810g abstractC0810g, Object obj, C0817n c0817n, C0821s<T> c0821s) throws IOException;

    abstract void j(r0 r0Var, Map.Entry<?, ?> entry) throws IOException;
}
