package androidx.camera.lifecycle;

import android.content.Context;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraEffect;
import androidx.camera.core.CameraFilter;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraInfoUnavailableException;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraX;
import androidx.camera.core.CameraXConfig;
import androidx.camera.core.ConcurrentCamera;
import androidx.camera.core.ExperimentalCameraInfo;
import androidx.camera.core.LayoutSettings;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCase;
import androidx.camera.core.UseCaseGroup;
import androidx.camera.core.ViewPort;
import androidx.camera.core.concurrent.CameraCoordinator;
import androidx.camera.core.impl.CameraConfig;
import androidx.camera.core.impl.CameraConfigProvider;
import androidx.camera.core.impl.CameraConfigs;
import androidx.camera.core.impl.CameraDeviceSurfaceManager;
import androidx.camera.core.impl.CameraInfoInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.ExtendedCameraConfigProviderStore;
import androidx.camera.core.impl.RestrictedCameraInfo;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.ContextUtil;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.FutureChain;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.lifecycle.e0;
import com.google.common.util.concurrent.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x4.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 m2\u00020\u0001:\u0001mB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\fH\u0007¢\u0006\u0004\b\"\u0010#J7\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u00152\u0016\u0010'\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040&\"\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b)\u0010*J'\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b)\u0010-J\u001f\u0010)\u001a\u0002012\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0.H\u0007¢\u0006\u0004\b)\u00102Jk\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u0006\u00103\u001a\u00020\u00152\b\u00104\u001a\u0004\u0018\u00010\u00152\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\b\u00109\u001a\u0004\u0018\u0001082\u000e\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0.2\u0016\u0010'\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040&\"\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b>\u0010\bJ'\u0010?\u001a\u00020\u00122\u0016\u0010'\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040&\"\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0012H\u0017¢\u0006\u0004\bA\u0010\u0003J\u0017\u0010B\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00170.H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u001e\u0010N\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bN\u0010OR$\u0010Q\u001a\u0010\u0012\f\u0012\n P*\u0004\u0018\u00010!0!0\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR\u0014\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010U\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010W\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR \u0010\\\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020[0Y8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R$\u0010_\u001a\u00020^2\u0006\u0010_\u001a\u00020^8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR0\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00170.2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00170.8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\be\u0010E\"\u0004\bf\u0010gR\u001d\u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170.0.8G¢\u0006\u0006\u001a\u0004\bi\u0010ER\u0011\u0010k\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\bk\u0010l¨\u0006n"}, d2 = {"Landroidx/camera/lifecycle/ProcessCameraProvider;", "Landroidx/camera/lifecycle/LifecycleCameraProvider;", "<init>", "()V", "Landroidx/camera/core/UseCase;", "useCase", "", "isVideoCapture", "(Landroidx/camera/core/UseCase;)Z", "isPreview", "Landroid/content/Context;", "context", "Lcom/google/common/util/concurrent/p;", "Landroidx/camera/core/CameraX;", "getOrCreateCameraXInstance", "(Landroid/content/Context;)Lcom/google/common/util/concurrent/p;", "Landroidx/camera/core/CameraXConfig;", "cameraXConfig", "", "configureInstanceInternal", "(Landroidx/camera/core/CameraXConfig;)V", "Landroidx/camera/core/CameraSelector;", "cameraSelector", "Landroidx/camera/core/CameraInfo;", "cameraInfo", "Landroidx/camera/core/impl/CameraConfig;", "getCameraConfig", "(Landroidx/camera/core/CameraSelector;Landroidx/camera/core/CameraInfo;)Landroidx/camera/core/impl/CameraConfig;", "cameraX", "setCameraX", "(Landroidx/camera/core/CameraX;)V", "setContext", "(Landroid/content/Context;)V", "Ljava/lang/Void;", "shutdownAsync", "()Lcom/google/common/util/concurrent/p;", "Landroidx/lifecycle/e0;", "lifecycleOwner", "", "useCases", "Landroidx/camera/core/Camera;", "bindToLifecycle", "(Landroidx/lifecycle/e0;Landroidx/camera/core/CameraSelector;[Landroidx/camera/core/UseCase;)Landroidx/camera/core/Camera;", "Landroidx/camera/core/UseCaseGroup;", "useCaseGroup", "(Landroidx/lifecycle/e0;Landroidx/camera/core/CameraSelector;Landroidx/camera/core/UseCaseGroup;)Landroidx/camera/core/Camera;", "", "Landroidx/camera/core/ConcurrentCamera$SingleCameraConfig;", "singleCameraConfigs", "Landroidx/camera/core/ConcurrentCamera;", "(Ljava/util/List;)Landroidx/camera/core/ConcurrentCamera;", "primaryCameraSelector", "secondaryCameraSelector", "Landroidx/camera/core/LayoutSettings;", "primaryLayoutSettings", "secondaryLayoutSettings", "Landroidx/camera/core/ViewPort;", "viewPort", "Landroidx/camera/core/CameraEffect;", "effects", "bindToLifecycle$camera_lifecycle_release", "(Landroidx/lifecycle/e0;Landroidx/camera/core/CameraSelector;Landroidx/camera/core/CameraSelector;Landroidx/camera/core/LayoutSettings;Landroidx/camera/core/LayoutSettings;Landroidx/camera/core/ViewPort;Ljava/util/List;[Landroidx/camera/core/UseCase;)Landroidx/camera/core/Camera;", "isBound", "unbind", "([Landroidx/camera/core/UseCase;)V", "unbindAll", "hasCamera", "(Landroidx/camera/core/CameraSelector;)Z", "getAvailableCameraInfos", "()Ljava/util/List;", "getCameraInfo", "(Landroidx/camera/core/CameraSelector;)Landroidx/camera/core/CameraInfo;", "", "mLock", "Ljava/lang/Object;", "Landroidx/camera/core/CameraXConfig$Provider;", "mCameraXConfigProvider", "Landroidx/camera/core/CameraXConfig$Provider;", "mCameraXInitializeFuture", "Lcom/google/common/util/concurrent/p;", "kotlin.jvm.PlatformType", "mCameraXShutdownFuture", "Landroidx/camera/lifecycle/LifecycleCameraRepository;", "mLifecycleCameraRepository", "Landroidx/camera/lifecycle/LifecycleCameraRepository;", "mCameraX", "Landroidx/camera/core/CameraX;", "mContext", "Landroid/content/Context;", "", "Landroidx/camera/core/internal/CameraUseCaseAdapter$CameraId;", "Landroidx/camera/core/impl/RestrictedCameraInfo;", "mCameraInfoMap", "Ljava/util/Map;", "", "cameraOperatingMode", "getCameraOperatingMode", "()I", "setCameraOperatingMode", "(I)V", "cameraInfos", "getActiveConcurrentCameraInfos", "setActiveConcurrentCameraInfos", "(Ljava/util/List;)V", "activeConcurrentCameraInfos", "getAvailableConcurrentCameraInfos", "availableConcurrentCameraInfos", "isConcurrentCameraModeOn", "()Z", "Companion", "camera-lifecycle_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProcessCameraProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessCameraProvider.kt\nandroidx/camera/lifecycle/ProcessCameraProvider\n+ 2 Trace.kt\nandroidx/tracing/TraceKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,995:1\n27#2,5:996\n27#2,3:1001\n31#2:1006\n27#2,3:1007\n31#2:1016\n27#2,3:1017\n31#2:1022\n27#2,5:1023\n27#2,5:1028\n27#2,5:1033\n27#2,5:1038\n27#2,5:1043\n27#2,5:1048\n27#2,5:1053\n37#3,2:1004\n37#3,2:1010\n37#3,2:1012\n37#3,2:1014\n1855#4,2:1020\n*S KotlinDebug\n*F\n+ 1 ProcessCameraProvider.kt\nandroidx/camera/lifecycle/ProcessCameraProvider\n*L\n204#1:996,5\n244#1:1001,3\n244#1:1006\n327#1:1007,3\n327#1:1016\n557#1:1017,3\n557#1:1022\n665#1:1023,5\n679#1:1028,5\n687#1:1033,5\n711#1:1038,5\n736#1:1043,5\n761#1:1048,5\n830#1:1053,5\n261#1:1004,2\n388#1:1010,2\n453#1:1012,2\n467#1:1014,2\n589#1:1020,2\n*E\n"})
public final class ProcessCameraProvider implements LifecycleCameraProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final ProcessCameraProvider sAppInstance = new ProcessCameraProvider();

    @NotNull
    private final Map<CameraUseCaseAdapter.CameraId, RestrictedCameraInfo> mCameraInfoMap;

    @Nullable
    private CameraX mCameraX;

    @Nullable
    private CameraXConfig.Provider mCameraXConfigProvider;

    @Nullable
    private p<CameraX> mCameraXInitializeFuture;

    @NotNull
    private p<Void> mCameraXShutdownFuture;

    @Nullable
    private Context mContext;

    @NotNull
    private final LifecycleCameraRepository mLifecycleCameraRepository;

    @NotNull
    private final Object mLock = new Object();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/camera/lifecycle/ProcessCameraProvider$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/google/common/util/concurrent/p;", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "getInstance", "(Landroid/content/Context;)Lcom/google/common/util/concurrent/p;", "Landroidx/camera/core/CameraXConfig;", "cameraXConfig", "", "configureInstance", "(Landroidx/camera/core/CameraXConfig;)V", "sAppInstance", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "camera-lifecycle_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nProcessCameraProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessCameraProvider.kt\nandroidx/camera/lifecycle/ProcessCameraProvider$Companion\n+ 2 Trace.kt\nandroidx/tracing/TraceKt\n*L\n1#1,995:1\n27#2,5:996\n*S KotlinDebug\n*F\n+ 1 ProcessCameraProvider.kt\nandroidx/camera/lifecycle/ProcessCameraProvider$Companion\n*L\n992#1:996,5\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ProcessCameraProvider getInstance$lambda$0(Function1 function1, Object obj) {
            Intrinsics.checkNotNullParameter(function1, "$tmp0");
            return (ProcessCameraProvider) function1.invoke(obj);
        }

        @ExperimentalCameraProviderConfiguration
        @JvmStatic
        public final void configureInstance(@NotNull CameraXConfig cameraXConfig) {
            Intrinsics.checkNotNullParameter(cameraXConfig, "cameraXConfig");
            x9.a.b("CX:configureInstance");
            try {
                ProcessCameraProvider.sAppInstance.configureInstanceInternal(cameraXConfig);
                Unit unit = Unit.INSTANCE;
            } finally {
                x9.a.d();
            }
        }

        @JvmStatic
        @NotNull
        public final p<ProcessCameraProvider> getInstance(@NotNull final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            j.j(context);
            p orCreateCameraXInstance = ProcessCameraProvider.sAppInstance.getOrCreateCameraXInstance(context);
            final Function1<CameraX, ProcessCameraProvider> function1 = new Function1<CameraX, ProcessCameraProvider>() { // from class: androidx.camera.lifecycle.ProcessCameraProvider$Companion$getInstance$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final ProcessCameraProvider invoke(CameraX cameraX) {
                    ProcessCameraProvider processCameraProvider = ProcessCameraProvider.sAppInstance;
                    Intrinsics.checkNotNullExpressionValue(cameraX, "cameraX");
                    processCameraProvider.setCameraX(cameraX);
                    ProcessCameraProvider processCameraProvider2 = ProcessCameraProvider.sAppInstance;
                    Context applicationContext = ContextUtil.getApplicationContext(context);
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(context)");
                    processCameraProvider2.setContext(applicationContext);
                    return ProcessCameraProvider.sAppInstance;
                }
            };
            p<ProcessCameraProvider> pVarTransform = Futures.transform(orCreateCameraXInstance, new q.a() { // from class: androidx.camera.lifecycle.d
                @Override // q.a
                public final Object apply(Object obj) {
                    return ProcessCameraProvider.Companion.getInstance$lambda$0(function1, obj);
                }
            }, CameraXExecutors.directExecutor());
            Intrinsics.checkNotNullExpressionValue(pVarTransform, "context: Context): Liste…tExecutor()\n            )");
            return pVarTransform;
        }

        private Companion() {
        }
    }

    private ProcessCameraProvider() {
        p<Void> pVarImmediateFuture = Futures.immediateFuture(null);
        Intrinsics.checkNotNullExpressionValue(pVarImmediateFuture, "immediateFuture<Void>(null)");
        this.mCameraXShutdownFuture = pVarImmediateFuture;
        this.mLifecycleCameraRepository = new LifecycleCameraRepository();
        this.mCameraInfoMap = new HashMap();
    }

    @ExperimentalCameraProviderConfiguration
    @JvmStatic
    public static final void configureInstance(@NotNull CameraXConfig cameraXConfig) {
        INSTANCE.configureInstance(cameraXConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void configureInstanceInternal(final CameraXConfig cameraXConfig) {
        x9.a.b("CX:configureInstanceInternal");
        try {
            synchronized (this.mLock) {
                j.j(cameraXConfig);
                j.m(this.mCameraXConfigProvider == null, "CameraX has already been configured. To use a different configuration, shutdown() must be called.");
                this.mCameraXConfigProvider = new CameraXConfig.Provider() { // from class: androidx.camera.lifecycle.ProcessCameraProvider$configureInstanceInternal$1$1$1
                    @Override // androidx.camera.core.CameraXConfig.Provider
                    @NotNull
                    public final CameraXConfig getCameraXConfig() {
                        return cameraXConfig;
                    }
                };
                Unit unit = Unit.INSTANCE;
            }
            x9.a.d();
        } catch (Throwable th) {
            x9.a.d();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CameraInfo> getActiveConcurrentCameraInfos() {
        CameraX cameraX = this.mCameraX;
        if (cameraX == null) {
            return new ArrayList();
        }
        Intrinsics.checkNotNull(cameraX);
        List<CameraInfo> activeConcurrentCameraInfos = cameraX.getCameraFactory().getCameraCoordinator().getActiveConcurrentCameraInfos();
        Intrinsics.checkNotNullExpressionValue(activeConcurrentCameraInfos, "mCameraX!!.cameraFactory…tiveConcurrentCameraInfos");
        return activeConcurrentCameraInfos;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CameraConfig getCameraConfig(CameraSelector cameraSelector, CameraInfo cameraInfo) {
        CameraConfig cameraConfig = null;
        for (CameraFilter cameraFilter : cameraSelector.getCameraFilterSet()) {
            Intrinsics.checkNotNullExpressionValue(cameraFilter, "cameraSelector.cameraFilterSet");
            CameraFilter cameraFilter2 = cameraFilter;
            if (!Intrinsics.areEqual(cameraFilter2.getIdentifier(), CameraFilter.DEFAULT_ID)) {
                CameraConfigProvider configProvider = ExtendedCameraConfigProviderStore.getConfigProvider(cameraFilter2.getIdentifier());
                Context context = this.mContext;
                Intrinsics.checkNotNull(context);
                CameraConfig config = configProvider.getConfig(cameraInfo, context);
                if (config == null) {
                    continue;
                } else {
                    if (cameraConfig != null) {
                        throw new IllegalArgumentException("Cannot apply multiple extended camera configs at the same time.");
                    }
                    cameraConfig = config;
                }
            }
        }
        return cameraConfig == null ? CameraConfigs.defaultConfig() : cameraConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCameraOperatingMode() {
        CameraX cameraX = this.mCameraX;
        if (cameraX == null) {
            return 0;
        }
        Intrinsics.checkNotNull(cameraX);
        return cameraX.getCameraFactory().getCameraCoordinator().getCameraOperatingMode();
    }

    @JvmStatic
    @NotNull
    public static final p<ProcessCameraProvider> getInstance(@NotNull Context context) {
        return INSTANCE.getInstance(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p<CameraX> getOrCreateCameraXInstance(Context context) {
        synchronized (this.mLock) {
            p<CameraX> pVar = this.mCameraXInitializeFuture;
            if (pVar != null) {
                Intrinsics.checkNotNull(pVar, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<androidx.camera.core.CameraX>");
                return pVar;
            }
            final CameraX cameraX = new CameraX(context, this.mCameraXConfigProvider);
            p<CameraX> pVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0082c() { // from class: androidx.camera.lifecycle.a
                @Override // androidx.concurrent.futures.c.InterfaceC0082c
                public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                    return ProcessCameraProvider.getOrCreateCameraXInstance$lambda$18$lambda$17(this.f2493a, cameraX, aVar);
                }
            });
            this.mCameraXInitializeFuture = pVarA;
            Intrinsics.checkNotNull(pVarA, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<androidx.camera.core.CameraX>");
            return pVarA;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getOrCreateCameraXInstance$lambda$18$lambda$17(ProcessCameraProvider processCameraProvider, final CameraX cameraX, final androidx.concurrent.futures.c.a aVar) {
        Intrinsics.checkNotNullParameter(processCameraProvider, "this$0");
        Intrinsics.checkNotNullParameter(cameraX, "$cameraX");
        Intrinsics.checkNotNullParameter(aVar, "completer");
        synchronized (processCameraProvider.mLock) {
            FutureChain futureChainFrom = FutureChain.from(processCameraProvider.mCameraXShutdownFuture);
            final Function1<Void, p<Void>> function1 = new Function1<Void, p<Void>>() { // from class: androidx.camera.lifecycle.ProcessCameraProvider$getOrCreateCameraXInstance$1$1$1$future$1
                {
                    super(1);
                }

                @NotNull
                public final p<Void> invoke(@Nullable Void r6) {
                    return cameraX.getInitializeFuture();
                }
            };
            FutureChain futureChainTransformAsync = futureChainFrom.transformAsync(new AsyncFunction() { // from class: androidx.camera.lifecycle.c
                @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
                public final p apply(Object obj) {
                    return ProcessCameraProvider.getOrCreateCameraXInstance$lambda$18$lambda$17$lambda$16$lambda$15(function1, obj);
                }
            }, CameraXExecutors.directExecutor());
            Intrinsics.checkNotNullExpressionValue(futureChainTransformAsync, "cameraX = CameraX(contex…                        )");
            Futures.addCallback(futureChainTransformAsync, new FutureCallback<Void>() { // from class: androidx.camera.lifecycle.ProcessCameraProvider$getOrCreateCameraXInstance$1$1$1$1
                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public void onFailure(@NotNull Throwable t5) {
                    Intrinsics.checkNotNullParameter(t5, "t");
                    aVar.f(t5);
                }

                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public void onSuccess(@Nullable Void result) {
                    aVar.c(cameraX);
                }
            }, CameraXExecutors.directExecutor());
            Unit unit = Unit.INSTANCE;
        }
        return "ProcessCameraProvider-initializeCameraX";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p getOrCreateCameraXInstance$lambda$18$lambda$17$lambda$16$lambda$15(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return (p) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPreview(UseCase useCase) {
        return useCase instanceof Preview;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isVideoCapture(UseCase useCase) {
        return useCase.getCurrentConfig().containsOption(UseCaseConfig.OPTION_CAPTURE_TYPE) && useCase.getCurrentConfig().getCaptureType() == UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setActiveConcurrentCameraInfos(List<? extends CameraInfo> list) {
        CameraX cameraX = this.mCameraX;
        if (cameraX == null) {
            return;
        }
        Intrinsics.checkNotNull(cameraX);
        cameraX.getCameraFactory().getCameraCoordinator().setActiveConcurrentCameraInfos(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCameraOperatingMode(int i6) {
        CameraX cameraX = this.mCameraX;
        if (cameraX == null) {
            return;
        }
        Intrinsics.checkNotNull(cameraX);
        cameraX.getCameraFactory().getCameraCoordinator().setCameraOperatingMode(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCameraX(CameraX cameraX) {
        this.mCameraX = cameraX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setContext(Context context) {
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shutdownAsync$lambda$0(ProcessCameraProvider processCameraProvider) {
        Intrinsics.checkNotNullParameter(processCameraProvider, "this$0");
        processCameraProvider.unbindAll();
        processCameraProvider.mLifecycleCameraRepository.clear();
    }

    @NotNull
    public final Camera bindToLifecycle(@NotNull e0 lifecycleOwner, @NotNull CameraSelector cameraSelector, @NotNull UseCase... useCases) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        x9.a.b("CX:bindToLifecycle");
        try {
            if (getCameraOperatingMode() == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
            }
            setCameraOperatingMode(1);
            LayoutSettings layoutSettings = LayoutSettings.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(layoutSettings, "DEFAULT");
            Intrinsics.checkNotNullExpressionValue(layoutSettings, "DEFAULT");
            Camera cameraBindToLifecycle$camera_lifecycle_release = bindToLifecycle$camera_lifecycle_release(lifecycleOwner, cameraSelector, null, layoutSettings, layoutSettings, null, CollectionsKt.emptyList(), (UseCase[]) Arrays.copyOf(useCases, useCases.length));
            x9.a.d();
            return cameraBindToLifecycle$camera_lifecycle_release;
        } catch (Throwable th) {
            x9.a.d();
            throw th;
        }
    }

    @NotNull
    public final Camera bindToLifecycle$camera_lifecycle_release(@NotNull e0 lifecycleOwner, @NotNull CameraSelector primaryCameraSelector, @Nullable CameraSelector secondaryCameraSelector, @NotNull LayoutSettings primaryLayoutSettings, @NotNull LayoutSettings secondaryLayoutSettings, @Nullable ViewPort viewPort, @NotNull List<? extends CameraEffect> effects, @NotNull UseCase... useCases) {
        CameraInternal cameraInternal;
        RestrictedCameraInfo restrictedCameraInfo;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(primaryCameraSelector, "primaryCameraSelector");
        Intrinsics.checkNotNullParameter(primaryLayoutSettings, "primaryLayoutSettings");
        Intrinsics.checkNotNullParameter(secondaryLayoutSettings, "secondaryLayoutSettings");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        x9.a.b("CX:bindToLifecycle-internal");
        try {
            Threads.checkMainThread();
            CameraX cameraX = this.mCameraX;
            Intrinsics.checkNotNull(cameraX);
            CameraInternal cameraInternalSelect = primaryCameraSelector.select(cameraX.getCameraRepository().getCameras());
            Intrinsics.checkNotNullExpressionValue(cameraInternalSelect, "primaryCameraSelector.se…cameraRepository.cameras)");
            cameraInternalSelect.setPrimary(true);
            CameraInfo cameraInfo = getCameraInfo(primaryCameraSelector);
            Intrinsics.checkNotNull(cameraInfo, "null cannot be cast to non-null type androidx.camera.core.impl.RestrictedCameraInfo");
            RestrictedCameraInfo restrictedCameraInfo2 = (RestrictedCameraInfo) cameraInfo;
            if (secondaryCameraSelector != null) {
                CameraX cameraX2 = this.mCameraX;
                Intrinsics.checkNotNull(cameraX2);
                CameraInternal cameraInternalSelect2 = secondaryCameraSelector.select(cameraX2.getCameraRepository().getCameras());
                cameraInternalSelect2.setPrimary(false);
                CameraInfo cameraInfo2 = getCameraInfo(secondaryCameraSelector);
                Intrinsics.checkNotNull(cameraInfo2, "null cannot be cast to non-null type androidx.camera.core.impl.RestrictedCameraInfo");
                cameraInternal = cameraInternalSelect2;
                restrictedCameraInfo = (RestrictedCameraInfo) cameraInfo2;
            } else {
                cameraInternal = null;
                restrictedCameraInfo = null;
            }
            LifecycleCamera lifecycleCamera = this.mLifecycleCameraRepository.getLifecycleCamera(lifecycleOwner, CameraUseCaseAdapter.generateCameraId(restrictedCameraInfo2, restrictedCameraInfo));
            Collection<LifecycleCamera> lifecycleCameras = this.mLifecycleCameraRepository.getLifecycleCameras();
            for (UseCase useCase : ArraysKt.filterNotNull(useCases)) {
                for (LifecycleCamera lifecycleCamera2 : lifecycleCameras) {
                    Intrinsics.checkNotNullExpressionValue(lifecycleCamera2, "lifecycleCameras");
                    LifecycleCamera lifecycleCamera3 = lifecycleCamera2;
                    if (lifecycleCamera3.isBound(useCase) && !Intrinsics.areEqual(lifecycleCamera3, lifecycleCamera)) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str = String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{useCase}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                        throw new IllegalStateException(str);
                    }
                }
            }
            if (lifecycleCamera == null) {
                LifecycleCameraRepository lifecycleCameraRepository = this.mLifecycleCameraRepository;
                CameraX cameraX3 = this.mCameraX;
                Intrinsics.checkNotNull(cameraX3);
                CameraCoordinator cameraCoordinator = cameraX3.getCameraFactory().getCameraCoordinator();
                CameraX cameraX4 = this.mCameraX;
                Intrinsics.checkNotNull(cameraX4);
                CameraDeviceSurfaceManager cameraDeviceSurfaceManager = cameraX4.getCameraDeviceSurfaceManager();
                CameraX cameraX5 = this.mCameraX;
                Intrinsics.checkNotNull(cameraX5);
                lifecycleCamera = lifecycleCameraRepository.createLifecycleCamera(lifecycleOwner, new CameraUseCaseAdapter(cameraInternalSelect, cameraInternal, restrictedCameraInfo2, restrictedCameraInfo, primaryLayoutSettings, secondaryLayoutSettings, cameraCoordinator, cameraDeviceSurfaceManager, cameraX5.getDefaultConfigFactory()));
            }
            if (useCases.length == 0) {
                Intrinsics.checkNotNull(lifecycleCamera);
            } else {
                LifecycleCameraRepository lifecycleCameraRepository2 = this.mLifecycleCameraRepository;
                Intrinsics.checkNotNull(lifecycleCamera);
                List listListOf = CollectionsKt.listOf(Arrays.copyOf(useCases, useCases.length));
                CameraX cameraX6 = this.mCameraX;
                Intrinsics.checkNotNull(cameraX6);
                LifecycleCamera lifecycleCamera4 = lifecycleCamera;
                lifecycleCameraRepository2.bindToLifecycleCamera(lifecycleCamera4, viewPort, effects, listListOf, cameraX6.getCameraFactory().getCameraCoordinator());
                lifecycleCamera = lifecycleCamera4;
            }
            x9.a.d();
            return lifecycleCamera;
        } catch (Throwable th) {
            x9.a.d();
            throw th;
        }
    }

    @Override // androidx.camera.core.CameraProvider
    @NotNull
    public List<CameraInfo> getAvailableCameraInfos() {
        x9.a.b("CX:getAvailableCameraInfos");
        try {
            ArrayList arrayList = new ArrayList();
            CameraX cameraX = this.mCameraX;
            Intrinsics.checkNotNull(cameraX);
            LinkedHashSet<CameraInternal> cameras = cameraX.getCameraRepository().getCameras();
            Intrinsics.checkNotNullExpressionValue(cameras, "mCameraX!!.cameraRepository.cameras");
            Iterator<CameraInternal> it = cameras.iterator();
            while (it.hasNext()) {
                CameraInfo cameraInfo = it.next().getCameraInfo();
                Intrinsics.checkNotNullExpressionValue(cameraInfo, "camera.cameraInfo");
                arrayList.add(cameraInfo);
            }
            x9.a.d();
            return arrayList;
        } catch (Throwable th) {
            x9.a.d();
            throw th;
        }
    }

    @NotNull
    public final List<List<CameraInfo>> getAvailableConcurrentCameraInfos() {
        x9.a.b("CX:getAvailableConcurrentCameraInfos");
        try {
            Objects.requireNonNull(this.mCameraX);
            CameraX cameraX = this.mCameraX;
            Intrinsics.checkNotNull(cameraX);
            Objects.requireNonNull(cameraX.getCameraFactory().getCameraCoordinator());
            CameraX cameraX2 = this.mCameraX;
            Intrinsics.checkNotNull(cameraX2);
            List<List<CameraSelector>> concurrentCameraSelectors = cameraX2.getCameraFactory().getCameraCoordinator().getConcurrentCameraSelectors();
            Intrinsics.checkNotNullExpressionValue(concurrentCameraSelectors, "mCameraX!!.cameraFactory…concurrentCameraSelectors");
            ArrayList arrayList = new ArrayList();
            for (List<CameraSelector> list : concurrentCameraSelectors) {
                ArrayList arrayList2 = new ArrayList();
                for (CameraSelector cameraSelector : list) {
                    try {
                        Intrinsics.checkNotNullExpressionValue(cameraSelector, "cameraSelector");
                        arrayList2.add(getCameraInfo(cameraSelector));
                    } catch (IllegalArgumentException unused) {
                    }
                }
                arrayList.add(arrayList2);
            }
            return arrayList;
        } finally {
            x9.a.d();
        }
    }

    @Override // androidx.camera.core.CameraProvider
    @ExperimentalCameraInfo
    @NotNull
    public CameraInfo getCameraInfo(@NotNull CameraSelector cameraSelector) {
        Object restrictedCameraInfo;
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        x9.a.b("CX:getCameraInfo");
        try {
            CameraX cameraX = this.mCameraX;
            Intrinsics.checkNotNull(cameraX);
            CameraInfoInternal cameraInfoInternal = cameraSelector.select(cameraX.getCameraRepository().getCameras()).getCameraInfoInternal();
            Intrinsics.checkNotNullExpressionValue(cameraInfoInternal, "cameraSelector.select(mC…meras).cameraInfoInternal");
            CameraConfig cameraConfig = getCameraConfig(cameraSelector, cameraInfoInternal);
            CameraUseCaseAdapter.CameraId cameraIdCreate = CameraUseCaseAdapter.CameraId.create(cameraInfoInternal.getCameraId(), cameraConfig.getCompatibilityId());
            Intrinsics.checkNotNullExpressionValue(cameraIdCreate, "create(\n                …ilityId\n                )");
            synchronized (this.mLock) {
                try {
                    restrictedCameraInfo = this.mCameraInfoMap.get(cameraIdCreate);
                    if (restrictedCameraInfo == null) {
                        restrictedCameraInfo = new RestrictedCameraInfo(cameraInfoInternal, cameraConfig);
                        this.mCameraInfoMap.put(cameraIdCreate, restrictedCameraInfo);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
            RestrictedCameraInfo restrictedCameraInfo2 = (RestrictedCameraInfo) restrictedCameraInfo;
            x9.a.d();
            return restrictedCameraInfo2;
        } catch (Throwable th2) {
            x9.a.d();
            throw th2;
        }
    }

    @Override // androidx.camera.core.CameraProvider
    public boolean hasCamera(@NotNull CameraSelector cameraSelector) throws CameraInfoUnavailableException {
        boolean z5;
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        x9.a.b("CX:hasCamera");
        try {
            CameraX cameraX = this.mCameraX;
            Intrinsics.checkNotNull(cameraX);
            cameraSelector.select(cameraX.getCameraRepository().getCameras());
            z5 = true;
        } catch (IllegalArgumentException unused) {
            z5 = false;
        } finally {
            x9.a.d();
        }
        return z5;
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraProvider
    public boolean isBound(@NotNull UseCase useCase) {
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        for (LifecycleCamera lifecycleCamera : this.mLifecycleCameraRepository.getLifecycleCameras()) {
            Intrinsics.checkNotNullExpressionValue(lifecycleCamera, "mLifecycleCameraRepository.lifecycleCameras");
            if (lifecycleCamera.isBound(useCase)) {
                return true;
            }
        }
        return false;
    }

    public final boolean isConcurrentCameraModeOn() {
        return getCameraOperatingMode() == 2;
    }

    @NotNull
    public final p<Void> shutdownAsync() {
        p<Void> pVarImmediateFuture;
        Threads.runOnMainSync(new Runnable() { // from class: androidx.camera.lifecycle.b
            @Override // java.lang.Runnable
            public final void run() {
                ProcessCameraProvider.shutdownAsync$lambda$0(this.f2495a);
            }
        });
        CameraX cameraX = this.mCameraX;
        if (cameraX != null) {
            Intrinsics.checkNotNull(cameraX);
            cameraX.getCameraFactory().getCameraCoordinator().shutdown();
        }
        CameraX cameraX2 = this.mCameraX;
        if (cameraX2 != null) {
            Intrinsics.checkNotNull(cameraX2);
            pVarImmediateFuture = cameraX2.shutdown();
        } else {
            pVarImmediateFuture = Futures.immediateFuture(null);
        }
        Intrinsics.checkNotNullExpressionValue(pVarImmediateFuture, "if (mCameraX != null) mC…mediateFuture<Void>(null)");
        synchronized (this.mLock) {
            this.mCameraXConfigProvider = null;
            this.mCameraXInitializeFuture = null;
            this.mCameraXShutdownFuture = pVarImmediateFuture;
            this.mCameraInfoMap.clear();
            Unit unit = Unit.INSTANCE;
        }
        this.mCameraX = null;
        this.mContext = null;
        return pVarImmediateFuture;
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraProvider
    public void unbind(@NotNull UseCase... useCases) {
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        x9.a.b("CX:unbind");
        try {
            Threads.checkMainThread();
            if (getCameraOperatingMode() == 2) {
                throw new UnsupportedOperationException("Unbind usecase is not supported in concurrent camera mode, call unbindAll() first.");
            }
            this.mLifecycleCameraRepository.unbind(CollectionsKt.listOf(Arrays.copyOf(useCases, useCases.length)));
            Unit unit = Unit.INSTANCE;
            x9.a.d();
        } catch (Throwable th) {
            x9.a.d();
            throw th;
        }
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraProvider
    public void unbindAll() {
        x9.a.b("CX:unbindAll");
        try {
            Threads.checkMainThread();
            setCameraOperatingMode(0);
            this.mLifecycleCameraRepository.unbindAll();
            Unit unit = Unit.INSTANCE;
        } finally {
            x9.a.d();
        }
    }

    @NotNull
    public final Camera bindToLifecycle(@NotNull e0 lifecycleOwner, @NotNull CameraSelector cameraSelector, @NotNull UseCaseGroup useCaseGroup) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        Intrinsics.checkNotNullParameter(useCaseGroup, "useCaseGroup");
        x9.a.b("CX:bindToLifecycle-UseCaseGroup");
        try {
            if (getCameraOperatingMode() != 2) {
                setCameraOperatingMode(1);
                LayoutSettings layoutSettings = LayoutSettings.DEFAULT;
                Intrinsics.checkNotNullExpressionValue(layoutSettings, "DEFAULT");
                Intrinsics.checkNotNullExpressionValue(layoutSettings, "DEFAULT");
                ViewPort viewPort = useCaseGroup.getViewPort();
                List<CameraEffect> effects = useCaseGroup.getEffects();
                Intrinsics.checkNotNullExpressionValue(effects, "useCaseGroup.effects");
                List<UseCase> useCases = useCaseGroup.getUseCases();
                Intrinsics.checkNotNullExpressionValue(useCases, "useCaseGroup.useCases");
                UseCase[] useCaseArr = (UseCase[]) useCases.toArray(new UseCase[0]);
                Camera cameraBindToLifecycle$camera_lifecycle_release = bindToLifecycle$camera_lifecycle_release(lifecycleOwner, cameraSelector, null, layoutSettings, layoutSettings, viewPort, effects, (UseCase[]) Arrays.copyOf(useCaseArr, useCaseArr.length));
                x9.a.d();
                return cameraBindToLifecycle$camera_lifecycle_release;
            }
            throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first.");
        } catch (Throwable th) {
            x9.a.d();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x01fa A[Catch: all -> 0x0309, TryCatch #1 {all -> 0x0309, blocks: (B:3:0x000f, B:5:0x0016, B:7:0x001c, B:10:0x0057, B:12:0x005d, B:14:0x006b, B:16:0x0081, B:18:0x0097, B:19:0x00c2, B:21:0x00c8, B:22:0x00dd, B:24:0x00e3, B:26:0x00f8, B:27:0x00fc, B:28:0x010d, B:66:0x02da, B:29:0x0135, B:30:0x013c, B:31:0x013d, B:32:0x0142, B:33:0x0143, B:35:0x0157, B:37:0x015d, B:38:0x0162, B:39:0x017a, B:41:0x018c, B:44:0x0197, B:45:0x019e, B:46:0x019f, B:48:0x01b8, B:50:0x01c6, B:53:0x01f1, B:59:0x0209, B:65:0x02d7, B:55:0x01fa, B:57:0x0200, B:61:0x026c, B:62:0x0270, B:64:0x0276, B:69:0x02e3, B:70:0x02ea, B:71:0x02eb, B:72:0x02f0, B:73:0x02f1, B:74:0x02f8, B:75:0x02f9, B:76:0x0300, B:77:0x0301, B:78:0x0308), top: B:84:0x000f, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0200 A[Catch: all -> 0x0309, TryCatch #1 {all -> 0x0309, blocks: (B:3:0x000f, B:5:0x0016, B:7:0x001c, B:10:0x0057, B:12:0x005d, B:14:0x006b, B:16:0x0081, B:18:0x0097, B:19:0x00c2, B:21:0x00c8, B:22:0x00dd, B:24:0x00e3, B:26:0x00f8, B:27:0x00fc, B:28:0x010d, B:66:0x02da, B:29:0x0135, B:30:0x013c, B:31:0x013d, B:32:0x0142, B:33:0x0143, B:35:0x0157, B:37:0x015d, B:38:0x0162, B:39:0x017a, B:41:0x018c, B:44:0x0197, B:45:0x019e, B:46:0x019f, B:48:0x01b8, B:50:0x01c6, B:53:0x01f1, B:59:0x0209, B:65:0x02d7, B:55:0x01fa, B:57:0x0200, B:61:0x026c, B:62:0x0270, B:64:0x0276, B:69:0x02e3, B:70:0x02ea, B:71:0x02eb, B:72:0x02f0, B:73:0x02f1, B:74:0x02f8, B:75:0x02f9, B:76:0x0300, B:77:0x0301, B:78:0x0308), top: B:84:0x000f, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0276 A[Catch: all -> 0x0309, LOOP:2: B:62:0x0270->B:64:0x0276, LOOP_END, TryCatch #1 {all -> 0x0309, blocks: (B:3:0x000f, B:5:0x0016, B:7:0x001c, B:10:0x0057, B:12:0x005d, B:14:0x006b, B:16:0x0081, B:18:0x0097, B:19:0x00c2, B:21:0x00c8, B:22:0x00dd, B:24:0x00e3, B:26:0x00f8, B:27:0x00fc, B:28:0x010d, B:66:0x02da, B:29:0x0135, B:30:0x013c, B:31:0x013d, B:32:0x0142, B:33:0x0143, B:35:0x0157, B:37:0x015d, B:38:0x0162, B:39:0x017a, B:41:0x018c, B:44:0x0197, B:45:0x019e, B:46:0x019f, B:48:0x01b8, B:50:0x01c6, B:53:0x01f1, B:59:0x0209, B:65:0x02d7, B:55:0x01fa, B:57:0x0200, B:61:0x026c, B:62:0x0270, B:64:0x0276, B:69:0x02e3, B:70:0x02ea, B:71:0x02eb, B:72:0x02f0, B:73:0x02f1, B:74:0x02f8, B:75:0x02f9, B:76:0x0300, B:77:0x0301, B:78:0x0308), top: B:84:0x000f, inners: #0 }] */
    @NotNull
    public final ConcurrentCamera bindToLifecycle(@NotNull List<ConcurrentCamera.SingleCameraConfig> singleCameraConfigs) {
        Intrinsics.checkNotNullParameter(singleCameraConfigs, "singleCameraConfigs");
        x9.a.b("CX:bindToLifecycle-Concurrent");
        try {
            if (singleCameraConfigs.size() >= 2) {
                if (singleCameraConfigs.size() <= 2) {
                    ConcurrentCamera.SingleCameraConfig singleCameraConfig = singleCameraConfigs.get(0);
                    Intrinsics.checkNotNull(singleCameraConfig);
                    ConcurrentCamera.SingleCameraConfig singleCameraConfig2 = singleCameraConfig;
                    ConcurrentCamera.SingleCameraConfig singleCameraConfig3 = singleCameraConfigs.get(1);
                    Intrinsics.checkNotNull(singleCameraConfig3);
                    ConcurrentCamera.SingleCameraConfig singleCameraConfig4 = singleCameraConfig3;
                    ArrayList arrayList = new ArrayList();
                    if (Intrinsics.areEqual(singleCameraConfig2.getCameraSelector().getLensFacing(), singleCameraConfig4.getCameraSelector().getLensFacing())) {
                        if (getCameraOperatingMode() != 2) {
                            if (Intrinsics.areEqual(singleCameraConfig2.getLifecycleOwner(), singleCameraConfig4.getLifecycleOwner()) && Intrinsics.areEqual(singleCameraConfig2.getUseCaseGroup().getViewPort(), singleCameraConfig4.getUseCaseGroup().getViewPort()) && Intrinsics.areEqual(singleCameraConfig2.getUseCaseGroup().getEffects(), singleCameraConfig4.getUseCaseGroup().getEffects())) {
                                e0 lifecycleOwner = singleCameraConfig2.getLifecycleOwner();
                                Intrinsics.checkNotNullExpressionValue(lifecycleOwner, "firstCameraConfig.lifecycleOwner");
                                CameraSelector cameraSelector = singleCameraConfig2.getCameraSelector();
                                Intrinsics.checkNotNullExpressionValue(cameraSelector, "firstCameraConfig.cameraSelector");
                                ViewPort viewPort = singleCameraConfig2.getUseCaseGroup().getViewPort();
                                List<CameraEffect> effects = singleCameraConfig2.getUseCaseGroup().getEffects();
                                Intrinsics.checkNotNullExpressionValue(effects, "firstCameraConfig.useCaseGroup.effects");
                                ArrayList arrayList2 = new ArrayList();
                                for (ConcurrentCamera.SingleCameraConfig singleCameraConfig5 : singleCameraConfigs) {
                                    Intrinsics.checkNotNull(singleCameraConfig5);
                                    for (UseCase useCase : singleCameraConfig5.getUseCaseGroup().getUseCases()) {
                                        Intrinsics.checkNotNullExpressionValue(useCase, "config!!.useCaseGroup.useCases");
                                        UseCase useCase2 = useCase;
                                        String physicalCameraId = singleCameraConfig5.getCameraSelector().getPhysicalCameraId();
                                        if (physicalCameraId != null) {
                                            useCase2.setPhysicalCameraId(physicalCameraId);
                                        }
                                    }
                                    List<UseCase> useCases = singleCameraConfig5.getUseCaseGroup().getUseCases();
                                    Intrinsics.checkNotNullExpressionValue(useCases, "config.useCaseGroup.useCases");
                                    arrayList2.addAll(useCases);
                                }
                                setCameraOperatingMode(1);
                                LayoutSettings layoutSettings = LayoutSettings.DEFAULT;
                                Intrinsics.checkNotNullExpressionValue(layoutSettings, "DEFAULT");
                                Intrinsics.checkNotNullExpressionValue(layoutSettings, "DEFAULT");
                                UseCase[] useCaseArr = (UseCase[]) arrayList2.toArray(new UseCase[0]);
                                arrayList.add(bindToLifecycle$camera_lifecycle_release(lifecycleOwner, cameraSelector, null, layoutSettings, layoutSettings, viewPort, effects, (UseCase[]) Arrays.copyOf(useCaseArr, useCaseArr.length)));
                            } else {
                                throw new IllegalArgumentException("Two camera configs need to have the same lifecycle owner, view port and effects.");
                            }
                        } else {
                            throw new UnsupportedOperationException("Camera is already running, call unbindAll() before binding more cameras.");
                        }
                    } else {
                        Context context = this.mContext;
                        Intrinsics.checkNotNull(context);
                        if (context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent")) {
                            if (getCameraOperatingMode() != 1) {
                                ArrayList arrayList3 = new ArrayList();
                                try {
                                    CameraSelector cameraSelector2 = singleCameraConfig2.getCameraSelector();
                                    Intrinsics.checkNotNullExpressionValue(cameraSelector2, "firstCameraConfig.cameraSelector");
                                    CameraInfo cameraInfo = getCameraInfo(cameraSelector2);
                                    CameraSelector cameraSelector3 = singleCameraConfig4.getCameraSelector();
                                    Intrinsics.checkNotNullExpressionValue(cameraSelector3, "secondCameraConfig.cameraSelector");
                                    CameraInfo cameraInfo2 = getCameraInfo(cameraSelector3);
                                    arrayList3.add(cameraInfo);
                                    arrayList3.add(cameraInfo2);
                                    if (!getActiveConcurrentCameraInfos().isEmpty() && !Intrinsics.areEqual(arrayList3, getActiveConcurrentCameraInfos())) {
                                        throw new UnsupportedOperationException("Cameras are already running, call unbindAll() before binding more cameras.");
                                    }
                                    setCameraOperatingMode(2);
                                    if (Objects.equals(singleCameraConfig2.getUseCaseGroup().getUseCases(), singleCameraConfig4.getUseCaseGroup().getUseCases()) && singleCameraConfig2.getUseCaseGroup().getUseCases().size() == 2) {
                                        UseCase useCase3 = singleCameraConfig2.getUseCaseGroup().getUseCases().get(0);
                                        UseCase useCase4 = singleCameraConfig2.getUseCaseGroup().getUseCases().get(1);
                                        Intrinsics.checkNotNullExpressionValue(useCase3, "useCase0");
                                        if (!isVideoCapture(useCase3)) {
                                            if (isPreview(useCase3)) {
                                                Intrinsics.checkNotNullExpressionValue(useCase4, "useCase1");
                                                if (isVideoCapture(useCase4)) {
                                                    e0 lifecycleOwner2 = singleCameraConfig2.getLifecycleOwner();
                                                    Intrinsics.checkNotNullExpressionValue(lifecycleOwner2, "firstCameraConfig.lifecycleOwner");
                                                    CameraSelector cameraSelector4 = singleCameraConfig2.getCameraSelector();
                                                    Intrinsics.checkNotNullExpressionValue(cameraSelector4, "firstCameraConfig.cameraSelector");
                                                    CameraSelector cameraSelector5 = singleCameraConfig4.getCameraSelector();
                                                    LayoutSettings layoutSettings2 = singleCameraConfig2.getLayoutSettings();
                                                    Intrinsics.checkNotNullExpressionValue(layoutSettings2, "firstCameraConfig.layoutSettings");
                                                    LayoutSettings layoutSettings3 = singleCameraConfig4.getLayoutSettings();
                                                    Intrinsics.checkNotNullExpressionValue(layoutSettings3, "secondCameraConfig.layoutSettings");
                                                    ViewPort viewPort2 = singleCameraConfig2.getUseCaseGroup().getViewPort();
                                                    List<CameraEffect> effects2 = singleCameraConfig2.getUseCaseGroup().getEffects();
                                                    Intrinsics.checkNotNullExpressionValue(effects2, "firstCameraConfig.useCaseGroup.effects");
                                                    List<UseCase> useCases2 = singleCameraConfig2.getUseCaseGroup().getUseCases();
                                                    Intrinsics.checkNotNullExpressionValue(useCases2, "firstCameraConfig.useCaseGroup.useCases");
                                                    UseCase[] useCaseArr2 = (UseCase[]) useCases2.toArray(new UseCase[0]);
                                                    arrayList.add(bindToLifecycle$camera_lifecycle_release(lifecycleOwner2, cameraSelector4, cameraSelector5, layoutSettings2, layoutSettings3, viewPort2, effects2, (UseCase[]) Arrays.copyOf(useCaseArr2, useCaseArr2.length)));
                                                }
                                            }
                                            for (ConcurrentCamera.SingleCameraConfig singleCameraConfig6 : singleCameraConfigs) {
                                                Intrinsics.checkNotNull(singleCameraConfig6);
                                                e0 lifecycleOwner3 = singleCameraConfig6.getLifecycleOwner();
                                                Intrinsics.checkNotNullExpressionValue(lifecycleOwner3, "config!!.lifecycleOwner");
                                                CameraSelector cameraSelector6 = singleCameraConfig6.getCameraSelector();
                                                Intrinsics.checkNotNullExpressionValue(cameraSelector6, "config.cameraSelector");
                                                LayoutSettings layoutSettings4 = LayoutSettings.DEFAULT;
                                                Intrinsics.checkNotNullExpressionValue(layoutSettings4, "DEFAULT");
                                                Intrinsics.checkNotNullExpressionValue(layoutSettings4, "DEFAULT");
                                                ViewPort viewPort3 = singleCameraConfig6.getUseCaseGroup().getViewPort();
                                                List<CameraEffect> effects3 = singleCameraConfig6.getUseCaseGroup().getEffects();
                                                Intrinsics.checkNotNullExpressionValue(effects3, "config.useCaseGroup.effects");
                                                List<UseCase> useCases3 = singleCameraConfig6.getUseCaseGroup().getUseCases();
                                                Intrinsics.checkNotNullExpressionValue(useCases3, "config.useCaseGroup.useCases");
                                                UseCase[] useCaseArr3 = (UseCase[]) useCases3.toArray(new UseCase[0]);
                                                arrayList.add(bindToLifecycle$camera_lifecycle_release(lifecycleOwner3, cameraSelector6, null, layoutSettings4, layoutSettings4, viewPort3, effects3, (UseCase[]) Arrays.copyOf(useCaseArr3, useCaseArr3.length)));
                                            }
                                        } else {
                                            Intrinsics.checkNotNullExpressionValue(useCase4, "useCase1");
                                            if (!isPreview(useCase4)) {
                                                if (isPreview(useCase3)) {
                                                    Intrinsics.checkNotNullExpressionValue(useCase4, "useCase1");
                                                    if (isVideoCapture(useCase4)) {
                                                    }
                                                }
                                                while (r13.hasNext()) {
                                                    Intrinsics.checkNotNull(singleCameraConfig6);
                                                    e0 lifecycleOwner4 = singleCameraConfig6.getLifecycleOwner();
                                                    Intrinsics.checkNotNullExpressionValue(lifecycleOwner4, "config!!.lifecycleOwner");
                                                    CameraSelector cameraSelector7 = singleCameraConfig6.getCameraSelector();
                                                    Intrinsics.checkNotNullExpressionValue(cameraSelector7, "config.cameraSelector");
                                                    LayoutSettings layoutSettings5 = LayoutSettings.DEFAULT;
                                                    Intrinsics.checkNotNullExpressionValue(layoutSettings5, "DEFAULT");
                                                    Intrinsics.checkNotNullExpressionValue(layoutSettings5, "DEFAULT");
                                                    ViewPort viewPort4 = singleCameraConfig6.getUseCaseGroup().getViewPort();
                                                    List<CameraEffect> effects4 = singleCameraConfig6.getUseCaseGroup().getEffects();
                                                    Intrinsics.checkNotNullExpressionValue(effects4, "config.useCaseGroup.effects");
                                                    List<UseCase> useCases4 = singleCameraConfig6.getUseCaseGroup().getUseCases();
                                                    Intrinsics.checkNotNullExpressionValue(useCases4, "config.useCaseGroup.useCases");
                                                    UseCase[] useCaseArr4 = (UseCase[]) useCases4.toArray(new UseCase[0]);
                                                    arrayList.add(bindToLifecycle$camera_lifecycle_release(lifecycleOwner4, cameraSelector7, null, layoutSettings5, layoutSettings5, viewPort4, effects4, (UseCase[]) Arrays.copyOf(useCaseArr4, useCaseArr4.length)));
                                                }
                                            }
                                            e0 lifecycleOwner5 = singleCameraConfig2.getLifecycleOwner();
                                            Intrinsics.checkNotNullExpressionValue(lifecycleOwner5, "firstCameraConfig.lifecycleOwner");
                                            CameraSelector cameraSelector8 = singleCameraConfig2.getCameraSelector();
                                            Intrinsics.checkNotNullExpressionValue(cameraSelector8, "firstCameraConfig.cameraSelector");
                                            CameraSelector cameraSelector9 = singleCameraConfig4.getCameraSelector();
                                            LayoutSettings layoutSettings6 = singleCameraConfig2.getLayoutSettings();
                                            Intrinsics.checkNotNullExpressionValue(layoutSettings6, "firstCameraConfig.layoutSettings");
                                            LayoutSettings layoutSettings7 = singleCameraConfig4.getLayoutSettings();
                                            Intrinsics.checkNotNullExpressionValue(layoutSettings7, "secondCameraConfig.layoutSettings");
                                            ViewPort viewPort5 = singleCameraConfig2.getUseCaseGroup().getViewPort();
                                            List<CameraEffect> effects5 = singleCameraConfig2.getUseCaseGroup().getEffects();
                                            Intrinsics.checkNotNullExpressionValue(effects5, "firstCameraConfig.useCaseGroup.effects");
                                            List<UseCase> useCases5 = singleCameraConfig2.getUseCaseGroup().getUseCases();
                                            Intrinsics.checkNotNullExpressionValue(useCases5, "firstCameraConfig.useCaseGroup.useCases");
                                            UseCase[] useCaseArr5 = (UseCase[]) useCases5.toArray(new UseCase[0]);
                                            arrayList.add(bindToLifecycle$camera_lifecycle_release(lifecycleOwner5, cameraSelector8, cameraSelector9, layoutSettings6, layoutSettings7, viewPort5, effects5, (UseCase[]) Arrays.copyOf(useCaseArr5, useCaseArr5.length)));
                                        }
                                    } else {
                                        while (r13.hasNext()) {
                                            Intrinsics.checkNotNull(singleCameraConfig6);
                                            e0 lifecycleOwner6 = singleCameraConfig6.getLifecycleOwner();
                                            Intrinsics.checkNotNullExpressionValue(lifecycleOwner6, "config!!.lifecycleOwner");
                                            CameraSelector cameraSelector10 = singleCameraConfig6.getCameraSelector();
                                            Intrinsics.checkNotNullExpressionValue(cameraSelector10, "config.cameraSelector");
                                            LayoutSettings layoutSettings8 = LayoutSettings.DEFAULT;
                                            Intrinsics.checkNotNullExpressionValue(layoutSettings8, "DEFAULT");
                                            Intrinsics.checkNotNullExpressionValue(layoutSettings8, "DEFAULT");
                                            ViewPort viewPort6 = singleCameraConfig6.getUseCaseGroup().getViewPort();
                                            List<CameraEffect> effects6 = singleCameraConfig6.getUseCaseGroup().getEffects();
                                            Intrinsics.checkNotNullExpressionValue(effects6, "config.useCaseGroup.effects");
                                            List<UseCase> useCases6 = singleCameraConfig6.getUseCaseGroup().getUseCases();
                                            Intrinsics.checkNotNullExpressionValue(useCases6, "config.useCaseGroup.useCases");
                                            UseCase[] useCaseArr6 = (UseCase[]) useCases6.toArray(new UseCase[0]);
                                            arrayList.add(bindToLifecycle$camera_lifecycle_release(lifecycleOwner6, cameraSelector10, null, layoutSettings8, layoutSettings8, viewPort6, effects6, (UseCase[]) Arrays.copyOf(useCaseArr6, useCaseArr6.length)));
                                        }
                                    }
                                    setActiveConcurrentCameraInfos(arrayList3);
                                } catch (IllegalArgumentException unused) {
                                    throw new IllegalArgumentException("Invalid camera selectors in camera configs.");
                                }
                            } else {
                                throw new UnsupportedOperationException("Camera is already running, call unbindAll() before binding more cameras.");
                            }
                        } else {
                            throw new UnsupportedOperationException("Concurrent camera is not supported on the device.");
                        }
                    }
                    ConcurrentCamera concurrentCamera = new ConcurrentCamera(arrayList);
                    x9.a.d();
                    return concurrentCamera;
                }
                throw new IllegalArgumentException("Concurrent camera is only supporting two cameras at maximum.");
            }
            throw new IllegalArgumentException("Concurrent camera needs two camera configs.");
        } catch (Throwable th) {
            x9.a.d();
            throw th;
        }
    }
}
