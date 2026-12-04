package p025ib;

import Qa.d;
import java.util.List;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1331d;
import p032kotlin.jvm.internal.C1332e;
import p032kotlin.jvm.internal.C1334g;
import p032kotlin.jvm.internal.C1339l;
import p032kotlin.jvm.internal.C1340m;
import p032kotlin.jvm.internal.C1345s;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.C1349w;
import p032kotlin.jvm.internal.S;
import p032kotlin.jvm.internal.U;
import p035lb.C1366b0;
import p035lb.C1373f;
import p035lb.C1376g0;
import p035lb.C1377h;
import p035lb.C1378h0;
import p035lb.C1379i;
import p035lb.C1382j0;
import p035lb.C1383k;
import p035lb.C1385l;
import p035lb.C1395q;
import p035lb.C1397r0;
import p035lb.C1399s0;
import p035lb.C1409x0;
import p035lb.D;
import p035lb.K;
import p035lb.L;
import p035lb.P0;
import p035lb.U0;
import p035lb.V;
import p035lb.V0;
import p035lb.W;
import p035lb.W0;
import p035lb.b1;
import p035lb.e1;
import p035lb.f1;
import p035lb.h1;
import p035lb.i1;
import p035lb.k1;
import p035lb.l1;
import p035lb.n1;
import p035lb.o1;
import p035lb.p1;
import p035lb.q1;
import p035lb.r;
import p079za.A;
import p079za.B;
import p079za.C;
import p079za.E;
import p079za.F;
import p079za.G;
import p079za.q;
import p079za.v;
import p079za.x;
import p079za.y;
import p079za.z;

