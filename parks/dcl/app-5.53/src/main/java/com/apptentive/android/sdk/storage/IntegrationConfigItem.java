package com.apptentive.android.sdk.storage;

import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class IntegrationConfigItem implements Serializable {
    private static final String KEY_TOKEN = "token";
    private static final long serialVersionUID = 3509802144209212980L;
    private HashMap<String, String> contents = new HashMap<>();

    public HashMap<String, String> getContents() {
        return this.contents;
    }

    public void setToken(String str) {
        this.contents.put(KEY_TOKEN, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            IntegrationConfigItem integrationConfigItem = (IntegrationConfigItem) obj;
            HashMap<String, String> map = this.contents;
            if (map != null) {
                return map.equals(integrationConfigItem.contents);
            }
            if (integrationConfigItem.contents == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        HashMap<String, String> map = this.contents;
        if (map != null) {
            return map.hashCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public IntegrationConfigItem m3078clone() {
        IntegrationConfigItem integrationConfigItem = new IntegrationConfigItem();
        integrationConfigItem.contents.putAll(this.contents);
        return integrationConfigItem;
    }
}
