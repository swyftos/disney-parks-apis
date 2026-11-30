package yj;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayViewModel$captureComposeLazySnapshot$1", f = "OverlayViewModel.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
public final class la extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ xd k;
    public final /* synthetic */ si.b l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la(xd xdVar, si.b bVar, Continuation<? super la> continuation) {
        super(2, continuation);
        this.k = xdVar;
        this.l = bVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new la(this.k, this.l, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new la(this.k, this.l, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.j;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            h9 h9Var = this.k.e;
            si.b bVar = this.l;
            this.j = 1;
            h9Var.getClass();
            Object objG = kotlinx.coroutines.i.g(kotlinx.coroutines.g1.c(), new w8(h9Var, bVar, null), this);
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
