package com.disney.wdpro.ma.orion.compose.ui.common.loader;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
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
import n1.b2;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1", f = "OrionVistaLoaderComposable.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ b2<TextWithAccessibility> $currentMessage$delegate;
    final /* synthetic */ TextWithAccessibility $elapsedMessage;
    final /* synthetic */ Long $elapsedThresholdSeconds;
    final /* synthetic */ TextWithAccessibility $message;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Long l, b2<TextWithAccessibility> b2Var, Continuation<? super OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1> continuation) {
        super(2, continuation);
        this.$message = textWithAccessibility;
        this.$elapsedMessage = textWithAccessibility2;
        this.$elapsedThresholdSeconds = l;
        this.$currentMessage$delegate = b2Var;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(this.$message, this.$elapsedMessage, this.$elapsedThresholdSeconds, this.$currentMessage$delegate, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Long l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$currentMessage$delegate.setValue(this.$message);
            if (this.$elapsedMessage != null && (l = this.$elapsedThresholdSeconds) != null) {
                long jLongValue = l.longValue() * 1000;
                this.label = 1;
                if (z0.b(jLongValue, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$currentMessage$delegate.setValue(this.$elapsedMessage);
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
