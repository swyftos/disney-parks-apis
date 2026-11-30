package androidx.p001lifecycle;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class m0<T> {
    static final Object NOT_SET = new Object();
    static final int START_VERSION = -1;
    int mActiveCount;
    private boolean mChangingActiveState;
    private volatile Object mData;
    final Object mDataLock;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private p.b<s0<? super T>, m0<T>.d> mObservers;
    volatile Object mPendingData;
    private final Runnable mPostValueRunnable;
    private int mVersion;

    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (m0.this.mDataLock) {
                obj = m0.this.mPendingData;
                m0.this.mPendingData = m0.NOT_SET;
            }
            m0.this.setValue(obj);
        }
    }

    private class b extends m0<T>.d {
        b(s0<? super T> s0Var) {
            super(s0Var);
        }

        @Override // androidx.lifecycle.m0.d
        boolean d() {
            return true;
        }
    }

    class c extends m0<T>.d implements b0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final e0 f8487e;

        c(e0 e0Var, s0<? super T> s0Var) {
            super(s0Var);
            this.f8487e = e0Var;
        }

        @Override // androidx.lifecycle.m0.d
        void b() {
            this.f8487e.getLifecycle().d(this);
        }

        @Override // androidx.lifecycle.m0.d
        boolean c(e0 e0Var) {
            return this.f8487e == e0Var;
        }

        @Override // androidx.lifecycle.m0.d
        boolean d() {
            return this.f8487e.getLifecycle().getState().isAtLeast(u.b.STARTED);
        }

        @Override // androidx.p001lifecycle.b0
        public void onStateChanged(e0 e0Var, u.a aVar) {
            u.b state = this.f8487e.getLifecycle().getState();
            if (state == u.b.DESTROYED) {
                m0.this.removeObserver(this.f8489a);
                return;
            }
            u.b bVar = null;
            while (bVar != state) {
                a(d());
                bVar = state;
                state = this.f8487e.getLifecycle().getState();
            }
        }
    }

    private abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final s0<? super T> f8489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f8490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8491c = -1;

        d(s0<? super T> s0Var) {
            this.f8489a = s0Var;
        }

        void a(boolean z6) {
            if (z6 == this.f8490b) {
                return;
            }
            this.f8490b = z6;
            m0.this.changeActiveCounter(z6 ? 1 : -1);
            if (this.f8490b) {
                m0.this.dispatchingValue(this);
            }
        }

        void b() {
        }

        boolean c(e0 e0Var) {
            return false;
        }

        abstract boolean d();
    }

    public m0(T t6) {
        this.mDataLock = new Object();
        this.mObservers = new p.b<>();
        this.mActiveCount = 0;
        this.mPendingData = NOT_SET;
        this.mPostValueRunnable = new a();
        this.mData = t6;
        this.mVersion = 0;
    }

    static void assertMainThread(String str) {
        if (o.c.h().c()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void considerNotify(m0<T>.d dVar) {
        if (dVar.f8490b) {
            if (!dVar.d()) {
                dVar.a(false);
                return;
            }
            int i6 = dVar.f8491c;
            int i7 = this.mVersion;
            if (i6 >= i7) {
                return;
            }
            dVar.f8491c = i7;
            dVar.f8489a.onChanged((Object) this.mData);
        }
    }

    void changeActiveCounter(int i6) {
        int i7 = this.mActiveCount;
        this.mActiveCount = i6 + i7;
        if (this.mChangingActiveState) {
            return;
        }
        this.mChangingActiveState = true;
        while (true) {
            try {
                int i8 = this.mActiveCount;
                if (i7 == i8) {
                    this.mChangingActiveState = false;
                    return;
                }
                boolean z6 = i7 == 0 && i8 > 0;
                boolean z7 = i7 > 0 && i8 == 0;
                if (z6) {
                    onActive();
                } else if (z7) {
                    onInactive();
                }
                i7 = i8;
            } catch (Throwable th) {
                this.mChangingActiveState = false;
                throw th;
            }
        }
    }

    void dispatchingValue(m0<T>.d dVar) {
        if (this.mDispatchingValue) {
            this.mDispatchInvalidated = true;
            return;
        }
        this.mDispatchingValue = true;
        do {
            this.mDispatchInvalidated = false;
            if (dVar != null) {
                considerNotify(dVar);
                dVar = null;
            } else {
                p.b<s0<? super T>, m0<T>.d>.d dVarD = this.mObservers.d();
                while (dVarD.hasNext()) {
                    considerNotify((d) dVarD.next().getValue());
                    if (this.mDispatchInvalidated) {
                        break;
                    }
                }
            }
        } while (this.mDispatchInvalidated);
        this.mDispatchingValue = false;
    }

    public T getValue() {
        T t6 = (T) this.mData;
        if (t6 != NOT_SET) {
            return t6;
        }
        return null;
    }

    int getVersion() {
        return this.mVersion;
    }

    public boolean hasActiveObservers() {
        return this.mActiveCount > 0;
    }

    public boolean hasObservers() {
        return this.mObservers.size() > 0;
    }

    public boolean isInitialized() {
        return this.mData != NOT_SET;
    }

    public void observe(e0 e0Var, s0<? super T> s0Var) {
        assertMainThread("observe");
        if (e0Var.getLifecycle().getState() == u.b.DESTROYED) {
            return;
        }
        c cVar = new c(e0Var, s0Var);
        m0<T>.d dVarG = this.mObservers.g(s0Var, cVar);
        if (dVarG != null && !dVarG.c(e0Var)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarG != null) {
            return;
        }
        e0Var.getLifecycle().a(cVar);
    }

    public void observeForever(s0<? super T> s0Var) {
        assertMainThread("observeForever");
        b bVar = new b(s0Var);
        m0<T>.d dVarG = this.mObservers.g(s0Var, bVar);
        if (dVarG instanceof c) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarG != null) {
            return;
        }
        bVar.a(true);
    }

    protected void onActive() {
    }

    protected void onInactive() {
    }

    protected void postValue(T t6) {
        boolean z6;
        synchronized (this.mDataLock) {
            z6 = this.mPendingData == NOT_SET;
            this.mPendingData = t6;
        }
        if (z6) {
            o.c.h().d(this.mPostValueRunnable);
        }
    }

    public void removeObserver(s0<? super T> s0Var) {
        assertMainThread("removeObserver");
        m0<T>.d dVarH = this.mObservers.h(s0Var);
        if (dVarH == null) {
            return;
        }
        dVarH.b();
        dVarH.a(false);
    }

    public void removeObservers(e0 e0Var) {
        assertMainThread("removeObservers");
        for (Map.Entry<s0<? super T>, m0<T>.d> entry : this.mObservers) {
            if (entry.getValue().c(e0Var)) {
                removeObserver(entry.getKey());
            }
        }
    }

    protected void setValue(T t6) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = t6;
        dispatchingValue(null);
    }

    public m0() {
        this.mDataLock = new Object();
        this.mObservers = new p.b<>();
        this.mActiveCount = 0;
        Object obj = NOT_SET;
        this.mPendingData = obj;
        this.mPostValueRunnable = new a();
        this.mData = obj;
        this.mVersion = -1;
    }
}
