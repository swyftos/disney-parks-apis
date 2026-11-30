package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class ImplementationDetails {
    ImplementationDetails() {
    }

    static Map<String, Object> fromEventHubState(Map<String, Object> map) {
        if (MapUtils.isNullOrEmpty(map)) {
            return null;
        }
        String coreVersion = getCoreVersion(map);
        String wrapperName = getWrapperName(getWrapperType(map));
        HashMap map2 = new HashMap();
        map2.put(AssuranceConstants.DataStoreKeys.ENVIRONMENT, "app");
        map2.put("version", coreVersion + "+3.0.2");
        map2.put("name", "https://ns.adobe.com/experience/mobilesdk/android" + (StringUtils.isNullOrEmpty(wrapperName) ? "" : "/" + wrapperName));
        return new HashMap<String, Object>(map2) { // from class: com.adobe.marketing.mobile.ImplementationDetails.1
            final /* synthetic */ Map val$implementationDetails;

            {
                this.val$implementationDetails = map2;
                put("implementationDetails", map2);
            }
        };
    }

    private static String getCoreVersion(Map<String, Object> map) {
        if (map == null) {
            return AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN;
        }
        String strOptString = DataReader.optString(map, "version", null);
        return StringUtils.isNullOrEmpty(strOptString) ? AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN : strOptString;
    }

    private static String getWrapperType(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        if (!map.containsKey(EventHubConstants.EventDataKeys.WRAPPER)) {
            return WrapperType.NONE.getWrapperTag();
        }
        return DataReader.optString(DataReader.optTypedMap(Object.class, map, EventHubConstants.EventDataKeys.WRAPPER, null), "type", null);
    }

    private static String getWrapperName(String str) {
        if (WrapperType.NONE.getWrapperTag().equals(str)) {
            return "";
        }
        WrapperType wrapperTypeFromString = WrapperType.fromString(str);
        if (wrapperTypeFromString == WrapperType.CORDOVA) {
            return "cordova";
        }
        if (wrapperTypeFromString == WrapperType.FLUTTER) {
            return "flutter";
        }
        if (wrapperTypeFromString == WrapperType.REACT_NATIVE) {
            return "reactnative";
        }
        if (wrapperTypeFromString == WrapperType.UNITY) {
            return "unity";
        }
        if (wrapperTypeFromString == WrapperType.XAMARIN) {
            return "xamarin";
        }
        return AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN;
    }
}
