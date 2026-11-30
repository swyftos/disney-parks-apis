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
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.processing.TelemetryManager$flushTelemetryService$1", f = "TelemetryManager.kt", i = {}, l = {253}, m = "invokeSuspend", n = {}, s = {})
public final class dd extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int o;
    public final /* synthetic */ nc p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(nc ncVar, Continuation<? super dd> continuation) {
        super(2, continuation);
        this.p = ncVar;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new dd(this.p, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new dd(this.p, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.o;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                nc ncVar = this.p;
                this.o = 1;
                if (nc.a(ncVar, "forced", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            rg rgVar = this.p.a;
            rgVar.a.clear();
            rgVar.b.clear();
            rgVar.c = new JSONObject();
            rgVar.d = new JSONObject();
            rgVar.e = new JSONObject();
            rgVar.f = new JSONObject();
            this.p.i.f("Flush & stop Telemetry service");
        } catch (Exception e) {
            wd.a(this.p.i, "Failed to process report when flush Telemetry service", e);
        }
        return Unit.INSTANCE;
    }
}
