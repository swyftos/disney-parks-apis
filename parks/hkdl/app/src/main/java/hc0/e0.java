package hc0;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class e0 implements d {
    private final Set<d0<?>> a;
    private final Set<d0<?>> b;
    private final Set<d0<?>> c;
    private final Set<d0<?>> d;
    private final Set<d0<?>> e;
    private final Set<Class<?>> f;
    private final d g;

    private static class a implements pc0.c {
        private final Set<Class<?>> a;
        private final pc0.c b;

        public a(Set<Class<?>> set, pc0.c cVar) {
            this.a = set;
            this.b = cVar;
        }
    }

    e0(c<?> cVar, d dVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (q qVar : cVar.g()) {
            if (qVar.d()) {
                if (qVar.f()) {
                    hashSet4.add(qVar.b());
                } else {
                    hashSet.add(qVar.b());
                }
            } else if (qVar.c()) {
                hashSet3.add(qVar.b());
            } else if (qVar.f()) {
                hashSet5.add(qVar.b());
            } else {
                hashSet2.add(qVar.b());
            }
        }
        if (!cVar.k().isEmpty()) {
            hashSet.add(d0.b(pc0.c.class));
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = cVar.k();
        this.g = dVar;
    }

    @Override // hc0.d
    public <T> sc0.b<T> b(Class<T> cls) {
        return f(d0.b(cls));
    }

    @Override // hc0.d
    public <T> T c(d0<T> d0Var) {
        if (this.a.contains(d0Var)) {
            return (T) this.g.c(d0Var);
        }
        throw new s(String.format("Attempting to request an undeclared dependency %s.", d0Var));
    }

    @Override // hc0.d
    public <T> sc0.b<Set<T>> d(d0<T> d0Var) {
        if (this.e.contains(d0Var)) {
            return this.g.d(d0Var);
        }
        throw new s(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", d0Var));
    }

    @Override // hc0.d
    public <T> Set<T> e(d0<T> d0Var) {
        if (this.d.contains(d0Var)) {
            return this.g.e(d0Var);
        }
        throw new s(String.format("Attempting to request an undeclared dependency Set<%s>.", d0Var));
    }

    @Override // hc0.d
    public <T> sc0.b<T> f(d0<T> d0Var) {
        if (this.b.contains(d0Var)) {
            return this.g.f(d0Var);
        }
        throw new s(String.format("Attempting to request an undeclared dependency Provider<%s>.", d0Var));
    }

    @Override // hc0.d
    public <T> T get(Class<T> cls) {
        if (!this.a.contains(d0.b(cls))) {
            throw new s(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t = (T) this.g.get(cls);
        return !cls.equals(pc0.c.class) ? t : (T) new a(this.f, (pc0.c) t);
    }
}
