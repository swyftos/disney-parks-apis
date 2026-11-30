package com.adobe.marketing.mobile.campaign;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.util.StringUtils;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class CampaignHit {
    String payload;
    int timeout;
    String url;

    CampaignHit(String str, String str2, int i) {
        this.url = str;
        this.payload = str2;
        this.timeout = i;
    }

    HttpMethod getHttpCommand() {
        return !StringUtils.isNullOrEmpty(this.payload) ? HttpMethod.POST : HttpMethod.GET;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject(new HashMap<String, Object>() { // from class: com.adobe.marketing.mobile.campaign.CampaignHit.1
            {
                put("url", CampaignHit.this.url);
                put(AssuranceConstants.AssuranceEventKeys.PAYLOAD, CampaignHit.this.payload);
                put("timeout", Integer.valueOf(CampaignHit.this.timeout));
            }
        });
        return !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
    }
}
