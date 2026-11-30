package com.venuenext.vnlocationservice.venues;

import com.venuenext.vncoredata.utils.Utils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class Persona {
    private String defaultVenueName;
    private String name;
    private Map<String, List<String>> productServices;

    public Persona(String str, String str2, Map<String, List<String>> map) {
        this.name = str;
        this.productServices = map;
        this.defaultVenueName = str2;
    }

    private static Map<String, List<String>> constructProductServices(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("product_types");
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            String strOptString = jSONObjectOptJSONObject.optString("product_name");
            List arrayList = (List) map.get(strOptString);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("service_types");
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                arrayList.add(jSONArrayOptJSONArray2.optJSONObject(i2).optString("service_name"));
            }
            map.put(strOptString, arrayList);
        }
        return map;
    }

    public static Persona create(String str, String str2, JSONObject jSONObject) {
        return new Persona(str, str2, constructProductServices(jSONObject));
    }

    public String getAnalyticsName() {
        if (Utils.Str.EMPTY_STRING.equals(this.name)) {
            return null;
        }
        return this.name;
    }

    public String getDefaultVenueName() {
        return this.defaultVenueName;
    }

    public String getName() {
        return this.name;
    }

    public boolean hasProductService(String str, String str2) {
        List<String> list = this.productServices.get(str);
        if (str2 == null) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return String.format("%s product services:%s", this.name, this.productServices);
    }
}
