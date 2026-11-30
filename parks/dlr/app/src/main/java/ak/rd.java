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
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline$emitJSONObject$1", f = "AnalyticsPipeline.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
public final class rd extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int o;
    public final /* synthetic */ rc p;
    public final /* synthetic */ JSONObject q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd(rc rcVar, JSONObject jSONObject, Continuation<? super rd> continuation) {
        super(2, continuation);
        this.p = rcVar;
        this.q = jSONObject;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new rd(this.p, this.q, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new rd(this.p, this.q, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.o;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zm0.c0<JSONObject> c0Var = this.p.f;
            JSONObject jSONObject = this.q;
            this.o = 1;
            if (c0Var.emit(jSONObject, this) == coroutine_suspended) {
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
