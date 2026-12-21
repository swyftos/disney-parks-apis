package com.tagcommander.lib.p000serverside;

import com.tagcommander.lib.core.ETCConsentState;
import com.tagcommander.lib.core.TCCoreConstants;
import com.tagcommander.lib.core.TCLogger;
import com.tagcommander.lib.core.TCUser;
import com.tagcommander.lib.core.TCUtils;
import com.tagcommander.lib.p000serverside.events.base.TCEvent;
import com.tagcommander.lib.p000serverside.schemas.TCApp;
import com.tagcommander.lib.p000serverside.schemas.TCDevice;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class TCPostData {
    public static String getPostParameters(TCEvent tCEvent, ETCConsentState eTCConsentState) {
        JSONObject jsonObject = tCEvent.getJsonObject();
        try {
            JSONObject jSONObject = jsonObject.getJSONObject(TCEventPropertiesNames.TCE_CONTEXT);
            if (eTCConsentState == ETCConsentState.WAITING_FOR_CONSENT) {
                jsonObject.put(TCEventPropertiesNames.TCE_USER, TCCoreConstants.TC_WAITING_FOR_CONSENT);
            } else {
                jsonObject.put(TCEventPropertiesNames.TCE_USER, TCUser.getInstance().getJsonObject());
            }
            jSONObject.put("device", TCDevice.getInstance().getJsonObject());
            jSONObject.put("app", TCApp.getInstance().getJsonObject());
            jSONObject.put(TCEventPropertiesNames.TC_EVENTTIMESTAMP, TCUtils.stringToPreciseDouble(TCPredefinedVariables.getInstance().getData(TCServerSideConstants.kTCPredefinedVariable_CurrentCallMs)));
        } catch (Exception e) {
            TCLogger.getInstance().logMessage("Error forming post parameters: " + e.getMessage(), 6);
        }
        return jsonObject.toString();
    }
}
