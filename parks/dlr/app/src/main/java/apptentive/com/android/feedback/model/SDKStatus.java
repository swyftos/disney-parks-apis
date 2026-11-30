package apptentive.com.android.feedback.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001#BG\u0012\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\f\b\u0002\u0010\u0007\u001a\u00060\u0003j\u0002`\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\u0002\u0010\u000bJ\r\u0010\u0016\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\r\u0010\u0018\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\u0016\u0010\u001a\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004HÆ\u0003¢\u0006\u0002\u0010\u000fJP\u0010\u001b\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\f\b\u0002\u0010\u0007\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\n\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lapptentive/com/android/feedback/model/SDKStatus;", "", "expiry", "", "Lapptentive/com/android/core/TimeInterval;", "messageCenter", "Lapptentive/com/android/feedback/model/SDKStatus$MessageCenter;", "lastUpdate", "metricsEnabled", "", "hibernateUntil", "(DLapptentive/com/android/feedback/model/SDKStatus$MessageCenter;DZLjava/lang/Double;)V", "getExpiry", "()D", "getHibernateUntil", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLastUpdate", "getMessageCenter", "()Lapptentive/com/android/feedback/model/SDKStatus$MessageCenter;", "getMetricsEnabled", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "(DLapptentive/com/android/feedback/model/SDKStatus$MessageCenter;DZLjava/lang/Double;)Lapptentive/com/android/feedback/model/SDKStatus;", "equals", "other", "hashCode", "", "toString", "", "MessageCenter", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SDKStatus {
    private final double expiry;

    @Nullable
    private final Double hibernateUntil;
    private final double lastUpdate;

    @NotNull
    private final MessageCenter messageCenter;
    private final boolean metricsEnabled;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\f\b\u0002\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0006J\r\u0010\n\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\r\u0010\u000b\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J%\u0010\f\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\f\b\u0002\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0015\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/model/SDKStatus$MessageCenter;", "", "fgPoll", "", "Lapptentive/com/android/core/TimeInterval;", "bgPoll", "(DD)V", "getBgPoll", "()D", "getFgPoll", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class MessageCenter {
        private final double bgPoll;
        private final double fgPoll;

        public MessageCenter() {
            this(0.0d, 0.0d, 3, null);
        }

        public static /* synthetic */ MessageCenter copy$default(MessageCenter messageCenter, double d, double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                d = messageCenter.fgPoll;
            }
            if ((i & 2) != 0) {
                d2 = messageCenter.bgPoll;
            }
            return messageCenter.copy(d, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getFgPoll() {
            return this.fgPoll;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getBgPoll() {
            return this.bgPoll;
        }

        @NotNull
        public final MessageCenter copy(double fgPoll, double bgPoll) {
            return new MessageCenter(fgPoll, bgPoll);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MessageCenter)) {
                return false;
            }
            MessageCenter messageCenter = (MessageCenter) other;
            return Double.compare(this.fgPoll, messageCenter.fgPoll) == 0 && Double.compare(this.bgPoll, messageCenter.bgPoll) == 0;
        }

        public final double getBgPoll() {
            return this.bgPoll;
        }

        public final double getFgPoll() {
            return this.fgPoll;
        }

        public int hashCode() {
            return (Double.hashCode(this.fgPoll) * 31) + Double.hashCode(this.bgPoll);
        }

        @NotNull
        public String toString() {
            return "MessageCenter(fgPoll=" + this.fgPoll + ", bgPoll=" + this.bgPoll + ')';
        }

        public MessageCenter(double d, double d2) {
            this.fgPoll = d;
            this.bgPoll = d2;
        }

        public /* synthetic */ MessageCenter(double d, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 30.0d : d, (i & 2) != 0 ? 300.0d : d2);
        }
    }

    public SDKStatus() {
        this(0.0d, null, 0.0d, false, null, 31, null);
    }

    public static /* synthetic */ SDKStatus copy$default(SDKStatus sDKStatus, double d, MessageCenter messageCenter, double d2, boolean z, Double d3, int i, Object obj) {
        if ((i & 1) != 0) {
            d = sDKStatus.expiry;
        }
        double d4 = d;
        if ((i & 2) != 0) {
            messageCenter = sDKStatus.messageCenter;
        }
        MessageCenter messageCenter2 = messageCenter;
        if ((i & 4) != 0) {
            d2 = sDKStatus.lastUpdate;
        }
        double d5 = d2;
        if ((i & 8) != 0) {
            z = sDKStatus.metricsEnabled;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            d3 = sDKStatus.hibernateUntil;
        }
        return sDKStatus.copy(d4, messageCenter2, d5, z2, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getExpiry() {
        return this.expiry;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MessageCenter getMessageCenter() {
        return this.messageCenter;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getLastUpdate() {
        return this.lastUpdate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getMetricsEnabled() {
        return this.metricsEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getHibernateUntil() {
        return this.hibernateUntil;
    }

    @NotNull
    public final SDKStatus copy(double expiry, @NotNull MessageCenter messageCenter, double lastUpdate, boolean metricsEnabled, @Nullable Double hibernateUntil) {
        Intrinsics.checkNotNullParameter(messageCenter, "messageCenter");
        return new SDKStatus(expiry, messageCenter, lastUpdate, metricsEnabled, hibernateUntil);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDKStatus)) {
            return false;
        }
        SDKStatus sDKStatus = (SDKStatus) other;
        return Double.compare(this.expiry, sDKStatus.expiry) == 0 && Intrinsics.areEqual(this.messageCenter, sDKStatus.messageCenter) && Double.compare(this.lastUpdate, sDKStatus.lastUpdate) == 0 && this.metricsEnabled == sDKStatus.metricsEnabled && Intrinsics.areEqual(this.hibernateUntil, sDKStatus.hibernateUntil);
    }

    public final double getExpiry() {
        return this.expiry;
    }

    @Nullable
    public final Double getHibernateUntil() {
        return this.hibernateUntil;
    }

    public final double getLastUpdate() {
        return this.lastUpdate;
    }

    @NotNull
    public final MessageCenter getMessageCenter() {
        return this.messageCenter;
    }

    public final boolean getMetricsEnabled() {
        return this.metricsEnabled;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = ((((Double.hashCode(this.expiry) * 31) + this.messageCenter.hashCode()) * 31) + Double.hashCode(this.lastUpdate)) * 31;
        boolean z = this.metricsEnabled;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        Double d = this.hibernateUntil;
        return i + (d == null ? 0 : d.hashCode());
    }

    @NotNull
    public String toString() {
        return "SDKStatus(expiry=" + this.expiry + ", messageCenter=" + this.messageCenter + ", lastUpdate=" + this.lastUpdate + ", metricsEnabled=" + this.metricsEnabled + ", hibernateUntil=" + this.hibernateUntil + ')';
    }

    public SDKStatus(double d, @NotNull MessageCenter messageCenter, double d2, boolean z, @Nullable Double d3) {
        Intrinsics.checkNotNullParameter(messageCenter, "messageCenter");
        this.expiry = d;
        this.messageCenter = messageCenter;
        this.lastUpdate = d2;
        this.metricsEnabled = z;
        this.hibernateUntil = d3;
    }

    public /* synthetic */ SDKStatus(double d, MessageCenter messageCenter, double d2, boolean z, Double d3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0d : d, (i & 2) != 0 ? new MessageCenter(0.0d, 0.0d, 3, null) : messageCenter, (i & 4) == 0 ? d2 : 0.0d, (i & 8) != 0 ? true : z, (i & 16) != 0 ? null : d3);
    }
}
