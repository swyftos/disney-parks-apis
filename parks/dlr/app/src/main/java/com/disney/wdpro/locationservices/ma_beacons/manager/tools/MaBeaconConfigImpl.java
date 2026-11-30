package com.disney.wdpro.locationservices.ma_beacons.manager.tools;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nH\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u0012\u0010\u001c\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0002J\u0014\u0010 \u001a\u0004\u0018\u00010\u001a2\b\u0010!\u001a\u0004\u0018\u00010\u000bH\u0002R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/manager/tools/MaBeaconConfigImpl;", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconConfig;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "weakContext", "Ljava/lang/ref/WeakReference;", "listeners", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/ma_beacons/manager/tools/MaBeaconConfigImpl$WeakListener;", "sharedConfig", "Lorg/json/JSONObject;", "applicationContext", "getApplicationContext", "()Landroid/content/Context;", "getConfig", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "name", "loadFrom", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "content", "parseCachedConfig", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "registerListener", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconConfig$BeaconConfigListener;", "beaconConfigListener", "setCachedConfig", "jsonString", "unregisterListener", "updateListeners", "valueOf", "referent", "WeakListener", "Companion", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaBeaconConfigImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaBeaconConfigImpl.kt\ncom/disney/wdpro/locationservices/ma_beacons/manager/tools/MaBeaconConfigImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
public final class MaBeaconConfigImpl implements MaBeaconConfig {
    private static final long cacheTTL = 604800000;

    @NotNull
    private static final String cacheTime = "REMOTE_CONFIG_FETCH_DATE";

    @NotNull
    private static final String cacheValue = "REMOTE_CONFIG_JSON_STRING";

    @NotNull
    private static final String preferencesName = "BEACON_CONFIG_PREFERENCES";

    @NotNull
    private final Map<String, WeakListener> listeners;

    @Nullable
    private JSONObject sharedConfig;

    @NotNull
    private final WeakReference<Context> weakContext;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/manager/tools/MaBeaconConfigImpl$WeakListener;", "Ljava/lang/ref/WeakReference;", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconConfig$BeaconConfigListener;", "referent", "<init>", "(Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconConfig$BeaconConfigListener;)V", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class WeakListener extends WeakReference<MaBeaconConfig.BeaconConfigListener> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WeakListener(@NotNull MaBeaconConfig.BeaconConfigListener beaconConfigListener) {
            super(beaconConfigListener);
            Intrinsics.checkNotNullParameter(beaconConfigListener, "referent");
        }
    }

    @Inject
    public MaBeaconConfigImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.weakContext = new WeakReference<>(context.getApplicationContext());
        this.listeners = new HashMap();
        parseCachedConfig();
    }

    private final Context getApplicationContext() {
        return this.weakContext.get();
    }

    private final void parseCachedConfig() {
        String string;
        Context applicationContext = getApplicationContext();
        if (applicationContext != null) {
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(preferencesName, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            if (System.currentTimeMillis() - sharedPreferences.getLong(cacheTime, 0L) > cacheTTL || (string = sharedPreferences.getString(cacheValue, null)) == null) {
                return;
            }
            try {
                this.sharedConfig = new JSONObject(string);
            } catch (JSONException unused) {
            }
        }
    }

    private final void setCachedConfig(String jsonString) {
        Context applicationContext = getApplicationContext();
        if (applicationContext != null) {
            SharedPreferences.Editor editorEdit = applicationContext.getSharedPreferences(preferencesName, 0).edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
            if (jsonString != null) {
                editorEdit.putLong(cacheTime, System.currentTimeMillis()).putString(cacheValue, jsonString).apply();
            } else {
                editorEdit.remove(cacheTime).remove(cacheValue).apply();
            }
        }
    }

    private final void updateListeners() {
        Iterator it = new HashSet(this.listeners.keySet()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String str = (String) it.next();
            MaBeaconConfig.BeaconConfigListener beaconConfigListenerValueOf = valueOf(this.listeners.get(str));
            if (beaconConfigListenerValueOf != null) {
                Intrinsics.checkNotNull(str);
                Object config = getConfig(str);
                Intrinsics.checkNotNull(config);
                Result.box-impl(beaconConfigListenerValueOf.mo200onHandleConfigIoAF18A(config));
            } else {
                this.listeners.remove(str);
            }
        }
    }

    private final MaBeaconConfig.BeaconConfigListener valueOf(WeakListener referent) {
        if (referent != null) {
            return referent.get();
        }
        return null;
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconConfig
    @Nullable
    public synchronized Object getConfig(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        JSONObject jSONObject = this.sharedConfig;
        if (jSONObject != null) {
            try {
                return jSONObject.get(name);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconConfig
    public synchronized boolean loadFrom(@NotNull String content) {
        boolean z;
        Intrinsics.checkNotNullParameter(content, "content");
        try {
            this.sharedConfig = new JSONObject(content);
            setCachedConfig(content);
            updateListeners();
            z = true;
        } catch (JSONException unused) {
            z = false;
        }
        return z;
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconConfig
    @Nullable
    public synchronized MaBeaconConfig.BeaconConfigListener registerListener(@NotNull String name, @NotNull MaBeaconConfig.BeaconConfigListener beaconConfigListener) {
        MaBeaconConfig.BeaconConfigListener beaconConfigListenerValueOf;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(beaconConfigListener, "beaconConfigListener");
        beaconConfigListenerValueOf = valueOf(this.listeners.put(name, new WeakListener(beaconConfigListener)));
        Object config = getConfig(name);
        if (config != null) {
            Result.box-impl(beaconConfigListener.mo200onHandleConfigIoAF18A(config));
        }
        return beaconConfigListenerValueOf;
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconConfig
    @Nullable
    public synchronized MaBeaconConfig.BeaconConfigListener unregisterListener(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return valueOf(this.listeners.remove(name));
    }
}
