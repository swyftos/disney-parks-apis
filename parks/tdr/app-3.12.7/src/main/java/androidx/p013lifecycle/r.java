package androidx.p013lifecycle;

import java.util.Iterator;
import java.util.Map;
import p118j.b;

/* JADX INFO: compiled from: MediatorLiveData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class r<T> extends t<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b<LiveData<?>, a<?>> f19133l = new b<>();

    /* JADX INFO: compiled from: MediatorLiveData.java */
    private static class a<V> implements u<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final LiveData<V> f19134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final u<? super V> f19135b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f19136c = -1;

        a(LiveData<V> liveData, u<? super V> uVar) {
            this.f19134a = liveData;
            this.f19135b = uVar;
        }

        void a() {
            this.f19134a.j(this);
        }

        @Override // androidx.p013lifecycle.u
        public void b(V v10) {
            if (this.f19136c != this.f19134a.f()) {
                this.f19136c = this.f19134a.f();
                this.f19135b.b(v10);
            }
        }

        void c() {
            this.f19134a.n(this);
        }
    }

    @Override // androidx.p013lifecycle.LiveData
    protected void k() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.f19133l.iterator();
        while (it.hasNext()) {
            it.next().getValue().a();
        }
    }

    @Override // androidx.p013lifecycle.LiveData
    protected void l() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.f19133l.iterator();
        while (it.hasNext()) {
            it.next().getValue().c();
        }
    }

    public <S> void q(LiveData<S> liveData, u<? super S> uVar) {
        if (liveData == null) {
            throw new NullPointerException("source cannot be null");
        }
        a<?> aVar = new a<>(liveData, uVar);
        a<?> aVarJ = this.f19133l.j(liveData, aVar);
        if (aVarJ != null && aVarJ.f19135b != uVar) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVarJ == null && g()) {
            aVar.a();
        }
    }

    public <S> void r(LiveData<S> liveData) {
        a<?> aVarK = this.f19133l.k(liveData);
        if (aVarK != null) {
            aVarK.c();
        }
    }
}
