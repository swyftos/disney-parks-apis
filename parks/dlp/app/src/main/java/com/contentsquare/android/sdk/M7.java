package com.contentsquare.android.sdk;

import ch.qos.logback.core.joran.action.Action;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class M7 implements PreferencesStore.PreferencesStoreListener {

    @NotNull
    public final PreferencesStore a;

    @NotNull
    public final K7 b;

    @Nullable
    public String c;

    public M7(@NotNull PreferencesStore preferencesStore, @NotNull K7 k7) {
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        Intrinsics.checkNotNullParameter(k7, "userConfigurationHelper");
        this.a = preferencesStore;
        this.b = k7;
        preferencesStore.registerOnChangedListener(this);
    }

    @Nullable
    public final String a() {
        if (this.c == null) {
            String strA = this.b.a();
            if (strA == null || strA.length() == 0) {
                strA = UUID.randomUUID().toString();
                K7 k7 = this.b;
                k7.getClass();
                Intrinsics.checkNotNullParameter(strA, "userId");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uid", strA);
                jSONObject.put(LiveUpdateRequest.TIMESTAMP, System.currentTimeMillis());
                try {
                    k7.a.putString(PreferencesKey.USER_ID, jSONObject.toString());
                    k7.b.d("Saving USER ID config to sharedPrefs.");
                } catch (JSONException e) {
                    Q2.a(k7.b, "Failed to serialize and store the USER ID config.", e);
                }
            }
            this.c = strA;
        }
        if (this.a.getBoolean(PreferencesKey.IS_OPT_OUT, false)) {
            return null;
        }
        return this.c;
    }

    @Override // com.contentsquare.android.core.features.preferences.PreferencesStore.PreferencesStoreListener
    public final void onPreferenceChanged(@NotNull PreferencesKey preferencesKey) {
        Intrinsics.checkNotNullParameter(preferencesKey, Action.KEY_ATTRIBUTE);
        PreferencesKey preferencesKey2 = PreferencesKey.USER_ID;
        if (preferencesKey != preferencesKey2 || this.a.contains(preferencesKey2)) {
            return;
        }
        this.c = null;
    }
}
