package com.newrelic.agent.android.stores;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.crash.Crash;
import com.newrelic.agent.android.crash.CrashStore;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.com.google.gson.n;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SharedPrefsCrashStore extends SharedPrefsStore implements CrashStore {
    private static final String STORE_FILE = "NRCrashStore";

    public SharedPrefsCrashStore(Context context) {
        this(context, STORE_FILE);
    }

    @Override // com.newrelic.agent.android.stores.SharedPrefsStore, com.newrelic.agent.android.analytics.AnalyticsAttributeStore, com.newrelic.agent.android.payload.PayloadStore
    public List<Crash> fetchAll() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : super.fetchAll()) {
            if (obj instanceof String) {
                try {
                    arrayList.add(Crash.crashFromJsonString((String) obj));
                } catch (Exception e) {
                    SharedPrefsStore.log.error("Exception encountered while deserializing crash", e);
                }
            }
        }
        return arrayList;
    }

    public SharedPrefsCrashStore(Context context, String str) {
        super(context, str);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.crash.CrashStore, com.newrelic.agent.android.payload.PayloadStore
    public void delete(Crash crash) {
        try {
            synchronized (this) {
                this.sharedPrefs.edit().remove(crash.getUuid().toString()).commit();
            }
        } catch (Exception e) {
            SharedPrefsStore.log.error("SharedPrefsCrashStore.delete(): ", e);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.crash.CrashStore, com.newrelic.agent.android.payload.PayloadStore
    public boolean store(Crash crash) {
        boolean zCommit;
        synchronized (this) {
            try {
                try {
                    n nVarAsJsonObject = crash.asJsonObject();
                    nVarAsJsonObject.q("uploadCount", SafeJsonPrimitive.factory(Integer.valueOf(crash.getUploadCount())));
                    String string = nVarAsJsonObject.toString();
                    SharedPreferences.Editor editorEdit = this.sharedPrefs.edit();
                    editorEdit.putString(crash.getUuid().toString(), string);
                    StatsEngine.get().inc(MetricNames.SUPPORTABILITY_CRASH_SIZE_UNCOMPRESSED, string.length());
                    zCommit = editorEdit.commit();
                } catch (Exception e) {
                    SharedPrefsStore.log.error("SharedPrefsStore.store(String, String): ", e);
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zCommit;
    }
}
