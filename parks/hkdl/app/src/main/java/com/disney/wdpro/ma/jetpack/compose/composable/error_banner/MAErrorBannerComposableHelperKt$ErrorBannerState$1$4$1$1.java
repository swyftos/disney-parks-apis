package com.disney.wdpro.ma.jetpack.compose.composable.error_banner;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposableHelperKt$ErrorBannerState$1$4$1$1", f = "MAErrorBannerComposableHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MAErrorBannerComposableHelperKt$ErrorBannerState$1$4$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Visibility $shouldDisplayBannerWithCloseRetry;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MAErrorBannerComposableHelperKt$ErrorBannerState$1$4$1$1(Visibility visibility, Continuation<? super MAErrorBannerComposableHelperKt$ErrorBannerState$1$4$1$1> continuation) {
        super(2, continuation);
        this.$shouldDisplayBannerWithCloseRetry = visibility;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MAErrorBannerComposableHelperKt$ErrorBannerState$1$4$1$1(this.$shouldDisplayBannerWithCloseRetry, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Visibility visibility = this.$shouldDisplayBannerWithCloseRetry;
        visibility.setValue(!visibility.getValue());
        System.out.println((Object) ("Close retry Message Banner state  " + this.$shouldDisplayBannerWithCloseRetry));
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
