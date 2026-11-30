package com.android.volley;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class o {
    private static final int DEFAULT_NETWORK_THREAD_POOL_SIZE = 4;
    private final com.android.volley.b mCache;
    private com.android.volley.c mCacheDispatcher;
    private final PriorityBlockingQueue<n<?>> mCacheQueue;
    private final Set<n<?>> mCurrentRequests;
    private final q mDelivery;
    private final i[] mDispatchers;
    private final List<c> mFinishedListeners;
    private final h mNetwork;
    private final PriorityBlockingQueue<n<?>> mNetworkQueue;
    private final AtomicInteger mSequenceGenerator;

    class a implements b {
        final /* synthetic */ Object a;

        a(Object obj) {
            this.a = obj;
        }

        @Override // com.android.volley.o.b
        public boolean apply(n<?> nVar) {
            return nVar.getTag() == this.a;
        }
    }

    public interface b {
        boolean apply(n<?> nVar);
    }

    public interface c<T> {
        void a(n<T> nVar);
    }

    public o(com.android.volley.b bVar, h hVar, int i, q qVar) {
        this.mSequenceGenerator = new AtomicInteger();
        this.mCurrentRequests = new HashSet();
        this.mCacheQueue = new PriorityBlockingQueue<>();
        this.mNetworkQueue = new PriorityBlockingQueue<>();
        this.mFinishedListeners = new ArrayList();
        this.mCache = bVar;
        this.mNetwork = hVar;
        this.mDispatchers = new i[i];
        this.mDelivery = qVar;
    }

    public <T> n<T> add(n<T> nVar) {
        nVar.setRequestQueue(this);
        synchronized (this.mCurrentRequests) {
            this.mCurrentRequests.add(nVar);
        }
        nVar.setSequence(getSequenceNumber());
        nVar.addMarker("add-to-queue");
        if (nVar.shouldCache()) {
            this.mCacheQueue.add(nVar);
            return nVar;
        }
        this.mNetworkQueue.add(nVar);
        return nVar;
    }

    public <T> void addRequestFinishedListener(c<T> cVar) {
        synchronized (this.mFinishedListeners) {
            this.mFinishedListeners.add(cVar);
        }
    }

    public void cancelAll(b bVar) {
        synchronized (this.mCurrentRequests) {
            try {
                for (n<?> nVar : this.mCurrentRequests) {
                    if (bVar.apply(nVar)) {
                        nVar.cancel();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    <T> void finish(n<T> nVar) {
        synchronized (this.mCurrentRequests) {
            this.mCurrentRequests.remove(nVar);
        }
        synchronized (this.mFinishedListeners) {
            try {
                Iterator<c> it = this.mFinishedListeners.iterator();
                while (it.hasNext()) {
                    it.next().a(nVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public com.android.volley.b getCache() {
        return this.mCache;
    }

    public int getSequenceNumber() {
        return this.mSequenceGenerator.incrementAndGet();
    }

    public <T> void removeRequestFinishedListener(c<T> cVar) {
        synchronized (this.mFinishedListeners) {
            this.mFinishedListeners.remove(cVar);
        }
    }

    public void start() {
        stop();
        com.android.volley.c cVar = new com.android.volley.c(this.mCacheQueue, this.mNetworkQueue, this.mCache, this.mDelivery);
        this.mCacheDispatcher = cVar;
        cVar.start();
        for (int i = 0; i < this.mDispatchers.length; i++) {
            i iVar = new i(this.mNetworkQueue, this.mNetwork, this.mCache, this.mDelivery);
            this.mDispatchers[i] = iVar;
            iVar.start();
        }
    }

    public void stop() {
        com.android.volley.c cVar = this.mCacheDispatcher;
        if (cVar != null) {
            cVar.d();
        }
        for (i iVar : this.mDispatchers) {
            if (iVar != null) {
                iVar.d();
            }
        }
    }

    public void cancelAll(Object obj) {
        if (obj != null) {
            cancelAll((b) new a(obj));
            return;
        }
        throw new IllegalArgumentException("Cannot cancelAll with a null tag");
    }

    public o(com.android.volley.b bVar, h hVar, int i) {
        this(bVar, hVar, i, new f(new Handler(Looper.getMainLooper())));
    }

    public o(com.android.volley.b bVar, h hVar) {
        this(bVar, hVar, 4);
    }
}
