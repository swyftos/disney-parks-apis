package androidx.activity.compose;

import androidx.activity.FullyDrawnReporter;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ReportDrawn.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$1$1", f = "ReportDrawn.kt", i = {0}, l = {159}, m = "invokeSuspend", n = {"$this$reportWhenComplete$iv"}, s = {"L$0"})
final class ReportDrawnKt$ReportDrawnAfter$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
    final /* synthetic */ FullyDrawnReporter $fullyDrawnReporter;
    Object L$0;
    int label;

    ReportDrawnKt$ReportDrawnAfter$1$1(FullyDrawnReporter r1, Function1<? super Continuation<? super Unit>, ? extends Object> r2, Continuation<? super ReportDrawnKt$ReportDrawnAfter$1$1> r3) {
        this.$fullyDrawnReporter = r1;
        this.$block = r2;
        super(2, r3);
    }

    public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
        return new ReportDrawnKt$ReportDrawnAfter$1$1(this.$fullyDrawnReporter, this.$block, r3);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((CoroutineScope) r1, (Continuation) r2);
    }

    public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
        return create(r1, r2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object r6) {
        Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r1 = this.label;
        if (r1 == 0) goto L12;
        if (r1 != 1) goto L11;
        FullyDrawnReporter r5 = (FullyDrawnReporter) this.L$0;
        ResultKt.throwOnFailure(r6);     // Catch: Throwable -> L8
    L19:
        r5.removeReporter();
    L21:
        return Unit.INSTANCE;
    L8:
        Throwable th = th;
    L24:
        r5.removeReporter();
        throw th;
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        ResultKt.throwOnFailure(r6);
        FullyDrawnReporter r7 = this.$fullyDrawnReporter;
        Function1<Continuation<? super Unit>, Object> r2 = this.$block;
        r7.addReporter();
        if (r7.isFullyDrawnReported() == true) goto L21;
        this.L$0 = r7;     // Catch: Throwable -> L22
        this.label = 1;     // Catch: Throwable -> L22
        if (r2.invoke((Continuation) this) != r0) goto L18;
        return r0;
    L18:
        r5 = r7;
    L22:
        th = move-exception;
        th = th;
        r5 = r7;
        goto L24
    }
}
