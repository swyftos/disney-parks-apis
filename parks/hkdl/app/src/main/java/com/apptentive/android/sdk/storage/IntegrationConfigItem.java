package com.apptentive.android.sdk.storage;

import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class IntegrationConfigItem implements Serializable {
    private static final String KEY_TOKEN = "token";
    private static final long serialVersionUID = 3509802144209212980L;
    private HashMap<String, String> contents = new HashMap<>();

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

    public HashMap<String, String> getContents() {
        return this.contents;
    }

    public int hashCode() {
        HashMap<String, String> map = this.contents;
        if (map != null) {
            return map.hashCode();
        }
        return 0;
    }

    public void setToken(String str) {
        this.contents.put("token", str);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public IntegrationConfigItem m210clone() {
        IntegrationConfigItem integrationConfigItem = new IntegrationConfigItem();
        integrationConfigItem.contents.putAll(this.contents);
        return integrationConfigItem;
    }
}
