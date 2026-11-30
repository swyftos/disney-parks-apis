package com.disney.wdpro.ma.das.domain.repositories.availability;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.das.domain.model.DasExperienceAvailabilityResponse;
import com.disney.wdpro.ma.das.services.client.availabilityv2.GetExperienceAvailabilityForParkPayload;
import com.disney.wdpro.ma.das.services.models.response.SingleExperienceAvailabilityResponseV2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/das/domain/model/DasExperienceAvailabilityResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/das/domain/model/DasExperienceAvailabilityResponse;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.availability.DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailability$2$1", f = "DasSingleExperienceAvailabilityRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailability$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super DasExperienceAvailabilityResponse>, Object> {
    final /* synthetic */ String $experienceId;
    final /* synthetic */ String $parkId;
    int label;
    final /* synthetic */ DasSingleExperienceAvailabilityRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailability$2$1(DasSingleExperienceAvailabilityRepositoryImpl dasSingleExperienceAvailabilityRepositoryImpl, String str, String str2, Continuation<? super DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailability$2$1> continuation) {
        super(2, continuation);
        this.this$0 = dasSingleExperienceAvailabilityRepositoryImpl;
        this.$parkId = str;
        this.$experienceId = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DasExperienceAvailabilityResponse invokeSuspend$lambda$0(DasSingleExperienceAvailabilityRepositoryImpl dasSingleExperienceAvailabilityRepositoryImpl, SingleExperienceAvailabilityResponseV2 singleExperienceAvailabilityResponseV2) {
        return dasSingleExperienceAvailabilityRepositoryImpl.responseMapper.invoke(singleExperienceAvailabilityResponseV2);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailability$2$1(this.this$0, this.$parkId, this.$experienceId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f0<SingleExperienceAvailabilityResponseV2> experienceAvailabilityForPark = this.this$0.apiClient.getAvailabilityV2Resource().getExperienceAvailabilityForPark(new GetExperienceAvailabilityForParkPayload(new GetExperienceAvailabilityForParkPayload.PathParameters(this.$parkId, this.$experienceId)));
        final DasSingleExperienceAvailabilityRepositoryImpl dasSingleExperienceAvailabilityRepositoryImpl = this.this$0;
        return com.disney.wdpro.ma.support.core.result.ResultKt.map(experienceAvailabilityForPark, new Function1() { // from class: com.disney.wdpro.ma.das.domain.repositories.availability.a
            public final Object invoke(Object obj2) {
                return DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailability$2$1.invokeSuspend$lambda$0(dasSingleExperienceAvailabilityRepositoryImpl, (SingleExperienceAvailabilityResponseV2) obj2);
            }
        });
    }

    public final Object invoke(p0 p0Var, Continuation<? super DasExperienceAvailabilityResponse> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
