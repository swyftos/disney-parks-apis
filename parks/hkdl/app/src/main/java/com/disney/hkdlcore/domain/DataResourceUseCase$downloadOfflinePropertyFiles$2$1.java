package com.disney.hkdlcore.domain;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.hkdlcore.domain.DataResourceUseCase$downloadOfflinePropertyFiles$2$1", f = "DataResourceUseCase.kt", i = {0, 0, 0}, l = {493}, m = "invokeSuspend", n = {"localePath", "updatedRemotePath", "filePath"}, s = {"L$0", "L$1", "L$2"}, v = 1)
final class DataResourceUseCase$downloadOfflinePropertyFiles$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
    final /* synthetic */ String $locale;
    final /* synthetic */ String $remotePath;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DataResourceUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DataResourceUseCase$downloadOfflinePropertyFiles$2$1(String str, String str2, DataResourceUseCase dataResourceUseCase, Continuation<? super DataResourceUseCase$downloadOfflinePropertyFiles$2$1> continuation) {
        super(2, continuation);
        this.$locale = str;
        this.$remotePath = str2;
        this.this$0 = dataResourceUseCase;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DataResourceUseCase$downloadOfflinePropertyFiles$2$1(this.$locale, this.$remotePath, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        if (StringsKt.isBlank(this.$locale)) {
            str = C4Constants.LogDomain.DEFAULT;
        } else {
            str = "/" + this.$locale + "/";
        }
        String str2 = str;
        String str3 = this.$remotePath + ".json";
        String str4 = this.$remotePath + "_" + this.$locale + ".json";
        DataResourceUseCase dataResourceUseCase = this.this$0;
        String fileName = dataResourceUseCase.dataFileRepository.formatFileName(str4);
        this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
        this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
        this.L$2 = SpillingKt.nullOutSpilledVariable(str4);
        this.label = 1;
        Object objDownloadFile$default = DataResourceUseCase.downloadFile$default(dataResourceUseCase, str3, fileName, str2, false, this, 8, null);
        return objDownloadFile$default == coroutine_suspended ? coroutine_suspended : objDownloadFile$default;
    }

    public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
