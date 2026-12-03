package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Writer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
interface r0 {

    /* JADX INFO: compiled from: Writer.java */
    public enum a {
        ASCENDING,
        DESCENDING
    }

    void A(int i5, long j5) throws IOException;

    void B(int i5, boolean z4) throws IOException;

    void C(int i5, int i6) throws IOException;

    @Deprecated
    void D(int i5) throws IOException;

    void E(int i5, List<Long> list, boolean z4) throws IOException;

    void F(int i5, List<Integer> list, boolean z4) throws IOException;

    void G(int i5, List<Boolean> list, boolean z4) throws IOException;

    void H(int i5, float f5) throws IOException;

    @Deprecated
    void I(int i5) throws IOException;

    void J(int i5, List<Integer> list, boolean z4) throws IOException;

    void K(int i5, int i6) throws IOException;

    void L(int i5, List<Long> list, boolean z4) throws IOException;

    void M(int i5, List<Double> list, boolean z4) throws IOException;

    void N(int i5, int i6) throws IOException;

    void O(int i5, List<AbstractC0810g> list) throws IOException;

    void a(int i5, List<Float> list, boolean z4) throws IOException;

    void b(int i5, Object obj) throws IOException;

    void c(int i5, int i6) throws IOException;

    void d(int i5, List<String> list) throws IOException;

    @Deprecated
    void e(int i5, List<?> list, f0 f0Var) throws IOException;

    void f(int i5, String str) throws IOException;

    void g(int i5, long j5) throws IOException;

    void h(int i5, List<Integer> list, boolean z4) throws IOException;

    void i(int i5, int i6) throws IOException;

    void j(int i5, AbstractC0810g abstractC0810g) throws IOException;

    void k(int i5, long j5) throws IOException;

    void l(int i5, List<Integer> list, boolean z4) throws IOException;

    void m(int i5, Object obj, f0 f0Var) throws IOException;

    void n(int i5, List<Integer> list, boolean z4) throws IOException;

    void o(int i5, List<Long> list, boolean z4) throws IOException;

    void p(int i5, long j5) throws IOException;

    void q(int i5, List<Integer> list, boolean z4) throws IOException;

    <K, V> void r(int i5, I.a<K, V> aVar, Map<K, V> map) throws IOException;

    @Deprecated
    void s(int i5, Object obj, f0 f0Var) throws IOException;

    void t(int i5, int i6) throws IOException;

    void u(int i5, double d5) throws IOException;

    void v(int i5, List<Long> list, boolean z4) throws IOException;

    void w(int i5, List<Long> list, boolean z4) throws IOException;

    void x(int i5, long j5) throws IOException;

    a y();

    void z(int i5, List<?> list, f0 f0Var) throws IOException;
}
