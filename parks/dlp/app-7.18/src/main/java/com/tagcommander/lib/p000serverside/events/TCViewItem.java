package com.tagcommander.lib.p000serverside.events;

import androidx.annotation.NonNull;
import com.tagcommander.lib.core.TCLogger;
import com.tagcommander.lib.p000serverside.events.base.TCECommerceEvent;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import com.tagcommander.lib.p000serverside.schemas.TCItem;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class TCViewItem extends TCECommerceEvent {
    public Float revenue;

    public TCViewItem() {
        this.name = "view_item";
    }

    public TCViewItem(@NonNull List<TCItem> list) {
        this();
        this.items.addAll(list);
    }

    @Override // com.tagcommander.lib.p000serverside.events.base.TCECommerceEvent, com.tagcommander.lib.p000serverside.events.base.TCEvent
    public boolean verifyEvent() {
        boolean z = this.items.size() > 0;
        if (this.revenue == null || testString(this.currency)) {
            return z;
        }
        return false;
    }

    @Override // com.tagcommander.lib.p000serverside.events.base.TCEvent
    public JSONObject getJsonObject() {
        JSONObject jsonObject = super.getJsonObject();
        try {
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
            TCLogger.getInstance().logMessage("TCViewItem: Error putting information in JSON Object: " + e.getMessage(), 6);
        }
        return jsonObject;
    }
}
