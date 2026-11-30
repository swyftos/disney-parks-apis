package com.disney.wdpro.ma.detail.domain.common;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval;", "", "<init>", "()V", "AllDay", "TimeRange", "StartTime", "EndTime", "Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval$AllDay;", "Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval$EndTime;", "Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval$StartTime;", "Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval$TimeRange;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public abstract class DayTemporalInterval {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval$AllDay;", "Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval;", "<init>", "()V", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class AllDay extends DayTemporalInterval {

        @NotNull
        public static final AllDay INSTANCE = new AllDay();

        private AllDay() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval$EndTime;", "Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval;", "endTime", "Ljava/time/LocalTime;", "<init>", "(Ljava/time/LocalTime;)V", "getEndTime", "()Ljava/time/LocalTime;", "component1", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class EndTime extends DayTemporalInterval {

        @NotNull
        private final LocalTime endTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EndTime(@NotNull LocalTime localTime) {
            super(null);
            Intrinsics.checkNotNullParameter(localTime, "endTime");
            this.endTime = localTime;
        }

        public static /* synthetic */ EndTime copy$default(EndTime endTime, LocalTime localTime, int i, Object obj) {
            if ((i & 1) != 0) {
                localTime = endTime.endTime;
            }
            return endTime.copy(localTime);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalTime getEndTime() {
            return this.endTime;
        }

        @NotNull
        public final EndTime copy(@NotNull LocalTime endTime) {
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            return new EndTime(endTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EndTime) && Intrinsics.areEqual(this.endTime, ((EndTime) other).endTime);
        }

        @NotNull
        public final LocalTime getEndTime() {
            return this.endTime;
        }

        public int hashCode() {
            return this.endTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "EndTime(endTime=" + this.endTime + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval$StartTime;", "Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval;", "startTime", "Ljava/time/LocalTime;", "<init>", "(Ljava/time/LocalTime;)V", "getStartTime", "()Ljava/time/LocalTime;", "component1", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class StartTime extends DayTemporalInterval {

        @NotNull
        private final LocalTime startTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartTime(@NotNull LocalTime localTime) {
            super(null);
            Intrinsics.checkNotNullParameter(localTime, "startTime");
            this.startTime = localTime;
        }

        public static /* synthetic */ StartTime copy$default(StartTime startTime, LocalTime localTime, int i, Object obj) {
            if ((i & 1) != 0) {
                localTime = startTime.startTime;
            }
            return startTime.copy(localTime);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalTime getStartTime() {
            return this.startTime;
        }

        @NotNull
        public final StartTime copy(@NotNull LocalTime startTime) {
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            return new StartTime(startTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StartTime) && Intrinsics.areEqual(this.startTime, ((StartTime) other).startTime);
        }

        @NotNull
        public final LocalTime getStartTime() {
            return this.startTime;
        }

        public int hashCode() {
            return this.startTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "StartTime(startTime=" + this.startTime + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval$TimeRange;", "Lcom/disney/wdpro/ma/detail/domain/common/DayTemporalInterval;", "startTime", "Ljava/time/LocalTime;", "endTime", "<init>", "(Ljava/time/LocalTime;Ljava/time/LocalTime;)V", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "component1", "component2", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class TimeRange extends DayTemporalInterval {

        @NotNull
        private final LocalTime endTime;

        @NotNull
        private final LocalTime startTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TimeRange(@NotNull LocalTime localTime, @NotNull LocalTime localTime2) {
            super(null);
            Intrinsics.checkNotNullParameter(localTime, "startTime");
            Intrinsics.checkNotNullParameter(localTime2, "endTime");
            this.startTime = localTime;
            this.endTime = localTime2;
        }

        public static /* synthetic */ TimeRange copy$default(TimeRange timeRange, LocalTime localTime, LocalTime localTime2, int i, Object obj) {
            if ((i & 1) != 0) {
                localTime = timeRange.startTime;
            }
            if ((i & 2) != 0) {
                localTime2 = timeRange.endTime;
            }
            return timeRange.copy(localTime, localTime2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalTime getStartTime() {
            return this.startTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalTime getEndTime() {
            return this.endTime;
        }

        @NotNull
        public final TimeRange copy(@NotNull LocalTime startTime, @NotNull LocalTime endTime) {
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            return new TimeRange(startTime, endTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimeRange)) {
                return false;
            }
            TimeRange timeRange = (TimeRange) other;
            return Intrinsics.areEqual(this.startTime, timeRange.startTime) && Intrinsics.areEqual(this.endTime, timeRange.endTime);
        }

        @NotNull
        public final LocalTime getEndTime() {
            return this.endTime;
        }

        @NotNull
        public final LocalTime getStartTime() {
            return this.startTime;
        }

        public int hashCode() {
            return (this.startTime.hashCode() * 31) + this.endTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "TimeRange(startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
        }
    }

    public /* synthetic */ DayTemporalInterval(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DayTemporalInterval() {
    }
}
