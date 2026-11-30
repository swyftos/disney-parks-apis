package com.adobe.marketing.mobile;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class MobileServicesRulesResponseContentListener extends ExtensionListener {
    private static final String CONSEQUENCE_TRIGGERED = "triggeredconsequence";
    private static final String RULES_CONSEQUENCE_TYPE_TRACK = "an";
    private static final String RULES_RESPONSE_CONSEQUENCE_KEY_DETAIL = "detail";
    private static final String RULES_RESPONSE_CONSEQUENCE_KEY_TYPE = "type";

    protected MobileServicesRulesResponseContentListener(ExtensionApi extensionApi, String str, String str2) {
        super(extensionApi, str, str2);
    }

    public void hear(Event event) {
        Map mapOptVariantMap;
        EventData data = event.getData();
        if (data == null || data.size() == 0 || (mapOptVariantMap = data.optVariantMap("triggeredconsequence", (Map) null)) == null || mapOptVariantMap.isEmpty()) {
            return;
        }
        String strOptString = Variant.optVariantFromMap(mapOptVariantMap, "type").optString((String) null);
        if (StringUtils.isNullOrEmpty(strOptString) || !"an".equals(strOptString) || mapOptVariantMap.get("detail") == null) {
            return;
        }
        getParentExtension().handleAnalyticsEvent(new Event.Builder("Rule Analytics Request", EventType.GENERIC_TRACK, EventSource.REQUEST_CONTENT).setData(new EventData(((Variant) mapOptVariantMap.get("detail")).optVariantMap(new HashMap()))).build());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MobileServicesExtension getParentExtension() {
        return (MobileServicesExtension) super.getParentExtension();
    }
}
