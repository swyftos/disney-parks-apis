package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.common;

import com.disney.wdpro.analytics.CrashHelper;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmptyCrashHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/EmptyCrashHelper;", "Lcom/disney/wdpro/analytics/CrashHelper;", "<init>", "()V", "", "exception", "", "logHandledException", "(Ljava/lang/Throwable;)V", "", "crumb", "sendBreadcrumb", "(Ljava/lang/String;)V", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "eventName", "", "", "eventAttributes", "", "recordCustomEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Z", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmptyCrashHelper implements CrashHelper {
    @Override // com.disney.wdpro.analytics.CrashHelper
    @Deprecated(message = "Deprecated in Java")
    public void logHandledException(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
    }

    @Override // com.disney.wdpro.analytics.CrashHelper, com.disney.wdpro.dlog.AndroidRecordEventHelper
    public boolean recordCustomEvent(String eventType, String eventName, Map<String, ? extends Object> eventAttributes) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventAttributes, "eventAttributes");
        return false;
    }

    @Override // com.disney.wdpro.analytics.CrashHelper
    public void sendBreadcrumb(String crumb) {
        Intrinsics.checkNotNullParameter(crumb, "crumb");
    }

    @Inject
    public EmptyCrashHelper() {
    }
}
