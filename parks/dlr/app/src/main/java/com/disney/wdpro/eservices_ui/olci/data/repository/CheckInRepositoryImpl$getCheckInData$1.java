package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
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
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.CheckInRepositoryImpl", f = "CheckInRepositoryImpl.kt", i = {0, 0, 0, 0, 0}, l = {104}, m = "getCheckInData-hUnOzRk", n = {RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "sourceCheckIn", "localeAsString", "pageKey", "refreshData"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0"}, v = 1)
final class CheckInRepositoryImpl$getCheckInData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CheckInRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInRepositoryImpl$getCheckInData$1(CheckInRepositoryImpl checkInRepositoryImpl, Continuation<? super CheckInRepositoryImpl$getCheckInData$1> continuation) {
        super(continuation);
        this.this$0 = checkInRepositoryImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= BluetoothController.ERROR;
        Object objMo169getCheckInDatahUnOzRk = this.this$0.mo169getCheckInDatahUnOzRk(null, null, null, null, false, this);
        return objMo169getCheckInDatahUnOzRk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo169getCheckInDatahUnOzRk : Result.box-impl(objMo169getCheckInDatahUnOzRk);
    }
}
