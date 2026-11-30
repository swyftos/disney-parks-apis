package com.adobe.marketing.mobile.assurance.internal;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssuranceAppState.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0003\u0018\u0019\u001aB\u0005¢\u0006\u0002\u0010\u0002J\r\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011J\u0018\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0001J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0005H\u0001R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState;", "", "()V", "_sessionPhase", "Landroidx/compose/runtime/MutableState;", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$SessionPhase;", "_statusLogs", "", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$StatusLog;", "sessionPhase", "Landroidx/compose/runtime/State;", "getSessionPhase", "()Landroidx/compose/runtime/State;", "statusLogs", "getStatusLogs$assurance_phoneRelease", "clearLogs", "", "clearLogs$assurance_phoneRelease", "logStatus", "level", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$UILogColorVisibility;", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "", "onSessionPhaseChange", "AssuranceAuthorization", "SessionPhase", "StatusLog", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AssuranceAppState {
    private final MutableState<SessionPhase> _sessionPhase;
    private final MutableState<List<StatusLog>> _statusLogs;
    private final State<SessionPhase> sessionPhase;
    private final State<List<StatusLog>> statusLogs;

    public AssuranceAppState() {
        AssuranceConstants.AssuranceConnectionError assuranceConnectionError = null;
        State<SessionPhase> stateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(new SessionPhase.Disconnected(assuranceConnectionError, false, 3, assuranceConnectionError), (SnapshotMutationPolicy) null, 2, (Object) null);
        this._sessionPhase = stateMutableStateOf$default;
        this.sessionPhase = stateMutableStateOf$default;
        State<List<StatusLog>> stateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), (SnapshotMutationPolicy) null, 2, (Object) null);
        this._statusLogs = stateMutableStateOf$default2;
        this.statusLogs = stateMutableStateOf$default2;
    }

    /* JADX INFO: compiled from: AssuranceAppState.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$AssuranceAuthorization;", "", "()V", "PinConnect", "QuickConnect", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$AssuranceAuthorization$PinConnect;", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$AssuranceAuthorization$QuickConnect;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static abstract class AssuranceAuthorization {
        public /* synthetic */ AssuranceAuthorization(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private AssuranceAuthorization() {
        }

        /* JADX INFO: compiled from: AssuranceAppState.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$AssuranceAuthorization$PinConnect;", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$AssuranceAuthorization;", "sessionId", "", AssuranceConstants.DataStoreKeys.ENVIRONMENT, "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment;", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment;)V", "getEnvironment", "()Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment;", "getSessionId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final /* data */ class PinConnect extends AssuranceAuthorization {
            public static final int $stable = 0;
            private final AssuranceConstants.AssuranceEnvironment environment;
            private final String sessionId;

            public static /* synthetic */ PinConnect copy$default(PinConnect pinConnect, String str, AssuranceConstants.AssuranceEnvironment assuranceEnvironment, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = pinConnect.sessionId;
                }
                if ((i & 2) != 0) {
                    assuranceEnvironment = pinConnect.environment;
                }
                return pinConnect.copy(str, assuranceEnvironment);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final AssuranceConstants.AssuranceEnvironment getEnvironment() {
                return this.environment;
            }

            public final PinConnect copy(String sessionId, AssuranceConstants.AssuranceEnvironment environment) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                Intrinsics.checkNotNullParameter(environment, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
                return new PinConnect(sessionId, environment);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PinConnect)) {
                    return false;
                }
                PinConnect pinConnect = (PinConnect) other;
                return Intrinsics.areEqual(this.sessionId, pinConnect.sessionId) && this.environment == pinConnect.environment;
            }

            public int hashCode() {
                return (this.sessionId.hashCode() * 31) + this.environment.hashCode();
            }

            public String toString() {
                return "PinConnect(sessionId=" + this.sessionId + ", environment=" + this.environment + ')';
            }

            public final String getSessionId() {
                return this.sessionId;
            }

            public /* synthetic */ PinConnect(String str, AssuranceConstants.AssuranceEnvironment assuranceEnvironment, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? AssuranceConstants.AssuranceEnvironment.PROD : assuranceEnvironment);
            }

            public final AssuranceConstants.AssuranceEnvironment getEnvironment() {
                return this.environment;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PinConnect(String str, AssuranceConstants.AssuranceEnvironment assuranceEnvironment) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "sessionId");
                Intrinsics.checkNotNullParameter(assuranceEnvironment, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
                this.sessionId = str;
                this.environment = assuranceEnvironment;
            }
        }

        /* JADX INFO: compiled from: AssuranceAppState.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$AssuranceAuthorization$QuickConnect;", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$AssuranceAuthorization;", AssuranceConstants.DataStoreKeys.ENVIRONMENT, "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment;", "(Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment;)V", "getEnvironment", "()Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final /* data */ class QuickConnect extends AssuranceAuthorization {
            public static final int $stable = 0;
            private final AssuranceConstants.AssuranceEnvironment environment;

            /* JADX WARN: Illegal instructions before constructor call */
            public QuickConnect() {
                AssuranceConstants.AssuranceEnvironment assuranceEnvironment = null;
                this(assuranceEnvironment, 1, assuranceEnvironment);
            }

            public static /* synthetic */ QuickConnect copy$default(QuickConnect quickConnect, AssuranceConstants.AssuranceEnvironment assuranceEnvironment, int i, Object obj) {
                if ((i & 1) != 0) {
                    assuranceEnvironment = quickConnect.environment;
                }
                return quickConnect.copy(assuranceEnvironment);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final AssuranceConstants.AssuranceEnvironment getEnvironment() {
                return this.environment;
            }

            public final QuickConnect copy(AssuranceConstants.AssuranceEnvironment environment) {
                Intrinsics.checkNotNullParameter(environment, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
                return new QuickConnect(environment);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof QuickConnect) && this.environment == ((QuickConnect) other).environment;
            }

            public int hashCode() {
                return this.environment.hashCode();
            }

            public String toString() {
                return "QuickConnect(environment=" + this.environment + ')';
            }

            public /* synthetic */ QuickConnect(AssuranceConstants.AssuranceEnvironment assuranceEnvironment, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? AssuranceConstants.AssuranceEnvironment.PROD : assuranceEnvironment);
            }

            public final AssuranceConstants.AssuranceEnvironment getEnvironment() {
                return this.environment;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public QuickConnect(AssuranceConstants.AssuranceEnvironment assuranceEnvironment) {
                super(null);
                Intrinsics.checkNotNullParameter(assuranceEnvironment, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
                this.environment = assuranceEnvironment;
            }
        }
    }

    /* JADX INFO: compiled from: AssuranceAppState.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$SessionPhase;", "", "()V", "Authorizing", "Connected", "Disconnected", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$SessionPhase$Authorizing;", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$SessionPhase$Connected;", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$SessionPhase$Disconnected;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static abstract class SessionPhase {
        public /* synthetic */ SessionPhase(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private SessionPhase() {
        }

        /* JADX INFO: compiled from: AssuranceAppState.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$SessionPhase$Disconnected;", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$SessionPhase;", "error", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceConnectionError;", "reconnecting", "", "(Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceConnectionError;Z)V", "getError", "()Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceConnectionError;", "getReconnecting", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final /* data */ class Disconnected extends SessionPhase {
            public static final int $stable = 0;
            private final AssuranceConstants.AssuranceConnectionError error;
            private final boolean reconnecting;

            /* JADX WARN: Illegal instructions before constructor call */
            public Disconnected() {
                AssuranceConstants.AssuranceConnectionError assuranceConnectionError = null;
                this(assuranceConnectionError, false, 3, assuranceConnectionError);
            }

            public static /* synthetic */ Disconnected copy$default(Disconnected disconnected, AssuranceConstants.AssuranceConnectionError assuranceConnectionError, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    assuranceConnectionError = disconnected.error;
                }
                if ((i & 2) != 0) {
                    z = disconnected.reconnecting;
                }
                return disconnected.copy(assuranceConnectionError, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final AssuranceConstants.AssuranceConnectionError getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getReconnecting() {
                return this.reconnecting;
            }

            public final Disconnected copy(AssuranceConstants.AssuranceConnectionError error, boolean reconnecting) {
                return new Disconnected(error, reconnecting);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Disconnected)) {
                    return false;
                }
                Disconnected disconnected = (Disconnected) other;
                return this.error == disconnected.error && this.reconnecting == disconnected.reconnecting;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [int] */
            /* JADX WARN: Type inference failed for: r1v2, types: [int] */
            /* JADX WARN: Type inference failed for: r1v3 */
            /* JADX WARN: Type inference failed for: r1v4 */
            public int hashCode() {
                AssuranceConstants.AssuranceConnectionError assuranceConnectionError = this.error;
                int iHashCode = (assuranceConnectionError == null ? 0 : assuranceConnectionError.hashCode()) * 31;
                boolean z = this.reconnecting;
                ?? r1 = z;
                if (z) {
                    r1 = 1;
                }
                return iHashCode + r1;
            }

            public String toString() {
                return "Disconnected(error=" + this.error + ", reconnecting=" + this.reconnecting + ')';
            }

            public /* synthetic */ Disconnected(AssuranceConstants.AssuranceConnectionError assuranceConnectionError, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : assuranceConnectionError, (i & 2) != 0 ? false : z);
            }

            public final AssuranceConstants.AssuranceConnectionError getError() {
                return this.error;
            }

            public final boolean getReconnecting() {
                return this.reconnecting;
            }

            public Disconnected(AssuranceConstants.AssuranceConnectionError assuranceConnectionError, boolean z) {
                super(null);
                this.error = assuranceConnectionError;
                this.reconnecting = z;
            }
        }

        /* JADX INFO: compiled from: AssuranceAppState.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$SessionPhase$Authorizing;", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$SessionPhase;", "assuranceAuthorization", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$AssuranceAuthorization;", "(Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$AssuranceAuthorization;)V", "getAssuranceAuthorization", "()Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$AssuranceAuthorization;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final /* data */ class Authorizing extends SessionPhase {
            public static final int $stable = 0;
            private final AssuranceAuthorization assuranceAuthorization;

            public static /* synthetic */ Authorizing copy$default(Authorizing authorizing, AssuranceAuthorization assuranceAuthorization, int i, Object obj) {
                if ((i & 1) != 0) {
                    assuranceAuthorization = authorizing.assuranceAuthorization;
                }
                return authorizing.copy(assuranceAuthorization);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final AssuranceAuthorization getAssuranceAuthorization() {
                return this.assuranceAuthorization;
            }

            public final Authorizing copy(AssuranceAuthorization assuranceAuthorization) {
                Intrinsics.checkNotNullParameter(assuranceAuthorization, "assuranceAuthorization");
                return new Authorizing(assuranceAuthorization);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Authorizing) && Intrinsics.areEqual(this.assuranceAuthorization, ((Authorizing) other).assuranceAuthorization);
            }

            public int hashCode() {
                return this.assuranceAuthorization.hashCode();
            }

            public String toString() {
                return "Authorizing(assuranceAuthorization=" + this.assuranceAuthorization + ')';
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Authorizing(AssuranceAuthorization assuranceAuthorization) {
                super(null);
                Intrinsics.checkNotNullParameter(assuranceAuthorization, "assuranceAuthorization");
                this.assuranceAuthorization = assuranceAuthorization;
            }

            public final AssuranceAuthorization getAssuranceAuthorization() {
                return this.assuranceAuthorization;
            }
        }

        /* JADX INFO: compiled from: AssuranceAppState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$SessionPhase$Connected;", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$SessionPhase;", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Connected extends SessionPhase {
            public static final int $stable = 0;
            public static final Connected INSTANCE = new Connected();

            private Connected() {
                super(null);
            }
        }
    }

    /* JADX INFO: compiled from: AssuranceAppState.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$StatusLog;", "", "level", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$UILogColorVisibility;", MessagingConstants.Inbox.UIKeys.MESSAGE, "", "(Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$UILogColorVisibility;Ljava/lang/String;)V", "getLevel", "()Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$UILogColorVisibility;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class StatusLog {
        private final AssuranceConstants.UILogColorVisibility level;
        private final String message;

        public static /* synthetic */ StatusLog copy$default(StatusLog statusLog, AssuranceConstants.UILogColorVisibility uILogColorVisibility, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                uILogColorVisibility = statusLog.level;
            }
            if ((i & 2) != 0) {
                str = statusLog.message;
            }
            return statusLog.copy(uILogColorVisibility, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AssuranceConstants.UILogColorVisibility getLevel() {
            return this.level;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final StatusLog copy(AssuranceConstants.UILogColorVisibility level, String message) {
            Intrinsics.checkNotNullParameter(level, "level");
            Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
            return new StatusLog(level, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StatusLog)) {
                return false;
            }
            StatusLog statusLog = (StatusLog) other;
            return this.level == statusLog.level && Intrinsics.areEqual(this.message, statusLog.message);
        }

        public int hashCode() {
            return (this.level.hashCode() * 31) + this.message.hashCode();
        }

        public String toString() {
            return "StatusLog(level=" + this.level + ", message=" + this.message + ')';
        }

        public StatusLog(AssuranceConstants.UILogColorVisibility uILogColorVisibility, String str) {
            Intrinsics.checkNotNullParameter(uILogColorVisibility, "level");
            Intrinsics.checkNotNullParameter(str, MessagingConstants.Inbox.UIKeys.MESSAGE);
            this.level = uILogColorVisibility;
            this.message = str;
        }

        public final AssuranceConstants.UILogColorVisibility getLevel() {
            return this.level;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    public final State<SessionPhase> getSessionPhase() {
        return this.sessionPhase;
    }

    public final State<List<StatusLog>> getStatusLogs$assurance_phoneRelease() {
        return this.statusLogs;
    }

    public final void onSessionPhaseChange(SessionPhase sessionPhase) {
        Intrinsics.checkNotNullParameter(sessionPhase, "sessionPhase");
        this._sessionPhase.setValue(sessionPhase);
    }

    public final void logStatus(AssuranceConstants.UILogColorVisibility level, String status) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(status, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        MutableState<List<StatusLog>> mutableState = this._statusLogs;
        mutableState.setValue(CollectionsKt.plus((Collection) mutableState.getValue(), new StatusLog(level, status)));
    }

    public final void clearLogs$assurance_phoneRelease() {
        this._statusLogs.setValue(CollectionsKt.emptyList());
    }
}
