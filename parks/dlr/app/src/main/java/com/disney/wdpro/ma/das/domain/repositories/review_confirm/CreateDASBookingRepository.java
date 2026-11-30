package com.disney.wdpro.ma.das.domain.repositories.review_confirm;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.core.result.Result;
import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JT\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/review_confirm/CreateDASBookingRepository;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "createDasBooking", "Lcom/disney/wdpro/ma/support/core/result/Result;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "bookingGuestId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "primaryGuestId", "guestIds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "experienceId", "startTime", "Ljava/time/LocalDateTime;", "endTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CreateDASBookingRepository {
    @Nullable
    Object createDasBooking(@NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull String str3, @NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2, @NotNull Continuation<? super Result<Unit>> continuation);
}
