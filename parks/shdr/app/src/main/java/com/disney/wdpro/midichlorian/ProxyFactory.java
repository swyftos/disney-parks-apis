package com.disney.wdpro.midichlorian;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
public class ProxyFactory {
    private static final String ASYNC_THREAD_PREFIX = "async";
    private static final int CORE_POOL_SIZE;
    private static final int CPU_COUNT;
    private static final int KEEP_ALIVE = 1;
    private static final int MAXIMUM_POOL_SIZE;
    private static final String PRELOAD_THREAD_PREFIX = "preload";
    private static final String UIEVENT_THREAD_PREFIX = "uievent";
    private ExecutorService asyncExecutor;
    private final InvocationCallableFactory callableFactory;
    private ExecutorService preloadExecutor;
    private final ExecutionThreadEnforcer threadEnforcer;
    private ExecutorService uiEventExecutor;

    public interface ExecutionThreadEnforcer {
        void enforceNonUI(String str);

        void enforceUI(String str);
    }

    private final class ProxyInvocationHandler<T> implements InvocationHandler {
        private final T apiClient;
        private final boolean noCacheInstance;
        private final boolean preloadInstance;

        ProxyInvocationHandler(T t, boolean z, boolean z2) {
            this.apiClient = t;
            this.noCacheInstance = z;
            this.preloadInstance = z2;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            Invocation invocation = new Invocation(this.apiClient, method, (Object[]) MoreObjects.firstNonNull(objArr, new Object[0]));
            if (invocation.isRequestingNoCacheInstance()) {
                return ProxyFactory.this.createProxy(this.apiClient, true, this.preloadInstance);
            }
            if (invocation.isRequestingPreloadInstance()) {
                return ProxyFactory.this.createProxy(this.apiClient, this.noCacheInstance, true);
            }
            Callable<T> callableCreate = ProxyFactory.this.callableFactory.create(invocation, this.noCacheInstance, this.preloadInstance);
            if (!invocation.isUIEvent()) {
                return invocation.isAsync() ? ProxyFactory.this.asyncExecutor.submit(callableCreate) : callableCreate.call();
            }
            ProxyFactory.this.threadEnforcer.enforceUI(method.getName());
            if (this.preloadInstance) {
                ProxyFactory.this.preloadExecutor.submit(callableCreate);
                return null;
            }
            ProxyFactory.this.uiEventExecutor.submit(callableCreate);
            return null;
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = iAvailableProcessors;
        CORE_POOL_SIZE = iAvailableProcessors + 1;
        MAXIMUM_POOL_SIZE = (iAvailableProcessors * 2) + 1;
    }

    @Inject
    public ProxyFactory(InvocationCallableFactory invocationCallableFactory, ExecutionThreadEnforcer executionThreadEnforcer) {
        this.uiEventExecutor = createThreadPool(UIEVENT_THREAD_PREFIX);
        this.preloadExecutor = Executors.newFixedThreadPool(2, createNamedFactory(PRELOAD_THREAD_PREFIX));
        this.asyncExecutor = createThreadPool(ASYNC_THREAD_PREFIX);
        this.callableFactory = (InvocationCallableFactory) Preconditions.checkNotNull(invocationCallableFactory, "The callable factory cannot be null.");
        this.threadEnforcer = (ExecutionThreadEnforcer) Preconditions.checkNotNull(executionThreadEnforcer, "The threadEnforcer cannot be null.");
    }

    protected ProxyFactory(InvocationCallableFactory invocationCallableFactory, ExecutionThreadEnforcer executionThreadEnforcer, ExecutorService executorService, ExecutorService executorService2, ExecutorService executorService3) {
        this.uiEventExecutor = createThreadPool(UIEVENT_THREAD_PREFIX);
        this.preloadExecutor = Executors.newFixedThreadPool(2, createNamedFactory(PRELOAD_THREAD_PREFIX));
        this.asyncExecutor = createThreadPool(ASYNC_THREAD_PREFIX);
        this.callableFactory = (InvocationCallableFactory) Preconditions.checkNotNull(invocationCallableFactory, "The callable factory cannot be null.");
        this.threadEnforcer = (ExecutionThreadEnforcer) Preconditions.checkNotNull(executionThreadEnforcer, "The threadEnforcer cannot be null.");
        this.uiEventExecutor = (ExecutorService) Preconditions.checkNotNull(executorService, "The uiEventExecutor cannot be null.");
        this.preloadExecutor = (ExecutorService) Preconditions.checkNotNull(executorService2, "The preloadExecutor cannot be null.");
        this.asyncExecutor = (ExecutorService) Preconditions.checkNotNull(executorService3, "The asyncExecutor cannot be null.");
    }

    private static final ThreadFactory createNamedFactory(String str) {
        return new ThreadFactoryBuilder().setNameFormat(str + "-%d").build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> T createProxy(T t, boolean z, boolean z2) {
        Preconditions.checkNotNull(t, "The apiClient cannot be null.");
        return (T) Proxy.newProxyInstance(t.getClass().getClassLoader(), t.getClass().getInterfaces(), new ProxyInvocationHandler(t, z, z2));
    }

    private static final ThreadPoolExecutor createThreadPool(String str) {
        return new ThreadPoolExecutor(CORE_POOL_SIZE, MAXIMUM_POOL_SIZE, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(), createNamedFactory(str));
    }

    public <T> T createProxy(T t) {
        return (T) createProxy(t, false, false);
    }
}
