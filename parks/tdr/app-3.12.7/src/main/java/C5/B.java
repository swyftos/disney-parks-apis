package C5;

import com.google.firebase.components.DependencyException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: RestrictedComponentContainer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class B implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<A<?>> f1004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<A<?>> f1005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<A<?>> f1006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<A<?>> f1007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<A<?>> f1008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<Class<?>> f1009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f1010g;

    /* JADX INFO: compiled from: RestrictedComponentContainer.java */
    private static class a implements X5.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<Class<?>> f1011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final X5.c f1012b;

        public a(Set<Class<?>> set, X5.c cVar) {
            this.f1011a = set;
            this.f1012b = cVar;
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
            hashSet.add(A.b(X5.c.class));
        }
        this.f1004a = Collections.unmodifiableSet(hashSet);
        this.f1005b = Collections.unmodifiableSet(hashSet2);
        this.f1006c = Collections.unmodifiableSet(hashSet3);
        this.f1007d = Collections.unmodifiableSet(hashSet4);
        this.f1008e = Collections.unmodifiableSet(hashSet5);
        this.f1009f = cVar.k();
        this.f1010g = dVar;
    }

    @Override // C5.d
    public <T> T a(Class<T> cls) {
        if (!this.f1004a.contains(A.b(cls))) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t10 = (T) this.f1010g.a(cls);
        return !cls.equals(X5.c.class) ? t10 : (T) new a(this.f1009f, (X5.c) t10);
    }

    @Override // C5.d
    public <T> p007a6.a<T> b(A<T> a10) {
        if (this.f1006c.contains(a10)) {
            return this.f1010g.b(a10);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", a10));
    }

    @Override // C5.d
    public <T> p007a6.b<T> d(A<T> a10) {
        if (this.f1005b.contains(a10)) {
            return this.f1010g.d(a10);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", a10));
    }

    @Override // C5.d
    public <T> Set<T> e(A<T> a10) {
        if (this.f1007d.contains(a10)) {
            return this.f1010g.e(a10);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", a10));
    }

    @Override // C5.d
    public <T> p007a6.b<Set<T>> f(A<T> a10) {
        if (this.f1008e.contains(a10)) {
            return this.f1010g.f(a10);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", a10));
    }

    @Override // C5.d
    public <T> T g(A<T> a10) {
        if (this.f1004a.contains(a10)) {
            return (T) this.f1010g.g(a10);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", a10));
    }

    @Override // C5.d
    public <T> p007a6.b<T> h(Class<T> cls) {
        return d(A.b(cls));
    }

    @Override // C5.d
    public <T> p007a6.a<T> i(Class<T> cls) {
        return b(A.b(cls));
    }
}
