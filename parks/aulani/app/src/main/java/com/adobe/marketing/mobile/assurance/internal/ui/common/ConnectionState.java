package com.adobe.marketing.mobile.assurance.internal.ui.common;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConnectionState.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState;", "", "()V", "Connected", "Connecting", "Disconnected", "Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState$Connected;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState$Connecting;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState$Disconnected;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class ConnectionState {
    public /* synthetic */ ConnectionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ConnectionState() {
    }

    /* JADX INFO: compiled from: ConnectionState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState$Disconnected;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState;", "error", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceConnectionError;", "(Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceConnectionError;)V", "getError", "()Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceConnectionError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Disconnected extends ConnectionState {
        public static final int $stable = 0;
        private final AssuranceConstants.AssuranceConnectionError error;

        public static /* synthetic */ Disconnected copy$default(Disconnected disconnected, AssuranceConstants.AssuranceConnectionError assuranceConnectionError, int i, Object obj) {
            if ((i & 1) != 0) {
                assuranceConnectionError = disconnected.error;
            }
            return disconnected.copy(assuranceConnectionError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AssuranceConstants.AssuranceConnectionError getError() {
            return this.error;
        }

        public final Disconnected copy(AssuranceConstants.AssuranceConnectionError error) {
            return new Disconnected(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Disconnected) && this.error == ((Disconnected) other).error;
        }

        public int hashCode() {
            AssuranceConstants.AssuranceConnectionError assuranceConnectionError = this.error;
            if (assuranceConnectionError == null) {
                return 0;
            }
            return assuranceConnectionError.hashCode();
        }

        public String toString() {
            return "Disconnected(error=" + this.error + ')';
        }

        public final AssuranceConstants.AssuranceConnectionError getError() {
            return this.error;
        }

        public Disconnected(AssuranceConstants.AssuranceConnectionError assuranceConnectionError) {
            super(null);
            this.error = assuranceConnectionError;
        }
    }

    /* JADX INFO: compiled from: ConnectionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState$Connecting;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState;", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Connecting extends ConnectionState {
        public static final int $stable = 0;
        public static final Connecting INSTANCE = new Connecting();

        private Connecting() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConnectionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState$Connected;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState;", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Connected extends ConnectionState {
        public static final int $stable = 0;
        public static final Connected INSTANCE = new Connected();

        private Connected() {
            super(null);
        }
    }
}
