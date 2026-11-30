package com.disney.wdpro.midichlorian;

import com.google.common.base.j;
import com.google.common.base.p;
import com.google.common.util.concurrent.w;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Singleton
public class ProxyFactory {
    private static final int ASYNC_CORE_POOL_SIZE = 2;
    private static final int ASYNC_MAXIMUM_POOL_SIZE = 4;
    private static final String ASYNC_THREAD_PREFIX = "async";
    private static final int CORE_POOL_SIZE;
    private static final int CPU_COUNT;
    private static final int KEEP_ALIVE = 1;
    private static final int KEEP_ALIVE_SECONDS = 30;
    private static final int MAXIMUM_POOL_SIZE;
    private static final String PRELOAD_THREAD_PREFIX = "preload";
    private static final int QUEUE_CAPACITY = 128;
    private static final String UIEVENT_THREAD_PREFIX = "uievent";
    private static final int UI_CORE_POOL_SIZE;
    private static final int UI_MAXIMUM_POOL_SIZE;
    private ExecutorService asyncExecutor;
    private final InvocationCallableFactory callableFactory;
    private ExecutorService preloadExecutor;
    private final AtomicLong rejectedTasks;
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
            Invocation invocation = new Invocation(this.apiClient, method, (Object[]) j.a(objArr, new Object[0]));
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
        CORE_POOL_SIZE = iAvailableProcessors + KEEP_ALIVE;
        MAXIMUM_POOL_SIZE = (iAvailableProcessors * ASYNC_CORE_POOL_SIZE) + KEEP_ALIVE;
        UI_CORE_POOL_SIZE = Math.min(ASYNC_CORE_POOL_SIZE, iAvailableProcessors);
        UI_MAXIMUM_POOL_SIZE = iAvailableProcessors;
    }

    @Inject
    public ProxyFactory(InvocationCallableFactory invocationCallableFactory, ExecutionThreadEnforcer executionThreadEnforcer) {
        this.rejectedTasks = new AtomicLong(0L);
        this.uiEventExecutor = createUIEventExecutor();
        this.preloadExecutor = createPreloadExecutor();
        this.asyncExecutor = createAsyncExecutor();
        this.callableFactory = (InvocationCallableFactory) p.t(invocationCallableFactory, "The callable factory cannot be null.");
        this.threadEnforcer = (ExecutionThreadEnforcer) p.t(executionThreadEnforcer, "The threadEnforcer cannot be null.");
    }

    private ExecutorService createAsyncExecutor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(ASYNC_CORE_POOL_SIZE, ASYNC_MAXIMUM_POOL_SIZE, 30L, TimeUnit.SECONDS, new SynchronousQueue(), createNamedFactory(ASYNC_THREAD_PREFIX), new RejectedExecutionHandler() { // from class: com.disney.wdpro.midichlorian.ProxyFactory.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                ProxyFactory.this.rejectedTasks.incrementAndGet();
                if (threadPoolExecutor2.isShutdown()) {
                    return;
                }
                ProxyFactory.createNamedFactory("async-overflow").newThread(runnable).start();
            }
        });
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThreadFactory createNamedFactory(String str) {
        return new w().f(str + "-%d").b();
    }

    private ExecutorService createPreloadExecutor() {
        return new ThreadPoolExecutor(ASYNC_CORE_POOL_SIZE, ASYNC_CORE_POOL_SIZE, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(50), createNamedFactory(PRELOAD_THREAD_PREFIX), new ThreadPoolExecutor.DiscardOldestPolicy());
    }

    private static final ThreadPoolExecutor createThreadPool(String str) {
        return new ThreadPoolExecutor(CORE_POOL_SIZE, MAXIMUM_POOL_SIZE, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(), createNamedFactory(str));
    }

    private ExecutorService createUIEventExecutor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(UI_CORE_POOL_SIZE, UI_MAXIMUM_POOL_SIZE, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(QUEUE_CAPACITY), createNamedFactory(UIEVENT_THREAD_PREFIX), new RejectedExecutionHandler() { // from class: com.disney.wdpro.midichlorian.ProxyFactory.2
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                ProxyFactory.this.rejectedTasks.incrementAndGet();
                if (threadPoolExecutor2.isShutdown()) {
                    return;
                }
                runnable.run();
            }
        });
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    public <T> T createProxy(T t) {
        return (T) createProxy(t, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> T createProxy(T t, boolean z, boolean z2) {
        p.t(t, "The apiClient cannot be null.");
        return (T) Proxy.newProxyInstance(t.getClass().getClassLoader(), t.getClass().getInterfaces(), new ProxyInvocationHandler(t, z, z2));
    }

    protected ProxyFactory(InvocationCallableFactory invocationCallableFactory, ExecutionThreadEnforcer executionThreadEnforcer, ExecutorService executorService, ExecutorService executorService2, ExecutorService executorService3) {
        this.rejectedTasks = new AtomicLong(0L);
        this.uiEventExecutor = createUIEventExecutor();
        this.preloadExecutor = createPreloadExecutor();
        this.asyncExecutor = createAsyncExecutor();
        this.callableFactory = (InvocationCallableFactory) p.t(invocationCallableFactory, "The callable factory cannot be null.");
        this.threadEnforcer = (ExecutionThreadEnforcer) p.t(executionThreadEnforcer, "The threadEnforcer cannot be null.");
        this.uiEventExecutor = (ExecutorService) p.t(executorService, "The uiEventExecutor cannot be null.");
        this.preloadExecutor = (ExecutorService) p.t(executorService2, "The preloadExecutor cannot be null.");
        this.asyncExecutor = (ExecutorService) p.t(executorService3, "The asyncExecutor cannot be null.");
    }
}
