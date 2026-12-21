package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
interface e0 {
    void A(List<Integer> list) throws IOException;

    <K, V> void B(Map<K, V> map, I.a<K, V> aVar, C2290n c2290n) throws IOException;

    <T> void C(T t10, f0<T> f0Var, C2290n c2290n) throws IOException;

    void D(List<Integer> list) throws IOException;

    long E() throws IOException;

    String F() throws IOException;

    int G() throws IOException;

    void H(List<String> list) throws IOException;

    void I(List<Float> list) throws IOException;

    @Deprecated
    <T> void J(List<T> list, f0<T> f0Var, C2290n c2290n) throws IOException;

    boolean K() throws IOException;

    int L() throws IOException;

    void M(List<AbstractC2283g> list) throws IOException;

    void N(List<Double> list) throws IOException;

    long O() throws IOException;

    String P() throws IOException;

    long a() throws IOException;

    void b(List<Integer> list) throws IOException;

    void c(List<Long> list) throws IOException;

    boolean d() throws IOException;

    long e() throws IOException;

    void f(List<Long> list) throws IOException;

    int g() throws IOException;

    void h(List<Long> list) throws IOException;

    <T> void i(T t10, f0<T> f0Var, C2290n c2290n) throws IOException;

    void j(List<Integer> list) throws IOException;

    int k() throws IOException;

    int l() throws IOException;

    void m(List<Boolean> list) throws IOException;

    void n(List<String> list) throws IOException;

    AbstractC2283g o() throws IOException;

    int p() throws IOException;

    <T> void q(List<T> list, f0<T> f0Var, C2290n c2290n) throws IOException;

    void r(List<Long> list) throws IOException;

    double readDouble() throws IOException;

    float readFloat() throws IOException;

    int s();

    void t(List<Integer> list) throws IOException;

    long u() throws IOException;

    <T> T v(Class<T> cls, C2290n c2290n) throws IOException;

    void w(List<Integer> list) throws IOException;

    int x() throws IOException;

    @Deprecated
    <T> T y(Class<T> cls, C2290n c2290n) throws IOException;

    void z(List<Long> list) throws IOException;
}
