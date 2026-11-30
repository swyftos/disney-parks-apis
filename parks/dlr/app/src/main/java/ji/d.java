package ji;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.compose.analytics.instrumentation.HeapInstrumentation$instrumentModifierVerticalScrollInternal$1$scrollWatcher$2$1$1", f = "HeapInstrumentation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    public final /* synthetic */ hi.d o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(hi.d dVar, Continuation<? super d> continuation) {
        super(2, continuation);
        this.o = dVar;
    }

    @NotNull
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(this.o, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new d(this.o, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.o.i();
        return Unit.INSTANCE;
    }
}
