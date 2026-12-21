package com.tagcommander.lib.p000serverside.events;

import androidx.annotation.NonNull;
import com.tagcommander.lib.core.TCLogger;
import com.tagcommander.lib.core.TCUtils;
import com.tagcommander.lib.p000serverside.events.base.TCECommerceEvent;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class TCAddPaymentInfoEvent extends TCECommerceEvent {
    public String coupon;
    public String paymentMethod;
    public Float revenue;

    public TCAddPaymentInfoEvent() {
        this.name = "add_payment_info";
    }

    public TCAddPaymentInfoEvent(@NonNull String str) {
        this();
        this.paymentMethod = str;
    }

    @Override // com.tagcommander.lib.p000serverside.events.base.TCECommerceEvent, com.tagcommander.lib.p000serverside.events.base.TCEvent
    public boolean verifyEvent() {
        return TCUtils.testString(this.paymentMethod);
    }

    @Override // com.tagcommander.lib.p000serverside.events.base.TCEvent
    public JSONObject getJsonObject() {
        JSONObject jsonObject = super.getJsonObject();
        try {
            if (testString(this.paymentMethod)) {
                jsonObject.put(TCEventPropertiesNames.TCE_PAYMENTMETHOD, this.paymentMethod);
            }
            if (testString(this.coupon)) {
                jsonObject.put("coupon", this.coupon);
            }
            Float f = this.revenue;
            if (f != null) {
                jsonObject.put(TCEventPropertiesNames.TCE_REVENUE, f);
            }
            if (testString(this.currency)) {
                jsonObject.put(TCEventPropertiesNames.TCE_CURRENCY, this.currency);
            }
            if (this.items.size() > 0) {
                jsonObject.put(TCEventPropertiesNames.TCE_ITEMS, getItemListAsJson(this.items));
            }
        } catch (Exception e) {
            TCLogger.getInstance().logMessage("TCAddPaymentInfoEvent: Error putting information in JSON Object: " + e.getMessage(), 6);
        }
        return jsonObject;
    }
}
