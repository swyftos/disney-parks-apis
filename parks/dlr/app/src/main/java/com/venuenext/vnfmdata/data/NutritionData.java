package com.venuenext.vnfmdata.data;

import com.venuenext.vncoredata.BaseEntity;
import com.venuenext.vncoredata.utils.Utils;
import com.venuenext.vnlocationservice.Analytics;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class NutritionData extends BaseEntity implements Serializable {
    public List<String> labels;
    public NutritionDetail.List nutritionDetails;

    public static class NutritionDetail implements Serializable {
        public String displayName;
        public String displayValue;
        public String gfIdentifierName;
        public String gfIdentifierUnit;
        public double gfIdentifierValue;

        public static class List extends ArrayList<NutritionDetail> {
            private static final long serialVersionUID = 1;

            protected List(JSONArray jSONArray) {
                load(jSONArray);
            }

            protected static List fromJSON(JSONArray jSONArray) {
                if (jSONArray != null) {
                    return new List(jSONArray);
                }
                return null;
            }

            protected void load(JSONArray jSONArray) {
                clear();
                int length = jSONArray != null ? jSONArray.length() : 0;
                for (int i = 0; i < length; i++) {
                    add(new NutritionDetail(jSONArray.optJSONObject(i)));
                }
            }
        }

        public NutritionDetail(JSONObject jSONObject) {
            this.displayName = Utils.JSON.optString(jSONObject, "name", null);
            this.displayValue = Utils.JSON.optString(jSONObject, "display", null);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sync_google_fit");
            if (jSONObjectOptJSONObject != null) {
                this.gfIdentifierName = Utils.JSON.optString(jSONObjectOptJSONObject, "name", null);
                this.gfIdentifierUnit = Utils.JSON.optString(jSONObjectOptJSONObject, "unit", null);
                this.gfIdentifierValue = Utils.JSON.optDouble(jSONObjectOptJSONObject, "value", 0.0d);
            }
        }
    }

    public NutritionData(JSONObject jSONObject) {
        super(jSONObject);
        this.labels = new ArrayList();
        this.labels = getLabels(jSONObject.optJSONObject("labels"));
        this.nutritionDetails = NutritionDetail.List.fromJSON(jSONObject.optJSONArray("nutritional_values"));
    }

    private List<String> getLabels(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject.get(next);
                    if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
                        arrayList.add(next);
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    public static NutritionData restoreFromJson(JSONObject jSONObject) {
        String strOptString;
        if (jSONObject == null || (strOptString = Utils.JSON.optString(jSONObject, Analytics.DataStore.COLUMN, null)) == null) {
            return null;
        }
        return (NutritionData) Utils.Crypto.toObject(strOptString);
    }

    @Override // com.venuenext.vncoredata.BaseEntity
    public JSONObject toJson() {
        String base64String = Utils.Crypto.toBase64String(this);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Analytics.DataStore.COLUMN, base64String);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }
}
