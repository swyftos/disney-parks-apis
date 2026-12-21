package com.go.disney.disneycruise.analytics;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.NewRelic;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewRelicAnalyticsHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J,\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00150\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0010H\u0016J\u0014\u0010\u001a\u001a\u00020\u00072\n\u0010\u001b\u001a\u00060\u001cj\u0002`\u001dH\u0016J(\u0010\u001a\u001a\u00020\u00072\n\u0010\u001b\u001a\u00060\u001cj\u0002`\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00150\u0014H\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0016J$\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\f2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00150\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/go/disney/disneycruise/analytics/NewRelicAnalyticsHelper;", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "<init>", "(Lcom/disney/wdpro/commons/ParkAppConfiguration;)V", "initAgent", "", "context", "Landroid/content/Context;", "setCustomAttribute", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "value", "removeCustomAttribute", "recordCustomEvent", "", "eventType", "eventName", "attrs", "", "", "newAnalytics", "Lcom/go/disney/disneycruise/analytics/AppMetricsBuilder;", "setLowPowerModeState", "lowPowerMode", "recordHandledException", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "attributes", "isStarted", "recordBreadcrumb", "breadcrumbName", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class NewRelicAnalyticsHelper implements AppMetricsHelper {
    private final ParkAppConfiguration appConfiguration;
    public static final int $stable = 8;

    @Inject
    public NewRelicAnalyticsHelper(ParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "appConfiguration");
        this.appConfiguration = parkAppConfiguration;
    }

    @Override // com.go.disney.disneycruise.analytics.AppMetricsHelper
    public void initAgent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.appConfiguration.isRelease() ? "AA72001f9842e7b3289b0ee6c9461a65444885f227" : "AAaf529d653612515aecbbb4fa87ccf567a3841696";
        NewRelic.enableFeature(FeatureFlag.DefaultInteractions);
        NewRelic.enableFeature(FeatureFlag.CrashReporting);
        NewRelic.withApplicationToken(str).withApplicationVersion(this.appConfiguration.getAppVersionName()).start(context);
        NewRelic.setMaxEventBufferTime(60);
        String appBuildInfo = this.appConfiguration.getAppBuildInfo();
        Intrinsics.checkNotNullExpressionValue(appBuildInfo, "getAppBuildInfo(...)");
        setCustomAttribute("buildVariant", appBuildInfo);
        setCustomAttribute("buildNumber", "7");
    }

    @Override // com.go.disney.disneycruise.analytics.AppMetricsHelper
    public void setCustomAttribute(String name, String value) {
        Intrinsics.checkNotNullParameter(name, AppMeasurementSdk.ConditionalUserProperty.NAME);
        Intrinsics.checkNotNullParameter(value, "value");
        NewRelic.setAttribute(name, value);
    }

    @Override // com.go.disney.disneycruise.analytics.AppMetricsHelper
    public void removeCustomAttribute(String name) {
        Intrinsics.checkNotNullParameter(name, AppMeasurementSdk.ConditionalUserProperty.NAME);
        NewRelic.removeAttribute(name);
    }

    @Override // com.go.disney.disneycruise.analytics.AppMetricsHelper
    public boolean recordCustomEvent(String eventType, String eventName, Map<String, ? extends Object> attrs) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        return NewRelic.recordCustomEvent(eventType, eventName, attrs);
    }

    @Override // com.go.disney.disneycruise.analytics.AppMetricsHelper
    public AppMetricsBuilder newAnalytics() {
        return new AppMetricsBuilder(this);
    }

    @Override // com.go.disney.disneycruise.analytics.AppMetricsHelper
    public void setLowPowerModeState(boolean lowPowerMode) {
        setCustomAttribute("lowPowerMode", String.valueOf(lowPowerMode));
    }

    @Override // com.go.disney.disneycruise.analytics.AppMetricsHelper
    public void recordHandledException(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        NewRelic.recordHandledException(e);
    }

    @Override // com.go.disney.disneycruise.analytics.AppMetricsHelper
    public void recordHandledException(Exception e, Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        NewRelic.recordHandledException(e, attributes);
    }

    @Override // com.go.disney.disneycruise.analytics.AppMetricsHelper
    public boolean isStarted() {
        return NewRelic.isStarted();
    }

    @Override // com.go.disney.disneycruise.analytics.AppMetricsHelper
    public boolean recordBreadcrumb(String breadcrumbName, Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(breadcrumbName, "breadcrumbName");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        return NewRelic.recordBreadcrumb(breadcrumbName, attributes);
    }
}
