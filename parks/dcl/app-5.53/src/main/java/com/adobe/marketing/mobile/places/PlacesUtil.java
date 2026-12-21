package com.adobe.marketing.mobile.places;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class PlacesUtil {
    private static final String CLASS_NAME = "PlacesUtil";
    private static final double MAX_LAT = 90.0d;
    private static final double MAX_LON = 180.0d;
    private static final double MIN_LAT = -90.0d;
    private static final double MIN_LON = -180.0d;

    public static boolean isValidLat(double d) {
        return d >= MIN_LAT && d <= MAX_LAT;
    }

    public static boolean isValidLon(double d) {
        return d >= MIN_LON && d <= MAX_LON;
    }

    static List<Map<String, Object>> convertPOIListToMap(List<PlacesPOI> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<PlacesPOI> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toMap());
        }
        return arrayList;
    }

    public static List<PlacesPOI> convertMapToPOIList(List<Map> list) {
        ArrayList arrayList = new ArrayList();
        for (Map map : list) {
            PlacesPOI placesPOI = new PlacesPOI(DataReader.optString(map, AnalyticsConstants.EventDataKeys.Places.REGION_ID, (String) null), DataReader.optString(map, AnalyticsConstants.EventDataKeys.Places.REGION_NAME, (String) null), DataReader.optDouble(map, "latitude", 0.0d), DataReader.optDouble(map, "longitude", 0.0d), DataReader.optInt(map, "radius", 0), DataReader.optString(map, "libraryid", (String) null), DataReader.optInt(map, "weight", 0), DataReader.optStringMap(map, "regionmetadata", (Map) null));
            placesPOI.setUserIsWithin(DataReader.optBoolean(map, "useriswithin", false));
            arrayList.add(placesPOI);
        }
        return arrayList;
    }

    static Map<String, String> convertPOIMetadataToStringMap(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                if ((obj instanceof JSONObject) || (obj instanceof JSONArray)) {
                    Log.warning("Places", CLASS_NAME, String.format("Ignoring POI metadata with key: %s which contains invalid datatype.", next), new Object[0]);
                } else {
                    map.put(next, obj.toString());
                }
            } catch (Exception e) {
                Log.warning("Places", CLASS_NAME, "The value of [%s] is not supported: %s", next, e);
            }
        }
        return map;
    }
}
