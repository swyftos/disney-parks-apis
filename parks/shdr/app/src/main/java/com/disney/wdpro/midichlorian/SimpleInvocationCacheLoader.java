package com.disney.wdpro.midichlorian;

import com.google.common.cache.CacheLoader;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
public class SimpleInvocationCacheLoader extends CacheLoader<Invocation, Object> {
    private final ExecutorService executor = Executors.newFixedThreadPool(2, new ThreadFactoryBuilder().setNameFormat("cache-refresh-%d").build());

    @Override // com.google.common.cache.CacheLoader
    public Object load(Invocation invocation) throws Exception {
        return invocation.invoke();
    }

    @Override // com.google.common.cache.CacheLoader
    public ListenableFuture<Object> reload(final Invocation invocation, Object obj) throws Exception {
        if (invocation.isBlockingRefresh()) {
            return Futures.immediateFuture(invocation.invoke());
        }
        ListenableFutureTask listenableFutureTaskCreate = ListenableFutureTask.create(new Callable<Object>() { // from class: com.disney.wdpro.midichlorian.SimpleInvocationCacheLoader.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.util.concurrent.Callable
            public Object call() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                Object objInvoke = invocation.invoke();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return objInvoke;
            }
        });
        this.executor.execute(listenableFutureTaskCreate);
        return listenableFutureTaskCreate;
    }
}
