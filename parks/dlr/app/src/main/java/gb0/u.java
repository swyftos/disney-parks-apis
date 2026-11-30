package gb0;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
class u implements ob0.d, ob0.c {
    private final Map<Class<?>, ConcurrentHashMap<ob0.b<Object>, Executor>> a = new HashMap();
    private Queue<ob0.a<?>> b = new ArrayDeque();
    private final Executor c;

    u(Executor executor) {
        this.c = executor;
    }

    private synchronized Set<Map.Entry<ob0.b<Object>, Executor>> e(ob0.a<?> aVar) {
        ConcurrentHashMap<ob0.b<Object>, Executor> concurrentHashMap;
        try {
            concurrentHashMap = this.a.get(aVar.a());
        } catch (Throwable th) {
            throw th;
        }
        return concurrentHashMap == null ? Collections.EMPTY_SET : concurrentHashMap.entrySet();
    }

    @Override // ob0.d
    public <T> void a(Class<T> cls, ob0.b<? super T> bVar) {
        g(cls, this.c, bVar);
    }

    @Override // ob0.d
    public synchronized <T> void b(Class<T> cls, ob0.b<? super T> bVar) {
        c0.b(cls);
        c0.b(bVar);
        if (this.a.containsKey(cls)) {
            ConcurrentHashMap<ob0.b<Object>, Executor> concurrentHashMap = this.a.get(cls);
            concurrentHashMap.remove(bVar);
            if (concurrentHashMap.isEmpty()) {
                this.a.remove(cls);
            }
        }
    }

    void d() {
        Queue<ob0.a<?>> queue;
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
            Iterator<ob0.a<?>> it = queue.iterator();
            while (it.hasNext()) {
                f(it.next());
            }
        }
    }

    public void f(final ob0.a<?> aVar) {
        c0.b(aVar);
        synchronized (this) {
            try {
                Queue<ob0.a<?>> queue = this.b;
                if (queue != null) {
                    queue.add(aVar);
                    return;
                }
                for (final Map.Entry<ob0.b<Object>, Executor> entry : e(aVar)) {
                    entry.getValue().execute(new Runnable() { // from class: gb0.t
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((ob0.b) entry.getKey()).a(aVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized <T> void g(Class<T> cls, Executor executor, ob0.b<? super T> bVar) {
        try {
            c0.b(cls);
            c0.b(bVar);
            c0.b(executor);
            if (!this.a.containsKey(cls)) {
                this.a.put(cls, new ConcurrentHashMap<>());
            }
            this.a.get(cls).put(bVar, executor);
        } catch (Throwable th) {
            throw th;
        }
    }
}
