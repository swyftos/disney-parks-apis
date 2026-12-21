package com.tagcommander.lib.p000serverside.schemas;

import com.tagcommander.lib.core.TCAdditionalProperties;
import com.tagcommander.lib.core.TCLogger;
import com.tagcommander.lib.core.TCUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class TCItem extends TCAdditionalProperties {
    public String ID;
    public String affiliation;
    public String coupon;
    public Float discount;
    public Integer list_position;
    public TCProduct product;
    public Integer quantity;
    public String variant;

    public TCItem() {
        this.product = new TCProduct();
    }

    public TCItem(String str, TCProduct tCProduct, int i) {
        this.ID = str;
        this.product = tCProduct;
        this.quantity = Integer.valueOf(i);
    }

    public boolean verifyItem() {
        boolean zTestString = TCUtils.testString(this.ID);
        TCProduct tCProduct = this.product;
        return zTestString & (tCProduct != null && tCProduct.verifyProduct()) & (this.quantity != null);
    }

    public JSONObject getJsonObject() {
        JSONObject jSONObject = new JSONObject(getAdditionalProperties());
        try {
            TCUtils.setString("id", this.ID, jSONObject);
            TCUtils.setString(TCEventPropertiesNames.TCI_VARIANT, this.variant, jSONObject);
            TCUtils.setString("coupon", this.coupon, jSONObject);
            TCUtils.setString(TCEventPropertiesNames.TCI_AFFILIATION, this.affiliation, jSONObject);
            TCUtils.setInteger(TCEventPropertiesNames.TCI_QUANTITY, this.quantity, jSONObject);
            TCUtils.setInteger(TCEventPropertiesNames.TCI_LISTPOSITION, this.list_position, jSONObject);
            TCUtils.setFloat(TCEventPropertiesNames.TCI_DISCOUNT, this.discount, jSONObject);
            TCProduct tCProduct = this.product;
            if (tCProduct != null) {
                jSONObject.put(TCEventPropertiesNames.TCI_PRODUCT, tCProduct.getJsonObject());
            }
        } catch (Exception e) {
            TCLogger.getInstance().logMessage("TCItem: Error creating JSON Object: " + e.getMessage(), 6);
        }
        return jSONObject;
    }
}
