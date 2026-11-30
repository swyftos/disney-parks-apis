package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin;

import com.disney.wdpro.eservices_ui.olci.data.dto.post.GuestCheckInDetails;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin.RoomCheckInRemoteDataSourceImpl$postCheckInData$2", f = "RoomCheckInRemoteDataSourceImpl.kt", i = {0, 0}, l = {46}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-RoomCheckInRemoteDataSourceImpl$postCheckInData$2$1"}, s = {"L$0", "I$0"}, v = 1)
final class RoomCheckInRemoteDataSourceImpl$postCheckInData$2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends Boolean>>, Object> {
    final /* synthetic */ boolean $byPassCardAuth;
    final /* synthetic */ String $checkInSourceProcess;
    final /* synthetic */ GuestCheckInDetails $guestCheckInDetails;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ RoomCheckInRemoteDataSourceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RoomCheckInRemoteDataSourceImpl$postCheckInData$2(RoomCheckInRemoteDataSourceImpl roomCheckInRemoteDataSourceImpl, GuestCheckInDetails guestCheckInDetails, String str, boolean z, Continuation<? super RoomCheckInRemoteDataSourceImpl$postCheckInData$2> continuation) {
        super(1, continuation);
        this.this$0 = roomCheckInRemoteDataSourceImpl;
        this.$guestCheckInDetails = guestCheckInDetails;
        this.$checkInSourceProcess = str;
        this.$byPassCardAuth = z;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RoomCheckInRemoteDataSourceImpl$postCheckInData$2(this.this$0, this.$guestCheckInDetails, this.$checkInSourceProcess, this.$byPassCardAuth, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RoomCheckInRemoteDataSourceImpl roomCheckInRemoteDataSourceImpl = this.this$0;
                GuestCheckInDetails guestCheckInDetails = this.$guestCheckInDetails;
                String str = this.$checkInSourceProcess;
                boolean z = this.$byPassCardAuth;
                Result.Companion companion = Result.Companion;
                w0<Boolean> w0VarPostRoomCheckInDetails = roomCheckInRemoteDataSourceImpl.roomCheckInApiClient.postRoomCheckInDetails(roomCheckInRemoteDataSourceImpl.profileUserInfoManager.getSwid(), guestCheckInDetails, str, z);
                this.L$0 = SpillingKt.nullOutSpilledVariable(roomCheckInRemoteDataSourceImpl);
                this.I$0 = 0;
                this.label = 1;
                obj = w0VarPostRoomCheckInDetails.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            obj2 = Result.constructor-impl(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Result.box-impl(obj2);
    }

    public final Object invoke(Continuation<? super Result<Boolean>> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
