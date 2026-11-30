package com.disney.wdpro.recommender.domain.park_hopping_hours;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.domain.park_hopping_hours.model.ParkHoppingHours;
import com.disney.wdpro.recommender.services.model.parkhopping.V4ParkHoppingHoursResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/model/ParkHoppingHours;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.park_hopping_hours.RecommenderParkHoppingHoursRepositoryImpl$get$2$1", f = "RecommenderParkHoppingHoursRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class RecommenderParkHoppingHoursRepositoryImpl$get$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends ParkHoppingHours>>, Object> {
    final /* synthetic */ RecommenderParkHoppingHoursParams $params;
    int label;
    final /* synthetic */ RecommenderParkHoppingHoursRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderParkHoppingHoursRepositoryImpl$get$2$1(RecommenderParkHoppingHoursRepositoryImpl recommenderParkHoppingHoursRepositoryImpl, RecommenderParkHoppingHoursParams recommenderParkHoppingHoursParams, Continuation<? super RecommenderParkHoppingHoursRepositoryImpl$get$2$1> continuation) {
        super(2, continuation);
        this.this$0 = recommenderParkHoppingHoursRepositoryImpl;
        this.$params = recommenderParkHoppingHoursParams;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderParkHoppingHoursRepositoryImpl$get$2$1(this.this$0, this.$params, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.httpclient.j0 */
    public final Object invokeSuspend(Object obj) throws j0 {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f0 parkHoppingHours = this.this$0.api.getParkHoppingHours(this.$params.getDate());
        if (com.disney.wdpro.ma.support.core.result.ResultKt.isSuccess2XX(parkHoppingHours.d())) {
            V4ParkHoppingHoursResponse v4ParkHoppingHoursResponse = (V4ParkHoppingHoursResponse) parkHoppingHours.c();
            ModelMapper modelMapper = this.this$0.mapper;
            Intrinsics.checkNotNull(v4ParkHoppingHoursResponse);
            return modelMapper.map(v4ParkHoppingHoursResponse);
        }
        throw new j0(parkHoppingHours.d(), "getParkHoppingHours Service returned an error status: " + parkHoppingHours.d(), (Object) null);
    }

    public final Object invoke(p0 p0Var, Continuation<? super List<ParkHoppingHours>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