/* JADX INFO: compiled from: BuiltinSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Ð\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010&\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\u001aG\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001aG\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b0\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\t\u0010\u0007\u001aa\u0010\u0011\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00100\u0002\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u000b\"\u0004\b\u0002\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002*\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0002*\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0002¢\u0006\u0004\b\u001f\u0010\u0019\u001a\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0002H\u0007¢\u0006\u0004\b!\u0010\u0019\u001a\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0002*\u00020\"¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0002¢\u0006\u0004\b'\u0010\u0019\u001a\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0002H\u0007¢\u0006\u0004\b)\u0010\u0019\u001a\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020+0\u0002*\u00020*¢\u0006\u0004\b\u000b\u0010,\u001a\u0013\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u0002¢\u0006\u0004\b.\u0010\u0019\u001a\u0015\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u0002H\u0007¢\u0006\u0004\b0\u0010\u0019\u001a\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u0002020\u0002*\u000201¢\u0006\u0004\b\f\u00103\u001a\u0013\u00105\u001a\b\u0012\u0004\u0012\u0002040\u0002¢\u0006\u0004\b5\u0010\u0019\u001a\u0015\u00107\u001a\b\u0012\u0004\u0012\u0002060\u0002H\u0007¢\u0006\u0004\b7\u0010\u0019\u001a\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u0002090\u0002*\u000208¢\u0006\u0004\b\n\u0010:\u001a\u0013\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u0002¢\u0006\u0004\b<\u0010\u0019\u001a\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\u0002*\u00020=¢\u0006\u0004\b?\u0010@\u001a\u0013\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u0002¢\u0006\u0004\bB\u0010\u0019\u001a\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020D0\u0002*\u00020C¢\u0006\u0004\bE\u0010F\u001a\u0013\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u0002¢\u0006\u0004\bH\u0010\u0019\u001a\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u0002*\u00020I¢\u0006\u0004\bJ\u0010K\u001a\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020M0\u0002*\u00020L¢\u0006\u0004\bN\u0010O\u001aM\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010U0\u0002\"\b\b\u0000\u0010Q*\u00020P\"\n\b\u0001\u0010N*\u0004\u0018\u00018\u00002\f\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00000R2\f\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\bV\u0010W\u001a-\u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000X0\u0002\"\u0004\b\u0000\u0010Q2\f\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bY\u0010Z\u001aG\u0010\\\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010[0\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\\\u0010\u0007\u001a\u0017\u0010_\u001a\b\u0012\u0004\u0012\u00020^0\u0002*\u00020]¢\u0006\u0004\b_\u0010`\u001a\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020b0\u0002*\u00020a¢\u0006\u0004\bc\u0010d\u001a\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020f0\u0002*\u00020e¢\u0006\u0004\bg\u0010h\u001a\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020j0\u0002*\u00020i¢\u0006\u0004\bk\u0010l\u001a\u0017\u0010o\u001a\b\u0012\u0004\u0012\u00020n0\u0002*\u00020m¢\u0006\u0004\bo\u0010p\u001a\u0019\u0010s\u001a\b\u0012\u0004\u0012\u00020r0\u0002*\u00020qH\u0007¢\u0006\u0004\bs\u0010t\u001a\u0015\u0010v\u001a\b\u0012\u0004\u0012\u00020u0\u0002H\u0007¢\u0006\u0004\bv\u0010\u0019\"3\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002\"\b\b\u0000\u0010Q*\u00020P*\b\u0012\u0004\u0012\u00028\u00000\u00028F¢\u0006\f\u0012\u0004\bx\u0010y\u001a\u0004\bw\u0010Z¨\u0006{"}, d2 = {"K", "V", "Lhb/b;", "keySerializer", "valueSerializer", "Lza/q;", "m", "(Lhb/b;Lhb/b;)Lhb/b;", "", "j", "A", "B", "C", "aSerializer", "bSerializer", "cSerializer", "Lza/v;", "o", "(Lhb/b;Lhb/b;Lhb/b;)Lhb/b;", "Lkotlin/Char$Companion;", "", "y", "(Lkotlin/jvm/internal/g;)Lhb/b;", "", "d", "()Lhb/b;", "Lkotlin/Byte$Companion;", "", "x", "(Lkotlin/jvm/internal/e;)Lhb/b;", "", "c", "Lza/y;", "p", "Lkotlin/Short$Companion;", "", "D", "(Lkotlin/jvm/internal/S;)Lhb/b;", "", "n", "Lza/F;", "s", "Lkotlin/Int$Companion;", "", "(Lkotlin/jvm/internal/s;)Lhb/b;", "", "g", "Lza/A;", "q", "Lkotlin/Long$Companion;", "", "(Lkotlin/jvm/internal/w;)Lhb/b;", "", "i", "Lza/C;", "r", "Lkotlin/Float$Companion;", "", "(Lkotlin/jvm/internal/m;)Lhb/b;", "", "f", "Lkotlin/Double$Companion;", "", "z", "(Lkotlin/jvm/internal/l;)Lhb/b;", "", "e", "Lkotlin/Boolean$Companion;", "", "w", "(Lkotlin/jvm/internal/d;)Lhb/b;", "", "b", "Lza/G;", "J", "(Lza/G;)Lhb/b;", "Lkotlin/String$Companion;", "", "E", "(Lkotlin/jvm/internal/U;)Lhb/b;", "", "T", "LQa/d;", "kClass", "elementSerializer", "", "a", "(LQa/d;Lhb/b;)Lhb/b;", "", "h", "(Lhb/b;)Lhb/b;", "", "k", "Lza/z$a;", "Lza/z;", "G", "(Lza/z$a;)Lhb/b;", "Lza/B$a;", "Lza/B;", "H", "(Lza/B$a;)Lhb/b;", "Lza/x$a;", "Lza/x;", "F", "(Lza/x$a;)Lhb/b;", "Lza/E$a;", "Lza/E;", "I", "(Lza/E$a;)Lhb/b;", "LVa/a$a;", "LVa/a;", "u", "(LVa/a$a;)Lhb/b;", "LWa/b$a;", "LWa/b;", "v", "(LWa/b$a;)Lhb/b;", "", "l", "t", "getNullable$annotations", "(Lhb/b;)V", "nullable", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a {
    public static final b<Float> A(C1340m c1340m) {
        C1346t.f(c1340m, "<this>");
        return L.a;
    }

    public static final b<Integer> B(C1345s c1345s) {
        C1346t.f(c1345s, "<this>");
        return W.a;
    }

    public static final b<Long> C(C1349w c1349w) {
        C1346t.f(c1349w, "<this>");
        return C1378h0.a;
    }

    public static final b<Short> D(S s) {
        C1346t.f(s, "<this>");
        return V0.a;
    }

    public static final b<String> E(U u) {
        C1346t.f(u, "<this>");
        return W0.a;
    }

    public static final b<x> F(x.Companion companion) {
        C1346t.f(companion, "<this>");
        return f1.a;
    }

    public static final b<z> G(z.Companion companion) {
        C1346t.f(companion, "<this>");
        return i1.a;
    }

    public static final b<B> H(B.Companion companion) {
        C1346t.f(companion, "<this>");
        return l1.a;
    }

    public static final b<E> I(E.Companion companion) {
        C1346t.f(companion, "<this>");
        return o1.a;
    }

    public static final b<G> J(G g) {
        C1346t.f(g, "<this>");
        return p1.b;
    }

    public static final <T, E extends T> b<E[]> a(d<T> kClass, b<E> elementSerializer) {
        C1346t.f(kClass, "kClass");
        C1346t.f(elementSerializer, "elementSerializer");
        return new P0(kClass, elementSerializer);
    }

    public static final b<boolean[]> b() {
        return C1377h.c;
    }

    public static final b<byte[]> c() {
        return C1383k.c;
    }

    public static final b<char[]> d() {
        return C1395q.c;
    }

    public static final b<double[]> e() {
        return p035lb.B.c;
    }

    public static final b<float[]> f() {
        return K.c;
    }

    public static final b<int[]> g() {
        return V.c;
    }

    public static final <T> b<List<T>> h(b<T> elementSerializer) {
        C1346t.f(elementSerializer, "elementSerializer");
        return new C1373f(elementSerializer);
    }

    public static final b<long[]> i() {
        return C1376g0.c;
    }

    public static final <K, V> b<Map.Entry<K, V>> j(b<K> keySerializer, b<V> valueSerializer) {
        C1346t.f(keySerializer, "keySerializer");
        C1346t.f(valueSerializer, "valueSerializer");
        return new C1382j0(keySerializer, valueSerializer);
    }

    public static final <K, V> b<Map<K, V>> k(b<K> keySerializer, b<V> valueSerializer) {
        C1346t.f(keySerializer, "keySerializer");
        C1346t.f(valueSerializer, "valueSerializer");
        return new C1366b0(keySerializer, valueSerializer);
    }

    public static final b l() {
        return C1397r0.a;
    }

    public static final <K, V> b<q<K, V>> m(b<K> keySerializer, b<V> valueSerializer) {
        C1346t.f(keySerializer, "keySerializer");
        C1346t.f(valueSerializer, "valueSerializer");
        return new C1409x0(keySerializer, valueSerializer);
    }

    public static final b<short[]> n() {
        return U0.c;
    }

    public static final <A, B, C> b<v<A, B, C>> o(b<A> aSerializer, b<B> bSerializer, b<C> cSerializer) {
        C1346t.f(aSerializer, "aSerializer");
        C1346t.f(bSerializer, "bSerializer");
        C1346t.f(cSerializer, "cSerializer");
        return new b1(aSerializer, bSerializer, cSerializer);
    }

    public static final b<y> p() {
        return e1.c;
    }

    public static final b<A> q() {
        return h1.c;
    }

    public static final b<C> r() {
        return k1.c;
    }

    public static final b<F> s() {
        return n1.c;
    }

    public static final <T> b<T> t(b<T> bVar) {
        C1346t.f(bVar, "<this>");
        return bVar.getDescriptor().b() ? bVar : new C1399s0(bVar);
    }

    public static final b<Va.a> u(Va.a.Companion companion) {
        C1346t.f(companion, "<this>");
        return D.a;
    }

    public static final b<Wa.b> v(Wa.b.Companion companion) {
        C1346t.f(companion, "<this>");
        return q1.a;
    }

    public static final b<Boolean> w(C1331d c1331d) {
        C1346t.f(c1331d, "<this>");
        return C1379i.a;
    }

    public static final b<Byte> x(C1332e c1332e) {
        C1346t.f(c1332e, "<this>");
        return C1385l.a;
    }

    public static final b<Character> y(C1334g c1334g) {
        C1346t.f(c1334g, "<this>");
        return r.a;
    }

    public static final b<Double> z(C1339l c1339l) {
        C1346t.f(c1339l, "<this>");
        return p035lb.C.a;
    }
}
