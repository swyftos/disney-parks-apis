package com.android.volley;

import android.os.Process;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class c extends Thread {
    private static final boolean g = v.b;
    private final BlockingQueue<n<?>> a;
    private final BlockingQueue<n<?>> b;
    private final com.android.volley.b c;
    private final q d;
    private volatile boolean e = false;
    private final b f = new b(this);

    class a implements Runnable {
        final /* synthetic */ n a;

        a(n nVar) {
            this.a = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.b.put(this.a);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private static class b implements n.b {
        private final Map<String, List<n<?>>> a = new HashMap();
        private final c b;

        b(c cVar) {
            this.b = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized boolean d(n<?> nVar) {
            try {
                String cacheKey = nVar.getCacheKey();
                if (!this.a.containsKey(cacheKey)) {
                    this.a.put(cacheKey, null);
                    nVar.setNetworkRequestCompleteListener(this);
                    if (v.b) {
                        v.b("new request, sending to network %s", cacheKey);
                    }
                    return false;
                }
                List<n<?>> arrayList = this.a.get(cacheKey);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                nVar.addMarker("waiting-for-response");
                arrayList.add(nVar);
                this.a.put(cacheKey, arrayList);
                if (v.b) {
                    v.b("Request for cacheKey=%s is in flight, putting on hold.", cacheKey);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.android.volley.n.b
        public synchronized void a(n<?> nVar) {
            try {
                String cacheKey = nVar.getCacheKey();
                List<n<?>> listRemove = this.a.remove(cacheKey);
                if (listRemove != null && !listRemove.isEmpty()) {
                    if (v.b) {
                        v.e("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(listRemove.size()), cacheKey);
                    }
                    n<?> nVarRemove = listRemove.remove(0);
                    this.a.put(cacheKey, listRemove);
                    nVarRemove.setNetworkRequestCompleteListener(this);
                    try {
                        this.b.b.put(nVarRemove);
                    } catch (InterruptedException e) {
                        v.c("Couldn't add request to queue. %s", e.toString());
                        Thread.currentThread().interrupt();
                        this.b.d();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.android.volley.n.b
        public void b(n<?> nVar, p<?> pVar) {
            List<n<?>> listRemove;
            com.android.volley.b.a aVar = pVar.b;
            if (aVar == null || aVar.a()) {
                a(nVar);
                return;
            }
            String cacheKey = nVar.getCacheKey();
            synchronized (this) {
                listRemove = this.a.remove(cacheKey);
            }
            if (listRemove != null) {
                if (v.b) {
                    v.e("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(listRemove.size()), cacheKey);
                }
                Iterator<n<?>> it = listRemove.iterator();
                while (it.hasNext()) {
                    this.b.d.a(it.next(), pVar);
                }
            }
        }
    }

    public c(BlockingQueue<n<?>> blockingQueue, BlockingQueue<n<?>> blockingQueue2, com.android.volley.b bVar, q qVar) {
        this.a = blockingQueue;
        this.b = blockingQueue2;
        this.c = bVar;
        this.d = qVar;
    }

    private void c() throws InterruptedException {
        n<?> nVarTake = this.a.take();
        nVarTake.addMarker("cache-queue-take");
        if (nVarTake.isCanceled()) {
            nVarTake.finish("cache-discard-canceled");
            return;
        }
        com.android.volley.b.a aVar = this.c.get(nVarTake.getCacheKey());
        if (aVar == null) {
            nVarTake.addMarker("cache-miss");
            if (this.f.d(nVarTake)) {
                return;
            }
            this.b.put(nVarTake);
            return;
        }
        if (aVar.a()) {
            nVarTake.addMarker("cache-hit-expired");
            nVarTake.setCacheEntry(aVar);
            if (this.f.d(nVarTake)) {
                return;
            }
            this.b.put(nVarTake);
            return;
        }
        nVarTake.addMarker("cache-hit");
        p<?> networkResponse = nVarTake.parseNetworkResponse(new k(aVar.a, aVar.g));
        nVarTake.addMarker("cache-hit-parsed");
        if (!aVar.b()) {
            this.d.a(nVarTake, networkResponse);
            return;
        }
        nVarTake.addMarker("cache-hit-refresh-needed");
        nVarTake.setCacheEntry(aVar);
        networkResponse.d = true;
        if (this.f.d(nVarTake)) {
            this.d.a(nVarTake, networkResponse);
        } else {
            this.d.b(nVarTake, networkResponse, new a(nVarTake));
        }
    }

    public void d() {
        this.e = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (g) {
            v.e("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.c.initialize();
        while (true) {
            try {
                c();
            } catch (InterruptedException unused) {
                if (this.e) {
                    return;
                }
            }
        }
    }
}
