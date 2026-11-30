package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin.RoomCheckInRemoteDataSourceImpl$getCheckInData$2", f = "RoomCheckInRemoteDataSourceImpl.kt", i = {0, 0}, l = {28}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-RoomCheckInRemoteDataSourceImpl$getCheckInData$2$1"}, s = {"L$0", "I$0"}, v = 1)
final class RoomCheckInRemoteDataSourceImpl$getCheckInData$2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends RoomCheckInDetails>>, Object> {
    final /* synthetic */ String $checkInSourceProcess;
    final /* synthetic */ String $localeAsString;
    final /* synthetic */ String $reservationNumber;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ RoomCheckInRemoteDataSourceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RoomCheckInRemoteDataSourceImpl$getCheckInData$2(String str, RoomCheckInRemoteDataSourceImpl roomCheckInRemoteDataSourceImpl, String str2, String str3, Continuation<? super RoomCheckInRemoteDataSourceImpl$getCheckInData$2> continuation) {
        super(1, continuation);
        this.$reservationNumber = str;
        this.this$0 = roomCheckInRemoteDataSourceImpl;
        this.$checkInSourceProcess = str2;
        this.$localeAsString = str3;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RoomCheckInRemoteDataSourceImpl$getCheckInData$2(this.$reservationNumber, this.this$0, this.$checkInSourceProcess, this.$localeAsString, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$reservationNumber.length() > 0) {
                    RoomCheckInRemoteDataSourceImpl roomCheckInRemoteDataSourceImpl = this.this$0;
                    String str = this.$reservationNumber;
                    String str2 = this.$checkInSourceProcess;
                    String str3 = this.$localeAsString;
                    Result.Companion companion = Result.Companion;
                    w0<RoomCheckInDetails> w0VarFetchRoomCheckInDetails = roomCheckInRemoteDataSourceImpl.roomCheckInApiClient.fetchRoomCheckInDetails(roomCheckInRemoteDataSourceImpl.profileUserInfoManager.getSwid(), str, str2, str3);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(roomCheckInRemoteDataSourceImpl);
                    this.I$0 = 0;
                    this.label = 1;
                    obj = w0VarFetchRoomCheckInDetails.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(new Throwable("Empty reservation number")));
                }
                return Result.box-impl(obj2);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            obj2 = Result.constructor-impl((RoomCheckInDetails) obj);
        } catch (Throwable th) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Result.box-impl(obj2);
    }

    public final Object invoke(Continuation<? super Result<? extends RoomCheckInDetails>> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
