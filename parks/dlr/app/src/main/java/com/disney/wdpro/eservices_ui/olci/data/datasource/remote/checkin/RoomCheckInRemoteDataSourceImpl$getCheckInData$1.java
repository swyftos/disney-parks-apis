package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin;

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
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin.RoomCheckInRemoteDataSourceImpl", f = "RoomCheckInRemoteDataSourceImpl.kt", i = {0, 0, 0}, l = {20}, m = "getCheckInData-BWLJW6A", n = {RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "checkInSourceProcess", "localeAsString"}, s = {"L$0", "L$1", "L$2"}, v = 1)
final class RoomCheckInRemoteDataSourceImpl$getCheckInData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RoomCheckInRemoteDataSourceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RoomCheckInRemoteDataSourceImpl$getCheckInData$1(RoomCheckInRemoteDataSourceImpl roomCheckInRemoteDataSourceImpl, Continuation<? super RoomCheckInRemoteDataSourceImpl$getCheckInData$1> continuation) {
        super(continuation);
        this.this$0 = roomCheckInRemoteDataSourceImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= BluetoothController.ERROR;
        Object objMo151getCheckInDataBWLJW6A = this.this$0.mo151getCheckInDataBWLJW6A(null, null, null, this);
        return objMo151getCheckInDataBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo151getCheckInDataBWLJW6A : Result.box-impl(objMo151getCheckInDataBWLJW6A);
    }
}
