package com.newrelic.agent.android.stores;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.sessionReplay.SessionReplayStore;
import com.newrelic.com.google.gson.JsonArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SharedPrefsSessionReplayStore extends SharedPrefsStore implements SessionReplayStore {
    private static final String STORE_FILE = "NRSessionReplayStore";
    private static final AgentLog log = AgentLogManager.getAgentLog();

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayStore, com.newrelic.agent.android.payload.PayloadStore
    public void delete(Object obj) {
    }

    public SharedPrefsSessionReplayStore(Context context) {
        this(context, STORE_FILE);
    }

    public SharedPrefsSessionReplayStore(Context context, String str) {
        super(context, str);
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayStore, com.newrelic.agent.android.payload.PayloadStore
    public boolean store(Object obj) {
        boolean zApplyOrCommitEditor;
        synchronized (this) {
            try {
                try {
                    SharedPreferences.Editor editorEdit = this.sharedPrefs.edit();
                    editorEdit.putString("SessionReplayFrame", obj.toString());
                    zApplyOrCommitEditor = applyOrCommitEditor(editorEdit);
                } catch (Exception e) {
                    log.error("SharedPrefsStore.store(String, String): ", e);
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zApplyOrCommitEditor;
    }

    @Override // com.newrelic.agent.android.stores.SharedPrefsStore, com.newrelic.agent.android.analytics.AnalyticsAttributeStore, com.newrelic.agent.android.payload.PayloadStore
    public List fetchAll() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(this.sharedPrefs.getString("SessionReplayFrame", new JsonArray().toString()));
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return arrayList;
        }
    }
}
