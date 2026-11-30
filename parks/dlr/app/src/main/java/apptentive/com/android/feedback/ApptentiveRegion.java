package apptentive.com.android.feedback;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0007\b\t\n\u000b\fB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveRegion;", "", "value", "", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "AU", "CN", "Custom", "EU", "UNKNOWN", "US", "Lapptentive/com/android/feedback/ApptentiveRegion$AU;", "Lapptentive/com/android/feedback/ApptentiveRegion$CN;", "Lapptentive/com/android/feedback/ApptentiveRegion$Custom;", "Lapptentive/com/android/feedback/ApptentiveRegion$EU;", "Lapptentive/com/android/feedback/ApptentiveRegion$UNKNOWN;", "Lapptentive/com/android/feedback/ApptentiveRegion$US;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ApptentiveRegion {

    @NotNull
    private final String value;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveRegion$AU;", "Lapptentive/com/android/feedback/ApptentiveRegion;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AU extends ApptentiveRegion {

        @NotNull
        public static final AU INSTANCE = new AU();

        private AU() {
            super("au", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveRegion$CN;", "Lapptentive/com/android/feedback/ApptentiveRegion;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class CN extends ApptentiveRegion {

        @NotNull
        public static final CN INSTANCE = new CN();

        private CN() {
            super("cn", null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveRegion$Custom;", "Lapptentive/com/android/feedback/ApptentiveRegion;", "value", "", "(Ljava/lang/String;)V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Custom extends ApptentiveRegion {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Custom(@NotNull String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "value");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveRegion$EU;", "Lapptentive/com/android/feedback/ApptentiveRegion;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class EU extends ApptentiveRegion {

        @NotNull
        public static final EU INSTANCE = new EU();

        private EU() {
            super("eu", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveRegion$UNKNOWN;", "Lapptentive/com/android/feedback/ApptentiveRegion;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class UNKNOWN extends ApptentiveRegion {

        @NotNull
        public static final UNKNOWN INSTANCE = new UNKNOWN();

        private UNKNOWN() {
            super("unknown", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveRegion$US;", "Lapptentive/com/android/feedback/ApptentiveRegion;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class US extends ApptentiveRegion {

        @NotNull
        public static final US INSTANCE = new US();

        private US() {
            super("us", null);
        }
    }

    public /* synthetic */ ApptentiveRegion(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    private ApptentiveRegion(String str) {
        this.value = str;
    }
}
