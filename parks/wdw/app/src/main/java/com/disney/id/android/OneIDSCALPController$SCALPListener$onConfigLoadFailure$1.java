package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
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

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.disney.id.android.OneIDSCALPController$SCALPListener$onConfigLoadFailure$1", f = "OneIDSCALPController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OneIDSCALPController$SCALPListener$onConfigLoadFailure$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ OneIDSCALPController.SCALPListener this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OneIDSCALPController$SCALPListener$onConfigLoadFailure$1(OneIDSCALPController.SCALPListener sCALPListener, Continuation<? super OneIDSCALPController$SCALPListener$onConfigLoadFailure$1> continuation) {
        super(2, continuation);
        this.this$0 = sCALPListener;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new OneIDSCALPController$SCALPListener$onConfigLoadFailure$1(this.this$0, continuation);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.getController().setLoaded(SCALPController.SiteConfigDownloadStatus.FailedToDownload);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
