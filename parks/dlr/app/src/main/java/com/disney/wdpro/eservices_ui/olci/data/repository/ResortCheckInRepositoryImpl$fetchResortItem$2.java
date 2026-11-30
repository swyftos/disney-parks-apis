package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.domain.CheckInException;
import com.disney.wdpro.eservices_ui.olci.domain.NotNetworkConnectionException;
import com.disney.wdpro.service.model.resort.ResortItem;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/disney/wdpro/service/model/resort/ResortItem;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.ResortCheckInRepositoryImpl$fetchResortItem$2", f = "ResortCheckInRepositoryImpl.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ResortCheckInRepositoryImpl$fetchResortItem$2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends ResortItem>>, Object> {
    final /* synthetic */ String $reservationNumber;
    int label;
    final /* synthetic */ ResortCheckInRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ResortCheckInRepositoryImpl$fetchResortItem$2(ResortCheckInRepositoryImpl resortCheckInRepositoryImpl, String str, Continuation<? super ResortCheckInRepositoryImpl$fetchResortItem$2> continuation) {
        super(1, continuation);
        this.this$0 = resortCheckInRepositoryImpl;
        this.$reservationNumber = str;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ResortCheckInRepositoryImpl$fetchResortItem$2(this.this$0, this.$reservationNumber, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.checkInLocalDataSource.fetchResortItem() != null) {
                    Result.Companion companion = Result.Companion;
                    obj2 = Result.constructor-impl(this.this$0.checkInLocalDataSource.fetchResortItem());
                } else {
                    if (!this.this$0.hasNetworkConnection()) {
                        throw new NotNetworkConnectionException();
                    }
                    Result.Companion companion2 = Result.Companion;
                    ResortCheckInRepositoryImpl resortCheckInRepositoryImpl = this.this$0;
                    String str = this.$reservationNumber;
                    this.label = 1;
                    obj = resortCheckInRepositoryImpl.getResortItem(str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Result.box-impl(obj2);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            obj2 = Result.constructor-impl(obj);
        } catch (CheckInException e) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(e));
        }
        return Result.box-impl(obj2);
    }

    public final Object invoke(Continuation<? super Result<? extends ResortItem>> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
