package com.go.disney.disneycruise.braze;

import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BrazeNewRelicAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JM\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\fj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001`\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0013¢\u0006\u0004\b!\u0010 J\u0015\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\u0017J\u0015\u0010%\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\u0017J\u0015\u0010&\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'¨\u0006("}, d2 = {"Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;", "", "Lcom/go/disney/disneycruise/analytics/NewRelicAnalyticsHelper;", "newRelicAnalyticsHelper", "<init>", "(Lcom/go/disney/disneycruise/analytics/NewRelicAnalyticsHelper;)V", "", "attributeName", "attributeValue", "userId", "", "setResult", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "createSetUserAttributeEventAttrs", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Z)Ljava/util/HashMap;", "eventName", "", "attrs", "", "trackBrazeSetupEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "trackChangeUserEvent", "(Ljava/lang/String;)V", "enabled", "trackSetUserAttributeEnabled", "(Ljava/lang/String;ZLjava/lang/String;Z)V", "code", "errorInfo", "trackRequestUMFailed", "(Ljava/lang/String;Ljava/lang/String;)V", "trackMissingRequireAttributes", "()V", "trackVideoJsonFormatError", "url", "trackInvalidURL", "type", "trackInvalidNotificationType", "trackInvalidExperienceType", "Lcom/go/disney/disneycruise/analytics/NewRelicAnalyticsHelper;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nBrazeNewRelicAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrazeNewRelicAnalytics.kt\ncom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"})
public final class BrazeNewRelicAnalytics {
    private final NewRelicAnalyticsHelper newRelicAnalyticsHelper;

    @Inject
    public BrazeNewRelicAnalytics(NewRelicAnalyticsHelper newRelicAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(newRelicAnalyticsHelper, "newRelicAnalyticsHelper");
        this.newRelicAnalyticsHelper = newRelicAnalyticsHelper;
    }

    public final void trackChangeUserEvent(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        HashMap map = new HashMap();
        map.put("userId", userId);
        trackBrazeSetupEvent("changeUserEvent", map);
    }

    public final void trackSetUserAttributeEnabled(String attributeName, boolean enabled, String userId, boolean setResult) {
        Intrinsics.checkNotNullParameter(attributeName, "attributeName");
        trackBrazeSetupEvent("setBrazeCustomUserAttributeEnabled", createSetUserAttributeEventAttrs(attributeName, Boolean.valueOf(enabled), userId, setResult));
    }

    private final HashMap<String, Object> createSetUserAttributeEventAttrs(String attributeName, Object attributeValue, String userId, boolean setResult) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("brazeAttribute", attributeName);
        map.put("brazeAttributeValue", attributeValue);
        map.put("setCustomUserAttributesResult", Boolean.valueOf(setResult));
        String str = "N/A";
        if (userId != null) {
            if (userId.length() == 0) {
                userId = "N/A";
            }
            str = userId;
        }
        map.put("userId", str);
        return map;
    }

    private final void trackBrazeSetupEvent(String eventName, Map<String, ? extends Object> attrs) {
        this.newRelicAnalyticsHelper.recordCustomEvent("BrazeSetupEvent", eventName, attrs);
    }

    public final void trackRequestUMFailed(String code, String errorInfo) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        HashMap map = new HashMap();
        map.put("typeValue", "unified.messaging");
        map.put("code", code);
        map.put("errorInfo", errorInfo);
        this.newRelicAnalyticsHelper.recordCustomEvent("requestEvent", "response.error", map);
    }

    public final void trackMissingRequireAttributes() {
        HashMap map = new HashMap();
        map.put("typeValue", "Video");
        this.newRelicAnalyticsHelper.recordCustomEvent("notificationEvent", "missing.required.attributes", map);
    }

    public final void trackVideoJsonFormatError() {
        HashMap map = new HashMap();
        map.put("typeValue", "Video");
        this.newRelicAnalyticsHelper.recordCustomEvent("notificationEvent", "json.format.error", map);
    }

    public final void trackInvalidURL(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HashMap map = new HashMap();
        map.put("errorInfo", url);
        this.newRelicAnalyticsHelper.recordCustomEvent("deepLinkEvent", "invalid.url", map);
    }

    public final void trackInvalidNotificationType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put("errorInfo", type);
        this.newRelicAnalyticsHelper.recordCustomEvent("notificationEvent", "invalid.type", map);
    }

    public final void trackInvalidExperienceType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put("errorInfo", type);
        this.newRelicAnalyticsHelper.recordCustomEvent("notificationEvent", "invalid.experienceType", map);
    }
}
