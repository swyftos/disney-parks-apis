package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.domain.CheckInException;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInMainData;
import com.disney.wdpro.eservices_ui.olci.domain.StaticContentException;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainData;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.CheckInRepositoryImpl$getCheckInData$2", f = "CheckInRepositoryImpl.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CheckInRepositoryImpl$getCheckInData$2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends CheckInMainData>>, Object> {
    final /* synthetic */ String $localeAsString;
    final /* synthetic */ String $pageKey;
    final /* synthetic */ boolean $refreshData;
    final /* synthetic */ String $reservationNumber;
    final /* synthetic */ String $sourceCheckIn;
    int label;
    final /* synthetic */ CheckInRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInRepositoryImpl$getCheckInData$2(CheckInRepositoryImpl checkInRepositoryImpl, boolean z, String str, String str2, String str3, String str4, Continuation<? super CheckInRepositoryImpl$getCheckInData$2> continuation) {
        super(1, continuation);
        this.this$0 = checkInRepositoryImpl;
        this.$refreshData = z;
        this.$reservationNumber = str;
        this.$sourceCheckIn = str2;
        this.$localeAsString = str3;
        this.$pageKey = str4;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CheckInRepositoryImpl$getCheckInData$2(this.this$0, this.$refreshData, this.$reservationNumber, this.$sourceCheckIn, this.$localeAsString, this.$pageKey, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objM168fetchRemoteDatayxL6bBk;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.validateLobbyCheckInUseCase.invoke();
                if (this.this$0.checkInLocalDataSource.getResortItem() == null || this.this$0.staticContentLocalDataSource.getCheckInStaticContent() == null || this.this$0.checkInLocalDataSource.getRoomCheckInDetails() == null || this.this$0.profileLocalDataSource.getProfile() == null || this.$refreshData) {
                    if (this.$refreshData) {
                        this.this$0.checkInLocalDataSource.clearDataSource();
                    }
                    CheckInRepositoryImpl checkInRepositoryImpl = this.this$0;
                    String str = this.$reservationNumber;
                    String str2 = this.$sourceCheckIn;
                    String str3 = this.$localeAsString;
                    String str4 = this.$pageKey;
                    this.label = 1;
                    objM168fetchRemoteDatayxL6bBk = checkInRepositoryImpl.m168fetchRemoteDatayxL6bBk(str, str2, str3, str4, this);
                    if (objM168fetchRemoteDatayxL6bBk == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    Result.Companion companion = Result.Companion;
                    objM168fetchRemoteDatayxL6bBk = Result.constructor-impl(this.this$0.getCheckInMainData());
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objM168fetchRemoteDatayxL6bBk = ((Result) obj).unbox-impl();
            }
        } catch (CheckInException e) {
            Result.Companion companion2 = Result.Companion;
            objM168fetchRemoteDatayxL6bBk = Result.constructor-impl(ResultKt.createFailure(e));
        } catch (StaticContentException e2) {
            Result.Companion companion3 = Result.Companion;
            objM168fetchRemoteDatayxL6bBk = Result.constructor-impl(ResultKt.createFailure(e2));
        }
        return Result.box-impl(objM168fetchRemoteDatayxL6bBk);
    }

    public final Object invoke(Continuation<? super Result<CheckInMainData>> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
