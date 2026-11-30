package com.disney.wdpro.ma.das.domain.repositories.availability;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.model.DasExperienceAvailabilityResponse;
import com.disney.wdpro.ma.das.services.client.availabilityv2.GetExperiencesAvailabilityForParkPayload;
import com.disney.wdpro.ma.das.services.models.response.ExperienceAvailabilityResponseV2;
import java.util.List;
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

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/model/DasExperienceAvailabilityResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.availability.FdsExperienceAvailabilityRepositoryImpl$getAllAvailability$2$1", f = "FdsExperienceAvailabilityRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class FdsExperienceAvailabilityRepositoryImpl$getAllAvailability$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends DasExperienceAvailabilityResponse>>, Object> {
    final /* synthetic */ String $parkId;
    int label;
    final /* synthetic */ FdsExperienceAvailabilityRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FdsExperienceAvailabilityRepositoryImpl$getAllAvailability$2$1(FdsExperienceAvailabilityRepositoryImpl fdsExperienceAvailabilityRepositoryImpl, String str, Continuation<? super FdsExperienceAvailabilityRepositoryImpl$getAllAvailability$2$1> continuation) {
        super(2, continuation);
        this.this$0 = fdsExperienceAvailabilityRepositoryImpl;
        this.$parkId = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List invokeSuspend$lambda$1(FdsExperienceAvailabilityRepositoryImpl fdsExperienceAvailabilityRepositoryImpl, ExperienceAvailabilityResponseV2 experienceAvailabilityResponseV2) {
        return fdsExperienceAvailabilityRepositoryImpl.responseMapper.invoke(experienceAvailabilityResponseV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List invokeSuspend$lambda$2(FdsExperienceAvailabilityRepositoryImpl fdsExperienceAvailabilityRepositoryImpl, ExperienceAvailabilityResponseV2 experienceAvailabilityResponseV2) {
        return fdsExperienceAvailabilityRepositoryImpl.responseMapper.invoke(experienceAvailabilityResponseV2);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FdsExperienceAvailabilityRepositoryImpl$getAllAvailability$2$1(this.this$0, this.$parkId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.this$0.guestSwidProvider.getGuestSwid() == null) {
            throw new IllegalStateException("User is not logged-in");
        }
        String str = this.$parkId;
        if (str == null || str.length() == 0) {
            f0 experiencesAvailability = this.this$0.apiClient.availabilityV2Resource().getExperiencesAvailability();
            final FdsExperienceAvailabilityRepositoryImpl fdsExperienceAvailabilityRepositoryImpl = this.this$0;
            return (List) com.disney.wdpro.ma.support.core.result.ResultKt.map(experiencesAvailability, new Function1() { // from class: com.disney.wdpro.ma.das.domain.repositories.availability.c
                public final Object invoke(Object obj2) {
                    return FdsExperienceAvailabilityRepositoryImpl$getAllAvailability$2$1.invokeSuspend$lambda$2(fdsExperienceAvailabilityRepositoryImpl, (ExperienceAvailabilityResponseV2) obj2);
                }
            });
        }
        f0 experiencesAvailabilityForPark = this.this$0.apiClient.availabilityV2Resource().getExperiencesAvailabilityForPark(new GetExperiencesAvailabilityForParkPayload(new GetExperiencesAvailabilityForParkPayload.PathParameters(this.$parkId)));
        final FdsExperienceAvailabilityRepositoryImpl fdsExperienceAvailabilityRepositoryImpl2 = this.this$0;
        return (List) com.disney.wdpro.ma.support.core.result.ResultKt.map(experiencesAvailabilityForPark, new Function1() { // from class: com.disney.wdpro.ma.das.domain.repositories.availability.b
            public final Object invoke(Object obj2) {
                return FdsExperienceAvailabilityRepositoryImpl$getAllAvailability$2$1.invokeSuspend$lambda$1(fdsExperienceAvailabilityRepositoryImpl2, (ExperienceAvailabilityResponseV2) obj2);
            }
        });
    }

    public final Object invoke(p0 p0Var, Continuation<? super List<DasExperienceAvailabilityResponse>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
