package com.disney.id.android.core.token;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.telemetry.EventAction;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/core/token/ClaimAnomalyReporter;", C4Constants.LogDomain.DEFAULT, "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "<init>", "(Lcom/disney/id/android/core/logging/Stumper;Lcom/disney/id/android/telemetry/Telemetry;)V", "report", C4Constants.LogDomain.DEFAULT, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, C4Constants.LogDomain.DEFAULT, "anomalies", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/core/token/ClaimAnomaly;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ClaimAnomalyReporter {

    @NotNull
    private static final String TAG = "ClaimAnomalyReporter";

    @NotNull
    private final Stumper stumper;

    @NotNull
    private final Telemetry telemetry;
    public static final int $stable = 8;

    public ClaimAnomalyReporter(@NotNull Stumper stumper, @NotNull Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        this.stumper = stumper;
        this.telemetry = telemetry;
    }

    public static /* synthetic */ void report$default(ClaimAnomalyReporter claimAnomalyReporter, String str, List list, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 4) != 0) {
            telemetryEventKey = null;
        }
        claimAnomalyReporter.report(str, list, telemetryEventKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence report$lambda$0(String str, ClaimAnomaly claimAnomaly) {
        Intrinsics.checkNotNullParameter(claimAnomaly, "it");
        return str + "." + claimAnomaly.getClaim() + ":" + claimAnomaly.getFound();
    }

    public final void report(@NotNull final String source, @NotNull List<ClaimAnomaly> anomalies, @Nullable TelemetryEventKey telemetryEventKey) {
        Intrinsics.checkNotNullParameter(source, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        Intrinsics.checkNotNullParameter(anomalies, "anomalies");
        if (anomalies.isEmpty()) {
            return;
        }
        String str = "claimAnomaly(" + CollectionsKt.joinToString$default(anomalies, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.id.android.core.token.a
            public final Object invoke(Object obj) {
                return ClaimAnomalyReporter.report$lambda$0(source, (ClaimAnomaly) obj);
            }
        }, 30, (Object) null) + ")";
        Stumper.w$default(this.stumper, TAG, "Unexpected claim type, ignoring claim: " + str, null, null, 12, null);
        if (telemetryEventKey != null) {
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_ADVISORY, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, str, null, null, 48, null);
        } else {
            Telemetry.startEvent$default(this.telemetry, null, EventAction.LOG_TOKEN_CLAIM_ANOMALY, str, TelemetryErrorCategory.ERROR_CATEGORY_ADVISORY, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, true, null, null, 193, null);
        }
    }
}
