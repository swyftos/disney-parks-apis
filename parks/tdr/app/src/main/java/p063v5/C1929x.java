package p063v5;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p059u5.k;
import p059u5.m;
import p059u5.n;

/* JADX INFO: renamed from: v5.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Iterators.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1929x {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: v5.x$a */
    /* JADX INFO: compiled from: Iterators.java */
    class a<T> extends AbstractC1908b<T> {
        final /* synthetic */ Iterator c;
        final /* synthetic */ n d;

        a(Iterator it, n nVar) {
            this.c = it;
            this.d = nVar;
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
        @Override // p063v5.AbstractC1908b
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

    /* JADX INFO: renamed from: v5.x$b */
    /* JADX INFO: compiled from: Iterators.java */
    private enum b implements Iterator<Object> {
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
            C1914h.c(false);
        }
    }

    /* JADX INFO: renamed from: v5.x$c */
    /* JADX INFO: compiled from: Iterators.java */
    private static final class c<T> extends Y<T> {
        private static final Object b = new Object();
        private Object a;

        c(T t) {
            this.a = t;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a != b;
        }

        @Override // java.util.Iterator
        public T next() {
            T t = (T) this.a;
            Object obj = b;
            if (t == obj) {
                throw new NoSuchElementException();
            }
            this.a = obj;
            return t;
        }
    }

    public static <T> boolean a(Collection<T> collection, Iterator<? extends T> it) {
        m.j(collection);
        m.j(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static <T> boolean b(Iterator<T> it, n<? super T> nVar) {
        return l(it, nVar) != -1;
    }

    static void c(Iterator<?> it) {
        m.j(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static boolean d(Iterator<?> it, Object obj) {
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

    public static boolean e(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !k.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    static <T> Iterator<T> f() {
        return b.INSTANCE;
    }

    public static <T> Y<T> g(Iterator<T> it, n<? super T> nVar) {
        m.j(it);
        m.j(nVar);
        return new a(it, nVar);
    }

    public static <T> T h(Iterator<T> it, n<? super T> nVar) {
        m.j(it);
        m.j(nVar);
        while (it.hasNext()) {
            T next = it.next();
            if (nVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    public static <T> T i(Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static <T> T j(Iterator<? extends T> it, T t) {
        return it.hasNext() ? it.next() : t;
    }

    public static <T> T k(Iterator<T> it) {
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

    public static <T> int l(Iterator<T> it, n<? super T> nVar) {
        m.k(nVar, "predicate");
        int i = 0;
        while (it.hasNext()) {
            if (nVar.apply(it.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    static <T> T m(Iterator<T> it) {
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        it.remove();
        return next;
    }

    public static boolean n(Iterator<?> it, Collection<?> collection) {
        m.j(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static <T> boolean o(Iterator<T> it, n<? super T> nVar) {
        m.j(nVar);
        boolean z = false;
        while (it.hasNext()) {
            if (nVar.apply(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static <T> Y<T> p(T t) {
        return new c(t);
    }
}
