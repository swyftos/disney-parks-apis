package com.mrousavy.camera.react;

import android.content.res.Resources;
import androidx.camera.core.MeteringPoint;
import androidx.camera.view.PreviewView;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.mrousavy.camera.core.CameraSession;
import com.mrousavy.camera.core.CameraSession_FocusKt;
import com.mrousavy.camera.core.FocusRequiresPreviewError;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"focus", "", "Lcom/mrousavy/camera/react/CameraView;", "pointMap", "Lcom/facebook/react/bridge/ReadableMap;", "(Lcom/mrousavy/camera/react/CameraView;Lcom/facebook/react/bridge/ReadableMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCameraView+Focus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraView+Focus.kt\ncom/mrousavy/camera/react/CameraView_FocusKt\n+ 2 runOnUiThread.kt\ncom/mrousavy/camera/core/utils/RunOnUiThreadKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,20:1\n9#2,6:21\n15#2,6:36\n351#3,9:27\n360#3,2:42\n*S KotlinDebug\n*F\n+ 1 CameraView+Focus.kt\ncom/mrousavy/camera/react/CameraView_FocusKt\n*L\n14#1:21,6\n14#1:36,6\n14#1:27,9\n14#1:42,2\n*E\n"})
public final class CameraView_FocusKt {

    /* JADX INFO: renamed from: com.mrousavy.camera.react.CameraView_FocusKt$focus$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        double D$0;
        double D$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CameraView_FocusKt.focus(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object focus(@NotNull CameraView cameraView, @NotNull ReadableMap readableMap, @NotNull Continuation<? super Unit> continuation) throws FocusRequiresPreviewError {
        AnonymousClass1 anonymousClass1;
        Object objCreatePoint;
        CameraSession cameraSession;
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
        Object result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(result);
            final double d = readableMap.getDouble("x");
            final double d2 = readableMap.getDouble("y");
            final PreviewView previewView = cameraView.getPreviewView();
            if (previewView != null) {
                if (UiThreadUtil.isOnUiThread()) {
                    float f = Resources.getSystem().getDisplayMetrics().density;
                    objCreatePoint = previewView.getMeteringPointFactory().createPoint(((float) d) * f, ((float) d2) * f);
                } else {
                    anonymousClass1.L$0 = cameraView;
                    anonymousClass1.L$1 = previewView;
                    anonymousClass1.D$0 = d;
                    anonymousClass1.D$1 = d2;
                    anonymousClass1.label = 1;
                    final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass1), 1);
                    cancellableContinuationImpl.initCancellability();
                    UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.mrousavy.camera.react.CameraView_FocusKt$focus$$inlined$runOnUiThreadAndWait$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!cancellableContinuationImpl.isCancelled()) {
                                float f2 = Resources.getSystem().getDisplayMetrics().density;
                                cancellableContinuationImpl.resumeWith(Result.constructor-impl(previewView.getMeteringPointFactory().createPoint(((float) d) * f2, ((float) d2) * f2)));
                                return;
                            }
                            throw new CancellationException();
                        }
                    });
                    result = cancellableContinuationImpl.getResult();
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
                    }
                    if (result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                Intrinsics.checkNotNullExpressionValue(objCreatePoint, "runOnUiThreadAndWait(...)");
                cameraSession = cameraView.getCameraSession();
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 2;
                if (CameraSession_FocusKt.focus(cameraSession, (MeteringPoint) objCreatePoint, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            throw new FocusRequiresPreviewError();
        }
        if (i2 == 1) {
            cameraView = (CameraView) anonymousClass1.L$0;
            ResultKt.throwOnFailure(result);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(result);
        }
        return Unit.INSTANCE;
        objCreatePoint = result;
        Intrinsics.checkNotNullExpressionValue(objCreatePoint, "runOnUiThreadAndWait(...)");
        cameraSession = cameraView.getCameraSession();
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 2;
        if (CameraSession_FocusKt.focus(cameraSession, (MeteringPoint) objCreatePoint, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
