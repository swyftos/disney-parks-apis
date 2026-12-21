package p267u5;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p254t5.k;
import p254t5.m;
import p254t5.n;

/* JADX INFO: renamed from: u5.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Iterators.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C5177x {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: u5.x$a */
    /* JADX INFO: compiled from: Iterators.java */
    class a<T> extends AbstractC5156b<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f55245c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n f55246d;

        a(Iterator it, n nVar) {
            this.f55245c = it;
            this.f55246d = nVar;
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
        @Override // p267u5.AbstractC5156b
        protected T a() {
            while (this.f55245c.hasNext()) {
                T t10 = (T) this.f55245c.next();
                if (this.f55246d.apply(t10)) {
                    return t10;
                }
            }
            return b();
        }
    }

    /* JADX INFO: renamed from: u5.x$b */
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
            C5162h.c(false);
        }
    }

    /* JADX INFO: renamed from: u5.x$c */
    /* JADX INFO: compiled from: Iterators.java */
    private static final class c<T> extends Y<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Object f55249b = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f55250a;

        c(T t10) {
            this.f55250a = t10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f55250a != f55249b;
        }

        @Override // java.util.Iterator
        public T next() {
            T t10 = (T) this.f55250a;
            Object obj = f55249b;
            if (t10 == obj) {
                throw new NoSuchElementException();
            }
            this.f55250a = obj;
            return t10;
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

    public static <T> T j(Iterator<? extends T> it, T t10) {
        return it.hasNext() ? it.next() : t10;
    }

    public static <T> T k(Iterator<T> it) {
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("expected one element but was: <");
        sb2.append(next);
        for (int i10 = 0; i10 < 4 && it.hasNext(); i10++) {
            sb2.append(", ");
            sb2.append(it.next());
        }
        if (it.hasNext()) {
            sb2.append(", ...");
        }
        sb2.append('>');
        throw new IllegalArgumentException(sb2.toString());
    }

    public static <T> int l(Iterator<T> it, n<? super T> nVar) {
        m.k(nVar, "predicate");
        int i10 = 0;
        while (it.hasNext()) {
            if (nVar.apply(it.next())) {
                return i10;
            }
            i10++;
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
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static <T> boolean o(Iterator<T> it, n<? super T> nVar) {
        m.j(nVar);
        boolean z10 = false;
        while (it.hasNext()) {
            if (nVar.apply(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static <T> Y<T> p(T t10) {
        return new c(t10);
    }
}
