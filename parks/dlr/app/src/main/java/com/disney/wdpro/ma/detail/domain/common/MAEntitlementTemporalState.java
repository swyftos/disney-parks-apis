package com.disney.wdpro.ma.detail.domain.common;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \f2\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "", "<init>", "()V", "RangedStartTimeWithEndDate", "MultipleDatesWithTimes", "MultipleDates", "AllDay", "SingleDayTimeRange", "SingleDayStartTime", "SingleDayStartTimeWithSameDayEndDate", "UnknownTemporal", "Companion", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$AllDay;", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$MultipleDates;", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$MultipleDatesWithTimes;", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$RangedStartTimeWithEndDate;", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$SingleDayStartTime;", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$SingleDayStartTimeWithSameDayEndDate;", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$SingleDayTimeRange;", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$UnknownTemporal;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public abstract class MAEntitlementTemporalState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$AllDay;", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/time/LocalDate;)V", "getDate", "()Ljava/time/LocalDate;", "component1", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class AllDay extends MAEntitlementTemporalState {

        @NotNull
        private final LocalDate date;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AllDay(@NotNull LocalDate localDate) {
            super(null);
            Intrinsics.checkNotNullParameter(localDate, "date");
            this.date = localDate;
        }

        public static /* synthetic */ AllDay copy$default(AllDay allDay, LocalDate localDate, int i, Object obj) {
            if ((i & 1) != 0) {
                localDate = allDay.date;
            }
            return allDay.copy(localDate);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final AllDay copy(@NotNull LocalDate date) {
            Intrinsics.checkNotNullParameter(date, "date");
            return new AllDay(date);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AllDay) && Intrinsics.areEqual(this.date, ((AllDay) other).date);
        }

        @NotNull
        public final LocalDate getDate() {
            return this.date;
        }

        public int hashCode() {
            return this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "AllDay(date=" + this.date + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$Companion;", "", "<init>", "()V", "getEntitlementTemporalState", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "startDateStr", "", "startTimeStr", "endDateStr", "endTimeStr", "getEntitlementTemporalState$ma_detail_domain_release", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MAEntitlementTemporalState getEntitlementTemporalState$ma_detail_domain_release(@Nullable String startDateStr, @Nullable String startTimeStr, @Nullable String endDateStr, @Nullable String endTimeStr) {
            LocalDate localDate = startDateStr != null ? MAEntitlementTemporalStateKt.toLocalDate(startDateStr) : null;
            LocalDate localDate2 = endDateStr != null ? MAEntitlementTemporalStateKt.toLocalDate(endDateStr) : null;
            LocalTime localTime = startTimeStr != null ? MAEntitlementTemporalStateKt.toLocalTime(startTimeStr) : null;
            LocalTime localTime2 = endTimeStr != null ? MAEntitlementTemporalStateKt.toLocalTime(endTimeStr) : null;
            if (localDate != null && localDate2 != null && localTime != null && localTime2 != null) {
                if (!Intrinsics.areEqual(localDate, localDate2)) {
                    LocalDateTime localDateTimeOf = LocalDateTime.of(localDate, localTime);
                    Intrinsics.checkNotNullExpressionValue(localDateTimeOf, "of(...)");
                    LocalDateTime localDateTimeOf2 = LocalDateTime.of(localDate2, localTime2);
                    Intrinsics.checkNotNullExpressionValue(localDateTimeOf2, "of(...)");
                    return new MultipleDatesWithTimes(localDateTimeOf, localDateTimeOf2);
                }
                if (Intrinsics.areEqual(localTime, localTime2)) {
                    LocalDateTime localDateTimeOf3 = LocalDateTime.of(localDate, localTime);
                    Intrinsics.checkNotNullExpressionValue(localDateTimeOf3, "of(...)");
                    return new SingleDayStartTime(localDateTimeOf3);
                }
                LocalDateTime localDateTimeOf4 = LocalDateTime.of(localDate, localTime);
                Intrinsics.checkNotNullExpressionValue(localDateTimeOf4, "of(...)");
                LocalDateTime localDateTimeOf5 = LocalDateTime.of(localDate, localTime2);
                Intrinsics.checkNotNullExpressionValue(localDateTimeOf5, "of(...)");
                return new SingleDayTimeRange(localDateTimeOf4, localDateTimeOf5);
            }
            if (localDate != null && localDate2 != null && localTime != null) {
                if (Intrinsics.areEqual(localDate, localDate2)) {
                    LocalDateTime localDateTimeOf6 = LocalDateTime.of(localDate, localTime);
                    Intrinsics.checkNotNullExpressionValue(localDateTimeOf6, "of(...)");
                    return new SingleDayStartTimeWithSameDayEndDate(localDateTimeOf6, localDate2);
                }
                LocalDateTime localDateTimeOf7 = LocalDateTime.of(localDate, localTime);
                Intrinsics.checkNotNullExpressionValue(localDateTimeOf7, "of(...)");
                return new RangedStartTimeWithEndDate(localDateTimeOf7, localDate2);
            }
            if (localDate != null && localDate2 != null && !Intrinsics.areEqual(localDate, localDate2)) {
                return new MultipleDates(localDate, localDate2);
            }
            if (localDate == null || localTime == null || localTime2 == null) {
                if (localDate == null || localTime == null) {
                    return (localDate != null && localTime == null && localTime2 == null) ? new AllDay(localDate) : UnknownTemporal.INSTANCE;
                }
                LocalDateTime localDateTimeOf8 = LocalDateTime.of(localDate, localTime);
                Intrinsics.checkNotNullExpressionValue(localDateTimeOf8, "of(...)");
                return new SingleDayStartTime(localDateTimeOf8);
            }
            if (Intrinsics.areEqual(localTime, localTime2)) {
                LocalDateTime localDateTimeOf9 = LocalDateTime.of(localDate, localTime);
                Intrinsics.checkNotNullExpressionValue(localDateTimeOf9, "of(...)");
                return new SingleDayStartTime(localDateTimeOf9);
            }
            LocalDateTime localDateTimeOf10 = LocalDateTime.of(localDate, localTime);
            Intrinsics.checkNotNullExpressionValue(localDateTimeOf10, "of(...)");
            LocalDateTime localDateTimeOf11 = LocalDateTime.of(localDate, localTime2);
            Intrinsics.checkNotNullExpressionValue(localDateTimeOf11, "of(...)");
            return new SingleDayTimeRange(localDateTimeOf10, localDateTimeOf11);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$MultipleDates;", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "startDate", "Ljava/time/LocalDate;", "endDate", "<init>", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "getStartDate", "()Ljava/time/LocalDate;", "getEndDate", "component1", "component2", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class MultipleDates extends MAEntitlementTemporalState {

        @NotNull
        private final LocalDate endDate;

        @NotNull
        private final LocalDate startDate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MultipleDates(@NotNull LocalDate localDate, @NotNull LocalDate localDate2) {
            super(null);
            Intrinsics.checkNotNullParameter(localDate, "startDate");
            Intrinsics.checkNotNullParameter(localDate2, "endDate");
            this.startDate = localDate;
            this.endDate = localDate2;
        }

        public static /* synthetic */ MultipleDates copy$default(MultipleDates multipleDates, LocalDate localDate, LocalDate localDate2, int i, Object obj) {
            if ((i & 1) != 0) {
                localDate = multipleDates.startDate;
            }
            if ((i & 2) != 0) {
                localDate2 = multipleDates.endDate;
            }
            return multipleDates.copy(localDate, localDate2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getEndDate() {
            return this.endDate;
        }

        @NotNull
        public final MultipleDates copy(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            return new MultipleDates(startDate, endDate);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultipleDates)) {
                return false;
            }
            MultipleDates multipleDates = (MultipleDates) other;
            return Intrinsics.areEqual(this.startDate, multipleDates.startDate) && Intrinsics.areEqual(this.endDate, multipleDates.endDate);
        }

        @NotNull
        public final LocalDate getEndDate() {
            return this.endDate;
        }

        @NotNull
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        public int hashCode() {
            return (this.startDate.hashCode() * 31) + this.endDate.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultipleDates(startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$MultipleDatesWithTimes;", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "<init>", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "component1", "component2", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class MultipleDatesWithTimes extends MAEntitlementTemporalState {

        @NotNull
        private final LocalDateTime endDateTime;

        @NotNull
        private final LocalDateTime startDateTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MultipleDatesWithTimes(@NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
            super(null);
            Intrinsics.checkNotNullParameter(localDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(localDateTime2, "endDateTime");
            this.startDateTime = localDateTime;
            this.endDateTime = localDateTime2;
        }

        public static /* synthetic */ MultipleDatesWithTimes copy$default(MultipleDatesWithTimes multipleDatesWithTimes, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
            if ((i & 1) != 0) {
                localDateTime = multipleDatesWithTimes.startDateTime;
            }
            if ((i & 2) != 0) {
                localDateTime2 = multipleDatesWithTimes.endDateTime;
            }
            return multipleDatesWithTimes.copy(localDateTime, localDateTime2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDateTime getEndDateTime() {
            return this.endDateTime;
        }

        @NotNull
        public final MultipleDatesWithTimes copy(@NotNull LocalDateTime startDateTime, @NotNull LocalDateTime endDateTime) {
            Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
            return new MultipleDatesWithTimes(startDateTime, endDateTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultipleDatesWithTimes)) {
                return false;
            }
            MultipleDatesWithTimes multipleDatesWithTimes = (MultipleDatesWithTimes) other;
            return Intrinsics.areEqual(this.startDateTime, multipleDatesWithTimes.startDateTime) && Intrinsics.areEqual(this.endDateTime, multipleDatesWithTimes.endDateTime);
        }

        @NotNull
        public final LocalDateTime getEndDateTime() {
            return this.endDateTime;
        }

        @NotNull
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        public int hashCode() {
            return (this.startDateTime.hashCode() * 31) + this.endDateTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultipleDatesWithTimes(startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$RangedStartTimeWithEndDate;", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "startDateTime", "Ljava/time/LocalDateTime;", "endDate", "Ljava/time/LocalDate;", "<init>", "(Ljava/time/LocalDateTime;Ljava/time/LocalDate;)V", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDate", "()Ljava/time/LocalDate;", "component1", "component2", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class RangedStartTimeWithEndDate extends MAEntitlementTemporalState {

        @NotNull
        private final LocalDate endDate;

        @NotNull
        private final LocalDateTime startDateTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RangedStartTimeWithEndDate(@NotNull LocalDateTime localDateTime, @NotNull LocalDate localDate) {
            super(null);
            Intrinsics.checkNotNullParameter(localDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(localDate, "endDate");
            this.startDateTime = localDateTime;
            this.endDate = localDate;
        }

        public static /* synthetic */ RangedStartTimeWithEndDate copy$default(RangedStartTimeWithEndDate rangedStartTimeWithEndDate, LocalDateTime localDateTime, LocalDate localDate, int i, Object obj) {
            if ((i & 1) != 0) {
                localDateTime = rangedStartTimeWithEndDate.startDateTime;
            }
            if ((i & 2) != 0) {
                localDate = rangedStartTimeWithEndDate.endDate;
            }
            return rangedStartTimeWithEndDate.copy(localDateTime, localDate);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getEndDate() {
            return this.endDate;
        }

        @NotNull
        public final RangedStartTimeWithEndDate copy(@NotNull LocalDateTime startDateTime, @NotNull LocalDate endDate) {
            Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            return new RangedStartTimeWithEndDate(startDateTime, endDate);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RangedStartTimeWithEndDate)) {
                return false;
            }
            RangedStartTimeWithEndDate rangedStartTimeWithEndDate = (RangedStartTimeWithEndDate) other;
            return Intrinsics.areEqual(this.startDateTime, rangedStartTimeWithEndDate.startDateTime) && Intrinsics.areEqual(this.endDate, rangedStartTimeWithEndDate.endDate);
        }

        @NotNull
        public final LocalDate getEndDate() {
            return this.endDate;
        }

        @NotNull
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        public int hashCode() {
            return (this.startDateTime.hashCode() * 31) + this.endDate.hashCode();
        }

        @NotNull
        public String toString() {
            return "RangedStartTimeWithEndDate(startDateTime=" + this.startDateTime + ", endDate=" + this.endDate + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$SingleDayStartTime;", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "startDateTime", "Ljava/time/LocalDateTime;", "<init>", "(Ljava/time/LocalDateTime;)V", "getStartDateTime", "()Ljava/time/LocalDateTime;", "component1", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class SingleDayStartTime extends MAEntitlementTemporalState {

        @NotNull
        private final LocalDateTime startDateTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SingleDayStartTime(@NotNull LocalDateTime localDateTime) {
            super(null);
            Intrinsics.checkNotNullParameter(localDateTime, "startDateTime");
            this.startDateTime = localDateTime;
        }

        public static /* synthetic */ SingleDayStartTime copy$default(SingleDayStartTime singleDayStartTime, LocalDateTime localDateTime, int i, Object obj) {
            if ((i & 1) != 0) {
                localDateTime = singleDayStartTime.startDateTime;
            }
            return singleDayStartTime.copy(localDateTime);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        @NotNull
        public final SingleDayStartTime copy(@NotNull LocalDateTime startDateTime) {
            Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
            return new SingleDayStartTime(startDateTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SingleDayStartTime) && Intrinsics.areEqual(this.startDateTime, ((SingleDayStartTime) other).startDateTime);
        }

        @NotNull
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        public int hashCode() {
            return this.startDateTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "SingleDayStartTime(startDateTime=" + this.startDateTime + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$SingleDayStartTimeWithSameDayEndDate;", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "startDateTime", "Ljava/time/LocalDateTime;", "endDate", "Ljava/time/LocalDate;", "<init>", "(Ljava/time/LocalDateTime;Ljava/time/LocalDate;)V", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDate", "()Ljava/time/LocalDate;", "component1", "component2", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class SingleDayStartTimeWithSameDayEndDate extends MAEntitlementTemporalState {

        @NotNull
        private final LocalDate endDate;

        @NotNull
        private final LocalDateTime startDateTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SingleDayStartTimeWithSameDayEndDate(@NotNull LocalDateTime localDateTime, @NotNull LocalDate localDate) {
            super(null);
            Intrinsics.checkNotNullParameter(localDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(localDate, "endDate");
            this.startDateTime = localDateTime;
            this.endDate = localDate;
        }

        public static /* synthetic */ SingleDayStartTimeWithSameDayEndDate copy$default(SingleDayStartTimeWithSameDayEndDate singleDayStartTimeWithSameDayEndDate, LocalDateTime localDateTime, LocalDate localDate, int i, Object obj) {
            if ((i & 1) != 0) {
                localDateTime = singleDayStartTimeWithSameDayEndDate.startDateTime;
            }
            if ((i & 2) != 0) {
                localDate = singleDayStartTimeWithSameDayEndDate.endDate;
            }
            return singleDayStartTimeWithSameDayEndDate.copy(localDateTime, localDate);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getEndDate() {
            return this.endDate;
        }

        @NotNull
        public final SingleDayStartTimeWithSameDayEndDate copy(@NotNull LocalDateTime startDateTime, @NotNull LocalDate endDate) {
            Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            return new SingleDayStartTimeWithSameDayEndDate(startDateTime, endDate);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SingleDayStartTimeWithSameDayEndDate)) {
                return false;
            }
            SingleDayStartTimeWithSameDayEndDate singleDayStartTimeWithSameDayEndDate = (SingleDayStartTimeWithSameDayEndDate) other;
            return Intrinsics.areEqual(this.startDateTime, singleDayStartTimeWithSameDayEndDate.startDateTime) && Intrinsics.areEqual(this.endDate, singleDayStartTimeWithSameDayEndDate.endDate);
        }

        @NotNull
        public final LocalDate getEndDate() {
            return this.endDate;
        }

        @NotNull
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        public int hashCode() {
            return (this.startDateTime.hashCode() * 31) + this.endDate.hashCode();
        }

        @NotNull
        public String toString() {
            return "SingleDayStartTimeWithSameDayEndDate(startDateTime=" + this.startDateTime + ", endDate=" + this.endDate + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$SingleDayTimeRange;", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "<init>", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "component1", "component2", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class SingleDayTimeRange extends MAEntitlementTemporalState {

        @NotNull
        private final LocalDateTime endDateTime;

        @NotNull
        private final LocalDateTime startDateTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SingleDayTimeRange(@NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
            super(null);
            Intrinsics.checkNotNullParameter(localDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(localDateTime2, "endDateTime");
            this.startDateTime = localDateTime;
            this.endDateTime = localDateTime2;
        }

        public static /* synthetic */ SingleDayTimeRange copy$default(SingleDayTimeRange singleDayTimeRange, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
            if ((i & 1) != 0) {
                localDateTime = singleDayTimeRange.startDateTime;
            }
            if ((i & 2) != 0) {
                localDateTime2 = singleDayTimeRange.endDateTime;
            }
            return singleDayTimeRange.copy(localDateTime, localDateTime2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDateTime getEndDateTime() {
            return this.endDateTime;
        }

        @NotNull
        public final SingleDayTimeRange copy(@NotNull LocalDateTime startDateTime, @NotNull LocalDateTime endDateTime) {
            Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
            return new SingleDayTimeRange(startDateTime, endDateTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SingleDayTimeRange)) {
                return false;
            }
            SingleDayTimeRange singleDayTimeRange = (SingleDayTimeRange) other;
            return Intrinsics.areEqual(this.startDateTime, singleDayTimeRange.startDateTime) && Intrinsics.areEqual(this.endDateTime, singleDayTimeRange.endDateTime);
        }

        @NotNull
        public final LocalDateTime getEndDateTime() {
            return this.endDateTime;
        }

        @NotNull
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        public int hashCode() {
            return (this.startDateTime.hashCode() * 31) + this.endDateTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "SingleDayTimeRange(startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState$UnknownTemporal;", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "<init>", "()V", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class UnknownTemporal extends MAEntitlementTemporalState {

        @NotNull
        public static final UnknownTemporal INSTANCE = new UnknownTemporal();

        private UnknownTemporal() {
            super(null);
        }
    }

    public /* synthetic */ MAEntitlementTemporalState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MAEntitlementTemporalState() {
    }
}
