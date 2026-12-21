package com.disney.wdpro.hawkeye.headless.agt.control;

import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AGTLogRetrievalLoggingUtilities.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"logRetrieval", "", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "message", "", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class AGTLogRetrievalLoggingUtilitiesKt {
    public static final void logRetrieval(HawkeyeAGTLogger hawkeyeAGTLogger, String message) {
        Intrinsics.checkNotNullParameter(hawkeyeAGTLogger, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        hawkeyeAGTLogger.log(new HawkeyeAGTLogEvent.DeviceLogRetrieval(message));
    }
}
