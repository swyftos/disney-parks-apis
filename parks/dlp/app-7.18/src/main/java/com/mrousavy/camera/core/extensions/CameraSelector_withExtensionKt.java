package com.mrousavy.camera.core.extensions;

import android.content.Context;
import android.util.Log;
import androidx.camera.core.CameraSelector;
import androidx.camera.extensions.ExtensionsManager;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.core.content.ContextCompat;
import com.google.common.util.concurrent.ListenableFuture;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a<\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/camera/core/CameraSelector;", "Landroid/content/Context;", TCEventPropertiesNames.TCE_CONTEXT, "Landroidx/camera/lifecycle/ProcessCameraProvider;", "provider", "", "needsImageAnalysis", "", "extension", "", "extensionDebugName", "withExtension", "(Landroidx/camera/core/CameraSelector;Landroid/content/Context;Landroidx/camera/lifecycle/ProcessCameraProvider;ZILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CameraSelector_withExtensionKt {

    /* JADX INFO: renamed from: com.mrousavy.camera.core.extensions.CameraSelector_withExtensionKt$withExtension$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CameraSelector_withExtensionKt.withExtension(null, null, null, false, 0, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object withExtension(@NotNull CameraSelector cameraSelector, @NotNull Context context, @NotNull ProcessCameraProvider processCameraProvider, boolean z, int i, @NotNull String str, @NotNull Continuation<? super CameraSelector> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objAwait);
            Log.i("CameraSelector", str + " is enabled, looking up vendor " + str + " extension...");
            Executor mainExecutor = ContextCompat.getMainExecutor(context);
            Intrinsics.checkNotNullExpressionValue(mainExecutor, "getMainExecutor(...)");
            ListenableFuture instanceAsync = ExtensionsManager.getInstanceAsync(context, processCameraProvider);
            Intrinsics.checkNotNullExpressionValue(instanceAsync, "getInstanceAsync(...)");
            anonymousClass1.L$0 = cameraSelector;
            anonymousClass1.L$1 = str;
            anonymousClass1.Z$0 = z;
            anonymousClass1.I$0 = i;
            anonymousClass1.label = 1;
            objAwait = ListenableFuture_awaitKt.await(instanceAsync, mainExecutor, anonymousClass1);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = anonymousClass1.I$0;
            z = anonymousClass1.Z$0;
            str = (String) anonymousClass1.L$1;
            cameraSelector = (CameraSelector) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objAwait);
        }
        ExtensionsManager extensionsManager = (ExtensionsManager) objAwait;
        if (!extensionsManager.isExtensionAvailable(cameraSelector, i)) {
            return cameraSelector;
        }
        if (z && !extensionsManager.isImageAnalysisSupported(cameraSelector, i)) {
            Log.i("CameraSelector", "Device supports a " + str + " vendor extension, but we cannot use it since we need ImageAnalysis and this extension does not work with ImageAnalysis use-cases.");
            return cameraSelector;
        }
        Log.i("CameraSelector", "Device supports a " + str + " vendor extension! Enabling...");
        CameraSelector extensionEnabledCameraSelector = extensionsManager.getExtensionEnabledCameraSelector(cameraSelector, i);
        Intrinsics.checkNotNullExpressionValue(extensionEnabledCameraSelector, "getExtensionEnabledCameraSelector(...)");
        return extensionEnabledCameraSelector;
    }
}
