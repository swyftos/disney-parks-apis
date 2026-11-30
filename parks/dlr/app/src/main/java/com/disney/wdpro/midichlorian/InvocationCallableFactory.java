package com.disney.wdpro.midichlorian;

import com.google.common.base.c0;
import com.google.common.base.s;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Singleton
public class InvocationCallableFactory {
    private Map<Long, Boolean> globalNoCache = new HashMap();
    private final InvocationCache invocationCache;
    private final StickyEventPoster poster;

    private final class CacheEvict implements Callable<Object> {
        private final Invocation invocation;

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
            Object objInvoke = this.invocation.invoke();
            evictCache();
            return objInvoke;
        }
    }

    private final class Cacheable implements Callable<Object> {
        private Invocation invocation;
        private boolean localNoCache;

        Cacheable(Invocation invocation, boolean z) {
            this.invocation = invocation;
            this.localNoCache = z;
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            if (InvocationCallableFactory.this.isGlobalNoCache() || this.localNoCache) {
                InvocationCallableFactory.this.invocationCache.invalidate(this.invocation);
            }
            try {
                return InvocationCallableFactory.this.invocationCache.get(this.invocation);
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                c0.i(cause, Exception.class);
                throw c0.f(cause);
            }
        }
    }

    private static final class PreloadUIEvent implements Callable {
        private Invocation invocation;

        PreloadUIEvent(Invocation invocation) {
            s.e(invocation.isUIEvent(), "The invocation should be Async to use this Callable.");
            this.invocation = invocation;
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            try {
                this.invocation.invoke();
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    private static final class SimpleInvocation implements Callable<Object> {
        private Invocation invocation;

        SimpleInvocation(Invocation invocation) {
            this.invocation = invocation;
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            return this.invocation.invoke();
        }
    }

    private final class UIEvent implements Callable {
        private Set<String> ids;
        private Invocation invocation;
        private boolean noCacheInstance;

        UIEvent(Invocation invocation, boolean z, Set<String> set) {
            s.t(invocation, "The invocation cannot be null");
            s.t(set, "The ids cannot be null");
            s.e(invocation.isUIEvent(), "The invocation should be an UIEvent to use this Callable.");
            s.e(!invocation.isReturningVoid(), "The invocation cannot return void, void UIEvents uses PreloadUIEvent callable.");
            this.noCacheInstance = z;
            this.invocation = invocation;
            this.ids = set;
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            Object objInvoke;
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
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    @Inject
    public InvocationCallableFactory(InvocationCache invocationCache, StickyEventPoster stickyEventPoster) {
        this.invocationCache = (InvocationCache) s.t(invocationCache, "The invocation cannot be null");
        this.poster = (StickyEventPoster) s.t(stickyEventPoster, "The poster cannot be null");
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
        s.t("The invocation cannot be null", invocation);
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
