package com.disney.wdpro.midichlorian;

import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
public class InvocationCallableFactory {
    private Map<Long, Boolean> globalNoCache = new HashMap();
    private final InvocationCache invocationCache;
    private final StickyEventPoster poster;

    @NBSInstrumented
    private final class CacheEvict implements Callable<Object> {
        private final Invocation invocation;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        CacheEvict(Invocation invocation) {
            this.invocation = invocation;
        }

        private void evictCache() {
            if (this.invocation.isCacheEvictAll()) {
                InvocationCallableFactory.this.invocationCache.invalidateAll();
            } else {
                InvocationCallableFactory.this.invocationCache.invalidateEvictRegions(this.invocation);
            }
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object objInvoke = this.invocation.invoke();
            evictCache();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objInvoke;
        }
    }

    @NBSInstrumented
    private final class Cacheable implements Callable<Object> {
        private Invocation invocation;
        private boolean localNoCache;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        Cacheable(Invocation invocation, boolean z) {
            this.invocation = invocation;
            this.localNoCache = z;
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (InvocationCallableFactory.this.isGlobalNoCache() || this.localNoCache) {
                InvocationCallableFactory.this.invocationCache.invalidate(this.invocation);
            }
            try {
                Object obj = InvocationCallableFactory.this.invocationCache.get(this.invocation);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return obj;
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                Throwables.propagateIfPossible(cause, Exception.class);
                RuntimeException runtimeExceptionPropagate = Throwables.propagate(cause);
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw runtimeExceptionPropagate;
            }
        }
    }

    @NBSInstrumented
    private static final class PreloadUIEvent implements Callable {
        private Invocation invocation;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        PreloadUIEvent(Invocation invocation) {
            Preconditions.checkArgument(invocation.isUIEvent(), "The invocation should be Async to use this Callable.");
            this.invocation = invocation;
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                this.invocation.invoke();
            } catch (Throwable unused) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    @NBSInstrumented
    private static final class SimpleInvocation implements Callable<Object> {
        private Invocation invocation;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        SimpleInvocation(Invocation invocation) {
            this.invocation = invocation;
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object objInvoke = this.invocation.invoke();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objInvoke;
        }
    }

    @NBSInstrumented
    private final class UIEvent implements Callable {
        private Set<String> ids;
        private Invocation invocation;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private boolean noCacheInstance;

        UIEvent(Invocation invocation, boolean z, Set<String> set) {
            Preconditions.checkNotNull(invocation, "The invocation cannot be null");
            Preconditions.checkNotNull(set, "The ids cannot be null");
            Preconditions.checkArgument(invocation.isUIEvent(), "The invocation should be an UIEvent to use this Callable.");
            Preconditions.checkArgument(!invocation.isReturningVoid(), "The invocation cannot return void, void UIEvents uses PreloadUIEvent callable.");
            this.noCacheInstance = z;
            this.invocation = invocation;
            this.ids = set;
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            Object objInvoke;
            NBSRunnableInstrumentation.preRunMethod(this);
            long id = Thread.currentThread().getId();
            InvocationCallableFactory.this.globalNoCache.put(Long.valueOf(id), Boolean.valueOf(this.noCacheInstance));
            try {
                objInvoke = this.invocation.invoke();
            } catch (Throwable th) {
                ExceptionAwareEvent exceptionAwareEventCreateExceptionEvent = ExceptionAwareEvent.Factory.createExceptionEvent(this.invocation.getReturnType());
                exceptionAwareEventCreateExceptionEvent.setException(th);
                objInvoke = exceptionAwareEventCreateExceptionEvent;
            }
            InvocationCallableFactory.this.globalNoCache.remove(Long.valueOf(id));
            try {
                InvocationCallableFactory.this.poster.postEvent(objInvoke, this.ids);
            } catch (Exception unused) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    @Inject
    public InvocationCallableFactory(InvocationCache invocationCache, StickyEventPoster stickyEventPoster) {
        this.invocationCache = (InvocationCache) Preconditions.checkNotNull(invocationCache, "The invocation cannot be null");
        this.poster = (StickyEventPoster) Preconditions.checkNotNull(stickyEventPoster, "The poster cannot be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isGlobalNoCache() {
        long id = Thread.currentThread().getId();
        if (this.globalNoCache.containsKey(Long.valueOf(id))) {
            return this.globalNoCache.get(Long.valueOf(id)).booleanValue();
        }
        return false;
    }

    Callable create(Invocation invocation, boolean z, boolean z2) {
        Preconditions.checkNotNull("The invocation cannot be null", invocation);
        if (invocation.isCacheable()) {
            return new Cacheable(invocation, z);
        }
        if (invocation.isCacheEvict()) {
            return new CacheEvict(invocation);
        }
        if (invocation.isUIEvent()) {
            return (z2 || invocation.isReturningVoid()) ? new PreloadUIEvent(invocation) : new UIEvent(invocation, z, this.poster.getStickyListenerIds(invocation.getReturnType()));
        }
        return new SimpleInvocation(invocation);
    }
}
