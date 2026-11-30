package ak;

import android.app.Activity;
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
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.explanation.LongSnapshotExplanationLayoutManager$displayExplanation$1", f = "LongSnapshotExplanationLayoutManager.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
public final class mf extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public hj o;
    public mg p;
    public int q;
    public final /* synthetic */ mg r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf(mg mgVar, Continuation<? super mf> continuation) {
        super(2, continuation);
        this.r = mgVar;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new mf(this.r, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new mf(this.r, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        hj hjVar;
        mg mgVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.q;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mg mgVar2 = this.r;
            hjVar = new hj();
            mg mgVar3 = this.r;
            Activity activity = mgVar3.a.a.get();
            if (activity != null) {
                this.o = hjVar;
                this.p = mgVar2;
                this.q = 1;
                if (hjVar.a(activity, mgVar3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            mgVar = mgVar2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mgVar = this.p;
            hjVar = this.o;
            ResultKt.throwOnFailure(obj);
        }
        mgVar.d = hjVar;
        mg mgVar4 = this.r;
        fi fiVar = mgVar4.e;
        if (fiVar != null) {
            fiVar.invoke(new sj(new kk.a(uh.p.contentsquare_snapshot_explanation_title), new kk.a(uh.p.contentsquare_snapshot_explanation_message), new s1.b(uh.m.contentsquare_swipe_up), new dj(uh.p.contentsquare_snapshot_explanation_button, new ag(mgVar4)), null, 16));
        }
        return Unit.INSTANCE;
    }
}
