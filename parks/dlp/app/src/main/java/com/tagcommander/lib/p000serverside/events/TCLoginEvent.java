package com.tagcommander.lib.p000serverside.events;

import com.tagcommander.lib.core.TCLogger;
import com.tagcommander.lib.p000serverside.events.base.TCEvent;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
public class TCLoginEvent extends TCEvent {
    public String method;

    @Override // com.tagcommander.lib.p000serverside.events.base.TCEvent
    public boolean verifyEvent() {
        return true;
    }

    public TCLoginEvent() {
        this.name = "login";
    }

    @Override // com.tagcommander.lib.p000serverside.events.base.TCEvent
    public JSONObject getJsonObject() {
        JSONObject jsonObject = super.getJsonObject();
        try {
            if (testString(this.method)) {
                jsonObject.put(TCEventPropertiesNames.TCE_METHOD, this.method);
            }
        } catch (Exception e) {
            TCLogger.getInstance().logMessage("TCLoginEvent: Error putting information in JSON Object: " + e.getMessage(), 6);
        }
        return jsonObject;
    }
}
