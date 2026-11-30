package com.disney.wdpro.midichlorian;

import com.google.common.cache.g;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.p;
import com.google.common.util.concurrent.q;
import com.google.common.util.concurrent.w;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Singleton
public class SimpleInvocationCacheLoader extends g<Invocation, Object> {
    private final ExecutorService executor = Executors.newFixedThreadPool(2, new w().f("cache-refresh-%d").b());

    public Object load(Invocation invocation) throws Exception {
        return invocation.invoke();
    }

    public p<Object> reload(final Invocation invocation, Object obj) throws Exception {
        if (invocation.isBlockingRefresh()) {
            return i.d(invocation.invoke());
        }
        Runnable runnableA = q.a(new Callable<Object>() { // from class: com.disney.wdpro.midichlorian.SimpleInvocationCacheLoader.1
            @Override // java.util.concurrent.Callable
            public Object call() throws Exception {
                return invocation.invoke();
            }
        });
        this.executor.execute(runnableA);
        return runnableA;
    }
}
