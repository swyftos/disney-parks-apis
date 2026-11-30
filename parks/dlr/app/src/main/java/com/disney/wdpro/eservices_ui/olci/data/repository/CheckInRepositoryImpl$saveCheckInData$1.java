package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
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
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.CheckInRepositoryImpl", f = "CheckInRepositoryImpl.kt", i = {0, 0, 0}, l = {83}, m = "saveCheckInData-BWLJW6A", n = {"guestCheckInDetails", "checkInSourceProcess", "byPassCardAuth"}, s = {"L$0", "L$1", "Z$0"}, v = 1)
final class CheckInRepositoryImpl$saveCheckInData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CheckInRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInRepositoryImpl$saveCheckInData$1(CheckInRepositoryImpl checkInRepositoryImpl, Continuation<? super CheckInRepositoryImpl$saveCheckInData$1> continuation) {
        super(continuation);
        this.this$0 = checkInRepositoryImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= BluetoothController.ERROR;
        Object objMo171saveCheckInDataBWLJW6A = this.this$0.mo171saveCheckInDataBWLJW6A(null, null, false, this);
        return objMo171saveCheckInDataBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo171saveCheckInDataBWLJW6A : Result.box-impl(objMo171saveCheckInDataBWLJW6A);
    }
}
