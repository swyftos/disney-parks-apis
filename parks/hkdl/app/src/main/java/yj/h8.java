package yj;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.ScrollViewCaptureUseCase$cancel$1", f = "ScrollViewCaptureUseCase.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
public final class h8 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ mb k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8(mb mbVar, Continuation<? super h8> continuation) {
        super(2, continuation);
        this.k = mbVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new h8(this.k, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new h8(this.k, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.j;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mb mbVar = this.k;
            this.j = 1;
            if (mbVar.b(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
