package com.go.disney.disneycruise.athome.profile;

import com.disney.wdpro.analytics.CrashHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclCrashHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J(\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016J\u0012\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001c\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u0015\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0017H\u0017J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J,\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/athome/profile/DclCrashHelper;", "Lcom/disney/wdpro/analytics/CrashHelper;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "init", "", "recordBreadcrumb", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "attributes", "", "", "recordHandledException", "exception", "Ljava/lang/Exception;", "setAttribute", "key", "value", "removeAttribute", "logHandledException", "", "sendBreadcrumb", "crumb", "recordCustomEvent", "eventType", "eventName", "eventAttributes", "", "shutDown", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DclCrashHelper implements CrashHelper {
    public static final int $stable = 8;
    private final AppMetricsHelper appMetricsHelper;

    public /* bridge */ /* synthetic */ String getCurrentSessionId() {
        return super.getCurrentSessionId();
    }

    public void init() {
    }

    @Deprecated(message = "Deprecated in Java")
    public void logHandledException(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
    }

    public void sendBreadcrumb(String crumb) {
        Intrinsics.checkNotNullParameter(crumb, "crumb");
    }

    public /* bridge */ /* synthetic */ void sendBreadcrumb(String str, boolean z) {
        super.sendBreadcrumb(str, z);
    }

    public void shutDown() {
    }

    public /* bridge */ /* synthetic */ void trackTimedActionEnd(String str) {
        super.trackTimedActionEnd(str);
    }

    public /* bridge */ /* synthetic */ void trackTimedActionEnd(String str, String str2) {
        super.trackTimedActionEnd(str, str2);
    }

    public /* bridge */ /* synthetic */ void trackTimedActionStart(String str, Map map) {
        super.trackTimedActionStart(str, map);
    }

    public /* bridge */ /* synthetic */ void trackTimedActionUpdate(String str, Map map) {
        super.trackTimedActionUpdate(str, map);
    }

    public /* bridge */ /* synthetic */ void trackTimedActionsFlagAsBackgrounded() {
        super.trackTimedActionsFlagAsBackgrounded();
    }

    @Inject
    public DclCrashHelper(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
    }

    public boolean recordBreadcrumb(String name, Map<String, Object> attributes) {
        if (name == null || attributes == null) {
            return false;
        }
        return this.appMetricsHelper.recordBreadcrumb(name, attributes);
    }

    public void recordHandledException(Exception exception) {
        if (exception != null) {
            this.appMetricsHelper.recordHandledException(exception);
        }
    }

    public void setAttribute(String key, String value) {
        if (key == null || value == null) {
            return;
        }
        this.appMetricsHelper.setCustomAttribute(key, value);
    }

    public void removeAttribute(String key) {
        if (key != null) {
            this.appMetricsHelper.removeCustomAttribute(key);
        }
    }

    public boolean recordCustomEvent(String eventType, String eventName, Map<String, ? extends Object> eventAttributes) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventAttributes, "eventAttributes");
        return this.appMetricsHelper.recordCustomEvent(eventType, eventName, eventAttributes);
    }
}
