package androidx.camera.core;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import androidx.camera.core.impl.CameraDeviceSurfaceManager;
import androidx.camera.core.impl.CameraFactory;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.CameraRepository;
import androidx.camera.core.impl.CameraThreadConfig;
import androidx.camera.core.impl.CameraValidator;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.FutureChain;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.core.internal.compat.quirk.DeviceQuirks;
import androidx.camera.core.internal.compat.quirk.IncompleteCameraListQuirk;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class CameraX {
    private static final long RETRY_SLEEP_MILLIS = 500;
    private static final String RETRY_TOKEN = "retry_token";
    private static final String TAG = "CameraX";
    private static final long WAIT_INITIALIZED_TIMEOUT_MILLIS = 3000;
    private static CameraXConfig.Provider sConfigProvider;
    static CameraX sInstance;
    private Context mAppContext;
    private final Executor mCameraExecutor;
    private CameraFactory mCameraFactory;
    private final CameraXConfig mCameraXConfig;
    private UseCaseConfigFactory mDefaultConfigFactory;
    private final Handler mSchedulerHandler;
    private final HandlerThread mSchedulerThread;
    private CameraDeviceSurfaceManager mSurfaceManager;
    static final Object INSTANCE_LOCK = new Object();
    private static com.google.common.util.concurrent.p<Void> sInitializeFuture = Futures.immediateFailedFuture(new IllegalStateException("CameraX is not initialized."));
    private static com.google.common.util.concurrent.p<Void> sShutdownFuture = Futures.immediateFuture(null);
    final CameraRepository mCameraRepository = new CameraRepository();
    private final Object mInitializeLock = new Object();
    private InternalInitState mInitState = InternalInitState.UNINITIALIZED;
    private com.google.common.util.concurrent.p<Void> mShutdownInternalFuture = Futures.immediateFuture(null);

    /* JADX INFO: renamed from: androidx.camera.core.CameraX$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$androidx$camera$core$CameraX$InternalInitState;

        static {
            int[] iArr = new int[InternalInitState.values().length];
            $SwitchMap$androidx$camera$core$CameraX$InternalInitState = iArr;
            try {
                iArr[InternalInitState.UNINITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$camera$core$CameraX$InternalInitState[InternalInitState.INITIALIZING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$camera$core$CameraX$InternalInitState[InternalInitState.INITIALIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$androidx$camera$core$CameraX$InternalInitState[InternalInitState.SHUTDOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private enum InternalInitState {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZED,
        SHUTDOWN
    }

    CameraX(CameraXConfig cameraXConfig) {
        this.mCameraXConfig = (CameraXConfig) t4.j.j(cameraXConfig);
        Executor cameraExecutor = cameraXConfig.getCameraExecutor(null);
        Handler schedulerHandler = cameraXConfig.getSchedulerHandler(null);
        this.mCameraExecutor = cameraExecutor == null ? new CameraExecutor() : cameraExecutor;
        if (schedulerHandler != null) {
            this.mSchedulerThread = null;
            this.mSchedulerHandler = schedulerHandler;
        } else {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.mSchedulerThread = handlerThread;
            handlerThread.start();
            this.mSchedulerHandler = p4.i.a(handlerThread.getLooper());
        }
    }

    public static /* synthetic */ Object a(CameraX cameraX, Context context, androidx.concurrent.futures.c.a aVar) {
        cameraX.initAndRetryRecursively(cameraX.mCameraExecutor, SystemClock.elapsedRealtime(), context, aVar);
        return "CameraX initInternal";
    }

    public static /* synthetic */ Object c(final CameraX cameraX, final androidx.concurrent.futures.c.a aVar) {
        synchronized (INSTANCE_LOCK) {
            sInitializeFuture.addListener(new Runnable() { // from class: androidx.camera.core.i
                @Override // java.lang.Runnable
                public final void run() {
                    Futures.propagate(this.f2157a.shutdownInternal(), aVar);
                }
            }, CameraXExecutors.directExecutor());
        }
        return "CameraX shutdown";
    }

    private static CameraX checkInitialized() {
        CameraX cameraXWaitInitialized = waitInitialized();
        t4.j.m(cameraXWaitInitialized.isInitializedInternal(), "Must call CameraX.initialize() first");
        return cameraXWaitInitialized;
    }

    public static void configureInstance(final CameraXConfig cameraXConfig) {
        synchronized (INSTANCE_LOCK) {
            configureInstanceLocked(new CameraXConfig.Provider() { // from class: androidx.camera.core.m
                @Override // androidx.camera.core.CameraXConfig.Provider
                public final CameraXConfig getCameraXConfig() {
                    return CameraX.j(cameraXConfig);
                }
            });
        }
    }

    private static void configureInstanceLocked(CameraXConfig.Provider provider) {
        t4.j.j(provider);
        t4.j.m(sConfigProvider == null, "CameraX has already been configured. To use a different configuration, shutdown() must be called.");
        sConfigProvider = provider;
        Integer num = (Integer) provider.getCameraXConfig().retrieveOption(CameraXConfig.OPTION_MIN_LOGGING_LEVEL, null);
        if (num != null) {
            Logger.setMinLogLevel(num.intValue());
        }
    }

    public static /* synthetic */ CameraXConfig d(CameraXConfig cameraXConfig) {
        return cameraXConfig;
    }

    public static /* synthetic */ Object e(final CameraX cameraX, final Context context, final androidx.concurrent.futures.c.a aVar) {
        synchronized (INSTANCE_LOCK) {
            Futures.addCallback(FutureChain.from(sShutdownFuture).transformAsync(new AsyncFunction() { // from class: androidx.camera.core.e
                @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
                public final com.google.common.util.concurrent.p apply(Object obj) {
                    return this.f2132a.initInternal(context);
                }
            }, CameraXExecutors.directExecutor()), new FutureCallback<Void>() { // from class: androidx.camera.core.CameraX.1
                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public void onFailure(Throwable th) {
                    Logger.w(CameraX.TAG, "CameraX initialize() failed", th);
                    synchronized (CameraX.INSTANCE_LOCK) {
                        try {
                            if (CameraX.sInstance == cameraX) {
                                CameraX.shutdownLocked();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    aVar.f(th);
                }

                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public void onSuccess(Void r6) {
                    aVar.c(null);
                }
            }, CameraXExecutors.directExecutor());
        }
        return "CameraX-initialize";
    }

    public static /* synthetic */ CameraX f(CameraX cameraX, Void r6) {
        return cameraX;
    }

    public static /* synthetic */ void g(final CameraX cameraX, Context context, final Executor executor, final androidx.concurrent.futures.c.a aVar, final long j6) {
        cameraX.getClass();
        try {
            Application applicationFromContext = getApplicationFromContext(context);
            cameraX.mAppContext = applicationFromContext;
            if (applicationFromContext == null) {
                cameraX.mAppContext = context.getApplicationContext();
            }
            CameraFactory.Provider cameraFactoryProvider = cameraX.mCameraXConfig.getCameraFactoryProvider(null);
            if (cameraFactoryProvider == null) {
                throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
            }
            cameraX.mCameraFactory = cameraFactoryProvider.newInstance(cameraX.mAppContext, CameraThreadConfig.create(cameraX.mCameraExecutor, cameraX.mSchedulerHandler), cameraX.mCameraXConfig.getAvailableCamerasLimiter(null));
            CameraDeviceSurfaceManager.Provider deviceSurfaceManagerProvider = cameraX.mCameraXConfig.getDeviceSurfaceManagerProvider(null);
            if (deviceSurfaceManagerProvider == null) {
                throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
            }
            cameraX.mSurfaceManager = deviceSurfaceManagerProvider.newInstance(cameraX.mAppContext, cameraX.mCameraFactory.getCameraManager(), cameraX.mCameraFactory.getAvailableCameraIds());
            UseCaseConfigFactory.Provider useCaseConfigFactoryProvider = cameraX.mCameraXConfig.getUseCaseConfigFactoryProvider(null);
            if (useCaseConfigFactoryProvider == null) {
                throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
            }
            cameraX.mDefaultConfigFactory = useCaseConfigFactoryProvider.newInstance(cameraX.mAppContext);
            if (executor instanceof CameraExecutor) {
                ((CameraExecutor) executor).init(cameraX.mCameraFactory);
            }
            cameraX.mCameraRepository.init(cameraX.mCameraFactory);
            if (DeviceQuirks.get(IncompleteCameraListQuirk.class) != null) {
                CameraValidator.validateCameras(cameraX.mAppContext, cameraX.mCameraRepository);
            }
            cameraX.setStateToInitialized();
            aVar.c(null);
        } catch (InitializationException | CameraValidator.CameraIdListIncorrectException | RuntimeException e7) {
            if (SystemClock.elapsedRealtime() - j6 < 2500) {
                Logger.w(TAG, "Retry init. Start time " + j6 + " current time " + SystemClock.elapsedRealtime(), e7);
                p4.i.b(cameraX.mSchedulerHandler, new Runnable() { // from class: androidx.camera.core.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        CameraX cameraX2 = this.f2137a;
                        cameraX2.initAndRetryRecursively(executor, j6, cameraX2.mAppContext, aVar);
                    }
                }, RETRY_TOKEN, RETRY_SLEEP_MILLIS);
                return;
            }
            cameraX.setStateToInitialized();
            if (e7 instanceof CameraValidator.CameraIdListIncorrectException) {
                Logger.e(TAG, "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                aVar.c(null);
            } else if (e7 instanceof InitializationException) {
                aVar.f(e7);
            } else {
                aVar.f(new InitializationException(e7));
            }
        }
    }

    private static Application getApplicationFromContext(Context context) {
        for (Context applicationContext = context.getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
            if (applicationContext instanceof Application) {
                return (Application) applicationContext;
            }
        }
        return null;
    }

    public static CameraInternal getCameraWithCameraSelector(CameraSelector cameraSelector) {
        return cameraSelector.select(checkInitialized().getCameraRepository().getCameras());
    }

    private static CameraXConfig.Provider getConfigProvider(Context context) {
        ComponentCallbacks2 applicationFromContext = getApplicationFromContext(context);
        if (applicationFromContext instanceof CameraXConfig.Provider) {
            return (CameraXConfig.Provider) applicationFromContext;
        }
        try {
            return (CameraXConfig.Provider) Class.forName(context.getApplicationContext().getResources().getString(R.string.androidx_camera_default_config_provider)).getDeclaredConstructor(null).newInstance(null);
        } catch (Resources.NotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e7) {
            Logger.e(TAG, "Failed to retrieve default CameraXConfig.Provider from resources", e7);
            return null;
        }
    }

    @Deprecated
    public static Context getContext() {
        return checkInitialized().mAppContext;
    }

    private static com.google.common.util.concurrent.p<CameraX> getInstance() {
        com.google.common.util.concurrent.p<CameraX> instanceLocked;
        synchronized (INSTANCE_LOCK) {
            instanceLocked = getInstanceLocked();
        }
        return instanceLocked;
    }

    private static com.google.common.util.concurrent.p<CameraX> getInstanceLocked() {
        final CameraX cameraX = sInstance;
        return cameraX == null ? Futures.immediateFailedFuture(new IllegalStateException("Must call CameraX.initialize() first")) : Futures.transform(sInitializeFuture, new q.a() { // from class: androidx.camera.core.l
            @Override // q.a
            public final Object apply(Object obj) {
                return CameraX.f(this.f2195a, (Void) obj);
            }
        }, CameraXExecutors.directExecutor());
    }

    public static com.google.common.util.concurrent.p<CameraX> getOrCreateInstance(Context context) {
        com.google.common.util.concurrent.p<CameraX> instanceLocked;
        t4.j.k(context, "Context must not be null.");
        synchronized (INSTANCE_LOCK) {
            boolean z6 = sConfigProvider != null;
            instanceLocked = getInstanceLocked();
            if (instanceLocked.isDone()) {
                try {
                    instanceLocked.get();
                } catch (InterruptedException e7) {
                    throw new RuntimeException("Unexpected thread interrupt. Should not be possible since future is already complete.", e7);
                } catch (ExecutionException unused) {
                    shutdownLocked();
                    instanceLocked = null;
                }
            }
            if (instanceLocked == null) {
                if (!z6) {
                    CameraXConfig.Provider configProvider = getConfigProvider(context);
                    if (configProvider == null) {
                        throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
                    }
                    configureInstanceLocked(configProvider);
                }
                initializeInstanceLocked(context);
                instanceLocked = getInstanceLocked();
            }
        }
        return instanceLocked;
    }

    public static /* synthetic */ void i(CameraX cameraX, androidx.concurrent.futures.c.a aVar) {
        if (cameraX.mSchedulerThread != null) {
            Executor executor = cameraX.mCameraExecutor;
            if (executor instanceof CameraExecutor) {
                ((CameraExecutor) executor).deinit();
            }
            cameraX.mSchedulerThread.quit();
            aVar.c(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initAndRetryRecursively(final Executor executor, final long j6, final Context context, final androidx.concurrent.futures.c.a<Void> aVar) {
        executor.execute(new Runnable() { // from class: androidx.camera.core.n
            @Override // java.lang.Runnable
            public final void run() {
                CameraX.g(this.f2202a, context, executor, aVar, j6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.common.util.concurrent.p<Void> initInternal(final Context context) {
        com.google.common.util.concurrent.p<Void> pVarA;
        synchronized (this.mInitializeLock) {
            t4.j.m(this.mInitState == InternalInitState.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.mInitState = InternalInitState.INITIALIZING;
            pVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0086c() { // from class: androidx.camera.core.j
                @Override // androidx.concurrent.futures.c.InterfaceC0086c
                public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                    return CameraX.a(this.f2183a, context, aVar);
                }
            });
        }
        return pVarA;
    }

    public static com.google.common.util.concurrent.p<Void> initialize(Context context, final CameraXConfig cameraXConfig) {
        com.google.common.util.concurrent.p<Void> pVar;
        synchronized (INSTANCE_LOCK) {
            t4.j.j(context);
            configureInstanceLocked(new CameraXConfig.Provider() { // from class: androidx.camera.core.c
                @Override // androidx.camera.core.CameraXConfig.Provider
                public final CameraXConfig getCameraXConfig() {
                    return CameraX.d(cameraXConfig);
                }
            });
            initializeInstanceLocked(context);
            pVar = sInitializeFuture;
        }
        return pVar;
    }

    private static void initializeInstanceLocked(final Context context) {
        t4.j.j(context);
        t4.j.m(sInstance == null, "CameraX already initialized.");
        t4.j.j(sConfigProvider);
        final CameraX cameraX = new CameraX(sConfigProvider.getCameraXConfig());
        sInstance = cameraX;
        sInitializeFuture = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0086c() { // from class: androidx.camera.core.g
            @Override // androidx.concurrent.futures.c.InterfaceC0086c
            public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                return CameraX.e(this.f2146a, context, aVar);
            }
        });
    }

    public static boolean isInitialized() {
        boolean z6;
        synchronized (INSTANCE_LOCK) {
            try {
                CameraX cameraX = sInstance;
                z6 = cameraX != null && cameraX.isInitializedInternal();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    private boolean isInitializedInternal() {
        boolean z6;
        synchronized (this.mInitializeLock) {
            z6 = this.mInitState == InternalInitState.INITIALIZED;
        }
        return z6;
    }

    public static /* synthetic */ CameraXConfig j(CameraXConfig cameraXConfig) {
        return cameraXConfig;
    }

    public static /* synthetic */ Object l(final CameraX cameraX, final androidx.concurrent.futures.c.a aVar) {
        cameraX.mCameraRepository.deinit().addListener(new Runnable() { // from class: androidx.camera.core.h
            @Override // java.lang.Runnable
            public final void run() {
                CameraX.i(this.f2151a, aVar);
            }
        }, cameraX.mCameraExecutor);
        return "CameraX shutdownInternal";
    }

    private void setStateToInitialized() {
        synchronized (this.mInitializeLock) {
            this.mInitState = InternalInitState.INITIALIZED;
        }
    }

    public static com.google.common.util.concurrent.p<Void> shutdown() {
        com.google.common.util.concurrent.p<Void> pVarShutdownLocked;
        synchronized (INSTANCE_LOCK) {
            sConfigProvider = null;
            Logger.resetMinLogLevel();
            pVarShutdownLocked = shutdownLocked();
        }
        return pVarShutdownLocked;
    }

    private com.google.common.util.concurrent.p<Void> shutdownInternal() {
        synchronized (this.mInitializeLock) {
            try {
                this.mSchedulerHandler.removeCallbacksAndMessages(RETRY_TOKEN);
                int i6 = AnonymousClass2.$SwitchMap$androidx$camera$core$CameraX$InternalInitState[this.mInitState.ordinal()];
                if (i6 == 1) {
                    this.mInitState = InternalInitState.SHUTDOWN;
                    return Futures.immediateFuture(null);
                }
                if (i6 == 2) {
                    throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
                }
                if (i6 == 3) {
                    this.mInitState = InternalInitState.SHUTDOWN;
                    this.mShutdownInternalFuture = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0086c() { // from class: androidx.camera.core.k
                        @Override // androidx.concurrent.futures.c.InterfaceC0086c
                        public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                            return CameraX.l(this.f2190a, aVar);
                        }
                    });
                }
                return this.mShutdownInternalFuture;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static com.google.common.util.concurrent.p<Void> shutdownLocked() {
        final CameraX cameraX = sInstance;
        if (cameraX == null) {
            return sShutdownFuture;
        }
        sInstance = null;
        com.google.common.util.concurrent.p<Void> pVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0086c() { // from class: androidx.camera.core.d
            @Override // androidx.concurrent.futures.c.InterfaceC0086c
            public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                return CameraX.c(this.f2129a, aVar);
            }
        });
        sShutdownFuture = pVarA;
        return pVarA;
    }

    private static CameraX waitInitialized() {
        try {
            return (CameraX) getInstance().get(WAIT_INITIALIZED_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e7) {
            throw new IllegalStateException(e7);
        }
    }

    public CameraDeviceSurfaceManager getCameraDeviceSurfaceManager() {
        CameraDeviceSurfaceManager cameraDeviceSurfaceManager = this.mSurfaceManager;
        if (cameraDeviceSurfaceManager != null) {
            return cameraDeviceSurfaceManager;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public CameraFactory getCameraFactory() {
        CameraFactory cameraFactory = this.mCameraFactory;
        if (cameraFactory != null) {
            return cameraFactory;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public CameraRepository getCameraRepository() {
        return this.mCameraRepository;
    }

    public UseCaseConfigFactory getDefaultConfigFactory() {
        UseCaseConfigFactory useCaseConfigFactory = this.mDefaultConfigFactory;
        if (useCaseConfigFactory != null) {
            return useCaseConfigFactory;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }
}
