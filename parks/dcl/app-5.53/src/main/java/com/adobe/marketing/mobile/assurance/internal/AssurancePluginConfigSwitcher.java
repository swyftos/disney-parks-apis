package com.adobe.marketing.mobile.assurance.internal;

import android.content.SharedPreferences;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.services.Log;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class AssurancePluginConfigSwitcher implements AssurancePlugin {
    private static final String LOG_TAG = "AssurancePluginConfigSwitcher";
    private static final String PREF_KEY_MODIFIED_CONFIG_KEYS = "modifiedConfigKeys";
    private SharedPreferences pref = MobileCore.getApplication().getSharedPreferences(AssuranceConstants.DataStoreKeys.DATASTORE_NAME, 0);
    private AssuranceSession session;

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public void onSessionConnected() {
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public void onSessionDisconnected(int i) {
    }

    AssurancePluginConfigSwitcher() {
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public String getVendor() {
        return AssuranceConstants.VENDOR_ASSURANCE_MOBILE;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public String getControlType() {
        return AssuranceConstants.ControlType.CONFIG_UPDATE;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public void onEventReceived(AssuranceEvent assuranceEvent) {
        HashMap<String, Object> controlDetail = assuranceEvent.getControlDetail();
        if (AssuranceUtil.isNullOrEmpty(controlDetail)) {
            Log.warning("Assurance", LOG_TAG, "ConfigUpdate Control event details is empty, Ignoring to update config.", new Object[0]);
            return;
        }
        Log.debug("Assurance", LOG_TAG, "Updating the configuration.", new Object[0]);
        MobileCore.updateConfiguration(controlDetail);
        saveModifiedKeys(controlDetail.keySet());
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public void onRegistered(AssuranceSession assuranceSession) {
        this.session = assuranceSession;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public void onSessionTerminated() {
        SharedPreferences sharedPreferences = this.pref;
        if (sharedPreferences == null) {
            return;
        }
        Set<String> stringSet = sharedPreferences.getStringSet(PREF_KEY_MODIFIED_CONFIG_KEYS, null);
        if (stringSet != null) {
            HashMap map = new HashMap();
            Iterator<String> it = stringSet.iterator();
            while (it.hasNext()) {
                map.put(it.next(), null);
            }
            MobileCore.updateConfiguration(map);
        }
        clearModifiedKeys();
        this.session = null;
    }

    private void saveModifiedKeys(Set<String> set) {
        if (this.pref == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ConfigUpdate - Configuration modified for keys");
        Set<String> stringSet = this.pref.getStringSet(PREF_KEY_MODIFIED_CONFIG_KEYS, null);
        HashSet hashSet = stringSet == null ? new HashSet() : new HashSet(stringSet);
        hashSet.addAll(set);
        SharedPreferences.Editor editorEdit = this.pref.edit();
        editorEdit.putStringSet(PREF_KEY_MODIFIED_CONFIG_KEYS, hashSet);
        editorEdit.apply();
        for (String str : set) {
            sb.append("\n ");
            sb.append(str);
        }
        AssuranceSession assuranceSession = this.session;
        if (assuranceSession != null) {
            assuranceSession.logLocalUI(AssuranceConstants.UILogColorVisibility.HIGH, sb.toString());
        }
    }

    private void clearModifiedKeys() {
        SharedPreferences.Editor editorEdit = this.pref.edit();
        editorEdit.remove(PREF_KEY_MODIFIED_CONFIG_KEYS);
        editorEdit.apply();
    }
}
