package androidx.p005lifecycle;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class LiveData<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Object f9698k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f9699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p046j.b<u<? super T>, LiveData<T>.c> f9700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f9701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f9703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile Object f9704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9706h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f9707i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f9708j;

    class LifecycleBoundObserver extends LiveData<T>.c implements InterfaceC0865k {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final InterfaceC0867m f9709e;

        LifecycleBoundObserver(InterfaceC0867m interfaceC0867m, u<? super T> uVar) {
            super(uVar);
            this.f9709e = interfaceC0867m;
        }

        @Override // androidx.lifecycle.LiveData.c
        void b() {
            this.f9709e.getLifecycle().c(this);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean d(InterfaceC0867m interfaceC0867m) {
            return this.f9709e == interfaceC0867m;
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean e() {
            return this.f9709e.getLifecycle().getState().b(AbstractC0862h.b.STARTED);
        }

        @Override // androidx.p005lifecycle.InterfaceC0865k
        public void h(InterfaceC0867m interfaceC0867m, AbstractC0862h.a aVar) {
            AbstractC0862h.b bVarB = this.f9709e.getLifecycle().getState();
            if (bVarB == AbstractC0862h.b.DESTROYED) {
                LiveData.this.n(this.f9713a);
                return;
            }
            AbstractC0862h.b bVar = null;
            while (bVar != bVarB) {
                a(e());
                bVar = bVarB;
                bVarB = this.f9709e.getLifecycle().getState();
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
            synchronized (LiveData.this.f9699a) {
                obj = LiveData.this.f9704f;
                LiveData.this.f9704f = LiveData.f9698k;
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

    public LiveData(T t5) {
        this.f9699a = new Object();
        this.f9700b = new p046j.b<>();
        this.f9701c = 0;
        this.f9704f = f9698k;
        this.f9708j = new a();
        this.f9703e = t5;
        this.f9705g = 0;
    }

    static void a(String str) {
        if (p041i.c.h().c()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void c(LiveData<T>.c cVar) {
        if (cVar.f9714b) {
            if (!cVar.e()) {
                cVar.a(false);
                return;
            }
            int i5 = cVar.f9715c;
            int i6 = this.f9705g;
            if (i5 >= i6) {
                return;
            }
            cVar.f9715c = i6;
            cVar.f9713a.b((Object) this.f9703e);
        }
    }

    void b(int i5) {
        int i6 = this.f9701c;
        this.f9701c = i5 + i6;
        if (this.f9702d) {
            return;
        }
        this.f9702d = true;
        while (true) {
            try {
                int i7 = this.f9701c;
                if (i6 == i7) {
                    this.f9702d = false;
                    return;
                }
                boolean z4 = i6 == 0 && i7 > 0;
                boolean z5 = i6 > 0 && i7 == 0;
                if (z4) {
                    k();
                } else if (z5) {
                    l();
                }
                i6 = i7;
            } catch (Throwable th) {
                this.f9702d = false;
                throw th;
            }
        }
    }

    void d(LiveData<T>.c cVar) {
        if (this.f9706h) {
            this.f9707i = true;
            return;
        }
        this.f9706h = true;
        do {
            this.f9707i = false;
            if (cVar != null) {
                c(cVar);
                cVar = null;
            } else {
                p046j.b<u<? super T>, LiveData<T>.c>.d dVarG = this.f9700b.g();
                while (dVarG.hasNext()) {
                    c((c) dVarG.next().getValue());
                    if (this.f9707i) {
                        break;
                    }
                }
            }
        } while (this.f9707i);
        this.f9706h = false;
    }

    public T e() {
        T t5 = (T) this.f9703e;
        if (t5 != f9698k) {
            return t5;
        }
        return null;
    }

    int f() {
        return this.f9705g;
    }

    public boolean g() {
        return this.f9701c > 0;
    }

    public boolean h() {
        return this.f9703e != f9698k;
    }

    public void i(InterfaceC0867m interfaceC0867m, u<? super T> uVar) {
        a("observe");
        if (interfaceC0867m.getLifecycle().getState() == AbstractC0862h.b.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(interfaceC0867m, uVar);
        LiveData<T>.c cVarJ = this.f9700b.j(uVar, lifecycleBoundObserver);
        if (cVarJ != null && !cVarJ.d(interfaceC0867m)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVarJ != null) {
            return;
        }
        interfaceC0867m.getLifecycle().a(lifecycleBoundObserver);
    }

    public void j(u<? super T> uVar) {
        a("observeForever");
        b bVar = new b(uVar);
        LiveData<T>.c cVarJ = this.f9700b.j(uVar, bVar);
        if (cVarJ instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVarJ != null) {
            return;
        }
        bVar.a(true);
    }

    protected void m(T t5) {
        boolean z4;
        synchronized (this.f9699a) {
            z4 = this.f9704f == f9698k;
            this.f9704f = t5;
        }
        if (z4) {
            p041i.c.h().d(this.f9708j);
        }
    }

    public void n(u<? super T> uVar) {
        a("removeObserver");
        LiveData<T>.c cVarK = this.f9700b.k(uVar);
        if (cVarK == null) {
            return;
        }
        cVarK.b();
        cVarK.a(false);
    }

    public void o(InterfaceC0867m interfaceC0867m) {
        a("removeObservers");
        for (Map.Entry<u<? super T>, LiveData<T>.c> entry : this.f9700b) {
            if (entry.getValue().d(interfaceC0867m)) {
                n(entry.getKey());
            }
        }
    }

    protected void p(T t5) {
        a("setValue");
        this.f9705g++;
        this.f9703e = t5;
        d(null);
    }

    public LiveData() {
        this.f9699a = new Object();
        this.f9700b = new p046j.b<>();
        this.f9701c = 0;
        Object obj = f9698k;
        this.f9704f = obj;
        this.f9708j = new a();
        this.f9703e = obj;
        this.f9705g = -1;
    }

    private abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final u<? super T> f9713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f9714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9715c = -1;

        c(u<? super T> uVar) {
            this.f9713a = uVar;
        }

        void a(boolean z4) {
            if (z4 == this.f9714b) {
                return;
            }
            this.f9714b = z4;
            LiveData.this.b(z4 ? 1 : -1);
            if (this.f9714b) {
                LiveData.this.d(this);
            }
        }

        boolean d(InterfaceC0867m interfaceC0867m) {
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
