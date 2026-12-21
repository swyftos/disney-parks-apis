package com.go.disney.disneycruise.analytics;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.Maps;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppMetricsBuilder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u00020\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/analytics/AppMetricsBuilder;", "", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "", "", "eventAttribute", "addToBreadcrumb", "(Ljava/util/Map$Entry;)Lcom/go/disney/disneycruise/analytics/AppMetricsBuilder;", "attributeKey", "attributeValue", "(Ljava/lang/String;Ljava/lang/String;)Lcom/go/disney/disneycruise/analytics/AppMetricsBuilder;", OnBoardMetricsAnalyticsConstants.ACTION, "setBreadcrumbAction", "(Ljava/lang/String;)Lcom/go/disney/disneycruise/analytics/AppMetricsBuilder;", "state", "setBreadcrumbState", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "sendBreadcrumb", "(Ljava/lang/String;)V", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "getAppMetricsHelper", "()Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "", "eventAttributes", "Ljava/util/Map;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AppMetricsBuilder {
    private final AppMetricsHelper appMetricsHelper;
    private final Map<String, Object> eventAttributes;

    public AppMetricsBuilder(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
        this.eventAttributes = Maps.newHashMap();
    }

    public final AppMetricsBuilder addToBreadcrumb(Map.Entry<String, String> eventAttribute) {
        Intrinsics.checkNotNullParameter(eventAttribute, "eventAttribute");
        this.eventAttributes.put(eventAttribute.getKey(), eventAttribute.getValue());
        return this;
    }

    public final AppMetricsBuilder addToBreadcrumb(String attributeKey, String attributeValue) {
        Intrinsics.checkNotNullParameter(attributeKey, "attributeKey");
        Intrinsics.checkNotNullParameter(attributeValue, "attributeValue");
        this.eventAttributes.put(attributeKey, attributeValue);
        return this;
    }

    public final AppMetricsBuilder setBreadcrumbAction(String action) {
        Intrinsics.checkNotNullParameter(action, OnBoardMetricsAnalyticsConstants.ACTION);
        addToBreadcrumb(OnBoardMetricsAnalyticsConstants.ACTION, action);
        return this;
    }

    public final AppMetricsBuilder setBreadcrumbState(String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        addToBreadcrumb("state", state);
        return this;
    }

    public final void sendBreadcrumb(String name) {
        Intrinsics.checkNotNullParameter(name, AppMeasurementSdk.ConditionalUserProperty.NAME);
        Preconditions.checkArgument(!Strings.isNullOrEmpty(name), "name parameter for crumb cannot be null or empty.", new Object[0]);
        if (this.appMetricsHelper.isStarted()) {
            this.appMetricsHelper.recordBreadcrumb(name, this.eventAttributes);
        }
        this.eventAttributes.clear();
    }
}
