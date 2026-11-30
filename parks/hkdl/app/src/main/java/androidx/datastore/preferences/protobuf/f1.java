package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
interface f1 {
    int A() throws IOException;

    void B(List<Long> list) throws IOException;

    void C(List<Integer> list) throws IOException;

    int D() throws IOException;

    long E() throws IOException;

    String F() throws IOException;

    int G() throws IOException;

    String H() throws IOException;

    <T> T I(Class<T> cls, o oVar) throws IOException;

    <T> void J(T t6, g1<T> g1Var, o oVar) throws IOException;

    <T> void K(List<T> list, g1<T> g1Var, o oVar) throws IOException;

    @Deprecated
    <T> T L(Class<T> cls, o oVar) throws IOException;

    <K, V> void M(Map<K, V> map, k0.a<K, V> aVar, o oVar) throws IOException;

    <T> void N(T t6, g1<T> g1Var, o oVar) throws IOException;

    @Deprecated
    <T> void O(List<T> list, g1<T> g1Var, o oVar) throws IOException;

    void a(List<Long> list) throws IOException;

    long b() throws IOException;

    int c() throws IOException;

    int d() throws IOException;

    int e() throws IOException;

    void f(List<Boolean> list) throws IOException;

    g g() throws IOException;

    int getTag();

    void h(List<Integer> list) throws IOException;

    long i() throws IOException;

    void j(List<Long> list) throws IOException;

    void k(List<Integer> list) throws IOException;

    void l(List<Integer> list) throws IOException;

    int m() throws IOException;

    void n(List<String> list) throws IOException;

    void o(List<Float> list) throws IOException;

    boolean p() throws IOException;

    void q(List<g> list) throws IOException;

    void r(List<Double> list) throws IOException;

    double readDouble() throws IOException;

    float readFloat() throws IOException;

    long s() throws IOException;

    long t() throws IOException;

    void u(List<Integer> list) throws IOException;

    boolean v() throws IOException;

    void w(List<Long> list) throws IOException;

    void x(List<Long> list) throws IOException;

    void y(List<Integer> list) throws IOException;

    void z(List<String> list) throws IOException;
}
