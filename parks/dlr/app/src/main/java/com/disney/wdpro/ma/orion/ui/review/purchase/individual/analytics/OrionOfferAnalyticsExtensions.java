package com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics;

import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer;
import com.disney.wdpro.ma.support.analytics.extensions.MAAnalyticsDurationExtensions;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0016J\u0014\u0010\u0005\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/OrionOfferAnalyticsExtensions;", "Lcom/disney/wdpro/ma/support/analytics/extensions/MAAnalyticsDurationExtensions;", "getAnalyticsTimeString", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer;", "getSearchWindow", "currentDateTime", "Ljava/time/LocalDateTime;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionOfferAnalyticsExtensions extends MAAnalyticsDurationExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static String getAnalyticsTimeString(@NotNull OrionOfferAnalyticsExtensions orionOfferAnalyticsExtensions, @NotNull OrionOffer orionOffer) {
            Intrinsics.checkNotNullParameter(orionOffer, "$receiver");
            return OrionOfferAnalyticsExtensions.super.getAnalyticsTimeString(orionOffer);
        }

        @Deprecated
        @NotNull
        public static String getDurationInMinutesFrom(@NotNull OrionOfferAnalyticsExtensions orionOfferAnalyticsExtensions, @Nullable LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
            Intrinsics.checkNotNullParameter(localDateTime2, "time");
            return OrionOfferAnalyticsExtensions.super.getDurationInMinutesFrom(localDateTime, localDateTime2);
        }

        @Deprecated
        @NotNull
        public static String getSearchWindow(@NotNull OrionOfferAnalyticsExtensions orionOfferAnalyticsExtensions, @NotNull OrionOffer orionOffer, @NotNull LocalDateTime localDateTime) {
            Intrinsics.checkNotNullParameter(orionOffer, "$receiver");
            Intrinsics.checkNotNullParameter(localDateTime, "currentDateTime");
            return OrionOfferAnalyticsExtensions.super.getSearchWindow(orionOffer, localDateTime);
        }

        @Deprecated
        public static long toAtLeastOneMinute(@NotNull OrionOfferAnalyticsExtensions orionOfferAnalyticsExtensions, @NotNull Duration duration) {
            Intrinsics.checkNotNullParameter(duration, "$receiver");
            return OrionOfferAnalyticsExtensions.super.toAtLeastOneMinute(duration);
        }
    }

    @NotNull
    default String getAnalyticsTimeString(@NotNull OrionOffer orionOffer) {
        Intrinsics.checkNotNullParameter(orionOffer, "<this>");
        DateTimeFormatter hourMinsAMPMPattern = DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern();
        String str = orionOffer.getStartTime().format(hourMinsAMPMPattern);
        if (str == null) {
            str = "";
        }
        String str2 = orionOffer.getEndTime().format(hourMinsAMPMPattern);
        return str + " - " + (str2 != null ? str2 : "");
    }

    @NotNull
    default String getSearchWindow(@NotNull OrionOffer orionOffer, @NotNull LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(orionOffer, "<this>");
        Intrinsics.checkNotNullParameter(localDateTime, "currentDateTime");
        LocalDateTime localDateTimeOf = LocalDateTime.of(orionOffer.getDate(), orionOffer.getStartTime());
        if (!Intrinsics.areEqual(localDateTime.toLocalDate(), localDateTimeOf.toLocalDate()) || localDateTime.isAfter(localDateTimeOf)) {
            return "0";
        }
        Duration durationBetween = Duration.between(localDateTime, localDateTimeOf);
        Intrinsics.checkNotNullExpressionValue(durationBetween, "between(...)");
        return String.valueOf(toAtLeastOneMinute(durationBetween));
    }
}
