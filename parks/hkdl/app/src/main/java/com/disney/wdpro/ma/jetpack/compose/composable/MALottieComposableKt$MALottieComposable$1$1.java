package com.disney.wdpro.ma.jetpack.compose.composable;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "<unused var>", "", ""}, k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.ma.jetpack.compose.composable.MALottieComposableKt$MALottieComposable$1$1", f = "MALottieComposable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MALottieComposableKt$MALottieComposable$1$1 extends SuspendLambda implements Function3<Integer, Throwable, Continuation<? super Boolean>, Object> {
    int label;

    MALottieComposableKt$MALottieComposable$1$1(Continuation<? super MALottieComposableKt$MALottieComposable$1$1> continuation) {
        super(3, continuation);
    }

    public final Object invoke(int i, Throwable th, Continuation<? super Boolean> continuation) {
        return new MALottieComposableKt$MALottieComposable$1$1(continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(false);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke(((Number) obj).intValue(), (Throwable) obj2, (Continuation<? super Boolean>) obj3);
    }
}
