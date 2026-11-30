package com.disney.wdpro.ma.das.domain.repositories.availability;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.model.DasExperienceAvailabilityResponse;
import com.disney.wdpro.ma.das.services.client.availabilityv3.GetExperiencesAvailabilityPayload;
import com.disney.wdpro.ma.das.services.models.response.SingleExperienceAvailabilityResponseV3;
import com.disney.wdpro.ma.support.core.result.Result;
import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/das/domain/model/DasExperienceAvailabilityResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/das/domain/model/DasExperienceAvailabilityResponse;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.availability.DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailabilityForGuests$2$1", f = "DasSingleExperienceAvailabilityRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailabilityForGuests$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super DasExperienceAvailabilityResponse>, Object> {
    final /* synthetic */ String $experienceId;
    final /* synthetic */ List<String> $guestIds;
    final /* synthetic */ String $primaryGuestId;
    int label;
    final /* synthetic */ DasSingleExperienceAvailabilityRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailabilityForGuests$2$1(DasSingleExperienceAvailabilityRepositoryImpl dasSingleExperienceAvailabilityRepositoryImpl, String str, String str2, List<String> list, Continuation<? super DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailabilityForGuests$2$1> continuation) {
        super(2, continuation);
        this.this$0 = dasSingleExperienceAvailabilityRepositoryImpl;
        this.$experienceId = str;
        this.$primaryGuestId = str2;
        this.$guestIds = list;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailabilityForGuests$2$1(this.this$0, this.$experienceId, this.$primaryGuestId, this.$guestIds, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(this.this$0.apiClient.availabilityV3Resource().getExperiencesAvailability(new GetExperiencesAvailabilityPayload(new GetExperiencesAvailabilityPayload.PathParameters(this.$experienceId), new GetExperiencesAvailabilityPayload.QueryParameters(this.$primaryGuestId, this.$guestIds))));
        if (result instanceof Result.Success) {
            return this.this$0.responseForGuestsMapper.invoke((SingleExperienceAvailabilityResponseV3) result.getData());
        }
        if (!(result instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue(localDateTimeNow, "now(...)");
        LocalDateTime localDateTimeNow2 = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue(localDateTimeNow2, "now(...)");
        LocalDateTime localDateTimeNow3 = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue(localDateTimeNow3, "now(...)");
        LocalDateTime localDateTimePlusHours = LocalDateTime.now().plusHours(1L);
        Intrinsics.checkNotNullExpressionValue(localDateTimePlusHours, "plusHours(...)");
        return new DasExperienceAvailabilityResponse(ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, false, localDateTimeNow, localDateTimeNow2, new SingleExperienceAvailabilityResponseV3.ShowTimeSchedule(localDateTimeNow3, localDateTimePlusHours), false);
    }

    public final Object invoke(p0 p0Var, Continuation<? super DasExperienceAvailabilityResponse> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
