package com.mrousavy.camera.react;

import android.util.Log;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.core.PermissionAwareActivity;
import com.facebook.react.modules.core.PermissionListener;
import com.facebook.react.uimanager.UIManagerHelper;
import com.mrousavy.camera.core.CameraError;
import com.mrousavy.camera.core.CameraQueues;
import com.mrousavy.camera.core.UnknownCameraError;
import com.mrousavy.camera.core.ViewNotFoundError;
import com.mrousavy.camera.core.types.PermissionStatus;
import com.mrousavy.camera.core.types.RecordVideoOptions;
import com.mrousavy.camera.core.types.TakeSnapshotOptions;
import com.mrousavy.camera.frameprocessors.VisionCameraInstaller;
import com.mrousavy.camera.frameprocessors.VisionCameraProxy;
import com.mrousavy.camera.react.utils.CallbackPromiseKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.ExecutorsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@ReactModule(name = "CameraView")
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0007J \u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J \u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J \u0010\u001b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J\u0018\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0018\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0018\u0010 \u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0018\u0010!\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J \u0010\"\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u000bH\u0002J\u0010\u0010&\u001a\u00020'2\u0006\u0010%\u001a\u00020\u000bH\u0002J\b\u0010(\u001a\u00020\u000bH\u0007J\b\u0010)\u001a\u00020\u000bH\u0007J\b\u0010*\u001a\u00020\u000bH\u0007J\u0018\u0010+\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010,\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010-\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010.\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/mrousavy/camera/react/CameraViewModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "backgroundCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "invalidate", "", "getName", "", "findCameraView", "Lcom/mrousavy/camera/react/CameraView;", "viewId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "installFrameProcessorBindings", "", "takePhoto", "viewTag", "options", "Lcom/facebook/react/bridge/ReadableMap;", "promise", "Lcom/facebook/react/bridge/Promise;", "takeSnapshot", "jsOptions", "startRecording", "onRecordCallback", "Lcom/facebook/react/bridge/Callback;", "pauseRecording", "resumeRecording", "stopRecording", "cancelRecording", "focus", "point", "canRequestPermission", "permission", "getPermission", "Lcom/mrousavy/camera/core/types/PermissionStatus;", "getCameraPermissionStatus", "getMicrophonePermissionStatus", "getLocationPermissionStatus", "requestPermission", "requestCameraPermission", "requestMicrophonePermission", "requestLocationPermission", "Companion", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCameraViewModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraViewModule.kt\ncom/mrousavy/camera/react/CameraViewModule\n+ 2 runOnUiThread.kt\ncom/mrousavy/camera/core/utils/RunOnUiThreadKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,262:1\n9#2,6:263\n15#2,6:278\n351#3,9:269\n360#3,2:284\n*S KotlinDebug\n*F\n+ 1 CameraViewModule.kt\ncom/mrousavy/camera/react/CameraViewModule\n*L\n68#1:263,6\n68#1:278,6\n68#1:269,9\n68#1:284,2\n*E\n"})
public final class CameraViewModule extends ReactContextBaseJavaModule {

    @NotNull
    public static final String TAG = "CameraView";

    @NotNull
    private final CoroutineScope backgroundCoroutineScope;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static int sharedRequestCode = 10;

