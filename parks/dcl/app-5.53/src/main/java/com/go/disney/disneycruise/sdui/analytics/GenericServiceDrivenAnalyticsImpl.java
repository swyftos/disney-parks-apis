package com.go.disney.disneycruise.sdui.analytics;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GenericServiceDrivenAnalyticsImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J(\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eH\u0002J(\u0010\u000f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/sdui/analytics/GenericServiceDrivenAnalyticsImpl;", "Lcom/go/disney/disneycruise/sdui/analytics/GenericServiceDrivenAnalytics;", "analyticsHelper", "Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;)V", "trackAnalytics", "", "template", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "trackState", "value", "", "data", "", "trackAction", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nGenericServiceDrivenAnalyticsImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericServiceDrivenAnalyticsImpl.kt\ncom/go/disney/disneycruise/sdui/analytics/GenericServiceDrivenAnalyticsImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
public final class GenericServiceDrivenAnalyticsImpl implements GenericServiceDrivenAnalytics {
    private final AdobeAnalyticsHelper analyticsHelper;

    public GenericServiceDrivenAnalyticsImpl(AdobeAnalyticsHelper adobeAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(adobeAnalyticsHelper, "analyticsHelper");
        this.analyticsHelper = adobeAnalyticsHelper;
    }

    @Override // com.go.disney.disneycruise.sdui.analytics.GenericServiceDrivenAnalytics
    public void trackAnalytics(Template415 template) {
        Intrinsics.checkNotNullParameter(template, "template");
        String type = template.getType();
        if (Intrinsics.areEqual(type, "trackState")) {
            trackState(template.getValue(), template.getData());
        } else if (Intrinsics.areEqual(type, "trackAction")) {
            trackAction(template.getValue(), template.getData());
        }
    }

    private final void trackState(String value, Map<String, String> data) {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.analyticsHelper.newAnalytics();
        if (data != null) {
            analyticsBuilderNewAnalytics.addContextData(data);
        }
        if (value != null) {
            analyticsBuilderNewAnalytics.trackState(value);
        }
    }

    private final void trackAction(String value, Map<String, String> data) {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.analyticsHelper.newAnalytics();
        if (data != null) {
            analyticsBuilderNewAnalytics.addContextData(data);
        }
        if (value != null) {
            analyticsBuilderNewAnalytics.trackAction(value);
        }
    }
}
