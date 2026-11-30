package co.ujet.android.modulemanager.entrypoints.call;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallTransport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState;", "", "()V", AnalyticsConstants.INTERNET_CONNECTED, "Connecting", "Disconnected", AnalyticsConstants.RESERVATION_LIST_ERROR_PAGE_VARIANT, "Failed", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState$Connected;", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState$Connecting;", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState$Disconnected;", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState$Error;", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState$Failed;", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class CallTransportState {
    public /* synthetic */ CallTransportState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: CallTransport.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState$Disconnected;", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState;", "()V", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Disconnected extends CallTransportState {
        public static final Disconnected INSTANCE = new Disconnected();

        private Disconnected() {
            super(null);
        }
    }

    private CallTransportState() {
    }

    /* JADX INFO: compiled from: CallTransport.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState$Connecting;", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState;", "()V", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Connecting extends CallTransportState {
        public static final Connecting INSTANCE = new Connecting();

        private Connecting() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CallTransport.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState$Connected;", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState;", "()V", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Connected extends CallTransportState {
        public static final Connected INSTANCE = new Connected();

        private Connected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CallTransport.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState$Error;", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState;", "failureReason", "Lco/ujet/android/modulemanager/entrypoints/call/FailureReason;", "(Lco/ujet/android/modulemanager/entrypoints/call/FailureReason;)V", "getFailureReason", "()Lco/ujet/android/modulemanager/entrypoints/call/FailureReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Error extends CallTransportState {
        private final FailureReason failureReason;

        public static /* synthetic */ Error copy$default(Error error, FailureReason failureReason, int i, Object obj) {
            if ((i & 1) != 0) {
                failureReason = error.failureReason;
            }
            return error.copy(failureReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FailureReason getFailureReason() {
            return this.failureReason;
        }

        public final Error copy(FailureReason failureReason) {
            Intrinsics.checkNotNullParameter(failureReason, "failureReason");
            return new Error(failureReason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && this.failureReason == ((Error) other).failureReason;
        }

        public int hashCode() {
            return this.failureReason.hashCode();
        }

        public String toString() {
            return "Error(failureReason=" + this.failureReason + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(FailureReason failureReason) {
            super(null);
            Intrinsics.checkNotNullParameter(failureReason, "failureReason");
            this.failureReason = failureReason;
        }

        public final FailureReason getFailureReason() {
            return this.failureReason;
        }
    }

    /* JADX INFO: compiled from: CallTransport.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState$Failed;", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportState;", "failureReason", "Lco/ujet/android/modulemanager/entrypoints/call/FailureReason;", "(Lco/ujet/android/modulemanager/entrypoints/call/FailureReason;)V", "getFailureReason", "()Lco/ujet/android/modulemanager/entrypoints/call/FailureReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Failed extends CallTransportState {
        private final FailureReason failureReason;

        public static /* synthetic */ Failed copy$default(Failed failed, FailureReason failureReason, int i, Object obj) {
            if ((i & 1) != 0) {
                failureReason = failed.failureReason;
            }
            return failed.copy(failureReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FailureReason getFailureReason() {
            return this.failureReason;
        }

        public final Failed copy(FailureReason failureReason) {
            Intrinsics.checkNotNullParameter(failureReason, "failureReason");
            return new Failed(failureReason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && this.failureReason == ((Failed) other).failureReason;
        }

        public int hashCode() {
            return this.failureReason.hashCode();
        }

        public String toString() {
            return "Failed(failureReason=" + this.failureReason + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(FailureReason failureReason) {
            super(null);
            Intrinsics.checkNotNullParameter(failureReason, "failureReason");
            this.failureReason = failureReason;
        }

        public final FailureReason getFailureReason() {
            return this.failureReason;
        }
    }
}
