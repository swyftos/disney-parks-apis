package androidx.p005lifecycle;

import java.util.Iterator;
import java.util.Map;
import p046j.b;

/* JADX INFO: compiled from: MediatorLiveData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class r<T> extends t<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b<LiveData<?>, a<?>> f9781l = new b<>();

    /* JADX INFO: compiled from: MediatorLiveData.java */
    private static class a<V> implements u<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final LiveData<V> f9782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final u<? super V> f9783b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9784c = -1;

        a(LiveData<V> liveData, u<? super V> uVar) {
            this.f9782a = liveData;
            this.f9783b = uVar;
        }

        void a() {
            this.f9782a.j(this);
        }

        @Override // androidx.p005lifecycle.u
        public void b(V v4) {
            if (this.f9784c != this.f9782a.f()) {
                this.f9784c = this.f9782a.f();
                this.f9783b.b(v4);
            }
        }

        void c() {
            this.f9782a.n(this);
        }
    }

    @Override // androidx.p005lifecycle.LiveData
    protected void k() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.f9781l.iterator();
        while (it.hasNext()) {
            it.next().getValue().a();
        }
    }

    @Override // androidx.p005lifecycle.LiveData
    protected void l() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.f9781l.iterator();
        while (it.hasNext()) {
            it.next().getValue().c();
        }
    }

    public <S> void q(LiveData<S> liveData, u<? super S> uVar) {
        if (liveData == null) {
            throw new NullPointerException("source cannot be null");
        }
        a<?> aVar = new a<>(liveData, uVar);
        a<?> aVarJ = this.f9781l.j(liveData, aVar);
        if (aVarJ != null && aVarJ.f9783b != uVar) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVarJ == null && g()) {
            aVar.a();
        }
    }

    public <S> void r(LiveData<S> liveData) {
        a<?> aVarK = this.f9781l.k(liveData);
        if (aVarK != null) {
            aVarK.c();
        }
    }
}
