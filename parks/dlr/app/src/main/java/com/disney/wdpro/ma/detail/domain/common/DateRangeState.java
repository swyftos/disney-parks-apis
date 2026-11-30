package com.disney.wdpro.ma.detail.domain.common;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/DateRangeState;", "", "<init>", "()V", "MultipleDates", "SingleDate", "UnknownTemporal", "Lcom/disney/wdpro/ma/detail/domain/common/DateRangeState$MultipleDates;", "Lcom/disney/wdpro/ma/detail/domain/common/DateRangeState$SingleDate;", "Lcom/disney/wdpro/ma/detail/domain/common/DateRangeState$UnknownTemporal;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public abstract class DateRangeState {

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/DateRangeState$MultipleDates;", "Lcom/disney/wdpro/ma/detail/domain/common/DateRangeState;", "startDate", "Ljava/time/LocalDate;", "endDate", "timeState", "Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval;", "<init>", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval;)V", "getStartDate", "()Ljava/time/LocalDate;", "getEndDate", "getTimeState", "()Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval;", "component1", "component2", "component3", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class MultipleDates extends DateRangeState {

        @NotNull
        private final LocalDate endDate;

        @NotNull
        private final LocalDate startDate;

        @NotNull
        private final DayTemporalInterval timeState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MultipleDates(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, @NotNull DayTemporalInterval dayTemporalInterval) {
            super(null);
            Intrinsics.checkNotNullParameter(localDate, "startDate");
            Intrinsics.checkNotNullParameter(localDate2, "endDate");
            Intrinsics.checkNotNullParameter(dayTemporalInterval, "timeState");
            this.startDate = localDate;
            this.endDate = localDate2;
            this.timeState = dayTemporalInterval;
        }

        public static /* synthetic */ MultipleDates copy$default(MultipleDates multipleDates, LocalDate localDate, LocalDate localDate2, DayTemporalInterval dayTemporalInterval, int i, Object obj) {
            if ((i & 1) != 0) {
                localDate = multipleDates.startDate;
            }
            if ((i & 2) != 0) {
                localDate2 = multipleDates.endDate;
            }
            if ((i & 4) != 0) {
                dayTemporalInterval = multipleDates.timeState;
            }
            return multipleDates.copy(localDate, localDate2, dayTemporalInterval);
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
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final DayTemporalInterval getTimeState() {
            return this.timeState;
        }

        @NotNull
        public final MultipleDates copy(@NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull DayTemporalInterval timeState) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            Intrinsics.checkNotNullParameter(timeState, "timeState");
            return new MultipleDates(startDate, endDate, timeState);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultipleDates)) {
                return false;
            }
            MultipleDates multipleDates = (MultipleDates) other;
            return Intrinsics.areEqual(this.startDate, multipleDates.startDate) && Intrinsics.areEqual(this.endDate, multipleDates.endDate) && Intrinsics.areEqual(this.timeState, multipleDates.timeState);
        }

        @NotNull
        public final LocalDate getEndDate() {
            return this.endDate;
        }

        @NotNull
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @NotNull
        public final DayTemporalInterval getTimeState() {
            return this.timeState;
        }

        public int hashCode() {
            return (((this.startDate.hashCode() * 31) + this.endDate.hashCode()) * 31) + this.timeState.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultipleDates(startDate=" + this.startDate + ", endDate=" + this.endDate + ", timeState=" + this.timeState + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/DateRangeState$SingleDate;", "Lcom/disney/wdpro/ma/detail/domain/common/DateRangeState;", "date", "Ljava/time/LocalDate;", "timeState", "Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval;", "<init>", "(Ljava/time/LocalDate;Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval;)V", "getDate", "()Ljava/time/LocalDate;", "getTimeState", "()Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval;", "component1", "component2", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class SingleDate extends DateRangeState {

        @NotNull
        private final LocalDate date;

        @NotNull
        private final DayTemporalInterval timeState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SingleDate(@NotNull LocalDate localDate, @NotNull DayTemporalInterval dayTemporalInterval) {
            super(null);
            Intrinsics.checkNotNullParameter(localDate, "date");
            Intrinsics.checkNotNullParameter(dayTemporalInterval, "timeState");
            this.date = localDate;
            this.timeState = dayTemporalInterval;
        }

        public static /* synthetic */ SingleDate copy$default(SingleDate singleDate, LocalDate localDate, DayTemporalInterval dayTemporalInterval, int i, Object obj) {
            if ((i & 1) != 0) {
                localDate = singleDate.date;
            }
            if ((i & 2) != 0) {
                dayTemporalInterval = singleDate.timeState;
            }
            return singleDate.copy(localDate, dayTemporalInterval);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DayTemporalInterval getTimeState() {
            return this.timeState;
        }

        @NotNull
        public final SingleDate copy(@NotNull LocalDate date, @NotNull DayTemporalInterval timeState) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(timeState, "timeState");
            return new SingleDate(date, timeState);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SingleDate)) {
                return false;
            }
            SingleDate singleDate = (SingleDate) other;
            return Intrinsics.areEqual(this.date, singleDate.date) && Intrinsics.areEqual(this.timeState, singleDate.timeState);
        }

        @NotNull
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final DayTemporalInterval getTimeState() {
            return this.timeState;
        }

        public int hashCode() {
            return (this.date.hashCode() * 31) + this.timeState.hashCode();
        }

        @NotNull
        public String toString() {
            return "SingleDate(date=" + this.date + ", timeState=" + this.timeState + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/DateRangeState$UnknownTemporal;", "Lcom/disney/wdpro/ma/detail/domain/common/DateRangeState;", "<init>", "()V", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class UnknownTemporal extends DateRangeState {

        @NotNull
        public static final UnknownTemporal INSTANCE = new UnknownTemporal();

        private UnknownTemporal() {
            super(null);
        }
    }

    public /* synthetic */ DateRangeState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DateRangeState() {
    }
}
