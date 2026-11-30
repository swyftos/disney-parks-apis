package com.venuenext.vncoredata;

import com.venuenext.vncoredata.utils.Utils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class BaseEntity implements Serializable {
    private transient JSONObject initialJSONData;
    protected transient Map<String, Object> mapData = new HashMap();

    public BaseEntity(JSONObject jSONObject) {
        this.initialJSONData = jSONObject;
        fillMapData();
    }

    protected void fillMapData() {
        JSONObject jSONObject = this.initialJSONData;
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = Utils.JSON.opt(this.initialJSONData, next, null);
            Map<String, Object> map = this.mapData;
            if (objOpt == null) {
                objOpt = Utils.Str.EMPTY_STRING;
            }
            map.put(next, objOpt);
        }
    }

    public JSONObject getInitialJSONData() {
        return this.initialJSONData;
    }

    public Map<String, Object> getMapData() {
        return this.mapData;
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = this.initialJSONData;
            if (jSONObject2 == null) {
                jSONObject2 = null;
            }
            jSONObject.put("initialJSONData", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
