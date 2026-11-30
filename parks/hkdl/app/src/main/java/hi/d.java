package hi;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.compose.analytics.instrumentation.HeapInstrumentation$instrumentModifierVerticalScrollInternal$1$scrollWatcher$2$1$1", f = "HeapInstrumentation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    public final /* synthetic */ fi.d j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(fi.d dVar, Continuation<? super d> continuation) {
        super(2, continuation);
        this.j = dVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(this.j, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new d(this.j, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.j.i();
        return Unit.INSTANCE;
    }
}
