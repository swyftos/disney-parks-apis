package com.google.common.collect;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class i1 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends d3<T> {
        final /* synthetic */ Iterator a;

        a(Iterator it) {
            this.a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return (T) this.a.next();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    class b<I> extends d3<I> {
        int a = 0;
        final /* synthetic */ Iterator[] b;

        b(Iterator[] itArr) {
            this.b = itArr;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TI; */
        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Iterator next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator it = this.b[this.a];
            Objects.requireNonNull(it);
            Iterator it2 = it;
            Iterator[] itArr = this.b;
            int i = this.a;
            itArr[i] = null;
            this.a = i + 1;
            return it2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b.length;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class c<T> extends com.google.common.collect.b<T> {
        final /* synthetic */ Iterator c;
        final /* synthetic */ com.google.common.base.t d;

        c(Iterator it, com.google.common.base.t tVar) {
            this.c = it;
            this.d = tVar;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.b
        protected T a() {
            while (this.c.hasNext()) {
                T t = (T) this.c.next();
                if (this.d.apply(t)) {
                    return t;
                }
            }
            return b();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, F] */
    class d<F, T> extends b3<F, T> {
        final /* synthetic */ com.google.common.base.k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Iterator it, com.google.common.base.k kVar) {
            super(it);
            this.b = kVar;
        }

        @Override // com.google.common.collect.b3
        T a(F f) {
            return (T) this.b.apply(f);
        }
    }

    private static final class e<T> extends com.google.common.collect.a<T> {
        static final e3<Object> d = new e(new Object[0], 0);
        private final T[] c;

        e(T[] tArr, int i) {
            super(tArr.length, i);
            this.c = tArr;
        }

        @Override // com.google.common.collect.a
        protected T a(int i) {
            return this.c[i];
        }
    }

    private static class f<T> implements Iterator<T> {
        private Iterator<? extends T> a;
        private Iterator<? extends T> b = i1.j();
        private Iterator<? extends Iterator<? extends T>> c;
        private Deque<Iterator<? extends Iterator<? extends T>>> d;

        f(Iterator<? extends Iterator<? extends T>> it) {
            this.c = (Iterator) com.google.common.base.s.s(it);
        }

        private Iterator<? extends Iterator<? extends T>> a() {
            while (true) {
                Iterator<? extends Iterator<? extends T>> it = this.c;
                if (it != null && it.hasNext()) {
                    return this.c;
                }
                Deque<Iterator<? extends Iterator<? extends T>>> deque = this.d;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.c = this.d.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((Iterator) com.google.common.base.s.s(this.b)).hasNext()) {
                Iterator<? extends Iterator<? extends T>> itA = a();
                this.c = itA;
                if (itA == null) {
                    return false;
                }
                Iterator<? extends T> next = itA.next();
                this.b = next;
                if (next instanceof f) {
                    f fVar = (f) next;
                    this.b = fVar.b;
                    if (this.d == null) {
                        this.d = new ArrayDeque();
                    }
                    this.d.addFirst(this.c);
                    if (fVar.d != null) {
                        while (!fVar.d.isEmpty()) {
                            this.d.addFirst(fVar.d.removeLast());
                        }
                    }
                    this.c = fVar.c;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator<? extends T> it = this.b;
            this.a = it;
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator<? extends T> it = this.a;
            if (it == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            it.remove();
            this.a = null;
        }
    }

    private enum g implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            r.d(false);
        }
    }

    private static final class h<T> extends d3<T> {
        private final T a;
        private boolean b;

        h(T t) {
            this.a = t;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.b;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.b) {
                throw new NoSuchElementException();
            }
            this.b = true;
            return this.a;
        }
    }

    public static <F, T> Iterator<T> A(Iterator<F> it, com.google.common.base.k<? super F, ? extends T> kVar) {
        com.google.common.base.s.s(kVar);
        return new d(it, kVar);
    }

    public static <T> com.google.common.base.p<T> B(Iterator<T> it, com.google.common.base.t<? super T> tVar) {
        com.google.common.base.s.s(it);
        com.google.common.base.s.s(tVar);
        while (it.hasNext()) {
            T next = it.next();
            if (tVar.apply(next)) {
                return com.google.common.base.p.e(next);
            }
        }
        return com.google.common.base.p.a();
    }

    public static <T> d3<T> C(Iterator<? extends T> it) {
        com.google.common.base.s.s(it);
        return it instanceof d3 ? (d3) it : new a(it);
    }

    public static <T> boolean a(Collection<T> collection, Iterator<? extends T> it) {
        com.google.common.base.s.s(collection);
        com.google.common.base.s.s(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static <T> boolean b(Iterator<T> it, com.google.common.base.t<? super T> tVar) {
        com.google.common.base.s.s(tVar);
        while (it.hasNext()) {
            if (!tVar.apply(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static <T> boolean c(Iterator<T> it, com.google.common.base.t<? super T> tVar) {
        return t(it, tVar) != -1;
    }

    static void d(Iterator<?> it) {
        com.google.common.base.s.s(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static <T> Iterator<T> e(Iterator<? extends Iterator<? extends T>> it) {
        return new f(it);
    }

    public static <T> Iterator<T> f(Iterator<? extends T> it, Iterator<? extends T> it2) {
        com.google.common.base.s.s(it);
        com.google.common.base.s.s(it2);
        return e(g(it, it2));
    }

    private static <I extends Iterator<?>> Iterator<I> g(I... iArr) {
        return new b(iArr);
    }

    public static boolean h(Iterator<?> it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean i(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !com.google.common.base.o.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    static <T> d3<T> j() {
        return k();
    }

    static <T> e3<T> k() {
        return (e3<T>) e.d;
    }

    static <T> Iterator<T> l() {
        return g.INSTANCE;
    }

    public static <T> d3<T> m(Iterator<T> it, com.google.common.base.t<? super T> tVar) {
        com.google.common.base.s.s(it);
        com.google.common.base.s.s(tVar);
        return new c(it, tVar);
    }

    public static <T> T n(Iterator<T> it, com.google.common.base.t<? super T> tVar) {
        com.google.common.base.s.s(it);
        com.google.common.base.s.s(tVar);
        while (it.hasNext()) {
            T next = it.next();
            if (tVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    public static <T> T o(Iterator<? extends T> it, com.google.common.base.t<? super T> tVar, T t) {
        com.google.common.base.s.s(it);
        com.google.common.base.s.s(tVar);
        while (it.hasNext()) {
            T next = it.next();
            if (tVar.apply(next)) {
                return next;
            }
        }
        return t;
    }

    public static <T> T p(Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static <T> T q(Iterator<? extends T> it, T t) {
        return it.hasNext() ? (T) p(it) : t;
    }

    public static <T> T r(Iterator<? extends T> it, T t) {
        return it.hasNext() ? it.next() : t;
    }

    public static <T> T s(Iterator<T> it) {
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("expected one element but was: <");
        sb.append(next);
        for (int i = 0; i < 4 && it.hasNext(); i++) {
            sb.append(", ");
            sb.append(it.next());
        }
        if (it.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    public static <T> int t(Iterator<T> it, com.google.common.base.t<? super T> tVar) {
        com.google.common.base.s.t(tVar, "predicate");
        int i = 0;
        while (it.hasNext()) {
            if (tVar.apply(it.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    static <T> T u(Iterator<T> it) {
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        it.remove();
        return next;
    }

    public static boolean v(Iterator<?> it, Collection<?> collection) {
        com.google.common.base.s.s(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static <T> boolean w(Iterator<T> it, com.google.common.base.t<? super T> tVar) {
        com.google.common.base.s.s(tVar);
        boolean z = false;
        while (it.hasNext()) {
            if (tVar.apply(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static <T> d3<T> x(T t) {
        return new h(t);
    }

    public static int y(Iterator<?> it) {
        long j = 0;
        while (it.hasNext()) {
            it.next();
            j++;
        }
        return com.google.common.primitives.g.o(j);
    }

    public static String z(Iterator<?> it) {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(it.next());
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }
}
