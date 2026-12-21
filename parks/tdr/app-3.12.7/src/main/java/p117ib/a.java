package p117ib;

import Qa.d;
import java.util.List;
import java.util.Map;
import p104hb.b;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4433d;
import p144kotlin.jvm.internal.C4434e;
import p144kotlin.jvm.internal.C4436g;
import p144kotlin.jvm.internal.C4441l;
import p144kotlin.jvm.internal.C4442m;
import p144kotlin.jvm.internal.C4447s;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.C4451w;
import p144kotlin.jvm.internal.S;
import p144kotlin.jvm.internal.U;
import p157lb.C4458b0;
import p157lb.C4465f;
import p157lb.C4468g0;
import p157lb.C4469h;
import p157lb.C4470h0;
import p157lb.C4471i;
import p157lb.C4474j0;
import p157lb.C4475k;
import p157lb.C4477l;
import p157lb.C4487q;
import p157lb.C4489r0;
import p157lb.C4491s0;
import p157lb.C4501x0;
import p157lb.D;
import p157lb.K;
import p157lb.L;
import p157lb.P0;
import p157lb.U0;
import p157lb.V;
import p157lb.V0;
import p157lb.W;
import p157lb.W0;
import p157lb.b1;
import p157lb.e1;
import p157lb.f1;
import p157lb.h1;
import p157lb.i1;
import p157lb.k1;
import p157lb.l1;
import p157lb.n1;
import p157lb.o1;
import p157lb.p1;
import p157lb.q1;
import p157lb.r;
import p337za.A;
import p337za.B;
import p337za.C;
import p337za.E;
import p337za.F;
import p337za.G;
import p337za.q;
import p337za.v;
import p337za.x;
import p337za.y;
import p337za.z;

