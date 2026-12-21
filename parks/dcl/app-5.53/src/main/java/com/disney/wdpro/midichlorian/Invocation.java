package com.disney.wdpro.midichlorian;

import com.disney.wdpro.dlog.DLog;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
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

    public int hashCode() {
        return Objects.hashCode(this.args) + Objects.hashCode(new Object[]{this.instance, this.method});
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

    Object invoke() throws Exception {
        try {
            String strGenerateTimeBasedId = generateTimeBasedId();
            DLog.v("id: %s >> calling %s", new Object[]{strGenerateTimeBasedId, prettyPrint()});
            Object objUnwrapIfAsync = unwrapIfAsync(this.method.invoke(this.instance, this.args));
            DLog.v("id: %s << name: %s returned: %s", new Object[]{strGenerateTimeBasedId, getName(), objUnwrapIfAsync});
            return objUnwrapIfAsync;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            Throwables.propagateIfPossible(cause, Exception.class);
            throw Throwables.propagate(cause);
        }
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

    private String generateTimeBasedId() {
        String string = Long.toString(System.currentTimeMillis());
        return string.substring(9, string.length());
    }

    boolean isRequestingNoCacheInstance() {
        return "noCache".equals(this.method.getName());
    }

    boolean isRequestingPreloadInstance() {
        return "preload".equals(this.method.getName());
    }

    boolean isUIEvent() {
        return this.method.getAnnotation(UIEvent.class) != null;
    }

    boolean isAsync() {
        return this.method.getAnnotation(Async.class) != null;
    }

    Class getReturnType() {
        return this.method.getReturnType();
    }

    boolean isCacheable() {
        return ((Cacheable) this.method.getAnnotation(Cacheable.class)) != null;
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

    public boolean isReturningVoid() {
        return Void.TYPE.equals(this.method.getReturnType());
    }

    String getCacheRegionName() {
        Cacheable cacheable = (Cacheable) this.method.getAnnotation(Cacheable.class);
        Preconditions.checkNotNull(cacheable, "Cache region is only declared in Cacheable annotatated methods.");
        String strRegion = cacheable.region();
        return Strings.isNullOrEmpty(strRegion) ? this.defaultRegion : strRegion;
    }

    String[] getEvictCacheRegionNames() {
        CacheEvict cacheEvict = (CacheEvict) this.method.getAnnotation(CacheEvict.class);
        Preconditions.checkNotNull(cacheEvict, "Evict regions are only declared in CacheEvict annotated methods.");
        Preconditions.checkState(!isCacheEvictAll(), "Evict regions cannot be enumerated when evictAll is true.");
        String[] strArrRegions = cacheEvict.regions();
        return strArrRegions.length == 0 ? new String[]{this.defaultRegion} : strArrRegions;
    }

    private String getName() {
        return this.method.getDeclaringClass().getSimpleName() + "." + this.method.getName() + "()";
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
