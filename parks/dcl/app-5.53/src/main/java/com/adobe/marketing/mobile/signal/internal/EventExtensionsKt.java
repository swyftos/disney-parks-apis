package com.adobe.marketing.mobile.signal.internal;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u0004H\u0002\u001a\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u0002*\u00020\u0004H\u0002\u001a\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u0002*\u00020\u0004H\u0002\u001a\f\u0010\u0007\u001a\u00020\u0002*\u00020\u0004H\u0000\u001a\u001a\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u0004H\u0002\u001a\f\u0010\t\u001a\u00020\n*\u00020\u0004H\u0000\u001a\f\u0010\u000b\u001a\u00020\n*\u00020\u0004H\u0000\u001a\f\u0010\f\u001a\u00020\n*\u00020\u0004H\u0000\u001a\u000e\u0010\r\u001a\u0004\u0018\u00010\u0002*\u00020\u0004H\u0000\u001a\u000e\u0010\u000e\u001a\u0004\u0018\u00010\u0002*\u00020\u0004H\u0000\u001a\f\u0010\u000f\u001a\u00020\u0010*\u00020\u0004H\u0000\u001a\u000e\u0010\u0011\u001a\u0004\u0018\u00010\u0002*\u00020\u0004H\u0000¨\u0006\u0012"}, d2 = {"consequence", "", "", "", "Lcom/adobe/marketing/mobile/Event;", "consequenceId", "consequenceType", "contentType", "details", "isCollectPii", "", "isOpenUrl", "isPostback", "templateBody", "templateUrl", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "", "urlToOpen", "signal_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class EventExtensionsKt {
    public static final /* synthetic */ boolean isPostback(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return Intrinsics.areEqual(consequenceType(event), SignalConstants.EventDataKeys.Signal.RULES_RESPONSE_CONSEQUENCE_TYPE_POSTBACKS);
    }

    public static final /* synthetic */ boolean isOpenUrl(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return Intrinsics.areEqual(consequenceType(event), "url");
    }

    public static final /* synthetic */ boolean isCollectPii(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return Intrinsics.areEqual(consequenceType(event), SignalConstants.EventDataKeys.Signal.RULES_RESPONSE_CONSEQUENCE_TYPE_PII);
    }

    public static final /* synthetic */ String contentType(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        String strOptString = DataReader.optString(details(event), SignalConstants.EventDataKeys.RuleEngine.CONTENT_TYPE, "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(\n        this.…NT_TYPE,\n        \"\"\n    )");
        return strOptString;
    }

    public static final /* synthetic */ String templateUrl(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return DataReader.optString(details(event), SignalConstants.EventDataKeys.RuleEngine.TEMPLATE_URL, (String) null);
    }

    public static final /* synthetic */ String templateBody(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return DataReader.optString(details(event), SignalConstants.EventDataKeys.RuleEngine.TEMPLATE_BODY, (String) null);
    }

    public static final /* synthetic */ String urlToOpen(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return DataReader.optString(details(event), "url", (String) null);
    }

    public static final /* synthetic */ int timeout(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return DataReader.optInt(details(event), SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, 0);
    }

    private static final Map<String, Object> consequence(Event event) {
        if (event.getEventData() == null) {
            return null;
        }
        return DataReader.optTypedMap(Object.class, event.getEventData(), "triggeredconsequence", (Map) null);
    }

    private static final String consequenceId(Event event) {
        return DataReader.optString(consequence(event), "id", (String) null);
    }

    private static final Map<String, Object> details(Event event) {
        return DataReader.optTypedMap(Object.class, consequence(event), "detail", (Map) null);
    }

    private static final String consequenceType(Event event) {
        return DataReader.optString(consequence(event), "type", (String) null);
    }
}
