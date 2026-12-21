package com.go.disney.disneycruise.analytics;

import android.content.Context;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppMetricsHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J,\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0010H&J\b\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\fH&J\u0014\u0010\u0015\u001a\u00020\u00032\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018H&J(\u0010\u0015\u001a\u00020\u00032\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0010H&J\b\u0010\u001a\u001a\u00020\fH&J$\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\b2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0010H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001dÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "", "initAgent", "", "context", "Landroid/content/Context;", "setCustomAttribute", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "value", "removeCustomAttribute", "recordCustomEvent", "", "eventType", "eventName", "attrs", "", "newAnalytics", "Lcom/go/disney/disneycruise/analytics/AppMetricsBuilder;", "setLowPowerModeState", "lowPowerMode", "recordHandledException", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "attributes", "isStarted", "recordBreadcrumb", "breadcrumbName", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface AppMetricsHelper {
    void initAgent(Context context);

    boolean isStarted();

    AppMetricsBuilder newAnalytics();

    boolean recordBreadcrumb(String breadcrumbName, Map<String, ? extends Object> attributes);

    boolean recordCustomEvent(String eventType, String eventName, Map<String, ? extends Object> attrs);

    void recordHandledException(Exception e);

    void recordHandledException(Exception e, Map<String, ? extends Object> attributes);

    void removeCustomAttribute(String name);

    void setCustomAttribute(String name, String value);

    void setLowPowerModeState(boolean lowPowerMode);
}
