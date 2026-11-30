package com.disney.wdpro.ma.das.domain.repositories.review_confirm;

import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.services.client.entitlementv2.CreateBookingPayload;
import com.disney.wdpro.ma.das.services.models.CreateBookingRequestBodyV2;
import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.review_confirm.CreateDASBookingRepositoryImpl$createDasBooking$2$1", f = "CreateDASBookingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CreateDASBookingRepositoryImpl$createDasBooking$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookingGuestId;
    final /* synthetic */ LocalDateTime $endTime;
    final /* synthetic */ String $experienceId;
    final /* synthetic */ List<String> $guestIds;
    final /* synthetic */ String $primaryGuestId;
    final /* synthetic */ LocalDateTime $startTime;
    int label;
    final /* synthetic */ CreateDASBookingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateDASBookingRepositoryImpl$createDasBooking$2$1(CreateDASBookingRepositoryImpl createDASBookingRepositoryImpl, List<String> list, String str, String str2, String str3, LocalDateTime localDateTime, LocalDateTime localDateTime2, Continuation<? super CreateDASBookingRepositoryImpl$createDasBooking$2$1> continuation) {
        super(2, continuation);
        this.this$0 = createDASBookingRepositoryImpl;
        this.$guestIds = list;
        this.$bookingGuestId = str;
        this.$primaryGuestId = str2;
        this.$experienceId = str3;
        this.$startTime = localDateTime;
        this.$endTime = localDateTime2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreateDASBookingRepositoryImpl$createDasBooking$2$1(this.this$0, this.$guestIds, this.$bookingGuestId, this.$primaryGuestId, this.$experienceId, this.$startTime, this.$endTime, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.httpclient.j0 */
    public final Object invokeSuspend(Object obj) throws j0 {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int iD = this.this$0.apiClient.entitlementV2Resource().createBooking(new CreateBookingPayload(new CreateBookingRequestBodyV2(this.$guestIds, this.$bookingGuestId, this.$primaryGuestId, this.$experienceId, this.$startTime, this.$endTime))).d();
        if (com.disney.wdpro.ma.support.core.result.ResultKt.isSuccess2XX(iD)) {
            return Unit.INSTANCE;
        }
        throw new j0(iD, "Create FDS Booking failed with status code " + iD, (Object) null);
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
