package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin.RoomCheckInRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.service.model.resort.ResortItem;
import fb.m;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlin/Result;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.CheckInRepositoryImpl$fetchRemoteData$2$deferredRoomCheckIn$1", f = "CheckInRepositoryImpl.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {}, v = 1)
@SourceDebugExtension({"SMAP\nCheckInRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/repository/CheckInRepositoryImpl$fetchRemoteData$2$deferredRoomCheckIn$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,444:1\n1#2:445\n*E\n"})
final class CheckInRepositoryImpl$fetchRemoteData$2$deferredRoomCheckIn$1 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends RoomCheckInDetails>>, Object> {
    final /* synthetic */ String $localeAsString;
    final /* synthetic */ String $reservationNumber;
    final /* synthetic */ ResortItem $resortItem;
    final /* synthetic */ String $sourceCheckIn;
    int label;
    final /* synthetic */ CheckInRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInRepositoryImpl$fetchRemoteData$2$deferredRoomCheckIn$1(CheckInRepositoryImpl checkInRepositoryImpl, String str, ResortItem resortItem, String str2, String str3, Continuation<? super CheckInRepositoryImpl$fetchRemoteData$2$deferredRoomCheckIn$1> continuation) {
        super(2, continuation);
        this.this$0 = checkInRepositoryImpl;
        this.$reservationNumber = str;
        this.$resortItem = resortItem;
        this.$sourceCheckIn = str2;
        this.$localeAsString = str3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckInRepositoryImpl$fetchRemoteData$2$deferredRoomCheckIn$1(this.this$0, this.$reservationNumber, this.$resortItem, this.$sourceCheckIn, this.$localeAsString, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    public final Object invokeSuspend(Object obj) {
        Object objMo151getCheckInDataBWLJW6A;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RoomCheckInRemoteDataSource roomCheckInRemoteDataSource = this.this$0.roomCheckInRemoteDataSource;
            String reservationNumber = this.$reservationNumber;
            if (reservationNumber == null) {
                reservationNumber = this.$resortItem.getReservationNumber();
            } else {
                if (!m.b(reservationNumber)) {
                    reservationNumber = null;
                }
                if (reservationNumber == null) {
                    reservationNumber = this.$resortItem.getReservationNumber();
                }
            }
            Intrinsics.checkNotNull(reservationNumber);
            String str = this.$sourceCheckIn;
            String str2 = this.$localeAsString;
            this.label = 1;
            objMo151getCheckInDataBWLJW6A = roomCheckInRemoteDataSource.mo151getCheckInDataBWLJW6A(reservationNumber, str, str2, this);
            if (objMo151getCheckInDataBWLJW6A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo151getCheckInDataBWLJW6A = ((Result) obj).unbox-impl();
        }
        return Result.box-impl(objMo151getCheckInDataBWLJW6A);
    }

    public final Object invoke(p0 p0Var, Continuation<? super Result<? extends RoomCheckInDetails>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
