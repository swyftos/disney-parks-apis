package apptentive.com.android.feedback.engagement.criteria;

import apptentive.com.android.core.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0000H\u0096\u0002J\r\u0010\u000b\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\f\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\tHÖ\u0001J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/DateTime;", "", "seconds", "", "Lapptentive/com/android/core/TimeInterval;", "(D)V", "getSeconds", "()D", "compareTo", "", "other", "component1", "copy", "equals", "", "", "hashCode", "toString", "", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DateTime implements Comparable<DateTime> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final double seconds;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/DateTime$Companion;", "", "()V", "now", "Lapptentive/com/android/feedback/engagement/criteria/DateTime;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DateTime now() {
            return new DateTime(w.c());
        }

        private Companion() {
        }
    }

    public DateTime(double d) {
        this.seconds = d;
    }

    public static /* synthetic */ DateTime copy$default(DateTime dateTime, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            d = dateTime.seconds;
        }
        return dateTime.copy(d);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getSeconds() {
        return this.seconds;
    }

    @NotNull
    public final DateTime copy(double seconds) {
        return new DateTime(seconds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DateTime) && Double.compare(this.seconds, ((DateTime) other).seconds) == 0;
    }

    public final double getSeconds() {
        return this.seconds;
    }

    public int hashCode() {
        return Double.hashCode(this.seconds);
    }

    @NotNull
    public String toString() {
        return String.valueOf(this.seconds);
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull DateTime other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Double.compare(this.seconds, other.seconds);
    }
}
