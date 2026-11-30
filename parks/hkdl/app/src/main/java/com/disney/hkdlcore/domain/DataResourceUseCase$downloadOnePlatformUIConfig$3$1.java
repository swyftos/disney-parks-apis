package com.disney.hkdlcore.domain;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.hkdlcore.domain.DataResourceUseCase$downloadOnePlatformUIConfig$3$1", f = "DataResourceUseCase.kt", i = {}, l = {442}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class DataResourceUseCase$downloadOnePlatformUIConfig$3$1 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $fileName;
    final /* synthetic */ String $filePath;
    int label;
    final /* synthetic */ DataResourceUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DataResourceUseCase$downloadOnePlatformUIConfig$3$1(DataResourceUseCase dataResourceUseCase, String str, String str2, Continuation<? super DataResourceUseCase$downloadOnePlatformUIConfig$3$1> continuation) {
        super(2, continuation);
        this.this$0 = dataResourceUseCase;
        this.$filePath = str;
        this.$fileName = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DataResourceUseCase$downloadOnePlatformUIConfig$3$1(this.this$0, this.$filePath, this.$fileName, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DataResourceUseCase dataResourceUseCase = this.this$0;
            String str = this.$filePath;
            String str2 = this.$fileName;
            this.label = 1;
            obj = DataResourceUseCase.downloadFile$default(dataResourceUseCase, str, str2, null, false, this, 4, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(obj != null);
    }

    public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
