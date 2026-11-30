package com.disney.hkdlcore.views.scanner;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.extensions.ContextExtKt;
import com.disney.hkdlcore.viewmodels.ScannerCameraState;
import com.disney.hkdlcore.viewmodels.ScannerCameraViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.hkdlcore.views.scanner.ScannerCameraComposableKt$ScannerCameraComposable$4$1", f = "ScannerCameraComposable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ScannerCameraComposableKt$ScannerCameraComposable$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ d.x<String, Boolean> $cameraPermissionLauncher;
    final /* synthetic */ Context $context;
    final /* synthetic */ ScannerCameraViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScannerCameraComposableKt$ScannerCameraComposable$4$1(Context context, ScannerCameraViewModel scannerCameraViewModel, d.x<String, Boolean> xVar, Continuation<? super ScannerCameraComposableKt$ScannerCameraComposable$4$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$viewModel = scannerCameraViewModel;
        this.$cameraPermissionLauncher = xVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScannerCameraComposableKt$ScannerCameraComposable$4$1(this.$context, this.$viewModel, this.$cameraPermissionLauncher, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (ContextExtKt.isDeviceHasCamera(this.$context)) {
            this.$cameraPermissionLauncher.a("android.permission.CAMERA");
        } else {
            this.$viewModel.setCameraState(ScannerCameraState.ScannerCameraViewDisabledState.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
