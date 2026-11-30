package com.adobe.marketing.mobile.campaign;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.internal.util.StringEncoder;
import com.adobe.marketing.mobile.services.DataEntity;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkingConstants;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.TimeUtils;
import java.io.File;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class Utils {
    private Utils() {
    }

    static CampaignHit campaignHitFromDataEntity(DataEntity dataEntity) {
        try {
            JSONObject jSONObject = new JSONObject(dataEntity.getData());
            return new CampaignHit(jSONObject.getString("url"), jSONObject.getString(AssuranceConstants.AssuranceEventKeys.PAYLOAD), jSONObject.getInt("timeout"));
        } catch (JSONException e) {
            Log.warning("Campaign", "campaignHitFromDataEntity", "JSON exception occurred converting data entity to campaign hit: %s", e.getMessage());
            return null;
        }
    }

    static void clearCachedAssetsNotInList(File file, List<String> list) {
        File[] fileArrListFiles = file.listFiles();
        if (file.isDirectory() && fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                clearCachedAssetsNotInList(file2, list);
            }
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!file.getName().equals(StringEncoder.sha2hash(it.next())) && file.exists()) {
                file.delete();
            }
        }
    }

    static void cleanDirectory(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (file.isDirectory() && fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                cleanDirectory(file2);
            }
        }
        file.delete();
    }

    static HashMap<String, String> extractMetadataFromResponse(HttpConnecting httpConnecting) {
        String strValueOf;
        HashMap<String, String> map = new HashMap<>();
        Date rFC2822Date = TimeUtils.parseRFC2822Date(httpConnecting.getResponsePropertyValue("Last-Modified"), TimeZone.getTimeZone("GMT"), Locale.US);
        if (rFC2822Date == null) {
            strValueOf = String.valueOf(new Date(0L).getTime());
        } else {
            strValueOf = String.valueOf(rFC2822Date.getTime());
        }
        map.put("Last-Modified", strValueOf);
        String responsePropertyValue = httpConnecting.getResponsePropertyValue(NetworkingConstants.Headers.ETAG);
        if (responsePropertyValue == null) {
            responsePropertyValue = "";
        }
        map.put(NetworkingConstants.Headers.ETAG, responsePropertyValue);
        return map;
    }

    static Map<String, String> extractHeadersFromCache(CacheResult cacheResult) {
        HashMap map = new HashMap();
        if (cacheResult == null) {
            return map;
        }
        Map<String, String> metadata = cacheResult.getMetadata();
        String str = metadata == null ? "" : metadata.get(NetworkingConstants.Headers.ETAG);
        map.put("If-None-Match", str != null ? str : "");
        String str2 = metadata == null ? null : metadata.get("Last-Modified");
        long j = 0;
        if (str2 != null) {
            try {
                j = Long.parseLong(str2);
            } catch (NumberFormatException unused) {
            }
        }
        map.put("If-Modified-Since", TimeUtils.getRFC2822Date(j, TimeZone.getTimeZone("GMT"), Locale.US));
        return map;
    }

    static Map<String, String> extractQueryParameters(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str2 : str.split("&")) {
            if (!StringUtils.isNullOrEmpty(str2)) {
                String[] strArrSplit = str2.split("=", 2);
                if (strArrSplit.length == 2 && !strArrSplit[0].isEmpty() && !strArrSplit[1].isEmpty()) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return map;
    }

    static boolean isInAppMessageEvent(Event event) {
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, event.getEventData(), "triggeredconsequence", null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            return false;
        }
        return "iam".equals(mapOptTypedMap.get("type"));
    }
}
