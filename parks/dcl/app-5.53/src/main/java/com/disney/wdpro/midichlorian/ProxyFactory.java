package com.disney.wdpro.midichlorian;

import com.disney.wdpro.dlog.DLog;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Singleton
public class ProxyFactory {
    private static final int CORE_POOL_SIZE;
    private static final int CPU_COUNT;
    private static final int MAXIMUM_POOL_SIZE;
    private static final int UI_CORE_POOL_SIZE;
    private static final int UI_MAXIMUM_POOL_SIZE;
    private final InvocationCallableFactory callableFactory;
    private final ExecutionThreadEnforcer threadEnforcer;
    private final AtomicLong rejectedTasks = new AtomicLong(0);
    private ExecutorService uiEventExecutor = createUIEventExecutor();
    private ExecutorService preloadExecutor = createPreloadExecutor();
    private ExecutorService asyncExecutor = createAsyncExecutor();

    public interface ExecutionThreadEnforcer {
        void enforceUI(String str);
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = iAvailableProcessors;
        CORE_POOL_SIZE = iAvailableProcessors + 1;
        MAXIMUM_POOL_SIZE = (iAvailableProcessors * 2) + 1;
        UI_CORE_POOL_SIZE = Math.min(2, iAvailableProcessors);
        UI_MAXIMUM_POOL_SIZE = iAvailableProcessors;
    }

    @Inject
    public ProxyFactory(InvocationCallableFactory invocationCallableFactory, ExecutionThreadEnforcer executionThreadEnforcer) {
        this.callableFactory = (InvocationCallableFactory) Preconditions.checkNotNull(invocationCallableFactory, "The callable factory cannot be null.");
        this.threadEnforcer = (ExecutionThreadEnforcer) Preconditions.checkNotNull(executionThreadEnforcer, "The threadEnforcer cannot be null.");
    }

    private ExecutorService createAsyncExecutor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 4, 30L, TimeUnit.SECONDS, new SynchronousQueue(), createNamedFactory("async"), new RejectedExecutionHandler() { // from class: com.disney.wdpro.midichlorian.ProxyFactory.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                ProxyFactory.this.rejectedTasks.incrementAndGet();
                DLog.w("ProxyFactory", new Object[]{"Async task rejected. Creating temporary thread."});
                if (threadPoolExecutor2.isShutdown()) {
                    return;
                }
                ProxyFactory.createNamedFactory("async-overflow").newThread(runnable).start();
            }
        });
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    private ExecutorService createUIEventExecutor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(UI_CORE_POOL_SIZE, UI_MAXIMUM_POOL_SIZE, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(128), createNamedFactory("uievent"), new RejectedExecutionHandler() { // from class: com.disney.wdpro.midichlorian.ProxyFactory.2
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                ProxyFactory.this.rejectedTasks.incrementAndGet();
                DLog.w("ProxyFactory", new Object[]{"UI Event task rejected. Queue full."});
                if (threadPoolExecutor2.isShutdown()) {
                    return;
                }
                runnable.run();
            }
        });
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    private ExecutorService createPreloadExecutor() {
        return new ThreadPoolExecutor(2, 2, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(50), createNamedFactory("preload"), new ThreadPoolExecutor.DiscardOldestPolicy());
    }

    public <T> T createProxy(T t) {
        return (T) createProxy(t, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> T createProxy(T t, boolean z, boolean z2) {
        Preconditions.checkNotNull(t, "The apiClient cannot be null.");
        return (T) Proxy.newProxyInstance(t.getClass().getClassLoader(), t.getClass().getInterfaces(), new ProxyInvocationHandler(t, z, z2));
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
            if (invocation.isUIEvent()) {
                ProxyFactory.this.threadEnforcer.enforceUI(method.getName());
                if (this.preloadInstance) {
                    ProxyFactory.this.preloadExecutor.submit(callableCreate);
                    return null;
                }
                ProxyFactory.this.uiEventExecutor.submit(callableCreate);
                return null;
            }
            if (invocation.isAsync()) {
                return ProxyFactory.this.asyncExecutor.submit(callableCreate);
            }
            return callableCreate.call();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThreadFactory createNamedFactory(String str) {
        return new ThreadFactoryBuilder().setNameFormat(str + "-%d").build();
    }
}
