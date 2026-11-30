package com.venuenext.vnfmdata.data.cart;

import com.venuenext.vncoredata.BaseEntity;
import com.venuenext.vncoredata.utils.Utils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class PaymentTypeTotal extends BaseEntity implements Serializable {
    private String paymentType;
    private int taxAmountInCents;
    private int totalAmountInCents;
    private JSONArray userAttributes;

    public static class List extends ArrayList<PaymentTypeTotal> {
        private static final long serialVersionUID = 1;

        public List() {
        }

        public static List fromJSON(JSONArray jSONArray) {
            if (jSONArray != null) {
                return new List(jSONArray);
            }
            return null;
        }

        public static List restoreFromJson(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            List list = new List();
            for (int i = 0; i < jSONArray.length(); i++) {
                list.add(PaymentTypeTotal.restoreFromJson(jSONArray.optJSONObject(i)));
            }
            return list;
        }

        public JSONArray toJson() {
            JSONArray jSONArray = new JSONArray();
            Iterator<PaymentTypeTotal> it = iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toJson());
            }
            return jSONArray;
        }

        private List(JSONArray jSONArray) {
            int length = jSONArray != null ? jSONArray.length() : 0;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                PaymentTypeTotal paymentTypeTotalCreateFromJson = jSONObjectOptJSONObject != null ? PaymentTypeTotal.createFromJson(jSONObjectOptJSONObject) : null;
                if (paymentTypeTotalCreateFromJson != null) {
                    add(paymentTypeTotalCreateFromJson);
                }
            }
        }
    }

    public PaymentTypeTotal(JSONObject jSONObject, String str, int i, int i2, JSONArray jSONArray) {
        super(jSONObject);
        this.paymentType = str;
        this.taxAmountInCents = i;
        this.totalAmountInCents = i2;
        this.userAttributes = jSONArray;
    }

    public static PaymentTypeTotal createFromJson(JSONObject jSONObject) {
        if (jSONObject != null) {
            return new PaymentTypeTotal(jSONObject, jSONObject.optString("payment_type"), jSONObject.optInt("tax_amount_in_cents", 0), jSONObject.optInt("total_amount_in_cents", 0), jSONObject.optJSONArray("user_attributes"));
        }
        return null;
    }

    public static PaymentTypeTotal restoreFromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new PaymentTypeTotal(jSONObject.optJSONObject("initialJSONData"), Utils.JSON.optString(jSONObject, "paymentType", null), jSONObject.optInt("taxAmountInCents", 0), jSONObject.optInt("totalAmountInCents", 0), jSONObject.optJSONArray("user_attributes"));
    }

    public String getPaymentType() {
        return this.paymentType;
    }

    public int getTaxAmountInCents() {
        return this.taxAmountInCents;
    }

    public int getTotalAmountInCents() {
        return this.totalAmountInCents;
    }

    public JSONArray getUserAttributes() {
        return this.userAttributes;
    }

    @Override // com.venuenext.vncoredata.BaseEntity
    public JSONObject toJson() {
        JSONObject json = super.toJson();
        if (json == null) {
            json = new JSONObject();
        }
        try {
            Object obj = this.paymentType;
            if (obj == null) {
                obj = JSONObject.NULL;
            }
            json.put("paymentType", obj);
            json.put("taxAmountInCents", this.taxAmountInCents);
            json.put("totalAmountInCents", this.totalAmountInCents);
            Object obj2 = this.userAttributes;
            if (obj2 == null) {
                obj2 = JSONObject.NULL;
            }
            json.put("userAttributes", obj2);
            return json;
        } catch (JSONException e) {
            e.printStackTrace();
            return json;
        }
    }
}
