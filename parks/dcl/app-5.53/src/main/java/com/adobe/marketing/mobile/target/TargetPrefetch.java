package com.adobe.marketing.mobile.target;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class TargetPrefetch {
    private static final String CLASS_NAME = "TargetPrefetch";
    private final String mboxName;
    private final TargetParameters targetParameters;

    String getMboxName() {
        return this.mboxName;
    }

    TargetParameters getTargetParameters() {
        return this.targetParameters;
    }

    public TargetPrefetch(String str, TargetParameters targetParameters) {
        this.mboxName = str;
        this.targetParameters = targetParameters;
    }

    public Map<String, Object> toEventData() {
        HashMap map = new HashMap();
        map.put("name", this.mboxName);
        TargetParameters targetParameters = this.targetParameters;
        if (targetParameters != null) {
            map.put("targetparams", targetParameters.toEventData());
        }
        return map;
    }

    static TargetPrefetch fromEventData(Map<String, Object> map) {
        if (TargetUtils.isNullOrEmpty(map)) {
            Log.debug("Target", CLASS_NAME, "Cannot create TargetPrefetch object, provided data Map is empty or null.", new Object[0]);
            return null;
        }
        try {
            return new TargetPrefetch(DataReader.getString(map, "name"), TargetParameters.fromEventData(DataReader.getTypedMap(Object.class, map, "targetparams")));
        } catch (DataReaderException unused) {
            Log.warning("Target", CLASS_NAME, "Cannot create TargetPrefetch object, provided data contains invalid fields.", new Object[0]);
            return null;
        }
    }
}
