package gk0;

import a0.d1;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.util.SizeF;
import android.view.Surface;
import androidx.camera.camera2.interop.Camera2CameraInfo;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Preview;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.UseCase;
import androidx.camera.core.UseCaseGroup;
import androidx.camera.core.ViewPort;
import androidx.camera.core.ZoomState;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.data.storage.StorageUtil;
import com.venuenext.vncoredata.utils.Utils;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00042\u00020\u00042\u00020\u00042\u00020\u00042\u00020\u0004B=\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010%\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u0002H\u0016¢\u0006\u0004\b-\u0010.JH\u00107\u001a\u00020\u001e2\u0006\u00100\u001a\u00020/2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2!\u00106\u001a\u001d\u0012\u0013\u0012\u00110#¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(5\u0012\u0004\u0012\u00020\u001e02H\u0017¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u001eH\u0017¢\u0006\u0004\b9\u0010:J#\u0010<\u001a\u00020,2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001e02H\u0017¢\u0006\u0004\b<\u0010=J\u001d\u0010?\u001a\u00020,2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000b0>H\u0007¢\u0006\u0004\b?\u0010@J#\u0010B\u001a\u00020\u001e2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u001e02H\u0017¢\u0006\u0004\bB\u0010CJ\u001f\u0010D\u001a\u00020\u001e2\u000e\b\u0002\u0010;\u001a\b\u0012\u0004\u0012\u00020A0>H\u0007¢\u0006\u0004\bD\u0010EJ#\u0010F\u001a\u00020\u001e2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u001e02H\u0017¢\u0006\u0004\bF\u0010CJ\u001f\u0010G\u001a\u00020\u001e2\u000e\b\u0002\u0010;\u001a\b\u0012\u0004\u0012\u00020A0>H\u0007¢\u0006\u0004\bG\u0010EJ\u0017\u0010J\u001a\u00020,2\u0006\u0010I\u001a\u00020HH\u0007¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020\u001e2\u0006\u0010L\u001a\u00020'H\u0017¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\u001e2\u0006\u0010P\u001a\u00020OH\u0017¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020,H\u0017¢\u0006\u0004\bS\u0010TR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010YR\u0014\u0010\\\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\"\u0010a\u001a\u0010\u0012\f\u0012\n ^*\u0004\u0018\u00010\u00070\u00070]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001c\u0010e\u001a\n ^*\u0004\u0018\u00010b0b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001c\u0010k\u001a\b\u0012\u0004\u0012\u00020,0f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010hR0\u0010o\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0lj\u0002`m0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010hR\u001e\u0010r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030p0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010hR\u001e\u0010t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030p0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010hR\u0018\u0010x\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010|\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001c\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001c\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001c\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001b\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010P\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0019\u0010\u0094\u0001\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001¨\u0006\u0095\u0001"}, d2 = {"Lgk0/t;", "Ldk0/t;", "Lcom/snap/camerakit/ImageProcessor;", "Lfk0/b;", Utils.Str.EMPTY_STRING, "Landroid/content/Context;", "context", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Ljava/util/concurrent/ExecutorService;", "executorService", "Ljava/io/File;", "videoOutputDirectory", "Lkotlin/Function0;", "Landroid/os/Looper;", "mainLooperProvider", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/e0;Ljava/util/concurrent/ExecutorService;Ljava/io/File;Lkotlin/jvm/functions/Function0;)V", "Landroidx/camera/core/CameraSelector;", "cameraSelector", "Lgk0/y;", "previewRequest", "Landroidx/camera/core/Preview$SurfaceProvider;", "H", "(Landroidx/camera/core/CameraSelector;Lgk0/y;)Landroidx/camera/core/Preview$SurfaceProvider;", "Lcom/snap/camerakit/ImageProcessor$Input;", "input", Utils.Str.EMPTY_STRING, "Lcom/snap/camerakit/ImageProcessor$Input$d;", "options", Utils.Str.EMPTY_STRING, "j0", "(Lcom/snap/camerakit/ImageProcessor$Input;Ljava/util/Set;)V", Utils.Str.EMPTY_STRING, "rotationDegrees", Utils.Str.EMPTY_STRING, "facingFront", "Q", "(IZ)I", Utils.Str.EMPTY_STRING, "fov", "D", "(F)F", "processor", "Ljava/io/Closeable;", "E", "(Lcom/snap/camerakit/ImageProcessor;)Ljava/io/Closeable;", "Lfk0/b$a;", "configuration", "inputOptions", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "succeeded", "callback", "c", "(Lfk0/b$a;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V", "U", "()V", "onAvailable", "e0", "(Lkotlin/jvm/functions/Function1;)Ljava/io/Closeable;", "Lcom/snap/camerakit/common/Consumer;", "d0", "(Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "Landroid/graphics/Bitmap;", "W", "(Lkotlin/jvm/functions/Function1;)V", "V", "(Lcom/snap/camerakit/common/Consumer;)V", "Z", "Y", "Landroidx/camera/core/FocusMeteringAction;", "focusMeteringAction", "O", "(Landroidx/camera/core/FocusMeteringAction;)Ljava/io/Closeable;", "factor", "m0", "(F)V", "Lfk0/a;", "flashConfiguration", "l0", "(Lfk0/a;)V", "M", "()Ljava/io/Closeable;", "a", "Ljava/util/concurrent/ExecutorService;", "b", "Ljava/io/File;", "Lkotlin/jvm/functions/Function0;", "d", "Landroid/content/Context;", "applicationContext", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "e", "Ljava/lang/ref/WeakReference;", "lifecycleOwnerWeakRef", "Ljava/util/concurrent/Executor;", "f", "Ljava/util/concurrent/Executor;", "mainExecutor", "Ljava/util/concurrent/atomic/AtomicReference;", "g", "Ljava/util/concurrent/atomic/AtomicReference;", "lastImageProcessor", "h", "imageProcessorInputConnection", "Lkotlin/Pair;", "Lcom/snap/camerakit/support/camerax/InputWithOptions;", "i", "connectedImageProcessorInput", "Ljava/util/concurrent/Future;", "j", "waitingForImageProcessorTask", "k", "userOperationTask", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "l", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "cameraProvider", "Landroidx/camera/core/Preview;", "m", "Landroidx/camera/core/Preview;", "preview", "Lgk0/x;", "n", "Lgk0/x;", "previewOutput", "Landroidx/camera/core/ImageCapture;", "o", "Landroidx/camera/core/ImageCapture;", "imageCapture", "Landroidx/camera/core/Camera;", "p", "Landroidx/camera/core/Camera;", "camera", "Landroidx/camera/core/ZoomState;", "q", "Landroidx/camera/core/ZoomState;", "zoomState", "r", "Lgk0/y;", "activePreviewRequest", "s", "Lfk0/a;", "t", "Landroidx/camera/core/FocusMeteringAction;", "previousFocusAction", "camera-kit-support-camerax_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@Instrumented
@SourceDebugExtension({"SMAP\nCameraXImageProcessorSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraXImageProcessorSource.kt\ncom/snap/camerakit/support/camerax/CameraXImageProcessorSource\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,757:1\n37#2,2:758\n1#3:760\n*S KotlinDebug\n*F\n+ 1 CameraXImageProcessorSource.kt\ncom/snap/camerakit/support/camerax/CameraXImageProcessorSource\n*L\n293#1:758,2\n*E\n"})
public final class t implements dk0.t<ImageProcessor>, fk0.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ExecutorService executorService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final File videoOutputDirectory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Function0<Looper> mainLooperProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Context applicationContext;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final WeakReference<e0> lifecycleOwnerWeakRef;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Executor mainExecutor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final AtomicReference<ImageProcessor> lastImageProcessor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private AtomicReference<Closeable> imageProcessorInputConnection;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final AtomicReference<Pair<ImageProcessor.Input, Set<ImageProcessor.Input.d>>> connectedImageProcessorInput;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final AtomicReference<Future<?>> waitingForImageProcessorTask;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final AtomicReference<Future<?>> userOperationTask;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private ProcessCameraProvider cameraProvider;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    private Preview preview;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    private PreviewOutput previewOutput;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    private ImageCapture imageCapture;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    private Camera camera;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    private ZoomState zoomState;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    private PreviewRequest activePreviewRequest;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    private fk0.a flashConfiguration;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    private FocusMeteringAction previousFocusAction;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/os/Looper;", "kotlin.jvm.PlatformType", "f", "()Landroid/os/Looper;"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function0<Looper> {
        public static final a l = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Looper invoke() {
            Looper mainLooper = Looper.getMainLooper();
            Intrinsics.checkNotNullExpressionValue(mainLooper, "getMainLooper()");
            return mainLooper;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/camera/core/ZoomState;", "kotlin.jvm.PlatformType", "it", Utils.Str.EMPTY_STRING, "a", "(Landroidx/camera/core/ZoomState;)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function1<ZoomState, Unit> {
        b() {
            super(1);
        }

        public final void a(ZoomState zoomState) {
            t.this.zoomState = zoomState;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ZoomState zoomState) {
            a(zoomState);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"gk0/t$c", "Landroidx/camera/core/ImageCapture$OnImageCapturedCallback;", "Landroidx/camera/core/ImageProxy;", StorageUtil.StorageKeyNames.IMAGE, Utils.Str.EMPTY_STRING, "onCaptureSuccess", "(Landroidx/camera/core/ImageProxy;)V", "camera-kit-support-camerax_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class c extends ImageCapture.OnImageCapturedCallback {
        final /* synthetic */ Closeable a;
        final /* synthetic */ t b;
        final /* synthetic */ Consumer<Bitmap> c;

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/snap/camerakit/ImageProcessor;", "processor", Utils.Str.EMPTY_STRING, "a", "(Lcom/snap/camerakit/ImageProcessor;)V"}, k = 3, mv = {1, 8, 0})
        static final class a extends Lambda implements Function1<ImageProcessor, Unit> {
            final /* synthetic */ t l;
            final /* synthetic */ ImageProxy p;
            final /* synthetic */ Consumer<Bitmap> q;

            /* JADX INFO: renamed from: gk0.t$c$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0000j\u0002`\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlin/Pair;", "Lcom/snap/camerakit/ImageProcessor$Input;", Utils.Str.EMPTY_STRING, "Lcom/snap/camerakit/ImageProcessor$Input$d;", "Lcom/snap/camerakit/support/camerax/InputWithOptions;", "<name for destructuring parameter 0>", Utils.Str.EMPTY_STRING, "a", "(Lkotlin/Pair;)V"}, k = 3, mv = {1, 8, 0})
            @SourceDebugExtension({"SMAP\nCameraXImageProcessorSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraXImageProcessorSource.kt\ncom/snap/camerakit/support/camerax/CameraXImageProcessorSource$takePhoto$2$1$onCaptureSuccess$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,757:1\n1#2:758\n*E\n"})
            static final class C0024a extends Lambda implements Function1<Pair<? extends ImageProcessor.Input, ? extends Set<? extends ImageProcessor.Input.d>>, Unit> {
                final /* synthetic */ ImageProxy l;
                final /* synthetic */ ImageProcessor p;
                final /* synthetic */ Consumer<Bitmap> q;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0024a(ImageProxy imageProxy, ImageProcessor imageProcessor, Consumer<Bitmap> consumer) {
                    super(1);
                    this.l = imageProxy;
                    this.p = imageProcessor;
                    this.q = consumer;
                }

                public final void a(@NotNull Pair<? extends ImageProcessor.Input, ? extends Set<? extends ImageProcessor.Input.d>> pair) {
                    Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
                    ImageProcessor.Input inputComponent1 = pair.component1();
                    Set<? extends ImageProcessor.Input.d> setComponent2 = pair.component2();
                    ImageProxy imageProxy = this.l;
                    try {
                        Bitmap bitmap = imageProxy.toBitmap();
                        AutoCloseableKt.closeFinally(imageProxy, null);
                        Intrinsics.checkNotNullExpressionValue(bitmap, "image.use { it.toBitmap() }");
                        Bitmap bitmapH = dk0.b.h(this.p, inputComponent1, bitmap, 0, 0L, (TimeUnit) null, setComponent2.contains(ImageProcessor.Input.d.b.a), setComponent2.contains(ImageProcessor.Input.d.c.a), true, 28, (Object) null);
                        if (bitmapH != bitmap) {
                            bitmap.recycle();
                        }
                        if (bitmapH != null) {
                            this.q.accept(bitmapH);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AutoCloseableKt.closeFinally(imageProxy, th);
                            throw th2;
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends ImageProcessor.Input, ? extends Set<? extends ImageProcessor.Input.d>> pair) {
                    a(pair);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(t tVar, ImageProxy imageProxy, Consumer<Bitmap> consumer) {
                super(1);
                this.l = tVar;
                this.p = imageProxy;
                this.q = consumer;
            }

            public final void a(@NotNull ImageProcessor processor) {
                Intrinsics.checkNotNullParameter(processor, "processor");
                fk0.d.a(this.l.connectedImageProcessorInput, new C0024a(this.p, processor, this.q));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ImageProcessor imageProcessor) {
                a(imageProcessor);
                return Unit.INSTANCE;
            }
        }

        c(Closeable closeable, t tVar, Consumer<Bitmap> consumer) {
            this.a = closeable;
            this.b = tVar;
            this.c = consumer;
        }

        public void onCaptureSuccess(@NotNull ImageProxy image) throws IOException {
            Intrinsics.checkNotNullParameter(image, "image");
            this.a.close();
            fk0.d.a(this.b.lastImageProcessor, new a(this.b, image, this.c));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/snap/camerakit/ImageProcessor;", "processor", Utils.Str.EMPTY_STRING, "a", "(Lcom/snap/camerakit/ImageProcessor;)V"}, k = 3, mv = {1, 8, 0})
    static final class d extends Lambda implements Function1<ImageProcessor, Unit> {
        final /* synthetic */ Size l;
        final /* synthetic */ Consumer<Bitmap> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Size size, Consumer<Bitmap> consumer) {
            super(1);
            this.l = size;
            this.p = consumer;
        }

        public final void a(@NotNull ImageProcessor processor) {
            Intrinsics.checkNotNullParameter(processor, "processor");
            Bitmap bitmapJ = dk0.b.j(processor, this.l.getWidth(), this.l.getHeight(), 0, (ImageProcessor.c.f) null, 12, (Object) null);
            if (bitmapJ != null) {
                this.p.accept(bitmapJ);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageProcessor imageProcessor) {
            a(imageProcessor);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/snap/camerakit/ImageProcessor;", "processor", Utils.Str.EMPTY_STRING, "a", "(Lcom/snap/camerakit/ImageProcessor;)V"}, k = 3, mv = {1, 8, 0})
    static final class e extends Lambda implements Function1<ImageProcessor, Unit> {
        final /* synthetic */ Ref.ObjectRef<Closeable> p;
        final /* synthetic */ Size q;
        final /* synthetic */ Ref.ObjectRef<File> r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Ref.ObjectRef<Closeable> objectRef, Size size, Ref.ObjectRef<File> objectRef2) {
            super(1);
            this.p = objectRef;
            this.q = size;
            this.r = objectRef2;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.io.File] */
        /* JADX WARN: Type inference failed for: r6v1, types: [T, java.io.Closeable] */
        public final void a(@NotNull ImageProcessor processor) {
            Intrinsics.checkNotNullParameter(processor, "processor");
            ?? file = new File(t.this.videoOutputDirectory, UUID.randomUUID() + ".mp4");
            this.p.element = dk0.j.a(processor, (File) file, this.q.getWidth(), this.q.getHeight(), androidx.core.content.a.checkSelfPermission(t.this.applicationContext, "android.permission.RECORD_AUDIO") == 0);
            this.r.element = file;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageProcessor imageProcessor) {
            a(imageProcessor);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/snap/camerakit/ImageProcessor;", "processor", Utils.Str.EMPTY_STRING, "a", "(Lcom/snap/camerakit/ImageProcessor;)V"}, k = 3, mv = {1, 8, 0})
    static final class f extends Lambda implements Function1<ImageProcessor, Unit> {
        final /* synthetic */ ImageProcessor.Input p;
        final /* synthetic */ Set<ImageProcessor.Input.d> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(ImageProcessor.Input input, Set<? extends ImageProcessor.Input.d> set) {
            super(1);
            this.p = input;
            this.q = set;
        }

        public final void a(@NotNull ImageProcessor processor) throws IOException {
            Intrinsics.checkNotNullParameter(processor, "processor");
            Closeable closeable = (Closeable) t.this.imageProcessorInputConnection.getAndSet(processor.connectInput(this.p, this.q));
            if (closeable != null) {
                closeable.close();
            }
            t.this.connectedImageProcessorInput.set(TuplesKt.to(this.p, this.q));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageProcessor imageProcessor) throws IOException {
            a(imageProcessor);
            return Unit.INSTANCE;
        }
    }

    @JvmOverloads
    public t(@NotNull Context context, @NotNull e0 lifecycleOwner, @NotNull ExecutorService executorService, @NotNull File videoOutputDirectory, @NotNull Function0<Looper> mainLooperProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        Intrinsics.checkNotNullParameter(videoOutputDirectory, "videoOutputDirectory");
        Intrinsics.checkNotNullParameter(mainLooperProvider, "mainLooperProvider");
        this.executorService = executorService;
        this.videoOutputDirectory = videoOutputDirectory;
        this.mainLooperProvider = mainLooperProvider;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.applicationContext = applicationContext;
        this.lifecycleOwnerWeakRef = new WeakReference<>(lifecycleOwner);
        this.mainExecutor = androidx.core.content.a.getMainExecutor(applicationContext);
        this.lastImageProcessor = new AtomicReference<>();
        this.imageProcessorInputConnection = new AtomicReference<>();
        this.connectedImageProcessorInput = new AtomicReference<>();
        this.waitingForImageProcessorTask = new AtomicReference<>();
        this.userOperationTask = new AtomicReference<>();
        this.flashConfiguration = fk0.a.C0021a.a;
        this.previousFocusAction = v.b;
    }

    private final float D(float fov) {
        ZoomState zoomState = this.zoomState;
        if (zoomState == null) {
            return fov;
        }
        return (float) (((double) 2) * Math.toDegrees(Math.atan(Math.tan(Math.toRadians(((double) fov) / 2.0d)) / ((double) zoomState.getZoomRatio()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(final t this$0, ImageProcessor processor) throws IOException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(processor, "$processor");
        if (!d1.a(this$0.lastImageProcessor, processor, (Object) null)) {
            throw new IllegalStateException("Unexpected ImageProcessor set before it was cleared");
        }
        Looper looperInvoke = this$0.mainLooperProvider.invoke();
        if (looperInvoke.getThread() == Thread.currentThread()) {
            this$0.U();
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Handler(looperInvoke).postAtFrontOfQueue(new Runnable() { // from class: gk0.r
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                t.G(this.a, countDownLatch);
            }
        });
        if (countDownLatch.await(5L, TimeUnit.SECONDS)) {
            return;
        }
        LogInstrumentation.w("CameraXImageProcSrc", "Timed out while waiting to stop camera preview");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(t this$0, CountDownLatch latch) throws IOException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(latch, "$latch");
        this$0.U();
        latch.countDown();
    }

    @SuppressLint({"RestrictedApi"})
    @ExperimentalCamera2Interop
    private final Preview.SurfaceProvider H(final CameraSelector cameraSelector, final PreviewRequest previewRequest) {
        return new Preview.SurfaceProvider() { // from class: gk0.f
            public final void onSurfaceRequested(SurfaceRequest surfaceRequest) throws CameraAccessException {
                t.I(this.a, previewRequest, cameraSelector, surfaceRequest);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(final t this$0, PreviewRequest previewRequest, CameraSelector cameraSelector, SurfaceRequest surfaceRequest) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(previewRequest, "$previewRequest");
        Intrinsics.checkNotNullParameter(cameraSelector, "$cameraSelector");
        Intrinsics.checkNotNullParameter(surfaceRequest, "surfaceRequest");
        if (this$0.activePreviewRequest != previewRequest) {
            LogInstrumentation.w("CameraXImageProcSrc", "Concurrent start camera preview requests.");
            surfaceRequest.willNotProvideSurface();
            return;
        }
        ProcessCameraProvider processCameraProvider = this$0.cameraProvider;
        if (processCameraProvider == null) {
            LogInstrumentation.w("CameraXImageProcSrc", "No camera provider present to get camera info.");
            surfaceRequest.willNotProvideSurface();
            return;
        }
        List listFilter = cameraSelector.filter(processCameraProvider.getAvailableCameraInfos());
        Intrinsics.checkNotNullExpressionValue(listFilter, "cameraSelector.filter(ca…der.availableCameraInfos)");
        CameraInfo cameraInfo = (CameraInfo) CollectionsKt.firstOrNull(listFilter);
        if (cameraInfo == null) {
            LogInstrumentation.w("CameraXImageProcSrc", "Could not find camera info that matches the camera selector.");
            surfaceRequest.willNotProvideSurface();
            return;
        }
        String cameraId = Camera2CameraInfo.from(cameraInfo).getCameraId();
        Intrinsics.checkNotNullExpressionValue(cameraId, "from(cameraInfo).cameraId");
        Object systemService = this$0.applicationContext.getSystemService("camera");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        CameraCharacteristics cameraCharacteristics = ((CameraManager) systemService).getCameraCharacteristics(cameraId);
        Intrinsics.checkNotNullExpressionValue(cameraCharacteristics, "cameraManager.getCameraCharacteristics(cameraId)");
        final SizeF sizeFM = v.m(cameraCharacteristics, v.c);
        Preview preview = this$0.preview;
        Rect viewPortCropRect = preview != null ? preview.getViewPortCropRect() : null;
        Size resolution = surfaceRequest.getResolution();
        Intrinsics.checkNotNullExpressionValue(resolution, "surfaceRequest.resolution");
        this$0.previewOutput = new PreviewOutput(previewRequest.getConfiguration().getFacingFront(), resolution, viewPortCropRect, cameraInfo.getSensorRotationDegrees());
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(resolution.getWidth(), resolution.getHeight());
        surfaceTexture.detachFromGLContext();
        final Surface surface = new Surface(surfaceTexture);
        surfaceRequest.provideSurface(surface, this$0.mainExecutor, new x4.b() { // from class: gk0.g
            public final void accept(Object obj) {
                t.J(surface, surfaceTexture, (SurfaceRequest.Result) obj);
            }
        });
        this$0.j0(com.snap.camerakit.b.a(ImageProcessor.Input.a, surfaceTexture, resolution.getWidth(), resolution.getHeight(), cameraInfo.getSensorRotationDegrees(v.o(this$0.applicationContext)), previewRequest.getConfiguration().getFacingFront(), new Callable() { // from class: gk0.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return t.K(this.a, sizeFM);
            }
        }, new Callable() { // from class: gk0.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return t.L(this.a, sizeFM);
            }
        }), viewPortCropRect == null ? previewRequest.b() : SetsKt.plus((Set<? extends ImageProcessor.Input.d.a.a>) previewRequest.b(), new ImageProcessor.Input.d.a.a(viewPortCropRect.width(), viewPortCropRect.height())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(Surface surface, SurfaceTexture surfaceTexture, SurfaceRequest.Result result) {
        Intrinsics.checkNotNullParameter(surface, "$surface");
        Intrinsics.checkNotNullParameter(surfaceTexture, "$surfaceTexture");
        surface.release();
        surfaceTexture.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float K(t this$0, SizeF fieldOfView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(fieldOfView, "$fieldOfView");
        return Float.valueOf(this$0.D(fieldOfView.getWidth()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float L(t this$0, SizeF fieldOfView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(fieldOfView, "$fieldOfView");
        return Float.valueOf(this$0.D(fieldOfView.getHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(Camera this_run) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        this_run.getCameraControl().enableTorch(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(t this$0, Camera this_run) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        this$0.previousFocusAction = v.b;
        this_run.getCameraControl().cancelFocusAndMetering();
    }

    private final int Q(int rotationDegrees, boolean facingFront) {
        return v.q(v.r(v.o(this.applicationContext)), rotationDegrees, !facingFront);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(t this$0, Function1 callback, PreviewRequest previewRequest, com.google.common.util.concurrent.p cameraProviderFuture, fk0.b.a configuration) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(previewRequest, "$previewRequest");
        Intrinsics.checkNotNullParameter(cameraProviderFuture, "$cameraProviderFuture");
        Intrinsics.checkNotNullParameter(configuration, "$configuration");
        e0 e0Var = this$0.lifecycleOwnerWeakRef.get();
        ViewPort viewPortBuild = null;
        if (e0Var != null) {
            if (e0Var.getLifecycle().b() == androidx.lifecycle.u.b.DESTROYED || !Intrinsics.areEqual(this$0.activePreviewRequest, previewRequest)) {
                callback.invoke(Boolean.FALSE);
            } else {
                ProcessCameraProvider processCameraProvider = (ProcessCameraProvider) cameraProviderFuture.get();
                this$0.cameraProvider = processCameraProvider;
                int i = !configuration.getFacingFront() ? 1 : 0;
                CameraSelector.Builder builder = new CameraSelector.Builder();
                try {
                    builder.addCameraFilter(new w(i));
                } catch (ClassNotFoundException e2) {
                    LogInstrumentation.w("CameraXImageProcSrc", "Failed to create LenientLensFacingCameraFilter, falling back to requireLensFacing(" + i + ')', e2);
                    builder.requireLensFacing(i);
                }
                CameraSelector cameraSelectorBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(cameraSelectorBuild, "Builder()\n              …                 .build()");
                boolean z = configuration instanceof fk0.b.a.Default;
                int iL = z ? v.l(((fk0.b.a.Default) configuration).getAspectRatio()) : 1;
                Preview previewBuild = new Preview.Builder().setTargetAspectRatio(iL).setTargetRotation(v.o(this$0.applicationContext)).build();
                previewBuild.setSurfaceProvider(this$0.H(cameraSelectorBuild, previewRequest));
                Intrinsics.checkNotNullExpressionValue(previewBuild, "Builder()\n              …                        }");
                this$0.preview = previewBuild;
                ImageCapture imageCaptureBuild = new ImageCapture.Builder().setCaptureMode(1).setTargetAspectRatio(iL).build();
                Intrinsics.checkNotNullExpressionValue(imageCaptureBuild, "Builder()\n              …                 .build()");
                this$0.imageCapture = imageCaptureBuild;
                fk0.e crop = z ? ((fk0.b.a.Default) configuration).getCrop() : fk0.e.b.a;
                viewPortBuild = crop instanceof fk0.e.a ? new ViewPort.Builder(((fk0.e.a) crop).a(), previewBuild.getTargetRotation()).build() : null;
                UseCaseGroup.Builder builderAddUseCase = new UseCaseGroup.Builder().addUseCase(previewBuild).addUseCase(imageCaptureBuild);
                if (viewPortBuild != null) {
                    builderAddUseCase.setViewPort(viewPortBuild);
                }
                UseCaseGroup useCaseGroupBuild = builderAddUseCase.build();
                Intrinsics.checkNotNullExpressionValue(useCaseGroupBuild, "Builder()\n              …                 .build()");
                Camera cameraBindToLifecycle = processCameraProvider.bindToLifecycle(e0Var, cameraSelectorBuild, useCaseGroupBuild);
                m0 zoomState = cameraBindToLifecycle.getCameraInfo().getZoomState();
                final b bVar = this$0.new b();
                zoomState.observe(e0Var, new s0() { // from class: gk0.p
                    public final void onChanged(Object obj) {
                        t.T(bVar, obj);
                    }
                });
                this$0.camera = cameraBindToLifecycle;
                callback.invoke(Boolean.TRUE);
            }
            viewPortBuild = Unit.INSTANCE;
        }
        if (viewPortBuild == null) {
            callback.invoke(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(Function1 tmp0, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(Function1 tmp0, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(Closeable focus, Closeable flash) throws IOException {
        Intrinsics.checkNotNullParameter(focus, "$focus");
        Intrinsics.checkNotNullParameter(flash, "$flash");
        focus.close();
        flash.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(t this$0, PreviewOutput this_run, Ref.ObjectRef enableFlashAndFocus, Size size, Consumer onAvailable) throws InterruptedException, IOException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(enableFlashAndFocus, "$enableFlashAndFocus");
        Intrinsics.checkNotNullParameter(size, "$size");
        Intrinsics.checkNotNullParameter(onAvailable, "$onAvailable");
        if ((this$0.flashConfiguration instanceof fk0.a.b) && !this_run.getFacingFront()) {
            fk0.a aVar = this$0.flashConfiguration;
            Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type com.snap.camerakit.support.camera.AllowsCameraFlash.FlashConfiguration.Enabled");
            fk0.a.b bVar = (fk0.a.b) aVar;
            bVar.getDelayDurationTimeUnit().sleep(bVar.getDelayDuration());
        }
        fk0.d.a(this$0.lastImageProcessor, new d(size, onAvailable));
        ((Closeable) enableFlashAndFocus.element).close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(Function1 tmp0, File file) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(t this$0, Ref.ObjectRef connection, Size size, Ref.ObjectRef resultFile) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(connection, "$connection");
        Intrinsics.checkNotNullParameter(size, "$size");
        Intrinsics.checkNotNullParameter(resultFile, "$resultFile");
        fk0.d.a(this$0.lastImageProcessor, this$0.new e(connection, size, resultFile));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(t this$0, Ref.ObjectRef flash, final Ref.ObjectRef connection, final Ref.ObjectRef resultFile, final Consumer onAvailable) throws IOException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(flash, "$flash");
        Intrinsics.checkNotNullParameter(connection, "$connection");
        Intrinsics.checkNotNullParameter(resultFile, "$resultFile");
        Intrinsics.checkNotNullParameter(onAvailable, "$onAvailable");
        Future<?> andSet = this$0.userOperationTask.getAndSet(this$0.executorService.submit(new Runnable() { // from class: gk0.c
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                t.i0(connection, resultFile, onAvailable);
            }
        }));
        if (andSet != null) {
            andSet.cancel(true);
        }
        ((Closeable) flash.element).close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void i0(Ref.ObjectRef connection, Ref.ObjectRef resultFile, Consumer onAvailable) throws IOException {
        Intrinsics.checkNotNullParameter(connection, "$connection");
        Intrinsics.checkNotNullParameter(resultFile, "$resultFile");
        Intrinsics.checkNotNullParameter(onAvailable, "$onAvailable");
        ((Closeable) connection.element).close();
        File file = (File) resultFile.element;
        if (file != null) {
            onAvailable.accept(file);
        }
    }

    private final void j0(final ImageProcessor.Input input, final Set<? extends ImageProcessor.Input.d> options) {
        try {
            Future<?> andSet = this.waitingForImageProcessorTask.getAndSet(this.executorService.submit(new Runnable() { // from class: gk0.j
                @Override // java.lang.Runnable
                public final void run() {
                    t.k0(this.a, input, options);
                }
            }));
            if (andSet != null) {
                andSet.cancel(true);
            }
        } catch (RejectedExecutionException e2) {
            LogInstrumentation.w("CameraXImageProcSrc", "Could not connect new Input to ImageProcessor due to ExecutorService shutdown", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(t this$0, ImageProcessor.Input input, Set options) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(input, "$input");
        Intrinsics.checkNotNullParameter(options, "$options");
        fk0.d.a(this$0.lastImageProcessor, this$0.new f(input, options));
    }

    @NotNull
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public Closeable a(@NotNull final ImageProcessor processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.lastImageProcessor.set(processor);
        return new Closeable() { // from class: gk0.l
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                t.F(this.a, processor);
            }
        };
    }

    @NotNull
    public Closeable M() {
        final Camera camera = this.camera;
        if (camera == null) {
            return v.a;
        }
        camera.getCameraControl().enableTorch(true);
        return new Closeable() { // from class: gk0.e
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                t.N(camera);
            }
        };
    }

    @NotNull
    public final Closeable O(@NotNull FocusMeteringAction focusMeteringAction) {
        Intrinsics.checkNotNullParameter(focusMeteringAction, "focusMeteringAction");
        final Camera camera = this.camera;
        if (camera == null) {
            return v.a;
        }
        camera.getCameraControl().startFocusAndMetering(focusMeteringAction);
        this.previousFocusAction = focusMeteringAction;
        return new Closeable() { // from class: gk0.d
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                t.P(this.a, camera);
            }
        };
    }

    public void R(boolean z) {
        fk0.b.C0023b.a(this, z);
    }

    public void U() throws IOException {
        Future<?> andSet = this.waitingForImageProcessorTask.getAndSet(null);
        if (andSet != null) {
            andSet.cancel(true);
        }
        Closeable andSet2 = this.imageProcessorInputConnection.getAndSet(null);
        if (andSet2 != null) {
            andSet2.close();
        }
        this.connectedImageProcessorInput.set(null);
        ProcessCameraProvider processCameraProvider = this.cameraProvider;
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new UseCase[]{this.imageCapture, this.preview});
        this.activePreviewRequest = null;
        this.cameraProvider = null;
        this.preview = null;
        this.previewOutput = null;
        this.imageCapture = null;
        this.camera = null;
        this.zoomState = null;
        if (processCameraProvider != null) {
            UseCase[] useCaseArr = (UseCase[]) listListOfNotNull.toArray(new UseCase[0]);
            processCameraProvider.unbind((UseCase[]) Arrays.copyOf(useCaseArr, useCaseArr.length));
        }
    }

    public final void V(@NotNull Consumer<Bitmap> onAvailable) {
        Closeable closeableO;
        Intrinsics.checkNotNullParameter(onAvailable, "onAvailable");
        ImageCapture imageCapture = this.imageCapture;
        if (imageCapture != null) {
            if (this.flashConfiguration instanceof fk0.a.b) {
                imageCapture.setFlashMode(1);
                closeableO = O(this.previousFocusAction);
            } else {
                imageCapture.setFlashMode(2);
                closeableO = v.a;
            }
            imageCapture.takePicture(this.executorService, new c(closeableO, this, onAvailable));
        }
    }

    public void W(@NotNull final Function1<? super Bitmap, Unit> onAvailable) {
        Intrinsics.checkNotNullParameter(onAvailable, "onAvailable");
        V(new Consumer() { // from class: gk0.q
            public final void accept(Object obj) {
                t.X(onAvailable, (Bitmap) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.io.Closeable] */
    public final void Y(@NotNull final Consumer<Bitmap> onAvailable) {
        T t;
        Intrinsics.checkNotNullParameter(onAvailable, "onAvailable");
        final PreviewOutput previewOutput = this.previewOutput;
        if (previewOutput != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = v.a;
            if ((this.flashConfiguration instanceof fk0.a.b) && this.camera != null) {
                final Closeable closeableO = O(this.previousFocusAction);
                if (!previewOutput.getFacingFront()) {
                    t = closeableO;
                    final Closeable closeableM = M();
                    t = new Closeable() { // from class: gk0.s
                        @Override // java.io.Closeable, java.lang.AutoCloseable
                        public final void close() throws IOException {
                            t.b0(closeableO, closeableM);
                        }
                    };
                }
                t = closeableO;
                objectRef.element = t;
            }
            final Size sizeB = fk0.f.b(v.p(previewOutput), Q(previewOutput.getRotationDegrees(), previewOutput.getFacingFront()), false, null, 6, null);
            Future<?> andSet = this.userOperationTask.getAndSet(this.executorService.submit(new Runnable() { // from class: gk0.b
                @Override // java.lang.Runnable
                public final void run() throws InterruptedException, IOException {
                    t.c0(this.a, previewOutput, objectRef, sizeB, onAvailable);
                }
            }));
            if (andSet != null) {
                andSet.cancel(true);
            }
        }
    }

    public void Z(@NotNull final Function1<? super Bitmap, Unit> onAvailable) {
        Intrinsics.checkNotNullParameter(onAvailable, "onAvailable");
        Y(new Consumer() { // from class: gk0.m
            public final void accept(Object obj) {
                t.a0(onAvailable, (Bitmap) obj);
            }
        });
    }

    @Override // fk0.b
    public void b(boolean z, @NotNull Set<? extends ImageProcessor.Input.d> set, @NotNull Function1<? super Boolean, Unit> function1) {
        fk0.b.C0023b.c(this, z, set, function1);
    }

    @Override // fk0.b
    @SuppressLint({"UnsafeOptInUsageError"})
    public void c(@NotNull final fk0.b.a configuration, @NotNull Set<? extends ImageProcessor.Input.d> inputOptions, @NotNull final Function1<? super Boolean, Unit> callback) throws IOException {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(inputOptions, "inputOptions");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final PreviewRequest previewRequest = new PreviewRequest(configuration, inputOptions);
        if (Intrinsics.areEqual(this.activePreviewRequest, previewRequest)) {
            callback.invoke(Boolean.TRUE);
            return;
        }
        U();
        this.activePreviewRequest = previewRequest;
        final com.google.common.util.concurrent.p companion = ProcessCameraProvider.Companion.getInstance(this.applicationContext);
        companion.addListener(new Runnable() { // from class: gk0.a
            @Override // java.lang.Runnable
            public final void run() {
                t.S(this.a, callback, previewRequest, companion, configuration);
            }
        }, this.mainExecutor);
    }

    @Override // fk0.b
    public void d(boolean z, @NotNull Set<? extends ImageProcessor.Input.d> set) {
        fk0.b.C0023b.b(this, z, set);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.io.Closeable] */
    @NotNull
    public final Closeable d0(@NotNull final Consumer<File> onAvailable) {
        Intrinsics.checkNotNullParameter(onAvailable, "onAvailable");
        PreviewOutput previewOutput = this.previewOutput;
        if (previewOutput == null) {
            return v.a;
        }
        final Size sizeA = fk0.f.a(v.p(previewOutput), Q(previewOutput.getRotationDegrees(), previewOutput.getFacingFront()), true, this.applicationContext);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = v.a;
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = v.a;
        if ((this.flashConfiguration instanceof fk0.a.b) && !previewOutput.getFacingFront()) {
            objectRef3.element = M();
        }
        Future<?> andSet = this.userOperationTask.getAndSet(this.executorService.submit(new Runnable() { // from class: gk0.n
            @Override // java.lang.Runnable
            public final void run() {
                t.g0(this.a, objectRef2, sizeA, objectRef);
            }
        }));
        if (andSet != null) {
            andSet.cancel(true);
        }
        return new Closeable() { // from class: gk0.o
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                t.h0(this.a, objectRef3, objectRef2, objectRef, onAvailable);
            }
        };
    }

    @NotNull
    public Closeable e0(@NotNull final Function1<? super File, Unit> onAvailable) {
        Intrinsics.checkNotNullParameter(onAvailable, "onAvailable");
        return d0(new Consumer() { // from class: gk0.k
            public final void accept(Object obj) {
                t.f0(onAvailable, (File) obj);
            }
        });
    }

    public void l0(@NotNull fk0.a flashConfiguration) {
        Intrinsics.checkNotNullParameter(flashConfiguration, "flashConfiguration");
        this.flashConfiguration = flashConfiguration;
    }

    public void m0(float factor) {
        ZoomState zoomState = this.zoomState;
        if (zoomState != null) {
            float fMax = Math.max(zoomState.getMinZoomRatio(), Math.min(zoomState.getMaxZoomRatio(), zoomState.getZoomRatio() * factor));
            Camera camera = this.camera;
            if (camera != null) {
                camera.getCameraControl().setZoomRatio(fMax);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ t(Context context, e0 e0Var, ExecutorService executorService, File file, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            executorService = Executors.newSingleThreadExecutor();
            Intrinsics.checkNotNullExpressionValue(executorService, "newSingleThreadExecutor()");
        }
        ExecutorService executorService2 = executorService;
        if ((i & 8) != 0) {
            File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
            if (externalFilesDir == null) {
                externalFilesDir = context.getFilesDir();
                Intrinsics.checkNotNullExpressionValue(externalFilesDir, "context.filesDir");
            }
            file = externalFilesDir;
        }
        this(context, e0Var, executorService2, file, (i & 16) != 0 ? a.l : function0);
    }
}
