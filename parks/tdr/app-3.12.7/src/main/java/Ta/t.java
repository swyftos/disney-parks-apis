package Ta;

import java.util.Iterator;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0005\"\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0002¢\u0006\u0004\b\u000b\u0010\f\u001aE\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0012\u0010\f\u001a-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\u00132\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a?\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00018\u00002\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000eH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aC\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\u00132\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00142\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000e¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"T", "", "LTa/j;", "g", "(Ljava/util/Iterator;)LTa/j;", "", "elements", "s", "([Ljava/lang/Object;)LTa/j;", "i", "()LTa/j;", "j", "(LTa/j;)LTa/j;", "R", "Lkotlin/Function1;", "iterator", "k", "(LTa/j;LKa/l;)LTa/j;", "h", "", "Lkotlin/Function0;", "nextFunction", "n", "(LKa/a;)LTa/j;", "seed", "p", "(Ljava/lang/Object;LKa/l;)LTa/j;", "seedFunction", "o", "(LKa/a;LKa/l;)LTa/j;", "kotlin-stdlib"}, k = 5, mv = {2, 1, 0}, xi = 49, xs = "kotlin/sequences/SequencesKt")
public class t extends o {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ta/t$a", "LTa/j;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f11408a;

        public a(Iterator it) {
            this.f11408a = it;
        }

        @Override // Ta.j
        public Iterator<T> iterator() {
            return this.f11408a;
        }
    }

    public static <T> j<T> g(Iterator<? extends T> it) {
        C4448t.f(it, "<this>");
        return h(new a(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> j<T> h(j<? extends T> jVar) {
        C4448t.f(jVar, "<this>");
        return jVar instanceof Ta.a ? jVar : new Ta.a(jVar);
    }

    public static <T> j<T> i() {
        return f.f11381a;
    }

    public static final <T> j<T> j(j<? extends j<? extends T>> jVar) {
        C4448t.f(jVar, "<this>");
        return k(jVar, new Ka.l() { // from class: Ta.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.l((j) obj);
            }
        });
    }

    private static final <T, R> j<R> k(j<? extends T> jVar, Ka.l<? super T, ? extends Iterator<? extends R>> lVar) {
        return jVar instanceof y ? ((y) jVar).d(lVar) : new h(jVar, new Ka.l() { // from class: Ta.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.m(obj);
            }
        }, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator l(j it) {
        C4448t.f(it, "it");
        return it.iterator();
    }

    public static <T> j<T> n(final Ka.a<? extends T> nextFunction) {
        C4448t.f(nextFunction, "nextFunction");
        return h(new i(nextFunction, new Ka.l() { // from class: Ta.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.q(nextFunction, obj);
            }
        }));
    }

    public static <T> j<T> o(Ka.a<? extends T> seedFunction, Ka.l<? super T, ? extends T> nextFunction) {
        C4448t.f(seedFunction, "seedFunction");
        C4448t.f(nextFunction, "nextFunction");
        return new i(seedFunction, nextFunction);
    }

    public static <T> j<T> p(final T t10, Ka.l<? super T, ? extends T> nextFunction) {
        C4448t.f(nextFunction, "nextFunction");
        return t10 == null ? f.f11381a : new i(new Ka.a() { // from class: Ta.p
            @Override // Ka.a
            public final Object invoke() {
                return t.r(t10);
            }
        }, nextFunction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object q(Ka.a aVar, Object it) {
        C4448t.f(it, "it");
        return aVar.invoke();
    }

    public static <T> j<T> s(T... elements) {
        C4448t.f(elements, "elements");
        return C4416j.u(elements);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object r(Object obj) {
        return obj;
    }
}
