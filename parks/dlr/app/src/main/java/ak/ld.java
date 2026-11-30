package ak;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayViewModel$resumeSnapshot$1", f = "OverlayViewModel.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
public final class ld extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int o;
    public final /* synthetic */ xd p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(xd xdVar, Continuation<? super ld> continuation) {
        super(2, continuation);
        this.p = xdVar;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ld(this.p, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ld(this.p, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0043  */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objG;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.o;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mb mbVar = this.p.b;
            this.o = 1;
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
