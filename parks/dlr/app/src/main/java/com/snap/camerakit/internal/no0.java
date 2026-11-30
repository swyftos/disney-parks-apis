package com.snap.camerakit.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class no0 extends AtomicReferenceArray implements Runnable, Callable, gc0 {
    public static final Object b = new Object();
    public static final Object c = new Object();
    public static final Object d = new Object();
    public static final Object e = new Object();
    public final Runnable a;

    public no0(Runnable runnable, og1 og1Var) {
        super(3);
        this.a = runnable;
        lazySet(0, og1Var);
    }

    public final void a(Future future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == e) {
                return;
            }
            if (obj == c) {
                future.cancel(false);
                return;
            } else if (obj == d) {
                future.cancel(true);
                return;
            }
        } while (!mo0.a(this, 1, obj, future));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == e || obj5 == (obj3 = c) || obj5 == (obj4 = d)) {
                break;
            }
            boolean z = get(2) != Thread.currentThread();
            if (z) {
                obj3 = obj4;
            }
            if (mo0.a(this, 1, obj5, obj3)) {
                if (obj5 == null) {
                    break;
                }
                ((Future) obj5).cancel(z);
                break;
            }
        }
        do {
            obj = get(0);
            if (obj == e || obj == (obj2 = b) || obj == null) {
                return;
            }
        } while (!mo0.a(this, 0, obj, obj2));
        ((og1) obj).b(this);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        run();
        return null;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        Object obj = get(0);
        return obj == b || obj == e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2;
        lazySet(2, Thread.currentThread());
        try {
            this.a.run();
            Object obj3 = get(0);
            if (obj3 != b && mo0.a(this, 0, obj3, e) && obj3 != null) {
                ((og1) obj3).b(this);
            }
            do {
                obj2 = get(1);
                if (obj2 == c || obj2 == d) {
                    break;
                }
            } while (!mo0.a(this, 1, obj2, e));
            lazySet(2, null);
        } catch (Throwable th) {
            try {
                ud0.g(th);
                throw th;
            } catch (Throwable th2) {
                Object obj4 = get(0);
                if (obj4 != b && mo0.a(this, 0, obj4, e) && obj4 != null) {
                    ((og1) obj4).b(this);
                }
                do {
                    obj = get(1);
                    if (obj == c || obj == d) {
                        break;
                    }
                } while (!mo0.a(this, 1, obj, e));
                lazySet(2, null);
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReferenceArray
    public final String toString() {
        String str;
        Object obj = get(1);
        if (obj == e) {
            str = "Finished";
        } else if (obj == c) {
            str = "Disposed(Sync)";
        } else if (obj == d) {
            str = "Disposed(Async)";
        } else {
            Object obj2 = get(2);
            if (obj2 == null) {
                str = "Waiting";
            } else {
                str = "Running on " + obj2;
            }
        }
        return no0.class.getSimpleName() + "[" + str + "]";
    }
}