/* JADX INFO: compiled from: BuiltinSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000Ð\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010&\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\u001aG\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001aG\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b0\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\t\u0010\u0007\u001aa\u0010\u0011\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00100\u0002\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u000b\"\u0004\b\u0002\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002*\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0002*\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0002¢\u0006\u0004\b\u001f\u0010\u0019\u001a\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0002H\u0007¢\u0006\u0004\b!\u0010\u0019\u001a\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0002*\u00020\"¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0002¢\u0006\u0004\b'\u0010\u0019\u001a\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0002H\u0007¢\u0006\u0004\b)\u0010\u0019\u001a\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020+0\u0002*\u00020*¢\u0006\u0004\b\u000b\u0010,\u001a\u0013\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u0002¢\u0006\u0004\b.\u0010\u0019\u001a\u0015\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u0002H\u0007¢\u0006\u0004\b0\u0010\u0019\u001a\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u0002020\u0002*\u000201¢\u0006\u0004\b\f\u00103\u001a\u0013\u00105\u001a\b\u0012\u0004\u0012\u0002040\u0002¢\u0006\u0004\b5\u0010\u0019\u001a\u0015\u00107\u001a\b\u0012\u0004\u0012\u0002060\u0002H\u0007¢\u0006\u0004\b7\u0010\u0019\u001a\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u0002090\u0002*\u000208¢\u0006\u0004\b\n\u0010:\u001a\u0013\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u0002¢\u0006\u0004\b<\u0010\u0019\u001a\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\u0002*\u00020=¢\u0006\u0004\b?\u0010@\u001a\u0013\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u0002¢\u0006\u0004\bB\u0010\u0019\u001a\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020D0\u0002*\u00020C¢\u0006\u0004\bE\u0010F\u001a\u0013\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u0002¢\u0006\u0004\bH\u0010\u0019\u001a\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u0002*\u00020I¢\u0006\u0004\bJ\u0010K\u001a\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020M0\u0002*\u00020L¢\u0006\u0004\bN\u0010O\u001aM\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010U0\u0002\"\b\b\u0000\u0010Q*\u00020P\"\n\b\u0001\u0010N*\u0004\u0018\u00018\u00002\f\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00000R2\f\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\bV\u0010W\u001a-\u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000X0\u0002\"\u0004\b\u0000\u0010Q2\f\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bY\u0010Z\u001aG\u0010\\\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010[0\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\\\u0010\u0007\u001a\u0017\u0010_\u001a\b\u0012\u0004\u0012\u00020^0\u0002*\u00020]¢\u0006\u0004\b_\u0010`\u001a\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020b0\u0002*\u00020a¢\u0006\u0004\bc\u0010d\u001a\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020f0\u0002*\u00020e¢\u0006\u0004\bg\u0010h\u001a\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020j0\u0002*\u00020i¢\u0006\u0004\bk\u0010l\u001a\u0017\u0010o\u001a\b\u0012\u0004\u0012\u00020n0\u0002*\u00020m¢\u0006\u0004\bo\u0010p\u001a\u0019\u0010s\u001a\b\u0012\u0004\u0012\u00020r0\u0002*\u00020qH\u0007¢\u0006\u0004\bs\u0010t\u001a\u0015\u0010v\u001a\b\u0012\u0004\u0012\u00020u0\u0002H\u0007¢\u0006\u0004\bv\u0010\u0019\"3\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002\"\b\b\u0000\u0010Q*\u00020P*\b\u0012\u0004\u0012\u00028\u00000\u00028F¢\u0006\f\u0012\u0004\bx\u0010y\u001a\u0004\bw\u0010Z¨\u0006{"}, d2 = {"K", "V", "Lhb/b;", "keySerializer", "valueSerializer", "Lza/q;", "m", "(Lhb/b;Lhb/b;)Lhb/b;", "", "j", "A", "B", "C", "aSerializer", "bSerializer", "cSerializer", "Lza/v;", "o", "(Lhb/b;Lhb/b;Lhb/b;)Lhb/b;", "Lkotlin/Char$Companion;", "", "y", "(Lkotlin/jvm/internal/g;)Lhb/b;", "", "d", "()Lhb/b;", "Lkotlin/Byte$Companion;", "", "x", "(Lkotlin/jvm/internal/e;)Lhb/b;", "", "c", "Lza/y;", "p", "Lkotlin/Short$Companion;", "", "D", "(Lkotlin/jvm/internal/S;)Lhb/b;", "", "n", "Lza/F;", "s", "Lkotlin/Int$Companion;", "", "(Lkotlin/jvm/internal/s;)Lhb/b;", "", "g", "Lza/A;", "q", "Lkotlin/Long$Companion;", "", "(Lkotlin/jvm/internal/w;)Lhb/b;", "", "i", "Lza/C;", "r", "Lkotlin/Float$Companion;", "", "(Lkotlin/jvm/internal/m;)Lhb/b;", "", "f", "Lkotlin/Double$Companion;", "", "z", "(Lkotlin/jvm/internal/l;)Lhb/b;", "", "e", "Lkotlin/Boolean$Companion;", "", "w", "(Lkotlin/jvm/internal/d;)Lhb/b;", "", "b", "Lza/G;", "J", "(Lza/G;)Lhb/b;", "Lkotlin/String$Companion;", "", "E", "(Lkotlin/jvm/internal/U;)Lhb/b;", "", "T", "LQa/d;", "kClass", "elementSerializer", "", "a", "(LQa/d;Lhb/b;)Lhb/b;", "", "h", "(Lhb/b;)Lhb/b;", "", "k", "Lza/z$a;", "Lza/z;", "G", "(Lza/z$a;)Lhb/b;", "Lza/B$a;", "Lza/B;", "H", "(Lza/B$a;)Lhb/b;", "Lza/x$a;", "Lza/x;", "F", "(Lza/x$a;)Lhb/b;", "Lza/E$a;", "Lza/E;", "I", "(Lza/E$a;)Lhb/b;", "LVa/a$a;", "LVa/a;", "u", "(LVa/a$a;)Lhb/b;", "LWa/b$a;", "LWa/b;", "v", "(LWa/b$a;)Lhb/b;", "", "l", "t", "getNullable$annotations", "(Lhb/b;)V", "nullable", "kotlinx-serialization-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final b<Float> A(C4442m c4442m) {
        C4448t.f(c4442m, "<this>");
        return L.f47522a;
    }

    public static final b<Integer> B(C4447s c4447s) {
        C4448t.f(c4447s, "<this>");
        return W.f47546a;
    }

    public static final b<Long> C(C4451w c4451w) {
        C4448t.f(c4451w, "<this>");
        return C4470h0.f47585a;
    }

    public static final b<Short> D(S s10) {
        C4448t.f(s10, "<this>");
        return V0.f47544a;
    }

    public static final b<String> E(U u10) {
        C4448t.f(u10, "<this>");
        return W0.f47548a;
    }

    public static final b<x> F(x.Companion companion) {
        C4448t.f(companion, "<this>");
        return f1.f47577a;
    }

    public static final b<z> G(z.Companion companion) {
        C4448t.f(companion, "<this>");
        return i1.f47592a;
    }

    public static final b<B> H(B.Companion companion) {
        C4448t.f(companion, "<this>");
        return l1.f47611a;
    }

    public static final b<E> I(E.Companion companion) {
        C4448t.f(companion, "<this>");
        return o1.f47618a;
    }

    public static final b<G> J(G g10) {
        C4448t.f(g10, "<this>");
        return p1.f47624b;
    }

    public static final <T, E extends T> b<E[]> a(d<T> kClass, b<E> elementSerializer) {
        C4448t.f(kClass, "kClass");
        C4448t.f(elementSerializer, "elementSerializer");
        return new P0(kClass, elementSerializer);
    }

    public static final b<boolean[]> b() {
        return C4469h.f47584c;
    }

    public static final b<byte[]> c() {
        return C4475k.f47601c;
    }

    public static final b<char[]> d() {
        return C4487q.f47626c;
    }

    public static final b<double[]> e() {
        return p157lb.B.f47480c;
    }

    public static final b<float[]> f() {
        return K.f47521c;
    }

    public static final b<int[]> g() {
        return V.f47543c;
    }

    public static final <T> b<List<T>> h(b<T> elementSerializer) {
        C4448t.f(elementSerializer, "elementSerializer");
        return new C4465f(elementSerializer);
    }

    public static final b<long[]> i() {
        return C4468g0.f47581c;
    }

    public static final <K, V> b<Map.Entry<K, V>> j(b<K> keySerializer, b<V> valueSerializer) {
        C4448t.f(keySerializer, "keySerializer");
        C4448t.f(valueSerializer, "valueSerializer");
        return new C4474j0(keySerializer, valueSerializer);
    }

    public static final <K, V> b<Map<K, V>> k(b<K> keySerializer, b<V> valueSerializer) {
        C4448t.f(keySerializer, "keySerializer");
        C4448t.f(valueSerializer, "valueSerializer");
        return new C4458b0(keySerializer, valueSerializer);
    }

    public static final b l() {
        return C4489r0.f47634a;
    }

    public static final <K, V> b<q<K, V>> m(b<K> keySerializer, b<V> valueSerializer) {
        C4448t.f(keySerializer, "keySerializer");
        C4448t.f(valueSerializer, "valueSerializer");
        return new C4501x0(keySerializer, valueSerializer);
    }

    public static final b<short[]> n() {
        return U0.f47542c;
    }

    public static final <A, B, C> b<v<A, B, C>> o(b<A> aSerializer, b<B> bSerializer, b<C> cSerializer) {
        C4448t.f(aSerializer, "aSerializer");
        C4448t.f(bSerializer, "bSerializer");
        C4448t.f(cSerializer, "cSerializer");
        return new b1(aSerializer, bSerializer, cSerializer);
    }

    public static final b<y> p() {
        return e1.f47573c;
    }

    public static final b<A> q() {
        return h1.f47587c;
    }

    public static final b<C> r() {
        return k1.f47606c;
    }

    public static final b<F> s() {
        return n1.f47616c;
    }

    public static final <T> b<T> t(b<T> bVar) {
        C4448t.f(bVar, "<this>");
        return bVar.getDescriptor().b() ? bVar : new C4491s0(bVar);
    }

    public static final b<Va.a> u(Va.a.Companion c0138a) {
        C4448t.f(c0138a, "<this>");
        return D.f47484a;
    }

    public static final b<Wa.b> v(Wa.b.Companion companion) {
        C4448t.f(companion, "<this>");
        return q1.f47630a;
    }

    public static final b<Boolean> w(C4433d c4433d) {
        C4448t.f(c4433d, "<this>");
        return C4471i.f47588a;
    }

    public static final b<Byte> x(C4434e c4434e) {
        C4448t.f(c4434e, "<this>");
        return C4477l.f47607a;
    }

    public static final b<Character> y(C4436g c4436g) {
        C4448t.f(c4436g, "<this>");
        return r.f47632a;
    }

    public static final b<Double> z(C4441l c4441l) {
        C4448t.f(c4441l, "<this>");
        return p157lb.C.f47482a;
    }
}
