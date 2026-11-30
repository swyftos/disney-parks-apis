package com.disney.wdpro.beaconservices.manager;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.beaconservices.model.FetchConfigTask;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Singleton
public class BeaconConfigImpl implements BeaconConfig {
    private static final long CACHE_LIFETIME = 604800000;
    private static final String CACHE_TIME = "REMOTE_CONFIG_FETCH_DATE";
    private static final String CACHE_VALUE = "REMOTE_CONFIG_JSON_STRING";
    private static final String PREFERENCES = "BEACON_CONFIG_PREFERENCES";
    private final Map<String, WeakListener> listeners = new HashMap();
    private JSONObject sharedConfig;
    private WeakReference<Context> weakContext;

    private static class WeakListener extends WeakReference<BeaconConfig.Listener> {
        WeakListener(BeaconConfig.Listener listener) {
            super(listener);
        }
    }

    @Inject
    public BeaconConfigImpl(Context context) {
        this.weakContext = new WeakReference<>(context.getApplicationContext());
        parseCachedConfig();
    }

    private Context getApplicationContext() {
        return this.weakContext.get();
    }

    private void parseCachedConfig() {
        String string;
        Context applicationContext = getApplicationContext();
        if (applicationContext != null) {
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(PREFERENCES, 0);
            if (System.currentTimeMillis() - sharedPreferences.getLong(CACHE_TIME, 0L) > CACHE_LIFETIME || (string = sharedPreferences.getString(CACHE_VALUE, null)) == null) {
                return;
            }
            try {
                this.sharedConfig = new JSONObject(string);
            } catch (JSONException unused) {
            }
        }
    }

    private void setCachedConfig(String str) {
        Context applicationContext = getApplicationContext();
        if (applicationContext != null) {
            SharedPreferences.Editor editorEdit = applicationContext.getSharedPreferences(PREFERENCES, 0).edit();
            if (str != null) {
                editorEdit.putLong(CACHE_TIME, System.currentTimeMillis()).putString(CACHE_VALUE, str).apply();
            } else {
                editorEdit.remove(CACHE_TIME).remove(CACHE_VALUE).apply();
            }
        }
    }

    private void updateListeners() {
        for (String str : new HashSet(this.listeners.keySet())) {
            BeaconConfig.Listener listenerValueOf = valueOf(this.listeners.get(str));
            if (listenerValueOf != null) {
                listenerValueOf.onHandleConfig(getConfig(str));
            } else {
                this.listeners.remove(str);
            }
        }
    }

    private BeaconConfig.Listener valueOf(WeakListener weakListener) {
        if (weakListener != null) {
            return weakListener.get();
        }
        return null;
    }

    @Override // com.disney.wdpro.beaconservices.manager.BeaconConfig
    public synchronized Object getConfig(String str) {
        JSONObject jSONObject = this.sharedConfig;
        if (jSONObject != null) {
            try {
                return jSONObject.get(str);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.beaconservices.manager.BeaconConfig
    public synchronized void loadFrom(String str) {
        if (str == null) {
            return;
        }
        try {
            try {
                this.sharedConfig = new JSONObject(str);
                setCachedConfig(str);
                updateListeners();
            } catch (JSONException unused) {
                new FetchConfigTask(this).execute(new URL(str));
            }
        } catch (MalformedURLException unused2) {
        }
    }

    @Override // com.disney.wdpro.beaconservices.manager.BeaconConfig
    public synchronized BeaconConfig.Listener registerListener(String str, BeaconConfig.Listener listener) {
        BeaconConfig.Listener listenerValueOf;
        listenerValueOf = valueOf(this.listeners.put(str, new WeakListener(listener)));
        Object config = getConfig(str);
        if (config != null) {
            listener.onHandleConfig(config);
        }
        return listenerValueOf;
    }

    @Override // com.disney.wdpro.beaconservices.manager.BeaconConfig
    public synchronized BeaconConfig.Listener unregisterListener(String str) {
        return valueOf(this.listeners.remove(str));
    }
}
