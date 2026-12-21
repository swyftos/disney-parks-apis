package C5;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: EventBus.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class s implements X5.d, X5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, ConcurrentHashMap<X5.b<Object>, Executor>> f1064a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue<X5.a<?>> f1065b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f1066c;

    s(Executor executor) {
        this.f1066c = executor;
    }

    private synchronized Set<Map.Entry<X5.b<Object>, Executor>> f(X5.a<?> aVar) {
        ConcurrentHashMap<X5.b<Object>, Executor> concurrentHashMap;
        try {
            concurrentHashMap = this.f1064a.get(aVar.b());
        } catch (Throwable th) {
            throw th;
        }
        return concurrentHashMap == null ? Collections.EMPTY_SET : concurrentHashMap.entrySet();
    }

    @Override // X5.d
    public <T> void a(Class<T> cls, X5.b<? super T> bVar) {
        c(cls, this.f1066c, bVar);
    }

    @Override // X5.d
    public synchronized <T> void b(Class<T> cls, X5.b<? super T> bVar) {
        z.b(cls);
        z.b(bVar);
        if (this.f1064a.containsKey(cls)) {
            ConcurrentHashMap<X5.b<Object>, Executor> concurrentHashMap = this.f1064a.get(cls);
            concurrentHashMap.remove(bVar);
            if (concurrentHashMap.isEmpty()) {
                this.f1064a.remove(cls);
            }
        }
    }

    @Override // X5.d
    public synchronized <T> void c(Class<T> cls, Executor executor, X5.b<? super T> bVar) {
        try {
            z.b(cls);
            z.b(bVar);
            z.b(executor);
            if (!this.f1064a.containsKey(cls)) {
                this.f1064a.put(cls, new ConcurrentHashMap<>());
            }
            this.f1064a.get(cls).put(bVar, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    void e() {
        Queue<X5.a<?>> queue;
        synchronized (this) {
            try {
                queue = this.f1065b;
                if (queue != null) {
                    this.f1065b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator<X5.a<?>> it = queue.iterator();
            while (it.hasNext()) {
                g(it.next());
            }
        }
    }

    public void g(final X5.a<?> aVar) {
        z.b(aVar);
        synchronized (this) {
            try {
                Queue<X5.a<?>> queue = this.f1065b;
                if (queue != null) {
                    queue.add(aVar);
                    return;
                }
                for (final Map.Entry<X5.b<Object>, Executor> entry : f(aVar)) {
                    entry.getValue().execute(new Runnable() { // from class: C5.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((X5.b) entry.getKey()).a(aVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
