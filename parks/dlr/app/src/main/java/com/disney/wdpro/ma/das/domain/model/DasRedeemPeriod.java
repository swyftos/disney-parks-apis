package com.disney.wdpro.ma.das.domain.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "redeem", "Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod$Redeem;", "showtime", "Ljava/time/LocalDateTime;", "<init>", "(Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod$Redeem;Ljava/time/LocalDateTime;)V", "getRedeem", "()Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod$Redeem;", "getShowtime", "()Ljava/time/LocalDateTime;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Redeem", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasRedeemPeriod {

    @NotNull
    private final Redeem redeem;

    @Nullable
    private final LocalDateTime showtime;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod$Redeem;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "After", "Between", "AllDay", "Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod$Redeem$After;", "Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod$Redeem$AllDay;", "Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod$Redeem$Between;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Redeem {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod$Redeem$After;", "Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod$Redeem;", "from", "Ljava/time/LocalDateTime;", "<init>", "(Ljava/time/LocalDateTime;)V", "getFrom", "()Ljava/time/LocalDateTime;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class After extends Redeem {

            @NotNull
            private final LocalDateTime from;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public After(@NotNull LocalDateTime localDateTime) {
                super(null);
                Intrinsics.checkNotNullParameter(localDateTime, "from");
                this.from = localDateTime;
            }

            public static /* synthetic */ After copy$default(After after, LocalDateTime localDateTime, int i, Object obj) {
                if ((i & 1) != 0) {
                    localDateTime = after.from;
                }
                return after.copy(localDateTime);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LocalDateTime getFrom() {
                return this.from;
            }

            @NotNull
            public final After copy(@NotNull LocalDateTime from) {
                Intrinsics.checkNotNullParameter(from, "from");
                return new After(from);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof After) && Intrinsics.areEqual(this.from, ((After) other).from);
            }

            @NotNull
            public final LocalDateTime getFrom() {
                return this.from;
            }

            public int hashCode() {
                return this.from.hashCode();
            }

            @NotNull
            public String toString() {
                return "After(from=" + this.from + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod$Redeem$AllDay;", "Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod$Redeem;", "<init>", "()V", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AllDay extends Redeem {

            @NotNull
            public static final AllDay INSTANCE = new AllDay();

            private AllDay() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod$Redeem$Between;", "Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod$Redeem;", "from", "Ljava/time/LocalDateTime;", "to", "<init>", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getFrom", "()Ljava/time/LocalDateTime;", "getTo", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Between extends Redeem {

            @NotNull
            private final LocalDateTime from;

            @NotNull
            private final LocalDateTime to;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Between(@NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
                super(null);
                Intrinsics.checkNotNullParameter(localDateTime, "from");
                Intrinsics.checkNotNullParameter(localDateTime2, "to");
                this.from = localDateTime;
                this.to = localDateTime2;
            }

            public static /* synthetic */ Between copy$default(Between between, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
                if ((i & 1) != 0) {
                    localDateTime = between.from;
                }
                if ((i & 2) != 0) {
                    localDateTime2 = between.to;
                }
                return between.copy(localDateTime, localDateTime2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LocalDateTime getFrom() {
                return this.from;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final LocalDateTime getTo() {
                return this.to;
            }

            @NotNull
            public final Between copy(@NotNull LocalDateTime from, @NotNull LocalDateTime to) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                return new Between(from, to);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Between)) {
                    return false;
                }
                Between between = (Between) other;
                return Intrinsics.areEqual(this.from, between.from) && Intrinsics.areEqual(this.to, between.to);
            }

            @NotNull
            public final LocalDateTime getFrom() {
                return this.from;
            }

            @NotNull
            public final LocalDateTime getTo() {
                return this.to;
            }

            public int hashCode() {
                return (this.from.hashCode() * 31) + this.to.hashCode();
            }

            @NotNull
            public String toString() {
                return "Between(from=" + this.from + ", to=" + this.to + ")";
            }
        }

        public /* synthetic */ Redeem(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Redeem() {
        }
    }

    public DasRedeemPeriod(@NotNull Redeem redeem, @Nullable LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(redeem, "redeem");
        this.redeem = redeem;
        this.showtime = localDateTime;
    }

    public static /* synthetic */ DasRedeemPeriod copy$default(DasRedeemPeriod dasRedeemPeriod, Redeem redeem, LocalDateTime localDateTime, int i, Object obj) {
        if ((i & 1) != 0) {
            redeem = dasRedeemPeriod.redeem;
        }
        if ((i & 2) != 0) {
            localDateTime = dasRedeemPeriod.showtime;
        }
        return dasRedeemPeriod.copy(redeem, localDateTime);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Redeem getRedeem() {
        return this.redeem;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getShowtime() {
        return this.showtime;
    }

    @NotNull
    public final DasRedeemPeriod copy(@NotNull Redeem redeem, @Nullable LocalDateTime showtime) {
        Intrinsics.checkNotNullParameter(redeem, "redeem");
        return new DasRedeemPeriod(redeem, showtime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasRedeemPeriod)) {
            return false;
        }
        DasRedeemPeriod dasRedeemPeriod = (DasRedeemPeriod) other;
        return Intrinsics.areEqual(this.redeem, dasRedeemPeriod.redeem) && Intrinsics.areEqual(this.showtime, dasRedeemPeriod.showtime);
    }

    @NotNull
    public final Redeem getRedeem() {
        return this.redeem;
    }

    @Nullable
    public final LocalDateTime getShowtime() {
        return this.showtime;
    }

    public int hashCode() {
        int iHashCode = this.redeem.hashCode() * 31;
        LocalDateTime localDateTime = this.showtime;
        return iHashCode + (localDateTime == null ? 0 : localDateTime.hashCode());
    }

    @NotNull
    public String toString() {
        return "DasRedeemPeriod(redeem=" + this.redeem + ", showtime=" + this.showtime + ")";
    }

    public /* synthetic */ DasRedeemPeriod(Redeem redeem, LocalDateTime localDateTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(redeem, (i & 2) != 0 ? null : localDateTime);
    }
}
