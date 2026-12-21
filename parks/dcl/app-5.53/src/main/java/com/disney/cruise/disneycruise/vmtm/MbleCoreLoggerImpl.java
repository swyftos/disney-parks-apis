package com.disney.cruise.disneycruise.vmtm;

import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MbleCoreLoggerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/cruise/disneycruise/vmtm/MbleCoreLoggerImpl;", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "magicBLEEventLogger", "Lcom/disney/cruise/disneycruise/vmtm/MagicBLEEventLogger;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;Lcom/disney/cruise/disneycruise/vmtm/MagicBLEEventLogger;)V", "getCurrentTimestamp", "", "logD", "", InAppMessageBase.MESSAGE, "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MbleCoreLoggerImpl implements MbleCoreLogger {
    private final AppMetricsHelper appMetricsHelper;
    private final MagicBLEEventLogger magicBLEEventLogger;

    @Inject
    public MbleCoreLoggerImpl(AppMetricsHelper appMetricsHelper, MagicBLEEventLogger magicBLEEventLogger) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        Intrinsics.checkNotNullParameter(magicBLEEventLogger, "magicBLEEventLogger");
        this.appMetricsHelper = appMetricsHelper;
        this.magicBLEEventLogger = magicBLEEventLogger;
    }

    private final String getCurrentTimestamp() {
        return String.valueOf(System.currentTimeMillis());
    }

    public void logD(String message) {
        Intrinsics.checkNotNullParameter(message, InAppMessageBase.MESSAGE);
        DLog.d("MBleCore: " + message, new Object[0]);
        MagicBLEConstants magicBLEConstants = MagicBLEConstants.INSTANCE;
        String moduleForMessage = magicBLEConstants.getModuleForMessage(message);
        this.appMetricsHelper.recordCustomEvent("DCL_Mobile_MagicBLE", magicBLEConstants.getEventName(moduleForMessage), MapsKt.mapOf(new Pair[]{TuplesKt.to(InAppMessageBase.MESSAGE, message), TuplesKt.to("module", moduleForMessage), TuplesKt.to("eventTypeName", moduleForMessage), TuplesKt.to("eventTimestamp", getCurrentTimestamp())}));
        if (StringsKt.contains(message, "Tokens Fetched Event Error", true)) {
            this.magicBLEEventLogger.logTokensFetchError(message);
        } else if (StringsKt.contains(message, "Tokens Fetched And Store Event", true)) {
            this.magicBLEEventLogger.logTokensFetchedAndStored();
        } else if (StringsKt.contains(message, "Token List Saved", true)) {
            this.magicBLEEventLogger.logTokenListSaved();
        }
    }
}
