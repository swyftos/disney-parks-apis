package F5;

import com.google.firebase.components.DependencyException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: RestrictedComponentContainer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class B implements d {
    private final Set<A<?>> a;
    private final Set<A<?>> b;
    private final Set<A<?>> c;
    private final Set<A<?>> d;
    private final Set<A<?>> e;
    private final Set<Class<?>> f;
    private final d g;

    /* JADX INFO: compiled from: RestrictedComponentContainer.java */
    private static class a implements p001a6.c {
        private final Set<Class<?>> a;
        private final p001a6.c b;

        public a(Set<Class<?>> set, p001a6.c cVar) {
            this.a = set;
            this.b = cVar;
        }
    }

    B(c<?> cVar, d dVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (q qVar : cVar.g()) {
            if (qVar.e()) {
                if (qVar.g()) {
                    hashSet4.add(qVar.c());
                } else {
                    hashSet.add(qVar.c());
                }
            } else if (qVar.d()) {
                hashSet3.add(qVar.c());
            } else if (qVar.g()) {
                hashSet5.add(qVar.c());
            } else {
                hashSet2.add(qVar.c());
            }
        }
        if (!cVar.k().isEmpty()) {
            hashSet.add(A.b(p001a6.c.class));
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = cVar.k();
        this.g = dVar;
    }

    @Override // F5.d
    public <T> T a(Class<T> cls) {
        if (!this.a.contains(A.b(cls))) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t = (T) this.g.a(cls);
        return !cls.equals(p001a6.c.class) ? t : (T) new a(this.f, (p001a6.c) t);
    }

    @Override // F5.d
    public <T> T c(A<T> a2) {
        if (this.a.contains(a2)) {
            return (T) this.g.c(a2);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", a2));
    }

    @Override // F5.d
    public <T> p008d6.b<Set<T>> d(A<T> a2) {
        if (this.e.contains(a2)) {
            return this.g.d(a2);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", a2));
    }

    @Override // F5.d
    public <T> Set<T> e(A<T> a2) {
        if (this.d.contains(a2)) {
            return this.g.e(a2);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", a2));
    }

    @Override // F5.d
    public <T> p008d6.b<T> f(A<T> a2) {
        if (this.b.contains(a2)) {
            return this.g.f(a2);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", a2));
    }

    @Override // F5.d
    public <T> p008d6.b<T> g(Class<T> cls) {
        return f(A.b(cls));
    }

    @Override // F5.d
    public <T> p008d6.a<T> h(A<T> a2) {
        if (this.c.contains(a2)) {
            return this.g.h(a2);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", a2));
    }

    @Override // F5.d
    public <T> p008d6.a<T> i(Class<T> cls) {
        return h(A.b(cls));
    }
}
