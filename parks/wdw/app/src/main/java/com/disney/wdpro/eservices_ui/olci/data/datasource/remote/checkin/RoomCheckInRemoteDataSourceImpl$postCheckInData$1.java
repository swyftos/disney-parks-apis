package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin.RoomCheckInRemoteDataSourceImpl", f = "RoomCheckInRemoteDataSourceImpl.kt", i = {0, 0, 0}, l = {39}, m = "postCheckInData-BWLJW6A", n = {"guestCheckInDetails", "checkInSourceProcess", "byPassCardAuth"}, s = {"L$0", "L$1", "Z$0"}, v = 1)
final class RoomCheckInRemoteDataSourceImpl$postCheckInData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RoomCheckInRemoteDataSourceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RoomCheckInRemoteDataSourceImpl$postCheckInData$1(RoomCheckInRemoteDataSourceImpl roomCheckInRemoteDataSourceImpl, Continuation<? super RoomCheckInRemoteDataSourceImpl$postCheckInData$1> continuation) {
        super(continuation);
        this.this$0 = roomCheckInRemoteDataSourceImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo54postCheckInDataBWLJW6A = this.this$0.mo54postCheckInDataBWLJW6A(null, null, false, this);
        return objMo54postCheckInDataBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo54postCheckInDataBWLJW6A : Result.box-impl(objMo54postCheckInDataBWLJW6A);
    }
}
