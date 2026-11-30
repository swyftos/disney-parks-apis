package yj;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline$1", f = "AnalyticsPipeline.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
public final class pc extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ rc k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc(rc rcVar, Continuation<? super pc> continuation) {
        super(2, continuation);
        this.k = rcVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pc(this.k, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new pc(this.k, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.j;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            rc rcVar = this.k;
            ln0.i<JSONObject> iVar = rcVar.e;
            ln0.c0<JSONObject> c0Var = rcVar.f;
            this.j = 1;
            if (iVar.collect(c0Var, this) == coroutine_suspended) {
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
