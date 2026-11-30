package com.disney.wdpro.midichlorian;

import com.disney.wdpro.midichlorian.annotations.Async;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.base.Throwables;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Invocation {
    private final Object[] args;
    private final String creatorThreadName = Thread.currentThread().getName();
    private final String defaultRegion;
    private final Object instance;
    private final Method method;

    public Invocation(Object obj, Method method, Object[] objArr) {
        this.instance = Preconditions.checkNotNull(obj, "The instance cannot be null");
        this.method = (Method) Preconditions.checkNotNull(method, "The method cannot be null");
        this.args = (Object[]) Preconditions.checkNotNull(objArr, "The arguments array cannot be null");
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
            Preconditions.checkState(!isCacheable(), this.method + " cannot be @UIEvent and @Cacheble at the same time.");
            Preconditions.checkState(isCacheEvict() ^ true, this.method + " cannot be @UIEvent and @CacheEvict at the same time.");
        }
        if (isAsync()) {
            if (!isReturningVoid() && !this.method.getReturnType().isAssignableFrom(Future.class)) {
                z = false;
            }
            Preconditions.checkState(z, "The Async annotated method should return an AsyncResult or void");
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof Invocation) {
            Invocation invocation = (Invocation) obj;
            if (Objects.equal(invocation.instance, this.instance) && Objects.equal(invocation.method, this.method) && Arrays.deepEquals(invocation.args, this.args)) {
                return true;
            }
        }
        return false;
    }

    String getCacheRegionName() {
        Cacheable cacheable = (Cacheable) this.method.getAnnotation(Cacheable.class);
        Preconditions.checkNotNull(cacheable, "Cache region is only declared in Cacheable annotatated methods.");
        String strRegion = cacheable != null ? cacheable.region() : null;
        return Strings.isNullOrEmpty(strRegion) ? this.defaultRegion : strRegion;
    }

    String[] getEvictCacheRegionNames() {
        CacheEvict cacheEvict = (CacheEvict) this.method.getAnnotation(CacheEvict.class);
        Preconditions.checkNotNull(cacheEvict, "Evict regions are only declared in CacheEvict annotated methods.");
        Preconditions.checkState(!isCacheEvictAll(), "Evict regions cannot be enumerated when evictAll is true.");
        String[] strArrRegions = cacheEvict.regions();
        return strArrRegions.length == 0 ? new String[]{this.defaultRegion} : strArrRegions;
    }

    Class getReturnType() {
        return this.method.getReturnType();
    }

    public int hashCode() {
        return Objects.hashCode(this.args) + Objects.hashCode(this.instance, this.method);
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
            Throwables.propagateIfPossible(cause, Exception.class);
            throw Throwables.propagate(cause);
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
        Preconditions.checkNotNull(cacheEvict, "Evict regions are only declared in CacheEvict annotated methods.");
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
