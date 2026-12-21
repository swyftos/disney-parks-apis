package androidx.p013lifecycle;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class LiveData<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Object f19050k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f19051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p118j.b<u<? super T>, LiveData<T>.c> f19052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f19054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f19055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile Object f19056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f19057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f19058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f19059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f19060j;

    class LifecycleBoundObserver extends LiveData<T>.c implements InterfaceC2338k {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final InterfaceC2340m f19061e;

        LifecycleBoundObserver(InterfaceC2340m interfaceC2340m, u<? super T> uVar) {
            super(uVar);
            this.f19061e = interfaceC2340m;
        }

        @Override // androidx.lifecycle.LiveData.c
        void b() {
            this.f19061e.getLifecycle().c(this);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean d(InterfaceC2340m interfaceC2340m) {
            return this.f19061e == interfaceC2340m;
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean e() {
            return this.f19061e.getLifecycle().b().b(AbstractC2335h.b.STARTED);
        }

        @Override // androidx.p013lifecycle.InterfaceC2338k
        public void h(InterfaceC2340m interfaceC2340m, AbstractC2335h.a aVar) {
            AbstractC2335h.b bVarB = this.f19061e.getLifecycle().b();
            if (bVarB == AbstractC2335h.b.DESTROYED) {
                LiveData.this.n(this.f19065a);
                return;
            }
            AbstractC2335h.b bVar = null;
            while (bVar != bVarB) {
                a(e());
                bVar = bVarB;
                bVarB = this.f19061e.getLifecycle().b();
            }
        }
    }

    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f19051a) {
                obj = LiveData.this.f19056f;
                LiveData.this.f19056f = LiveData.f19050k;
            }
            LiveData.this.p(obj);
        }
    }

    private class b extends LiveData<T>.c {
        b(u<? super T> uVar) {
            super(uVar);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean e() {
            return true;
        }
    }

    public LiveData(T t10) {
        this.f19051a = new Object();
        this.f19052b = new p118j.b<>();
        this.f19053c = 0;
        this.f19056f = f19050k;
        this.f19060j = new a();
        this.f19055e = t10;
        this.f19057g = 0;
    }

    static void a(String str) {
        if (p105i.c.h().c()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void c(LiveData<T>.c cVar) {
        if (cVar.f19066b) {
            if (!cVar.e()) {
                cVar.a(false);
                return;
            }
            int i10 = cVar.f19067c;
            int i11 = this.f19057g;
            if (i10 >= i11) {
                return;
            }
            cVar.f19067c = i11;
            cVar.f19065a.b((Object) this.f19055e);
        }
    }

    void b(int i10) {
        int i11 = this.f19053c;
        this.f19053c = i10 + i11;
        if (this.f19054d) {
            return;
        }
        this.f19054d = true;
        while (true) {
            try {
                int i12 = this.f19053c;
                if (i11 == i12) {
                    this.f19054d = false;
                    return;
                }
                boolean z10 = i11 == 0 && i12 > 0;
                boolean z11 = i11 > 0 && i12 == 0;
                if (z10) {
                    k();
                } else if (z11) {
                    l();
                }
                i11 = i12;
            } catch (Throwable th) {
                this.f19054d = false;
                throw th;
            }
        }
    }

    void d(LiveData<T>.c cVar) {
        if (this.f19058h) {
            this.f19059i = true;
            return;
        }
        this.f19058h = true;
        do {
            this.f19059i = false;
            if (cVar != null) {
                c(cVar);
                cVar = null;
            } else {
                p118j.b<u<? super T>, LiveData<T>.c>.d dVarG = this.f19052b.g();
                while (dVarG.hasNext()) {
                    c((c) dVarG.next().getValue());
                    if (this.f19059i) {
                        break;
                    }
                }
            }
        } while (this.f19059i);
        this.f19058h = false;
    }

    public T e() {
        T t10 = (T) this.f19055e;
        if (t10 != f19050k) {
            return t10;
        }
        return null;
    }

    int f() {
        return this.f19057g;
    }

    public boolean g() {
        return this.f19053c > 0;
    }

    public boolean h() {
        return this.f19055e != f19050k;
    }

    public void i(InterfaceC2340m interfaceC2340m, u<? super T> uVar) {
        a("observe");
        if (interfaceC2340m.getLifecycle().b() == AbstractC2335h.b.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(interfaceC2340m, uVar);
        LiveData<T>.c cVarJ = this.f19052b.j(uVar, lifecycleBoundObserver);
        if (cVarJ != null && !cVarJ.d(interfaceC2340m)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVarJ != null) {
            return;
        }
        interfaceC2340m.getLifecycle().a(lifecycleBoundObserver);
    }

    public void j(u<? super T> uVar) {
        a("observeForever");
        b bVar = new b(uVar);
        LiveData<T>.c cVarJ = this.f19052b.j(uVar, bVar);
        if (cVarJ instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVarJ != null) {
            return;
        }
        bVar.a(true);
    }

    protected void m(T t10) {
        boolean z10;
        synchronized (this.f19051a) {
            z10 = this.f19056f == f19050k;
            this.f19056f = t10;
        }
        if (z10) {
            p105i.c.h().d(this.f19060j);
        }
    }

    public void n(u<? super T> uVar) {
        a("removeObserver");
        LiveData<T>.c cVarK = this.f19052b.k(uVar);
        if (cVarK == null) {
            return;
        }
        cVarK.b();
        cVarK.a(false);
    }

    public void o(InterfaceC2340m interfaceC2340m) {
        a("removeObservers");
        for (Map.Entry<u<? super T>, LiveData<T>.c> entry : this.f19052b) {
            if (entry.getValue().d(interfaceC2340m)) {
                n(entry.getKey());
            }
        }
    }

    protected void p(T t10) {
        a("setValue");
        this.f19057g++;
        this.f19055e = t10;
        d(null);
    }

    public LiveData() {
        this.f19051a = new Object();
        this.f19052b = new p118j.b<>();
        this.f19053c = 0;
        Object obj = f19050k;
        this.f19056f = obj;
        this.f19060j = new a();
        this.f19055e = obj;
        this.f19057g = -1;
    }

    private abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final u<? super T> f19065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f19066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f19067c = -1;

        c(u<? super T> uVar) {
            this.f19065a = uVar;
        }

        void a(boolean z10) {
            if (z10 == this.f19066b) {
                return;
            }
            this.f19066b = z10;
            LiveData.this.b(z10 ? 1 : -1);
            if (this.f19066b) {
                LiveData.this.d(this);
            }
        }

        boolean d(InterfaceC2340m interfaceC2340m) {
            return false;
        }

        abstract boolean e();

        void b() {
        }
    }

    protected void k() {
    }

    protected void l() {
    }
}
