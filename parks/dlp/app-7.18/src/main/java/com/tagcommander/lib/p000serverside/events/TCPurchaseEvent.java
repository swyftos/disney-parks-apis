package com.tagcommander.lib.p000serverside.events;

import androidx.annotation.NonNull;
import com.tagcommander.lib.core.TCLogger;
import com.tagcommander.lib.core.TCUtils;
import com.tagcommander.lib.p000serverside.events.base.TCECommerceEvent;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import com.tagcommander.lib.p000serverside.schemas.TCItem;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class TCPurchaseEvent extends TCECommerceEvent {
    public String ID;
    public String coupon;
    public String paymentMethod;
    public Float revenue;
    public Float shippingAmount;
    public String status;
    public Float taxAmount;
    public String type;
    public String url;
    public Float value;

    public TCPurchaseEvent() {
        this.name = "purchase";
    }

    public TCPurchaseEvent(@NonNull String str, float f, float f2, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull List<TCItem> list) {
        this();
        this.ID = str;
        this.revenue = Float.valueOf(f);
        this.value = Float.valueOf(f2);
        this.currency = str2;
        this.type = str3;
        this.paymentMethod = str4;
        this.status = str5;
        this.items.addAll(list);
    }

    @Override // com.tagcommander.lib.p000serverside.events.base.TCECommerceEvent, com.tagcommander.lib.p000serverside.events.base.TCEvent
    public boolean verifyEvent() {
        return TCUtils.testString(this.ID) & TCUtils.testString(this.currency) & TCUtils.testString(this.type) & TCUtils.testString(this.paymentMethod) & TCUtils.testString(this.status) & (this.revenue != null) & (this.value != null) & (this.items.size() > 0);
    }

    @Override // com.tagcommander.lib.p000serverside.events.base.TCEvent
    public JSONObject getJsonObject() {
        JSONObject jsonObject = super.getJsonObject();
        try {
            if (testString(this.ID)) {
                jsonObject.put("id", this.ID);
            }
            Float f = this.revenue;
            if (f != null) {
                jsonObject.put(TCEventPropertiesNames.TCE_REVENUE, f);
            }
            Float f2 = this.value;
            if (f2 != null) {
                jsonObject.put("value", f2);
            }
            Float f3 = this.shippingAmount;
            if (f3 != null) {
                jsonObject.put(TCEventPropertiesNames.TCE_SHIPPINGAMOUNT, f3);
            }
            Float f4 = this.taxAmount;
            if (f4 != null) {
                jsonObject.put(TCEventPropertiesNames.TCE_TAXAMOUNT, f4);
            }
            if (testString(this.currency)) {
                jsonObject.put(TCEventPropertiesNames.TCE_CURRENCY, this.currency);
            }
            if (testString(this.coupon)) {
                jsonObject.put("coupon", this.coupon);
            }
            if (testString(this.type)) {
                jsonObject.put("type", this.type);
            }
            if (testString(this.paymentMethod)) {
                jsonObject.put(TCEventPropertiesNames.TCE_PAYMENTMETHOD, this.paymentMethod);
            }
            if (testString(this.status)) {
                jsonObject.put(TCEventPropertiesNames.TCE_STATUS, this.status);
            }
            if (testString(this.url)) {
                jsonObject.put(TCEventPropertiesNames.TCE_URL, this.url);
            }
            if (this.items.size() > 0) {
                jsonObject.put(TCEventPropertiesNames.TCE_ITEMS, getItemListAsJson(this.items));
            }
        } catch (Exception e) {
            TCLogger.getInstance().logMessage("TCPurchaseEvent: Error putting information in JSON Object: " + e.getMessage(), 6);
        }
        return jsonObject;
    }
}
