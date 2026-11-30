package com.disney.wdpro.recommender.domain.genie_day.usecase;

import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderGetItineraryDateFromGenieDayUseCase;", "", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "<init>", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "invoke", "Ljava/util/Date;", "recommenderGenieDay", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderGetItineraryDateFromGenieDayUseCase {
    public static final int $stable = 8;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @Inject
    public RecommenderGetItineraryDateFromGenieDayUseCase(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.dateTimeUtils = dateTimeUtils;
    }

    @NotNull
    public final Date invoke(@NotNull RecommenderGenieDay recommenderGenieDay) {
        Intrinsics.checkNotNullParameter(recommenderGenieDay, "recommenderGenieDay");
        if (recommenderGenieDay.getItinerary() != null) {
            String itineraryDate = recommenderGenieDay.getItinerary().getItineraryDate();
            Date serverDate$default = StringsKt.isBlank(itineraryDate) ? null : IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, itineraryDate, (String) null, 2, (Object) null);
            if (serverDate$default != null) {
                return serverDate$default;
            }
        }
        return this.dateTimeUtils.serverTodayStart();
    }
}
