package F5;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class s implements p001a6.d, p001a6.c {
    private final Map<Class<?>, ConcurrentHashMap<p001a6.b<Object>, Executor>> a = new HashMap();
    private Queue<p001a6.a<?>> b = new ArrayDeque();
    private final Executor c;

    s(Executor executor) {
        this.c = executor;
    }

    private synchronized Set<Map.Entry<p001a6.b<Object>, Executor>> f(p001a6.a<?> aVar) {
        ConcurrentHashMap<p001a6.b<Object>, Executor> concurrentHashMap;
        try {
            concurrentHashMap = this.a.get(aVar.b());
        } catch (Throwable th) {
            throw th;
        }
        return concurrentHashMap == null ? Collections.EMPTY_SET : concurrentHashMap.entrySet();
    }

    @Override // p001a6.d
    public <T> void a(Class<T> cls, p001a6.b<? super T> bVar) {
        c(cls, this.c, bVar);
    }

    @Override // p001a6.d
    public synchronized <T> void b(Class<T> cls, p001a6.b<? super T> bVar) {
        z.b(cls);
        z.b(bVar);
        if (this.a.containsKey(cls)) {
            ConcurrentHashMap<p001a6.b<Object>, Executor> concurrentHashMap = this.a.get(cls);
            concurrentHashMap.remove(bVar);
            if (concurrentHashMap.isEmpty()) {
                this.a.remove(cls);
            }
        }
    }

    @Override // p001a6.d
    public synchronized <T> void c(Class<T> cls, Executor executor, p001a6.b<? super T> bVar) {
        try {
            z.b(cls);
            z.b(bVar);
            z.b(executor);
            if (!this.a.containsKey(cls)) {
                this.a.put(cls, new ConcurrentHashMap<>());
            }
            this.a.get(cls).put(bVar, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    void e() {
        Queue<p001a6.a<?>> queue;
        synchronized (this) {
            try {
                queue = this.b;
                if (queue != null) {
                    this.b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator<p001a6.a<?>> it = queue.iterator();
            while (it.hasNext()) {
                g(it.next());
            }
        }
    }

    public void g(final p001a6.a<?> aVar) {
        z.b(aVar);
        synchronized (this) {
            try {
                Queue<p001a6.a<?>> queue = this.b;
                if (queue != null) {
                    queue.add(aVar);
                    return;
                }
                for (final Map.Entry<p001a6.b<Object>, Executor> entry : f(aVar)) {
                    entry.getValue().execute(new Runnable() { // from class: F5.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((p001a6.b) entry.getKey()).a(aVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
