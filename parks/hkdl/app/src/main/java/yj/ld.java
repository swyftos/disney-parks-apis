package yj;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayViewModel$resumeSnapshot$1", f = "OverlayViewModel.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
public final class ld extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ xd k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(xd xdVar, Continuation<? super ld> continuation) {
        super(2, continuation);
        this.k = xdVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ld(this.k, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ld(this.k, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0043  */
    public final Object invokeSuspend(Object obj) {
        Object objG;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.j;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mb mbVar = this.k.b;
            this.j = 1;
            mbVar.c.a.set(false);
            za zaVar = mbVar.e;
            if (zaVar != null) {
                mbVar.e = null;
                objG = kotlinx.coroutines.i.g(kotlinx.coroutines.g1.c(), new ca(zaVar, null), this);
                if (objG != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objG = Unit.INSTANCE;
                }
            } else {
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
