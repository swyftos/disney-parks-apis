package com.disney.wdpro.hawkeye.headless.api;

import com.disney.wdpro.hawkeye.headless.ble.HawkeyePermissionsException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeHeadless.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeReadyToQueryStatus;", "", "()V", "PermissionsNeeded", "Ready", "Unknown", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeReadyToQueryStatus$PermissionsNeeded;", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeReadyToQueryStatus$Ready;", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeReadyToQueryStatus$Unknown;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class HawkeyeReadyToQueryStatus {
    public /* synthetic */ HawkeyeReadyToQueryStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: HawkeyeHeadless.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeReadyToQueryStatus$Ready;", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeReadyToQueryStatus;", "()V", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Ready extends HawkeyeReadyToQueryStatus {
        public static final Ready INSTANCE = new Ready();

        private Ready() {
            super(null);
        }
    }

    private HawkeyeReadyToQueryStatus() {
    }

    /* JADX INFO: compiled from: HawkeyeHeadless.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeReadyToQueryStatus$PermissionsNeeded;", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeReadyToQueryStatus;", "Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyePermissionsException;", "exception", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyePermissionsException;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyePermissionsException;", "getException", "()Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyePermissionsException;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class PermissionsNeeded extends HawkeyeReadyToQueryStatus {
        private final HawkeyePermissionsException exception;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PermissionsNeeded) && Intrinsics.areEqual(this.exception, ((PermissionsNeeded) other).exception);
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        public String toString() {
            return "PermissionsNeeded(exception=" + this.exception + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PermissionsNeeded(HawkeyePermissionsException exception) {
            super(null);
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.exception = exception;
        }

        public final HawkeyePermissionsException getException() {
            return this.exception;
        }
    }

    /* JADX INFO: compiled from: HawkeyeHeadless.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeReadyToQueryStatus$Unknown;", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeReadyToQueryStatus;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(Ljava/lang/Exception;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Exception;", "getException", "()Ljava/lang/Exception;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Unknown extends HawkeyeReadyToQueryStatus {
        private final Exception exception;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unknown) && Intrinsics.areEqual(this.exception, ((Unknown) other).exception);
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        public String toString() {
            return "Unknown(exception=" + this.exception + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unknown(Exception exception) {
            super(null);
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.exception = exception;
        }

        public final Exception getException() {
            return this.exception;
        }
    }
}
