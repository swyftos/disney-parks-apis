package com.adobe.marketing.mobile.target;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class TargetRequest {
    private static final String CLASS_NAME = "TargetProduct";
    private AdobeCallback<String> contentCallback;
    private AdobeTargetDetailedCallback contentWithDataCallback;
    private final String defaultContent;
    private final String mboxName;
    private String responsePairId;
    private final TargetParameters targetParameters;

    public TargetRequest(String str, TargetParameters targetParameters, String str2, AdobeCallback<String> adobeCallback) {
        this.mboxName = str;
        this.targetParameters = targetParameters;
        this.defaultContent = str2;
        this.contentCallback = adobeCallback;
    }

    public TargetRequest(String str, TargetParameters targetParameters, String str2, AdobeTargetDetailedCallback adobeTargetDetailedCallback) {
        this.mboxName = str;
        this.targetParameters = targetParameters;
        this.defaultContent = str2;
        this.contentWithDataCallback = adobeTargetDetailedCallback;
    }

    public String getMboxName() {
        return this.mboxName;
    }

    TargetParameters getTargetParameters() {
        return this.targetParameters;
    }

    public String getDefaultContent() {
        return this.defaultContent;
    }

    String getResponsePairId() {
        return this.responsePairId;
    }

    public AdobeCallback<String> getContentCallback() {
        return this.contentCallback;
    }

    public AdobeTargetDetailedCallback getContentWithDataCallback() {
        return this.contentWithDataCallback;
    }

    public void setResponsePairId(String str) {
        this.responsePairId = str;
    }

    public Map<String, Object> toEventData() {
        HashMap map = new HashMap();
        map.put("name", this.mboxName);
        map.put("defaultContent", this.defaultContent);
        map.put("responsePairId", this.responsePairId);
        TargetParameters targetParameters = this.targetParameters;
        if (targetParameters != null) {
            map.put("targetparams", targetParameters.toEventData());
        }
        return map;
    }

    static TargetRequest fromEventData(Map<String, Object> map) {
        if (TargetUtils.isNullOrEmpty(map)) {
            Log.debug("Target", CLASS_NAME, "Cannot create TargetRequest object, provided data Map is empty or null.", new Object[0]);
            return null;
        }
        try {
            String string = DataReader.getString(map, "name");
            Map typedMap = DataReader.getTypedMap(Object.class, map, "targetparams");
            String string2 = DataReader.getString(map, "defaultContent");
            String string3 = DataReader.getString(map, "responsePairId");
            TargetRequest targetRequest = new TargetRequest(string, TargetParameters.fromEventData(typedMap), string2, (AdobeCallback<String>) null);
            targetRequest.setResponsePairId(string3);
            return targetRequest;
        } catch (DataReaderException unused) {
            Log.warning("Target", CLASS_NAME, "Cannot create TargetRequest object, provided data contains invalid fields.", new Object[0]);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            TargetRequest targetRequest = (TargetRequest) obj;
            String str = this.mboxName;
            if (str == null ? targetRequest.mboxName != null : !str.equals(targetRequest.mboxName)) {
                return false;
            }
            TargetParameters targetParameters = this.targetParameters;
            if (targetParameters == null ? targetRequest.targetParameters != null : !targetParameters.equals(targetRequest.targetParameters)) {
                return false;
            }
            String str2 = this.defaultContent;
            if (str2 == null ? targetRequest.defaultContent != null : !str2.equals(targetRequest.defaultContent)) {
                return false;
            }
            String str3 = this.responsePairId;
            if (str3 == null ? targetRequest.responsePairId != null : !str3.equals(targetRequest.responsePairId)) {
                return false;
            }
            AdobeCallback<String> adobeCallback = this.contentCallback;
            if (adobeCallback == null ? targetRequest.contentCallback != null : !adobeCallback.equals(targetRequest.contentCallback)) {
                return false;
            }
            AdobeTargetDetailedCallback adobeTargetDetailedCallback = this.contentWithDataCallback;
            if (adobeTargetDetailedCallback != null) {
                return adobeTargetDetailedCallback.equals(targetRequest.contentWithDataCallback);
            }
            if (targetRequest.contentWithDataCallback == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.mboxName, this.targetParameters, this.contentCallback, this.contentWithDataCallback, this.defaultContent, this.responsePairId);
    }
}
