package androidx.view;

import java.util.Iterator;
import java.util.Map;
import p.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class p0<T> extends r0<T> {
    private b<m0<?>, a<?>> mSources;

    private static class a<V> implements s0<V> {
        final m0<V> a;
        final s0<? super V> b;
        int c = -1;

        a(m0<V> m0Var, s0<? super V> s0Var) {
            this.a = m0Var;
            this.b = s0Var;
        }

        void a() {
            this.a.observeForever(this);
        }

        void b() {
            this.a.removeObserver(this);
        }

        @Override // androidx.view.s0
        public void onChanged(V v) {
            if (this.c != this.a.getVersion()) {
                this.c = this.a.getVersion();
                this.b.onChanged(v);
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
        a aVar = new a(m0Var, s0Var);
        a aVar2 = (a) this.mSources.i(m0Var, aVar);
        if (aVar2 != null && aVar2.b != s0Var) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVar2 == null && hasActiveObservers()) {
            aVar.a();
        }
    }

    @Override // androidx.view.m0
    protected void onActive() {
        Iterator it = this.mSources.iterator();
        while (it.hasNext()) {
            ((a) ((Map.Entry) it.next()).getValue()).a();
        }
    }

    @Override // androidx.view.m0
    protected void onInactive() {
        Iterator it = this.mSources.iterator();
        while (it.hasNext()) {
            ((a) ((Map.Entry) it.next()).getValue()).b();
        }
    }

    public <S> void removeSource(m0<S> m0Var) {
        a aVar = (a) this.mSources.j(m0Var);
        if (aVar != null) {
            aVar.b();
        }
    }

    public p0(T t) {
        super(t);
        this.mSources = new b<>();
    }
}
