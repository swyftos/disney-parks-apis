package com.disney.wdpro.ma.jetpack.compose.composable.loader;

import com.disney.wdpro.ma.jetpack.compose.composable.loader.data.MALoaderElapsedTimeConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.google.ar.core.ImageMetadata;
import k1.o1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.jetpack.compose.composable.loader.MALoaderComposableKt$MALoaderComposable$1$1$1", f = "MALoaderComposable.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MALoaderComposableKt$MALoaderComposable$1$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ MALoaderElapsedTimeConfig $it;
    final /* synthetic */ o1<TextWithAccessibility> $text$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MALoaderComposableKt$MALoaderComposable$1$1$1(MALoaderElapsedTimeConfig mALoaderElapsedTimeConfig, o1<TextWithAccessibility> o1Var, Continuation<? super MALoaderComposableKt$MALoaderComposable$1$1$1> continuation) {
        super(2, continuation);
        this.$it = mALoaderElapsedTimeConfig;
        this.$text$delegate = o1Var;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MALoaderComposableKt$MALoaderComposable$1$1$1(this.$it, this.$text$delegate, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long elapsedTimeInSeconds = this.$it.getElapsedTimeInSeconds() * ((long) 1000);
            this.label = 1;
            if (z0.b(elapsedTimeInSeconds, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$text$delegate.setValue(this.$it.getElapsedTimeText());
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
