package com.adobe.marketing.mobile;

import java.util.HashMap;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class LegacyContextData {
    protected Object value = null;
    protected HashMap<String, Object> contextData = new HashMap<>();

    LegacyContextData() {
    }

    public synchronized String toString() {
        String string;
        string = "";
        Object obj = this.value;
        if (obj != null) {
            string = obj.toString();
        }
        return super.toString() + string;
    }

    protected boolean containsKey(String str) {
        return this.contextData.containsKey(str);
    }

    protected void put(String str, LegacyContextData legacyContextData) {
        this.contextData.put(str, legacyContextData);
    }

    protected LegacyContextData get(String str) {
        return (LegacyContextData) this.contextData.get(str);
    }
}
