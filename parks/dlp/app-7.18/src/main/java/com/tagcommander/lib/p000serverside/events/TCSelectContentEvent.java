package com.tagcommander.lib.p000serverside.events;

import com.tagcommander.lib.core.TCLogger;
import com.tagcommander.lib.p000serverside.events.base.TCEvent;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class TCSelectContentEvent extends TCEvent {
    public String contentType;
    public String itemID;

    @Override // com.tagcommander.lib.p000serverside.events.base.TCEvent
    public boolean verifyEvent() {
        return true;
    }

    public TCSelectContentEvent() {
        this.name = "select_content";
    }

    @Override // com.tagcommander.lib.p000serverside.events.base.TCEvent
    public JSONObject getJsonObject() {
        JSONObject jsonObject = super.getJsonObject();
        try {
            if (testString(this.contentType)) {
                jsonObject.put(TCEventPropertiesNames.TCE_CONTENTTYPE, this.contentType);
            }
            if (testString(this.itemID)) {
                jsonObject.put(TCEventPropertiesNames.TCE_ITEMID, this.itemID);
            }
        } catch (Exception e) {
            TCLogger.getInstance().logMessage("TCSelectContentEvent: Error putting information in JSON Object: " + e.getMessage(), 6);
        }
        return jsonObject;
    }
}
