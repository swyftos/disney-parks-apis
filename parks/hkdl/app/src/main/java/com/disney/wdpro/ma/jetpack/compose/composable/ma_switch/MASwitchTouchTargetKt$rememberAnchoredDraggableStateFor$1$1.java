package com.disney.wdpro.ma.jetpack.compose.composable.ma_switch;

import c0.l;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import z.u2;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitchTouchTargetKt$rememberAnchoredDraggableStateFor$1$1", f = "MASwitchTouchTarget.kt", i = {}, l = {426}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MASwitchTouchTargetKt$rememberAnchoredDraggableStateFor$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ l<T> $anchoredDraggableState;
    final /* synthetic */ T $value;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MASwitchTouchTargetKt$rememberAnchoredDraggableStateFor$1$1(T t, l<T> lVar, Continuation<? super MASwitchTouchTargetKt$rememberAnchoredDraggableStateFor$1$1> continuation) {
        super(2, continuation);
        this.$value = t;
        this.$anchoredDraggableState = lVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MASwitchTouchTargetKt$rememberAnchoredDraggableStateFor$1$1(this.$value, this.$anchoredDraggableState, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!Intrinsics.areEqual(this.$value, this.$anchoredDraggableState.q())) {
                l<T> lVar = this.$anchoredDraggableState;
                T t = this.$value;
                u2 u2Var = MASwitchTouchTargetKt.AnimationSpec;
                this.label = 1;
                if (androidx.compose.foundation.gestures.a.u(lVar, t, u2Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
