package com.disney.hkdlcore.views.selfie;

import android.graphics.Bitmap;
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

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.hkdlcore.views.selfie.SelfieActivity$startSelfieCamera$1$1$1", f = "SelfieActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class SelfieActivity$startSelfieCamera$1$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
    final /* synthetic */ Bitmap $it;
    final /* synthetic */ SelfieActivity $this_runCatching;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelfieActivity$startSelfieCamera$1$1$1(SelfieActivity selfieActivity, Bitmap bitmap, Continuation<? super SelfieActivity$startSelfieCamera$1$1$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = selfieActivity;
        this.$it = bitmap;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelfieActivity$startSelfieCamera$1$1$1(this.$this_runCatching, this.$it, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$this_runCatching.bitmapToBase64(this.$it);
    }

    public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
