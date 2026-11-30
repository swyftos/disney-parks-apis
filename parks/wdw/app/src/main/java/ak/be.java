package ak;

import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.processing.TelemetryManager$terminateTelemetryService$1", f = "TelemetryManager.kt", i = {}, l = {233}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTelemetryManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryManager.kt\ncom/contentsquare/android/internal/core/telemetry/processing/TelemetryManager$terminateTelemetryService$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,279:1\n1855#2,2:280\n*S KotlinDebug\n*F\n+ 1 TelemetryManager.kt\ncom/contentsquare/android/internal/core/telemetry/processing/TelemetryManager$terminateTelemetryService$1\n*L\n232#1:280,2\n*E\n"})
public final class be extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public Iterator o;
    public int p;
    public final /* synthetic */ nc q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(nc ncVar, Continuation<? super be> continuation) {
        super(2, continuation);
        this.q = ncVar;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new be(this.q, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new be(this.q, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.p;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                it = this.q.j.iterator();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = this.o;
                ResultKt.throwOnFailure(obj);
            }
            while (it.hasNext()) {
                g9 g9Var = (g9) it.next();
                this.o = it;
                this.p = 1;
                if (g9Var.a(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            wd.a(this.q.i, "Failed to stop agent when terminate Telemetry service", e);
        }
        return Unit.INSTANCE;
    }
}
