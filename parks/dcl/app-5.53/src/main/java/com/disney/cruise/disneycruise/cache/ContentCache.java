package com.disney.cruise.disneycruise.cache;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.model.Content;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class ContentCache extends SharedPreferencesCache<Content> {
    private static ContentCache INSTANCE;

    public static ContentCache getInstance() {
        return getInstance(DclApplication.getInstance());
    }

    public static ContentCache getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = new ContentCache(context.getApplicationContext(), "contentCache");
        }
        return INSTANCE;
    }

    private ContentCache(Context context, String name) {
        super(context, name);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.cruise.disneycruise.cache.SharedPreferencesCache
    public Content onLoadData(SharedPreferences prefs) {
        String string = prefs.getString("content", null);
        if (string == null) {
            return null;
        }
        return (Content) GsonInstrumentation.fromJson(new Gson(), string, Content.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.cruise.disneycruise.cache.SharedPreferencesCache
    public void onSaveData(SharedPreferences prefs, Content content) {
        prefs.edit().putString("content", GsonInstrumentation.toJson(new Gson(), content)).apply();
    }

    @Override // com.disney.cruise.disneycruise.cache.SharedPreferencesCache
    public void clear() {
        super.clear();
        this.prefs.edit().clear().apply();
    }
}
