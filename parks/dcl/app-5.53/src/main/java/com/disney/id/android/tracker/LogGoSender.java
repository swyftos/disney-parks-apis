package com.disney.id.android.tracker;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.services.LogGoService;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogGoSender.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/tracker/LogGoSender;", "Lcom/disney/id/android/tracker/Sender;", "<init>", "()V", "Lcom/disney/id/android/tracker/OneIDTrackerEvent;", "event", "Lcom/disney/id/android/tracker/Sender$SenderResponse;", "send", "(Lcom/disney/id/android/tracker/OneIDTrackerEvent;)Lcom/disney/id/android/tracker/Sender$SenderResponse;", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/services/LogGoService;", "logGoService", "Lcom/disney/id/android/services/LogGoService;", "getLogGoService$OneID_release", "()Lcom/disney/id/android/services/LogGoService;", "setLogGoService$OneID_release", "(Lcom/disney/id/android/services/LogGoService;)V", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LogGoSender implements Sender {
    private static final String TAG = LogGoSender.class.getSimpleName();

    @Inject
    public LogGoService logGoService;

    @Inject
    public Logger logger;

    public LogGoSender() {
        OneIDDagger.getComponent().inject(this);
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final LogGoService getLogGoService$OneID_release() {
        LogGoService logGoService = this.logGoService;
        if (logGoService != null) {
            return logGoService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logGoService");
        return null;
    }

    @Override // com.disney.id.android.tracker.Sender
    public Sender.SenderResponse send(OneIDTrackerEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getCurrentStateParam$OneID_release().isEmpty()) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.e$default(logger$OneID_release, str, "Provided event has no parameters", null, 4, null);
            return Sender.SenderResponse.FAILURE_PERMANENT;
        }
        event.getCurrentStateParam$OneID_release().put("appid", "DTCI-ONEID-UI");
        try {
            getLogGoService$OneID_release().sendEvent(event.getCurrentStateParam$OneID_release()).execute();
            Logger logger$OneID_release2 = getLogger$OneID_release();
            String str2 = TAG;
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release2, str2, "Event sent // " + ((Object) event.getCurrentStateParam$OneID_release().get("action_name")), null, 4, null);
            return Sender.SenderResponse.SUCCESS;
        } catch (IOException e) {
            Logger logger$OneID_release3 = getLogger$OneID_release();
            String str3 = TAG;
            Intrinsics.checkNotNullExpressionValue(str3, "TAG");
            logger$OneID_release3.e(str3, "Event send failed // " + ((Object) event.getCurrentStateParam$OneID_release().get("action_name")), e);
            return Sender.SenderResponse.FAILURE;
        }
    }
}
