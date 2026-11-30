package com.disney.wdpro.eservices_ui.olci.domain.usecase;

import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.domain.usecase.CommitCheckInDataUseCase", f = "CommitCheckInDataUseCase.kt", i = {0, 0}, l = {40}, m = "invoke-0E7RQCE", n = {OlciNewRelicUtils.CHECK_IN_SOURCE, "byPassCardAuth"}, s = {"L$0", "Z$0"}, v = 1)
final class CommitCheckInDataUseCase$invoke$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CommitCheckInDataUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CommitCheckInDataUseCase$invoke$1(CommitCheckInDataUseCase commitCheckInDataUseCase, Continuation<? super CommitCheckInDataUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = commitCheckInDataUseCase;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= BluetoothController.ERROR;
        Object objM239invoke0E7RQCE = this.this$0.m239invoke0E7RQCE(null, false, this);
        return objM239invoke0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM239invoke0E7RQCE : Result.box-impl(objM239invoke0E7RQCE);
    }
}
