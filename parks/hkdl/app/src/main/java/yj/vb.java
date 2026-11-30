package yj;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayViewModel$captureRegularSnapshot$1", f = "OverlayViewModel.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
public final class vb extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ xd k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb(xd xdVar, Continuation<? super vb> continuation) {
        super(2, continuation);
        this.k = xdVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new vb(this.k, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new vb(this.k, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.j;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            lh lhVar = this.k.a;
            this.j = 1;
            lhVar.getClass();
            Object objG = kotlinx.coroutines.i.g(kotlinx.coroutines.g1.c(), new zg(lhVar, null), this);
            if (objG != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objG = Unit.INSTANCE;
            }
            if (objG == coroutine_suspended) {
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
