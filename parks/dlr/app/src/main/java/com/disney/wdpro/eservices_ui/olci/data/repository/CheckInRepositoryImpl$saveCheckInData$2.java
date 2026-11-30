package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin.RoomCheckInRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.GuestCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.CheckInRepositoryImpl$saveCheckInData$2", f = "CheckInRepositoryImpl.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CheckInRepositoryImpl$saveCheckInData$2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends Boolean>>, Object> {
    final /* synthetic */ boolean $byPassCardAuth;
    final /* synthetic */ String $checkInSourceProcess;
    final /* synthetic */ GuestCheckInDetails $guestCheckInDetails;
    int label;
    final /* synthetic */ CheckInRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInRepositoryImpl$saveCheckInData$2(CheckInRepositoryImpl checkInRepositoryImpl, GuestCheckInDetails guestCheckInDetails, String str, boolean z, Continuation<? super CheckInRepositoryImpl$saveCheckInData$2> continuation) {
        super(1, continuation);
        this.this$0 = checkInRepositoryImpl;
        this.$guestCheckInDetails = guestCheckInDetails;
        this.$checkInSourceProcess = str;
        this.$byPassCardAuth = z;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CheckInRepositoryImpl$saveCheckInData$2(this.this$0, this.$guestCheckInDetails, this.$checkInSourceProcess, this.$byPassCardAuth, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objMo152postCheckInDataBWLJW6A;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RoomCheckInRemoteDataSource roomCheckInRemoteDataSource = this.this$0.roomCheckInRemoteDataSource;
                GuestCheckInDetails guestCheckInDetails = this.$guestCheckInDetails;
                String str = this.$checkInSourceProcess;
                boolean z = this.$byPassCardAuth;
                this.label = 1;
                objMo152postCheckInDataBWLJW6A = roomCheckInRemoteDataSource.mo152postCheckInDataBWLJW6A(guestCheckInDetails, str, z, this);
                if (objMo152postCheckInDataBWLJW6A == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objMo152postCheckInDataBWLJW6A = ((Result) obj).unbox-impl();
            }
        } catch (IOException e) {
            Result.Companion companion = Result.Companion;
            objMo152postCheckInDataBWLJW6A = Result.constructor-impl(ResultKt.createFailure(new CheckInException(e.getMessage())));
        }
        return Result.box-impl(objMo152postCheckInDataBWLJW6A);
    }

    public final Object invoke(Continuation<? super Result<Boolean>> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
