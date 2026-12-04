package com.mrousavy.camera.core;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.FocusMeteringResult;
import androidx.camera.core.MeteringPoint;
import com.google.common.util.concurrent.ListenableFuture;
import com.mrousavy.camera.core.extensions.ListenableFuture_awaitKt;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0087@¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"focus", "", "Lcom/mrousavy/camera/core/CameraSession;", "meteringPoint", "Landroidx/camera/core/MeteringPoint;", "(Lcom/mrousavy/camera/core/CameraSession;Landroidx/camera/core/MeteringPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CameraSession_FocusKt {

    /* JADX INFO: renamed from: com.mrousavy.camera.core.CameraSession_FocusKt$focus$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CameraSession_FocusKt.focus(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @SuppressLint({"RestrictedApi"})
    @Nullable
    public static final Object focus(@NotNull CameraSession cameraSession, @NotNull MeteringPoint meteringPoint, @NotNull Continuation<? super Unit> continuation) throws FocusNotSupportedError, FocusCanceledError, CameraNotReadyError {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                Camera camera = cameraSession.getCamera();
                if (camera == null) {
                    throw new CameraNotReadyError();
                }
                FocusMeteringAction focusMeteringActionBuild = new FocusMeteringAction.Builder(meteringPoint).build();
                Intrinsics.checkNotNullExpressionValue(focusMeteringActionBuild, "build(...)");
                if (!camera.getCameraInfo().isFocusMeteringSupported(focusMeteringActionBuild)) {
                    throw new FocusNotSupportedError();
                }
                List meteringPointsAf = focusMeteringActionBuild.getMeteringPointsAf();
                Intrinsics.checkNotNullExpressionValue(meteringPointsAf, "getMeteringPointsAf(...)");
                Log.i(CameraSession.TAG, "Focusing to " + CollectionsKt.joinToString$default(meteringPointsAf, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mrousavy.camera.core.CameraSession_FocusKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return CameraSession_FocusKt.focus$lambda$0((MeteringPoint) obj);
                    }
                }, 31, (Object) null) + "...");
                ListenableFuture listenableFutureStartFocusAndMetering = camera.getCameraControl().startFocusAndMetering(focusMeteringActionBuild);
                Intrinsics.checkNotNullExpressionValue(listenableFutureStartFocusAndMetering, "startFocusAndMetering(...)");
                ExecutorService cameraExecutor = CameraQueues.INSTANCE.getCameraExecutor();
                anonymousClass1.label = 1;
                objAwait = ListenableFuture_awaitKt.await(listenableFutureStartFocusAndMetering, cameraExecutor, anonymousClass1);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
            }
            if (((FocusMeteringResult) objAwait).isFocusSuccessful()) {
                Log.i(CameraSession.TAG, "Focused successfully!");
            } else {
                Log.i(CameraSession.TAG, "Focus failed.");
            }
            return Unit.INSTANCE;
        } catch (CameraControl.OperationCanceledException unused) {
            throw new FocusCanceledError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence focus$lambda$0(MeteringPoint meteringPoint) {
        return "(" + meteringPoint.getX() + ", " + meteringPoint.getY() + ")";
    }
}
