package apptentive.com.android.feedback.model;

import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Configuration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u001d\u0012\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\r\u0010\u000e\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J!\u0010\u0010\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001e\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lapptentive/com/android/feedback/model/Configuration;", "", "expiry", "", "Lapptentive/com/android/core/TimeInterval;", "messageCenter", "Lapptentive/com/android/feedback/model/Configuration$MessageCenter;", "(DLapptentive/com/android/feedback/model/Configuration$MessageCenter;)V", "getExpiry", "()D", "setExpiry", "(D)V", "getMessageCenter", "()Lapptentive/com/android/feedback/model/Configuration$MessageCenter;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "MessageCenter", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Configuration {
    private double expiry;
    private final MessageCenter messageCenter;

    public Configuration() {
        this(FolioConstants.AMOUNT_ZERO, null, 3, null);
    }

    public static /* synthetic */ Configuration copy$default(Configuration configuration, double d, MessageCenter messageCenter, int i, Object obj) {
        if ((i & 1) != 0) {
            d = configuration.expiry;
        }
        if ((i & 2) != 0) {
            messageCenter = configuration.messageCenter;
        }
        return configuration.copy(d, messageCenter);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getExpiry() {
        return this.expiry;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MessageCenter getMessageCenter() {
        return this.messageCenter;
    }

    public final Configuration copy(double expiry, MessageCenter messageCenter) {
        Intrinsics.checkNotNullParameter(messageCenter, "messageCenter");
        return new Configuration(expiry, messageCenter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Configuration)) {
            return false;
        }
        Configuration configuration = (Configuration) other;
        return Double.compare(this.expiry, configuration.expiry) == 0 && Intrinsics.areEqual(this.messageCenter, configuration.messageCenter);
    }

    public int hashCode() {
        return (Double.hashCode(this.expiry) * 31) + this.messageCenter.hashCode();
    }

    public String toString() {
        return "Configuration(expiry=" + this.expiry + ", messageCenter=" + this.messageCenter + ')';
    }

    public Configuration(double d, MessageCenter messageCenter) {
        Intrinsics.checkNotNullParameter(messageCenter, "messageCenter");
        this.expiry = d;
        this.messageCenter = messageCenter;
    }

    public final double getExpiry() {
        return this.expiry;
    }

    public final void setExpiry(double d) {
        this.expiry = d;
    }

    public /* synthetic */ Configuration(double d, MessageCenter messageCenter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? FolioConstants.AMOUNT_ZERO : d, (i & 2) != 0 ? new MessageCenter(FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO, 3, null) : messageCenter);
    }

    public final MessageCenter getMessageCenter() {
        return this.messageCenter;
    }

    /* JADX INFO: compiled from: Configuration.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\f\b\u0002\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0006J\r\u0010\n\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\r\u0010\u000b\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J%\u0010\f\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\f\b\u0002\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0015\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/model/Configuration$MessageCenter;", "", "fgPoll", "", "Lapptentive/com/android/core/TimeInterval;", "bgPoll", "(DD)V", "getBgPoll", "()D", "getFgPoll", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class MessageCenter {
        private final double bgPoll;
        private final double fgPoll;

        public MessageCenter() {
            this(FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO, 3, null);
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

        public final MessageCenter copy(double fgPoll, double bgPoll) {
            return new MessageCenter(fgPoll, bgPoll);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MessageCenter)) {
                return false;
            }
            MessageCenter messageCenter = (MessageCenter) other;
            return Double.compare(this.fgPoll, messageCenter.fgPoll) == 0 && Double.compare(this.bgPoll, messageCenter.bgPoll) == 0;
        }

        public int hashCode() {
            return (Double.hashCode(this.fgPoll) * 31) + Double.hashCode(this.bgPoll);
        }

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

        public final double getFgPoll() {
            return this.fgPoll;
        }

        public final double getBgPoll() {
            return this.bgPoll;
        }
    }
}