    /* JADX INFO: Access modifiers changed from: private */
    public final Object findCameraView(final int i, Continuation<? super CameraView> continuation) throws ViewNotFoundError {
        Object result;
        if (UiThreadUtil.isOnUiThread()) {
            Log.d("CameraView", "Finding view " + i + "...");
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            if (reactApplicationContext == null) {
                throw new Error("React Context was null!");
            }
            UIManager uIManager = UIManagerHelper.getUIManager(reactApplicationContext, 2);
            if (uIManager == null) {
                throw new Error("UIManager not found!");
            }
            View viewResolveView = uIManager.resolveView(i);
            result = viewResolveView instanceof CameraView ? (CameraView) viewResolveView : null;
            if (result == null) {
                throw new ViewNotFoundError(i);
            }
            Log.d("CameraView", "Found view " + i + "!");
        } else {
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
            cancellableContinuationImpl.initCancellability();
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.mrousavy.camera.react.CameraViewModule$findCameraView$$inlined$runOnUiThreadAndWait$1
                @Override // java.lang.Runnable
                public final void run() throws ViewNotFoundError {
                    if (cancellableContinuationImpl.isCancelled()) {
                        throw new CancellationException();
                    }
                    Log.d("CameraView", "Finding view " + i + "...");
                    ReactApplicationContext reactApplicationContext2 = this.getReactApplicationContext();
                    if (reactApplicationContext2 == null) {
                        throw new Error("React Context was null!");
                    }
                    UIManager uIManager2 = UIManagerHelper.getUIManager(reactApplicationContext2, 2);
                    if (uIManager2 == null) {
                        throw new Error("UIManager not found!");
                    }
                    View viewResolveView2 = uIManager2.resolveView(i);
                    CameraView cameraView = viewResolveView2 instanceof CameraView ? (CameraView) viewResolveView2 : null;
                    if (cameraView == null) {
                        throw new ViewNotFoundError(i);
                    }
                    Log.d("CameraView", "Found view " + i + "!");
                    cancellableContinuationImpl.resumeWith(Result.constructor-impl(cameraView));
                }
            });
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
        }
        return result;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mrousavy/camera/react/CameraViewModule$Companion;", "", "<init>", "()V", "TAG", "", "sharedRequestCode", "", "getSharedRequestCode", "()I", "setSharedRequestCode", "(I)V", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getSharedRequestCode() {
            return CameraViewModule.sharedRequestCode;
        }

        public final void setSharedRequestCode(int i) {
            CameraViewModule.sharedRequestCode = i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraViewModule(@NotNull ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        this.backgroundCoroutineScope = CoroutineScopeKt.CoroutineScope(ExecutorsKt.from(CameraQueues.INSTANCE.getCameraExecutor()));
    }

    static {
        try {
            System.loadLibrary("VisionCamera");
        } catch (UnsatisfiedLinkError e) {
            Log.e(VisionCameraProxy.TAG, "Failed to load VisionCamera C++ library!", e);
            throw e;
        }
    }

    public void invalidate() {
        super/*com.facebook.react.bridge.BaseJavaModule*/.invalidate();
        if (CoroutineScopeKt.isActive(this.backgroundCoroutineScope)) {
            CoroutineScopeKt.cancel$default(this.backgroundCoroutineScope, "CameraViewModule has been destroyed.", (Throwable) null, 2, (Object) null);
        }
    }

    @NotNull
    public String getName() {
        return "CameraView";
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final boolean installFrameProcessorBindings() {
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            Intrinsics.checkNotNullExpressionValue(reactApplicationContext, "getReactApplicationContext(...)");
            VisionCameraInstaller.install(new VisionCameraProxy(reactApplicationContext));
            return true;
        } catch (Error e) {
            Log.e("CameraView", "Failed to install Frame Processor JSI Bindings!", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.mrousavy.camera.react.CameraViewModule$takePhoto$1, reason: invalid class name and case insensitive filesystem */
    static final class C00401 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $options;
        final /* synthetic */ Promise $promise;
        final /* synthetic */ int $viewTag;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00401(int i, Promise promise, ReadableMap readableMap, Continuation continuation) {
            super(2, continuation);
            this.$viewTag = i;
            this.$promise = promise;
            this.$options = readableMap;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return CameraViewModule.this.new C00401(this.$viewTag, this.$promise, this.$options, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0053  */
        /* JADX WARN: Code duplicated, block: B:29:0x0056  */
        public final Object invokeSuspend(Object obj) throws ViewNotFoundError {
            CameraView cameraView;
            Promise promise;
            ReadableMap readableMap;
            Promise promise2;
            CameraError unknownCameraError;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CameraViewModule cameraViewModule = CameraViewModule.this;
                    int i2 = this.$viewTag;
                    this.label = 1;
                    obj = cameraViewModule.findCameraView(i2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        promise2 = (Promise) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            promise2.resolve(obj);
                        } catch (Throwable th) {
                            th = th;
                            th.printStackTrace();
                            if (th instanceof CameraError) {
                                unknownCameraError = th;
                            } else {
                                unknownCameraError = new UnknownCameraError(th);
                            }
                            promise2.reject(unknownCameraError.getDomain() + "/" + unknownCameraError.getId(), unknownCameraError.getMessage(), unknownCameraError.getCause());
                        }
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.L$0 = promise;
                this.label = 2;
                obj = CameraView_TakePhotoKt.takePhoto(cameraView, readableMap, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                promise2 = promise;
                promise2.resolve(obj);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                promise2 = promise;
                th.printStackTrace();
                if (th instanceof CameraError) {
                    unknownCameraError = th;
                } else {
                    unknownCameraError = new UnknownCameraError(th);
                }
                promise2.reject(unknownCameraError.getDomain() + "/" + unknownCameraError.getId(), unknownCameraError.getMessage(), unknownCameraError.getCause());
            }
            cameraView = (CameraView) obj;
            promise = this.$promise;
            readableMap = this.$options;
        }
    }

    @ReactMethod
    public final void takePhoto(int viewTag, @NotNull ReadableMap options, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(promise, "promise");
        BuildersKt.launch$default(this.backgroundCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00401(viewTag, promise, options, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.mrousavy.camera.react.CameraViewModule$takeSnapshot$1, reason: invalid class name and case insensitive filesystem */
    static final class C00411 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $jsOptions;
        final /* synthetic */ Promise $promise;
        final /* synthetic */ int $viewTag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00411(int i, ReadableMap readableMap, Promise promise, Continuation continuation) {
            super(2, continuation);
            this.$viewTag = i;
            this.$jsOptions = readableMap;
            this.$promise = promise;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return CameraViewModule.this.new C00411(this.$viewTag, this.$jsOptions, this.$promise, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) throws ViewNotFoundError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CameraViewModule cameraViewModule = CameraViewModule.this;
                int i2 = this.$viewTag;
                this.label = 1;
                obj = cameraViewModule.findCameraView(i2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            final CameraView cameraView = (CameraView) obj;
            final CameraViewModule cameraViewModule2 = CameraViewModule.this;
            final ReadableMap readableMap = this.$jsOptions;
            final Promise promise = this.$promise;
            if (!UiThreadUtil.isOnUiThread()) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.mrousavy.camera.react.CameraViewModule$takeSnapshot$1$invokeSuspend$$inlined$runOnUiThread$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            TakeSnapshotOptions.Companion companion = TakeSnapshotOptions.INSTANCE;
                            ReactApplicationContext reactApplicationContext = cameraViewModule2.getReactApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(reactApplicationContext, "access$getReactApplicationContext(...)");
                            promise.resolve(CameraView_TakeSnapshotKt.takeSnapshot(cameraView, companion.fromJSValue(reactApplicationContext, readableMap)));
                        } catch (Throwable th) {
                            promise.reject(th);
                        }
                    }
                });
            } else {
                try {
                    TakeSnapshotOptions.Companion companion = TakeSnapshotOptions.INSTANCE;
                    ReactApplicationContext reactApplicationContext = cameraViewModule2.getReactApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(reactApplicationContext, "access$getReactApplicationContext(...)");
                    promise.resolve(CameraView_TakeSnapshotKt.takeSnapshot(cameraView, companion.fromJSValue(reactApplicationContext, readableMap)));
                } catch (Throwable th) {
                    promise.reject(th);
                }
            }
            return Unit.INSTANCE;
        }
    }

    @ReactMethod
    public final void takeSnapshot(int viewTag, @NotNull ReadableMap jsOptions, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(jsOptions, "jsOptions");
        Intrinsics.checkNotNullParameter(promise, "promise");
        BuildersKt.launch$default(this.backgroundCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00411(viewTag, jsOptions, promise, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.mrousavy.camera.react.CameraViewModule$startRecording$1, reason: invalid class name and case insensitive filesystem */
    static final class C00381 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $jsOptions;
        final /* synthetic */ Callback $onRecordCallback;
        final /* synthetic */ int $viewTag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00381(int i, ReadableMap readableMap, Callback callback, Continuation continuation) {
            super(2, continuation);
            this.$viewTag = i;
            this.$jsOptions = readableMap;
            this.$onRecordCallback = callback;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return CameraViewModule.this.new C00381(this.$viewTag, this.$jsOptions, this.$onRecordCallback, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) throws ViewNotFoundError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CameraViewModule cameraViewModule = CameraViewModule.this;
                int i2 = this.$viewTag;
                this.label = 1;
                obj = cameraViewModule.findCameraView(i2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CameraView cameraView = (CameraView) obj;
            try {
                RecordVideoOptions.Companion companion = RecordVideoOptions.INSTANCE;
                ReactApplicationContext reactApplicationContext = CameraViewModule.this.getReactApplicationContext();
                Intrinsics.checkNotNullExpressionValue(reactApplicationContext, "access$getReactApplicationContext(...)");
                CameraView_RecordVideoKt.startRecording(cameraView, companion.fromJSValue(reactApplicationContext, this.$jsOptions), this.$onRecordCallback);
            } catch (CameraError e) {
                this.$onRecordCallback.invoke(new Object[]{null, CallbackPromiseKt.makeErrorMap$default(e.getDomain() + "/" + e.getId(), e.getMessage(), e, null, 8, null)});
            } catch (Throwable th) {
                this.$onRecordCallback.invoke(new Object[]{null, CallbackPromiseKt.makeErrorMap$default("capture/unknown", "An unknown error occurred while trying to start a video recording! " + th.getMessage(), th, null, 8, null)});
            }
            return Unit.INSTANCE;
        }
    }

    @ReactMethod
    public final void startRecording(int viewTag, @NotNull ReadableMap jsOptions, @NotNull Callback onRecordCallback) {
        Intrinsics.checkNotNullParameter(jsOptions, "jsOptions");
        Intrinsics.checkNotNullParameter(onRecordCallback, "onRecordCallback");
        BuildersKt.launch$default(this.backgroundCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00381(viewTag, jsOptions, onRecordCallback, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.mrousavy.camera.react.CameraViewModule$pauseRecording$1, reason: invalid class name and case insensitive filesystem */
    static final class C00361 extends SuspendLambda implements Function2 {
        final /* synthetic */ Promise $promise;
        final /* synthetic */ int $viewTag;
        Object L$0;
        int label;
        final /* synthetic */ CameraViewModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00361(Promise promise, CameraViewModule cameraViewModule, int i, Continuation continuation) {
            super(2, continuation);
            this.$promise = promise;
            this.this$0 = cameraViewModule;
            this.$viewTag = i;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return new C00361(this.$promise, this.this$0, this.$viewTag, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0049  */
        /* JADX WARN: Code duplicated, block: B:24:0x004c  */
        public final Object invokeSuspend(Object obj) {
            CameraError th;
            Promise promise;
            CameraError unknownCameraError;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Promise promise2 = this.$promise;
                CameraViewModule cameraViewModule = this.this$0;
                int i2 = this.$viewTag;
                try {
                    this.L$0 = promise2;
                    this.label = 1;
                    Object objFindCameraView = cameraViewModule.findCameraView(i2, this);
                    if (objFindCameraView == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objFindCameraView;
                    promise = promise2;
                } catch (Throwable th2) {
                    th = th2;
                    promise = promise2;
                    th.printStackTrace();
                    if (th instanceof CameraError) {
                        unknownCameraError = th;
                    } else {
                        unknownCameraError = new UnknownCameraError(th);
                    }
                    promise.reject(unknownCameraError.getDomain() + "/" + unknownCameraError.getId(), unknownCameraError.getMessage(), unknownCameraError.getCause());
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                promise = (Promise) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th3) {
                    th = th3;
                    th.printStackTrace();
                    if (th instanceof CameraError) {
                        unknownCameraError = th;
                    } else {
                        unknownCameraError = new UnknownCameraError(th);
                    }
                    promise.reject(unknownCameraError.getDomain() + "/" + unknownCameraError.getId(), unknownCameraError.getMessage(), unknownCameraError.getCause());
                }
            }
            CameraView_RecordVideoKt.pauseRecording((CameraView) obj);
            promise.resolve((Object) null);
            return Unit.INSTANCE;
        }
    }

    @ReactMethod
    public final void pauseRecording(int viewTag, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        BuildersKt.launch$default(this.backgroundCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00361(promise, this, viewTag, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.mrousavy.camera.react.CameraViewModule$resumeRecording$1, reason: invalid class name and case insensitive filesystem */
    static final class C00371 extends SuspendLambda implements Function2 {
        final /* synthetic */ Promise $promise;
        final /* synthetic */ int $viewTag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00371(int i, Promise promise, Continuation continuation) {
            super(2, continuation);
            this.$viewTag = i;
            this.$promise = promise;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return CameraViewModule.this.new C00371(this.$viewTag, this.$promise, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) throws ViewNotFoundError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CameraViewModule cameraViewModule = CameraViewModule.this;
                int i2 = this.$viewTag;
                this.label = 1;
                obj = cameraViewModule.findCameraView(i2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CameraView cameraView = (CameraView) obj;
            Promise promise = this.$promise;
            try {
                CameraView_RecordVideoKt.resumeRecording(cameraView);
                promise.resolve((Object) null);
            } catch (Throwable th) {
                th.printStackTrace();
                CameraError unknownCameraError = th instanceof CameraError ? th : new UnknownCameraError(th);
                promise.reject(unknownCameraError.getDomain() + "/" + unknownCameraError.getId(), unknownCameraError.getMessage(), unknownCameraError.getCause());
            }
            return Unit.INSTANCE;
        }
    }

    @ReactMethod
    public final void resumeRecording(int viewTag, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        BuildersKt.launch$default(this.backgroundCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00371(viewTag, promise, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.mrousavy.camera.react.CameraViewModule$stopRecording$1, reason: invalid class name and case insensitive filesystem */
    static final class C00391 extends SuspendLambda implements Function2 {
        final /* synthetic */ Promise $promise;
        final /* synthetic */ int $viewTag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00391(int i, Promise promise, Continuation continuation) {
            super(2, continuation);
            this.$viewTag = i;
            this.$promise = promise;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return CameraViewModule.this.new C00391(this.$viewTag, this.$promise, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) throws ViewNotFoundError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CameraViewModule cameraViewModule = CameraViewModule.this;
                int i2 = this.$viewTag;
                this.label = 1;
                obj = cameraViewModule.findCameraView(i2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CameraView cameraView = (CameraView) obj;
            Promise promise = this.$promise;
            try {
                CameraView_RecordVideoKt.stopRecording(cameraView);
                promise.resolve((Object) null);
            } catch (Throwable th) {
                th.printStackTrace();
                CameraError unknownCameraError = th instanceof CameraError ? th : new UnknownCameraError(th);
                promise.reject(unknownCameraError.getDomain() + "/" + unknownCameraError.getId(), unknownCameraError.getMessage(), unknownCameraError.getCause());
            }
            return Unit.INSTANCE;
        }
    }

    @ReactMethod
    public final void stopRecording(int viewTag, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        BuildersKt.launch$default(this.backgroundCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00391(viewTag, promise, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.mrousavy.camera.react.CameraViewModule$cancelRecording$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Promise $promise;
        final /* synthetic */ int $viewTag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, Promise promise, Continuation continuation) {
            super(2, continuation);
            this.$viewTag = i;
            this.$promise = promise;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return CameraViewModule.this.new AnonymousClass1(this.$viewTag, this.$promise, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) throws ViewNotFoundError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CameraViewModule cameraViewModule = CameraViewModule.this;
                int i2 = this.$viewTag;
                this.label = 1;
                obj = cameraViewModule.findCameraView(i2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CameraView cameraView = (CameraView) obj;
            Promise promise = this.$promise;
            try {
                CameraView_RecordVideoKt.cancelRecording(cameraView);
                promise.resolve((Object) null);
            } catch (Throwable th) {
                th.printStackTrace();
                CameraError unknownCameraError = th instanceof CameraError ? th : new UnknownCameraError(th);
                promise.reject(unknownCameraError.getDomain() + "/" + unknownCameraError.getId(), unknownCameraError.getMessage(), unknownCameraError.getCause());
            }
            return Unit.INSTANCE;
        }
    }

    @ReactMethod
    public final void cancelRecording(int viewTag, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        BuildersKt.launch$default(this.backgroundCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(viewTag, promise, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.mrousavy.camera.react.CameraViewModule$focus$1, reason: invalid class name and case insensitive filesystem */
    static final class C00351 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $point;
        final /* synthetic */ Promise $promise;
        final /* synthetic */ int $viewTag;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00351(int i, Promise promise, ReadableMap readableMap, Continuation continuation) {
            super(2, continuation);
            this.$viewTag = i;
            this.$promise = promise;
            this.$point = readableMap;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return CameraViewModule.this.new C00351(this.$viewTag, this.$promise, this.$point, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0054  */
        /* JADX WARN: Code duplicated, block: B:30:0x0057  */
        public final Object invokeSuspend(Object obj) throws ViewNotFoundError {
            CameraView cameraView;
            Promise promise;
            ReadableMap readableMap;
            Promise promise2;
            CameraError unknownCameraError;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CameraViewModule cameraViewModule = CameraViewModule.this;
                    int i2 = this.$viewTag;
                    this.label = 1;
                    obj = cameraViewModule.findCameraView(i2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        promise2 = (Promise) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            promise2.resolve((Object) null);
                        } catch (Throwable th) {
                            th = th;
                            th.printStackTrace();
                            if (th instanceof CameraError) {
                                unknownCameraError = th;
                            } else {
                                unknownCameraError = new UnknownCameraError(th);
                            }
                            promise2.reject(unknownCameraError.getDomain() + "/" + unknownCameraError.getId(), unknownCameraError.getMessage(), unknownCameraError.getCause());
                        }
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.L$0 = promise;
                this.label = 2;
                if (CameraView_FocusKt.focus(cameraView, readableMap, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                promise2 = promise;
                promise2.resolve((Object) null);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                promise2 = promise;
                th.printStackTrace();
                if (th instanceof CameraError) {
                    unknownCameraError = th;
                } else {
                    unknownCameraError = new UnknownCameraError(th);
                }
                promise2.reject(unknownCameraError.getDomain() + "/" + unknownCameraError.getId(), unknownCameraError.getMessage(), unknownCameraError.getCause());
            }
            cameraView = (CameraView) obj;
            promise = this.$promise;
            readableMap = this.$point;
        }
    }

    @ReactMethod
    public final void focus(int viewTag, @NotNull ReadableMap point, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(promise, "promise");
        BuildersKt.launch$default(this.backgroundCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00351(viewTag, promise, point, null), 3, (Object) null);
    }

    private final boolean canRequestPermission(String permission) {
        PermissionAwareActivity currentActivity = getCurrentActivity();
        PermissionAwareActivity permissionAwareActivity = currentActivity instanceof PermissionAwareActivity ? currentActivity : null;
        if (permissionAwareActivity != null) {
            return permissionAwareActivity.shouldShowRequestPermissionRationale(permission);
        }
        return false;
    }

    private final PermissionStatus getPermission(String permission) {
        PermissionStatus permissionStatusFromPermissionStatus = PermissionStatus.INSTANCE.fromPermissionStatus(ContextCompat.checkSelfPermission(getReactApplicationContext(), permission));
        return (permissionStatusFromPermissionStatus == PermissionStatus.DENIED && canRequestPermission(permission)) ? PermissionStatus.NOT_DETERMINED : permissionStatusFromPermissionStatus;
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    @NotNull
    public final String getCameraPermissionStatus() {
        return getPermission("android.permission.CAMERA").getUnionValue();
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    @NotNull
    public final String getMicrophonePermissionStatus() {
        return getPermission("android.permission.RECORD_AUDIO").getUnionValue();
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    @NotNull
    public final String getLocationPermissionStatus() {
        PermissionStatus permission = getPermission("android.permission.ACCESS_FINE_LOCATION");
        if (permission == PermissionStatus.GRANTED) {
            return permission.getUnionValue();
        }
        return getPermission("android.permission.ACCESS_COARSE_LOCATION").getUnionValue();
    }

    private final void requestPermission(String permission, final Promise promise) {
        PermissionAwareActivity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity instanceof PermissionAwareActivity) {
            final int i = sharedRequestCode;
            sharedRequestCode = i + 1;
            currentActivity.requestPermissions(new String[]{permission}, i, new PermissionListener() { // from class: com.mrousavy.camera.react.CameraViewModule$$ExternalSyntheticLambda0
                public final boolean onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
                    return CameraViewModule.requestPermission$lambda$1(i, promise, i2, strArr, iArr);
                }
            });
            return;
        }
        promise.reject("NO_ACTIVITY", "No PermissionAwareActivity was found! Make sure the app has launched before calling this function.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean requestPermission$lambda$1(int i, Promise promise, int i2, String[] strArr, int[] iArr) {
        Intrinsics.checkNotNullParameter(strArr, "<unused var>");
        Intrinsics.checkNotNullParameter(iArr, "grantResults");
        if (i2 != i) {
            return false;
        }
        promise.resolve(PermissionStatus.INSTANCE.fromPermissionStatus(!(iArr.length == 0) ? iArr[0] : -1).getUnionValue());
        return true;
    }

    @ReactMethod
    public final void requestCameraPermission(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        requestPermission("android.permission.CAMERA", promise);
    }

    @ReactMethod
    public final void requestMicrophonePermission(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        requestPermission("android.permission.RECORD_AUDIO", promise);
    }

    @ReactMethod
    public final void requestLocationPermission(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        requestPermission("android.permission.ACCESS_FINE_LOCATION", promise);
    }
}
