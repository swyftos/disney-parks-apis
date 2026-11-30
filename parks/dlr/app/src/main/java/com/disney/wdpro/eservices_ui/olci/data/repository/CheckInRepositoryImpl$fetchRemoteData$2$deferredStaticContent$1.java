package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.commons.utils.FacilityUtilsKt;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.content.StaticContentRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.service.model.resort.ResortItem;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlin/Result;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.CheckInRepositoryImpl$fetchRemoteData$2$deferredStaticContent$1", f = "CheckInRepositoryImpl.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CheckInRepositoryImpl$fetchRemoteData$2$deferredStaticContent$1 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends CheckInStaticContent>>, Object> {
    final /* synthetic */ ResortItem $resortItem;
    int label;
    final /* synthetic */ CheckInRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInRepositoryImpl$fetchRemoteData$2$deferredStaticContent$1(CheckInRepositoryImpl checkInRepositoryImpl, ResortItem resortItem, Continuation<? super CheckInRepositoryImpl$fetchRemoteData$2$deferredStaticContent$1> continuation) {
        super(2, continuation);
        this.this$0 = checkInRepositoryImpl;
        this.$resortItem = resortItem;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckInRepositoryImpl$fetchRemoteData$2$deferredStaticContent$1(this.this$0, this.$resortItem, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objMo154fetchCheckInStaticContentgIAlus;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StaticContentRemoteDataSource staticContentRemoteDataSource = this.this$0.staticContentRemoteDataSource;
            String facilityId = FacilityUtilsKt.getFacilityId(this.$resortItem.getFacilityId());
            this.label = 1;
            objMo154fetchCheckInStaticContentgIAlus = staticContentRemoteDataSource.mo154fetchCheckInStaticContentgIAlus(facilityId, this);
            if (objMo154fetchCheckInStaticContentgIAlus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo154fetchCheckInStaticContentgIAlus = ((Result) obj).unbox-impl();
        }
        return Result.box-impl(objMo154fetchCheckInStaticContentgIAlus);
    }

    public final Object invoke(p0 p0Var, Continuation<? super Result<? extends CheckInStaticContent>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
