package com.braze.storage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DeviceKey;
import com.braze.storage.v0;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.support.StringUtils;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class v0 extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u0 f24794f = new u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BrazeConfigurationProvider f24795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f24796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f24797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.braze.models.outgoing.h f24798e;

    public v0(Context context, String str, String str2) throws NoSuchAlgorithmException {
        C4448t.f(context, "context");
        this.f24795b = new BrazeConfigurationProvider(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.storage.device_cache.v3" + StringUtils.getCacheFileSuffix(context, str, str2), 0);
        C4448t.e(sharedPreferences, "getSharedPreferences(...)");
        this.f24796c = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.braze.storage.device_cache.metadata" + StringUtils.getCacheFileSuffix(context, str, str2), 0);
        C4448t.e(sharedPreferences2, "getSharedPreferences(...)");
        this.f24797d = sharedPreferences2;
    }

    public static final String a(boolean z10, boolean z11) {
        return "Exporting the full device due to either: shouldShouldFullDeviceOnNextExport: " + z10 + ", shouldReportPushPermissionsAsGranted: " + z11;
    }

    public static final String d() {
        return "Caught exception confirming and unlocking device cache.";
    }

    public static final String f() {
        return "Sending full device on next export but keeping cache intact.";
    }

    public static final String h() {
        return "Caught exception confirming and unlocking JSON objects.";
    }

    public static final String i() {
        return "Failed to generate diff between the cached and live device. Returning the live device.";
    }

    public static final String j() {
        return "Remote Notification Enabled changed to true. Updating user subscription.";
    }

    public final void e() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: a3.g3
            @Override // Ka.a
            public final Object invoke() {
                return v0.f();
            }
        }, 6, (Object) null);
        this.f24797d.edit().putBoolean("sfone", true).apply();
    }

    @Override // com.braze.storage.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final com.braze.models.outgoing.h c() {
        JSONObject jsonObject;
        String str = "{}";
        JSONObject jSONObject = new JSONObject();
        com.braze.models.outgoing.h hVar = this.f24798e;
        JSONObject key = hVar != null ? hVar.getKey() : new JSONObject();
        try {
            String string = this.f24796c.getString("cached_device", "{}");
            if (string != null) {
                str = string;
            }
            jSONObject = new JSONObject(str);
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.i3
                @Override // Ka.a
                public final Object invoke() {
                    return v0.h();
                }
            }, 4, (Object) null);
        }
        u0 u0Var = f24794f;
        SharedPreferences sharedPreferences = this.f24797d;
        int i10 = Build.VERSION.SDK_INT;
        final boolean zA = u0Var.a(jSONObject, key, sharedPreferences.getInt("ldov", i10), i10);
        final boolean z10 = this.f24797d.getBoolean("sfone", false);
        if (z10 || zA) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.j3
                @Override // Ka.a
                public final Object invoke() {
                    return v0.a(z10, zA);
                }
            }, 7, (Object) null);
            jsonObject = u0Var.a(new JSONObject(), key);
        } else {
            jsonObject = u0Var.a(jSONObject, key);
        }
        if (jsonObject == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.k3
                @Override // Ka.a
                public final Object invoke() {
                    return v0.i();
                }
            }, 7, (Object) null);
            return this.f24798e;
        }
        BrazeConfigurationProvider configurationProvider = this.f24795b;
        C4448t.f(configurationProvider, "configurationProvider");
        C4448t.f(jsonObject, "jsonObject");
        C4448t.f(configurationProvider, "configurationProvider");
        String optionalString = null;
        String optionalString2 = null;
        String str2 = null;
        String optionalString3 = null;
        String optionalString4 = null;
        String optionalString5 = null;
        Boolean boolValueOf = null;
        Boolean boolValueOf2 = null;
        String optionalString6 = null;
        Boolean boolValueOf3 = null;
        for (DeviceKey deviceKey : DeviceKey.getEntries()) {
            String key2 = deviceKey.getKey();
            switch (com.braze.models.outgoing.f.f24287a[deviceKey.ordinal()]) {
                case 1:
                    optionalString5 = JsonUtils.getOptionalString(jsonObject, key2);
                    break;
                case 2:
                    optionalString2 = JsonUtils.getOptionalString(jsonObject, key2);
                    break;
                case 3:
                    optionalString = JsonUtils.getOptionalString(jsonObject, key2);
                    break;
                case 4:
                    optionalString4 = JsonUtils.getOptionalString(jsonObject, key2);
                    break;
                case 5:
                    String optionalString7 = JsonUtils.getOptionalString(jsonObject, key2);
                    if (optionalString7 != null && !Ua.s.i0(optionalString7)) {
                        str2 = optionalString7;
                    }
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    optionalString3 = JsonUtils.getOptionalString(jsonObject, key2);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (jsonObject.has(key2)) {
                        boolValueOf = Boolean.valueOf(jsonObject.optBoolean(key2, true));
                    }
                    G g10 = G.f62060a;
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (jsonObject.has(key2)) {
                        boolValueOf2 = Boolean.valueOf(jsonObject.optBoolean(key2, false));
                    }
                    G g11 = G.f62060a;
                    break;
                case 9:
                    optionalString6 = JsonUtils.getOptionalString(jsonObject, key2);
                    break;
                case 10:
                    if (jsonObject.has(key2)) {
                        boolValueOf3 = Boolean.valueOf(jsonObject.optBoolean(key2));
                    }
                    G g12 = G.f62060a;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        com.braze.models.outgoing.h hVar2 = new com.braze.models.outgoing.h(configurationProvider, optionalString, optionalString2, str2, optionalString3, optionalString4, optionalString5, boolValueOf, boolValueOf2, optionalString6, boolValueOf3);
        if (zA) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: a3.l3
                @Override // Ka.a
                public final Object invoke() {
                    return v0.j();
                }
            }, 6, (Object) null);
            hVar2.f24300l = true;
        }
        return hVar2;
    }

    @Override // com.braze.storage.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void c(com.braze.models.outgoing.h outboundObject, boolean z10) {
        String str = "{}";
        C4448t.f(outboundObject, "outboundObject");
        if (z10) {
            try {
                String string = this.f24796c.getString("cached_device", "{}");
                if (string != null) {
                    str = string;
                }
                this.f24796c.edit().putString("cached_device", JsonUtils.mergeJsonObjects(new JSONObject(str), outboundObject.getKey()).toString()).apply();
                this.f24797d.edit().putBoolean("sfone", false).putInt("ldov", Build.VERSION.SDK_INT).apply();
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.h3
                    @Override // Ka.a
                    public final Object invoke() {
                        return v0.d();
                    }
                }, 4, (Object) null);
            }
        }
    }
}
