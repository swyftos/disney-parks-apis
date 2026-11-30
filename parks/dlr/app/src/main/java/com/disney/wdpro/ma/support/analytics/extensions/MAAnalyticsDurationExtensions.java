package com.disney.wdpro.ma.support.analytics.extensions;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0016J\u0016\u0010\u0005\u001a\u00020\u0006*\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/analytics/extensions/MAAnalyticsDurationExtensions;", MAAnalyticsSList.EMPTY, "toAtLeastOneMinute", MAAnalyticsSList.EMPTY, "Ljava/time/Duration;", "getDurationInMinutesFrom", MAAnalyticsSList.EMPTY, "Ljava/time/LocalDateTime;", "time", "ma-analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAAnalyticsDurationExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static String getDurationInMinutesFrom(@NotNull MAAnalyticsDurationExtensions mAAnalyticsDurationExtensions, @Nullable LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
            Intrinsics.checkNotNullParameter(localDateTime2, "time");
            return MAAnalyticsDurationExtensions.super.getDurationInMinutesFrom(localDateTime, localDateTime2);
        }

        @Deprecated
        public static long toAtLeastOneMinute(@NotNull MAAnalyticsDurationExtensions mAAnalyticsDurationExtensions, @NotNull Duration duration) {
            Intrinsics.checkNotNullParameter(duration, "$receiver");
            return MAAnalyticsDurationExtensions.super.toAtLeastOneMinute(duration);
        }
    }

    @NotNull
    default String getDurationInMinutesFrom(@Nullable LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
        Intrinsics.checkNotNullParameter(localDateTime2, "time");
        return (localDateTime != null && localDateTime2.compareTo((ChronoLocalDateTime<?>) localDateTime.withSecond(0)) < 0) ? String.valueOf(Duration.between(localDateTime2, localDateTime.withSecond(0)).toMinutes()) : "0";
    }

    default long toAtLeastOneMinute(@NotNull Duration duration) {
        Intrinsics.checkNotNullParameter(duration, "<this>");
        long seconds = duration.getSeconds();
        if (1 <= seconds && seconds < 60) {
            duration = Duration.ofSeconds(60L);
        }
        return duration.toMinutes();
    }
}
