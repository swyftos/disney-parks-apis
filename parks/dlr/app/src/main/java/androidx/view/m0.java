package androidx.view;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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
        final e0 e;

        c(e0 e0Var, s0<? super T> s0Var) {
            super(s0Var);
            this.e = e0Var;
        }

        @Override // androidx.lifecycle.m0.d
        void b() {
            this.e.getLifecycle().d(this);
        }

        @Override // androidx.lifecycle.m0.d
        boolean c(e0 e0Var) {
            return this.e == e0Var;
        }

        @Override // androidx.lifecycle.m0.d
        boolean d() {
            return this.e.getLifecycle().getState().isAtLeast(u.b.STARTED);
        }

        @Override // androidx.view.b0
        public void onStateChanged(e0 e0Var, u.a aVar) {
            u.b state = this.e.getLifecycle().getState();
            if (state == u.b.DESTROYED) {
                m0.this.removeObserver(this.a);
                return;
            }
            u.b bVar = null;
            while (bVar != state) {
                a(d());
                bVar = state;
                state = this.e.getLifecycle().getState();
            }
        }
    }

    private abstract class d {
        final s0<? super T> a;
        boolean b;
        int c = -1;

        d(s0<? super T> s0Var) {
            this.a = s0Var;
        }

        void a(boolean z) {
            if (z == this.b) {
                return;
            }
            this.b = z;
            m0.this.changeActiveCounter(z ? 1 : -1);
            if (this.b) {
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

    public m0(T t) {
        this.mDataLock = new Object();
        this.mObservers = new p.b<>();
        this.mActiveCount = 0;
        this.mPendingData = NOT_SET;
        this.mPostValueRunnable = new a();
        this.mData = t;
        this.mVersion = 0;
    }

    static void assertMainThread(String str) {
        if (o.c.h().c()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void considerNotify(m0<T>.d dVar) {
        if (dVar.b) {
            if (!dVar.d()) {
                dVar.a(false);
                return;
            }
            int i = dVar.c;
            int i2 = this.mVersion;
            if (i >= i2) {
                return;
            }
            dVar.c = i2;
            dVar.a.onChanged((Object) this.mData);
        }
    }

    void changeActiveCounter(int i) {
        int i2 = this.mActiveCount;
        this.mActiveCount = i + i2;
        if (this.mChangingActiveState) {
            return;
        }
        this.mChangingActiveState = true;
        while (true) {
            try {
                int i3 = this.mActiveCount;
                if (i2 == i3) {
                    this.mChangingActiveState = false;
                    return;
                }
                boolean z = i2 == 0 && i3 > 0;
                boolean z2 = i2 > 0 && i3 == 0;
                if (z) {
                    onActive();
                } else if (z2) {
                    onInactive();
                }
                i2 = i3;
            } catch (Throwable th2) {
                this.mChangingActiveState = false;
                throw th2;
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
                p.b.d dVarE = this.mObservers.e();
                while (dVarE.hasNext()) {
                    considerNotify((d) ((Map.Entry) dVarE.next()).getValue());
                    if (this.mDispatchInvalidated) {
                        break;
                    }
                }
            }
        } while (this.mDispatchInvalidated);
        this.mDispatchingValue = false;
    }

    public T getValue() {
        T t = (T) this.mData;
        if (t != NOT_SET) {
            return t;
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
        d dVar = (d) this.mObservers.i(s0Var, cVar);
        if (dVar != null && !dVar.c(e0Var)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar != null) {
            return;
        }
        e0Var.getLifecycle().a(cVar);
    }

    public void observeForever(s0<? super T> s0Var) {
        assertMainThread("observeForever");
        b bVar = new b(s0Var);
        d dVar = (d) this.mObservers.i(s0Var, bVar);
        if (dVar instanceof c) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar != null) {
            return;
        }
        bVar.a(true);
    }

    protected void onActive() {
    }

    protected void onInactive() {
    }

    protected void postValue(T t) {
        boolean z;
        synchronized (this.mDataLock) {
            z = this.mPendingData == NOT_SET;
            this.mPendingData = t;
        }
        if (z) {
            o.c.h().d(this.mPostValueRunnable);
        }
    }

    public void removeObserver(s0<? super T> s0Var) {
        assertMainThread("removeObserver");
        d dVar = (d) this.mObservers.j(s0Var);
        if (dVar == null) {
            return;
        }
        dVar.b();
        dVar.a(false);
    }

    public void removeObservers(e0 e0Var) {
        assertMainThread("removeObservers");
        Iterator it = this.mObservers.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((d) entry.getValue()).c(e0Var)) {
                removeObserver((s0) entry.getKey());
            }
        }
    }

    protected void setValue(T t) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = t;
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
