package com.go.disney.disneycruise.di.video;

import com.disney.wdpro.analytics.CrashHelper;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: EmptyCrashHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/di/video/EmptyCrashHelper;", "Lcom/disney/wdpro/analytics/CrashHelper;", "<init>", "()V", "", "exception", "", "logHandledException", "(Ljava/lang/Throwable;)V", "", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "eventName", "", "", "eventAttributes", "", "recordCustomEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Z", "crumb", "sendBreadcrumb", "(Ljava/lang/String;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmptyCrashHelper implements CrashHelper {
    @Override // com.disney.wdpro.analytics.CrashHelper
    public void logHandledException(Throwable exception) {
    }

    @Override // com.disney.wdpro.analytics.CrashHelper, com.disney.wdpro.dlog.AndroidRecordEventHelper
    public boolean recordCustomEvent(String eventType, String eventName, Map<String, Object> eventAttributes) {
        return true;
    }

    @Override // com.disney.wdpro.analytics.CrashHelper
    public void sendBreadcrumb(String crumb) {
    }
}
