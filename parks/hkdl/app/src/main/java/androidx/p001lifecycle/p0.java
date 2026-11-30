package androidx.p001lifecycle;

import java.util.Iterator;
import java.util.Map;
import p.b;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class p0<T> extends r0<T> {
    private b<m0<?>, a<?>> mSources;

    private static class a<V> implements s0<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final m0<V> f8518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final s0<? super V> f8519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8520c = -1;

        a(m0<V> m0Var, s0<? super V> s0Var) {
            this.f8518a = m0Var;
            this.f8519b = s0Var;
        }

        void a() {
            this.f8518a.observeForever(this);
        }

        void b() {
            this.f8518a.removeObserver(this);
        }

        @Override // androidx.p001lifecycle.s0
        public void onChanged(V v6) {
            if (this.f8520c != this.f8518a.getVersion()) {
                this.f8520c = this.f8518a.getVersion();
                this.f8519b.onChanged(v6);
            }
        }
    }

    public p0() {
        this.mSources = new b<>();
    }

    public <S> void addSource(m0<S> m0Var, s0<? super S> s0Var) {
        if (m0Var == null) {
            throw new NullPointerException("source cannot be null");
        }
        a<?> aVar = new a<>(m0Var, s0Var);
        a<?> aVarG = this.mSources.g(m0Var, aVar);
        if (aVarG != null && aVarG.f8519b != s0Var) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVarG == null && hasActiveObservers()) {
            aVar.a();
        }
    }

    @Override // androidx.p001lifecycle.m0
    protected void onActive() {
        Iterator<Map.Entry<m0<?>, a<?>>> it = this.mSources.iterator();
        while (it.hasNext()) {
            it.next().getValue().a();
        }
    }

    @Override // androidx.p001lifecycle.m0
    protected void onInactive() {
        Iterator<Map.Entry<m0<?>, a<?>>> it = this.mSources.iterator();
        while (it.hasNext()) {
            it.next().getValue().b();
        }
    }

    public <S> void removeSource(m0<S> m0Var) {
        a<?> aVarH = this.mSources.h(m0Var);
        if (aVarH != null) {
            aVarH.b();
        }
    }

    public p0(T t6) {
        super(t6);
        this.mSources = new b<>();
    }
}
