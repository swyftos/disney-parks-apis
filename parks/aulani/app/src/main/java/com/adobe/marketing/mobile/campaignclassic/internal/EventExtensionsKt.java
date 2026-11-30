package com.adobe.marketing.mobile.campaignclassic.internal;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EventExtensions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\"$\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u0002*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u001a\u0010\n\u001a\u0004\u0018\u00010\u0002*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t\"\u0018\u0010\f\u001a\u00020\r*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000e\"\u0018\u0010\u000f\u001a\u00020\r*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000e\"\u0018\u0010\u0010\u001a\u00020\r*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000e\"\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u0002*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\t\"\u0018\u0010\u0013\u001a\u00020\r*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000e\"&\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0006\"\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u0002*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, d2 = {"additionalParameters", "", "", "", "Lcom/adobe/marketing/mobile/Event;", "getAdditionalParameters", "(Lcom/adobe/marketing/mobile/Event;)Ljava/util/Map;", "deliveryId", "getDeliveryId", "(Lcom/adobe/marketing/mobile/Event;)Ljava/lang/String;", "deviceToken", "getDeviceToken", "isRegisterEvent", "", "(Lcom/adobe/marketing/mobile/Event;)Z", "isTrackClickEvent", "isTrackReceiveEvent", MessagingConstants.Push.TrackingKeys.MESSAGE_ID, "getMessageId", "registrationStatus", "getRegistrationStatus", "trackingInfo", "getTrackingInfo", "userKey", "getUserKey", "campaignclassic_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class EventExtensionsKt {
    public static final boolean isRegisterEvent(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return DataReader.optBoolean(event.getEventData(), "registerdevice", false);
    }

    public static final boolean isTrackClickEvent(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return DataReader.optBoolean(event.getEventData(), "trackclick", false);
    }

    public static final boolean isTrackReceiveEvent(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return DataReader.optBoolean(event.getEventData(), "trackreceive", false);
    }

    public static final String getMessageId(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        String strOptString = DataReader.optString(getTrackingInfo(event), "_mId", "");
        String str = strOptString;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return strOptString;
    }

    public static final String getDeliveryId(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        String strOptString = DataReader.optString(getTrackingInfo(event), "_dId", "");
        String str = strOptString;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return strOptString;
    }

    public static final String getDeviceToken(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        String strOptString = DataReader.optString(event.getEventData(), "devicetoken", null);
        String str = strOptString;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return strOptString;
    }

    public static final String getUserKey(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        String strOptString = DataReader.optString(event.getEventData(), "userkey", null);
        String str = strOptString;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return strOptString;
    }

    public static final Map<String, Object> getAdditionalParameters(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        Map<String, Object> mapOptTypedMap = DataReader.optTypedMap(Object.class, event.getEventData(), "additionalparameters", null);
        if (mapOptTypedMap == null || mapOptTypedMap.isEmpty()) {
            return MapsKt.emptyMap();
        }
        Intrinsics.checkNotNullExpressionValue(mapOptTypedMap, "{\n            additionalParameters\n        }");
        return mapOptTypedMap;
    }

    private static final Map<String, String> getTrackingInfo(Event event) {
        return DataReader.optStringMap(event.getEventData(), "trackinfo", null);
    }

    public static final boolean getRegistrationStatus(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return DataReader.optBoolean(event.getEventData(), "registrationstatus", false);
    }
}
