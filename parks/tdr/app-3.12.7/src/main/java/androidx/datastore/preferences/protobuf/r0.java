package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Writer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
interface r0 {

    /* JADX INFO: compiled from: Writer.java */
    public enum a {
        ASCENDING,
        DESCENDING
    }

    void A(int i10, long j10) throws IOException;

    void B(int i10, boolean z10) throws IOException;

    void C(int i10, int i11) throws IOException;

    @Deprecated
    void D(int i10) throws IOException;

    void E(int i10, List<Long> list, boolean z10) throws IOException;

    void F(int i10, List<Integer> list, boolean z10) throws IOException;

    void G(int i10, List<Boolean> list, boolean z10) throws IOException;

    void H(int i10, float f10) throws IOException;

    @Deprecated
    void I(int i10) throws IOException;

    void J(int i10, List<Integer> list, boolean z10) throws IOException;

    void K(int i10, int i11) throws IOException;

    void L(int i10, List<Long> list, boolean z10) throws IOException;

    void M(int i10, List<Double> list, boolean z10) throws IOException;

    void N(int i10, int i11) throws IOException;

    void O(int i10, List<AbstractC2283g> list) throws IOException;

    void a(int i10, List<Float> list, boolean z10) throws IOException;

    void b(int i10, Object obj) throws IOException;

    void c(int i10, int i11) throws IOException;

    void d(int i10, List<String> list) throws IOException;

    @Deprecated
    void e(int i10, List<?> list, f0 f0Var) throws IOException;

    void f(int i10, String str) throws IOException;

    void g(int i10, long j10) throws IOException;

    void h(int i10, List<Integer> list, boolean z10) throws IOException;

    void i(int i10, int i11) throws IOException;

    void j(int i10, AbstractC2283g abstractC2283g) throws IOException;

    void k(int i10, long j10) throws IOException;

    void l(int i10, List<Integer> list, boolean z10) throws IOException;

    void m(int i10, Object obj, f0 f0Var) throws IOException;

    void n(int i10, List<Integer> list, boolean z10) throws IOException;

    void o(int i10, List<Long> list, boolean z10) throws IOException;

    void p(int i10, long j10) throws IOException;

    void q(int i10, List<Integer> list, boolean z10) throws IOException;

    <K, V> void r(int i10, I.a<K, V> aVar, Map<K, V> map) throws IOException;

    @Deprecated
    void s(int i10, Object obj, f0 f0Var) throws IOException;

    void t(int i10, int i11) throws IOException;

    void u(int i10, double d10) throws IOException;

    void v(int i10, List<Long> list, boolean z10) throws IOException;

    void w(int i10, List<Long> list, boolean z10) throws IOException;

    void x(int i10, long j10) throws IOException;

    a y();

    void z(int i10, List<?> list, f0 f0Var) throws IOException;
}
