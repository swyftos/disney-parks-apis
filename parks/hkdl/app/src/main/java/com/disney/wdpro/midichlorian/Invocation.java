package com.disney.wdpro.midichlorian;

import com.disney.wdpro.midichlorian.annotations.Async;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.google.common.base.l;
import com.google.common.base.p;
import com.google.common.base.v;
import com.google.common.base.z;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public class Invocation {
    private final Object[] args;
    private final String creatorThreadName = Thread.currentThread().getName();
    private final String defaultRegion;
    private final Object instance;
    private final Method method;

    public Invocation(Object obj, Method method, Object[] objArr) {
        this.instance = p.t(obj, "The instance cannot be null");
        this.method = (Method) p.t(method, "The method cannot be null");
        this.args = (Object[]) p.t(objArr, "The arguments array cannot be null");
        this.defaultRegion = method.getDeclaringClass().getSimpleName();
        validateState();
    }

    private String generateTimeBasedId() {
        String string = Long.toString(System.currentTimeMillis());
        return string.substring(9, string.length());
    }

    private String getName() {
        return this.method.getDeclaringClass().getSimpleName() + "." + this.method.getName() + "()";
    }

    private Object unwrapIfAsync(Object obj) throws ExecutionException, InterruptedException {
        if (isAsync()) {
            if (obj instanceof Future) {
                return ((Future) obj).get();
            }
            if (!isReturningVoid()) {
                throw new UnsupportedOperationException("@Async annotated method should return an AsyncResult or void");
            }
        }
        return obj;
    }

    private void validateState() {
        boolean z = true;
        if (isUIEvent()) {
            p.z(!isCacheable(), this.method + " cannot be @UIEvent and @Cacheble at the same time.");
            p.z(isCacheEvict() ^ true, this.method + " cannot be @UIEvent and @CacheEvict at the same time.");
        }
        if (isAsync()) {
            if (!isReturningVoid() && !this.method.getReturnType().isAssignableFrom(Future.class)) {
                z = false;
            }
            p.z(z, "The Async annotated method should return an AsyncResult or void");
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof Invocation) {
            Invocation invocation = (Invocation) obj;
            if (l.a(invocation.instance, this.instance) && l.a(invocation.method, this.method) && Arrays.deepEquals(invocation.args, this.args)) {
                return true;
            }
        }
        return false;
    }

    String getCacheRegionName() {
        Cacheable cacheable = (Cacheable) this.method.getAnnotation(Cacheable.class);
        p.t(cacheable, "Cache region is only declared in Cacheable annotatated methods.");
        String strRegion = cacheable.region();
        return v.b(strRegion) ? this.defaultRegion : strRegion;
    }

    String[] getEvictCacheRegionNames() {
        CacheEvict cacheEvict = (CacheEvict) this.method.getAnnotation(CacheEvict.class);
        p.t(cacheEvict, "Evict regions are only declared in CacheEvict annotated methods.");
        p.z(!isCacheEvictAll(), "Evict regions cannot be enumerated when evictAll is true.");
        String[] strArrRegions = cacheEvict.regions();
        return strArrRegions.length == 0 ? new String[]{this.defaultRegion} : strArrRegions;
    }

    Class getReturnType() {
        return this.method.getReturnType();
    }

    public int hashCode() {
        return l.b(this.args) + l.b(new Object[]{this.instance, this.method});
    }

    Object invoke() throws Exception {
        try {
            generateTimeBasedId();
            prettyPrint();
            Object objUnwrapIfAsync = unwrapIfAsync(this.method.invoke(this.instance, this.args));
            getName();
            return objUnwrapIfAsync;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            z.h(cause, Exception.class);
            throw z.e(cause);
        }
    }

    boolean isAsync() {
        return this.method.getAnnotation(Async.class) != null;
    }

    boolean isBlockingRefresh() {
        Cacheable cacheable = (Cacheable) this.method.getAnnotation(Cacheable.class);
        return cacheable != null && cacheable.blockingRefresh();
    }

    boolean isCacheEvict() {
        return ((CacheEvict) this.method.getAnnotation(CacheEvict.class)) != null;
    }

    boolean isCacheEvictAll() {
        CacheEvict cacheEvict = (CacheEvict) this.method.getAnnotation(CacheEvict.class);
        p.t(cacheEvict, "Evict regions are only declared in CacheEvict annotated methods.");
        return cacheEvict.evictAll();
    }

    boolean isCacheable() {
        return ((Cacheable) this.method.getAnnotation(Cacheable.class)) != null;
    }

    boolean isRequestingNoCacheInstance() {
        return "noCache".equals(this.method.getName());
    }

    boolean isRequestingPreloadInstance() {
        return "preload".equals(this.method.getName());
    }

    public boolean isReturningVoid() {
        return Void.TYPE.equals(this.method.getReturnType());
    }

    boolean isUIEvent() {
        return this.method.getAnnotation(UIEvent.class) != null;
    }

    String prettyPrint() {
        StringBuilder sb = new StringBuilder();
        sb.append(isUIEvent() ? "@UIEvent" : "      ");
        sb.append(" ");
        sb.append(getReturnType().getSimpleName());
        sb.append(" ");
        sb.append(getName());
        if (isCacheable()) {
            sb.append(String.format(" @Cacheable(region=%s) ", getCacheRegionName()));
        }
        if (isCacheEvict()) {
            sb.append(String.format(" @CacheEvict(%s) ", isCacheEvictAll() ? "evictAll = true" : Arrays.toString(getEvictCacheRegionNames())));
        }
        String str = "";
        sb.append(isAsync() ? "@Async" : "");
        if (isUIEvent()) {
            str = " creator: " + this.creatorThreadName;
        }
        sb.append(str);
        return sb.toString();
    }

    public String toString() {
        return getName();
    }
}
