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
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONException;
import org.json.JSONObject;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class v0 extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u0 f15316f = new u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BrazeConfigurationProvider f15317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f15318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f15319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.braze.models.outgoing.h f15320e;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public v0(Context context, String str, String str2) throws NoWhenBranchMatchedException, NoSuchAlgorithmException {
        kotlin.jvm.internal.t.f(context, "context");
        this.f15317b = new BrazeConfigurationProvider(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.storage.device_cache.v3" + StringUtils.getCacheFileSuffix(context, str, str2), 0);
        kotlin.jvm.internal.t.e(sharedPreferences, "getSharedPreferences(...)");
        this.f15318c = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.braze.storage.device_cache.metadata" + StringUtils.getCacheFileSuffix(context, str, str2), 0);
        kotlin.jvm.internal.t.e(sharedPreferences2, "getSharedPreferences(...)");
        this.f15319d = sharedPreferences2;
    }

    public static final String a(boolean z4, boolean z5) {
        return "Exporting the full device due to either: shouldShouldFullDeviceOnNextExport: " + z4 + ", shouldReportPushPermissionsAsGranted: " + z5;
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
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.g3
            public final Object invoke() {
                return v0.f();
            }
        }, 6, (Object) null);
        this.f15319d.edit().putBoolean("sfone", true).apply();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final com.braze.models.outgoing.h c() throws NoWhenBranchMatchedException {
        JSONObject jSONObjectA;
        String str = "{}";
        JSONObject jSONObject = new JSONObject();
        com.braze.models.outgoing.h hVar = this.f15320e;
        JSONObject key = hVar != null ? hVar.getKey() : new JSONObject();
        try {
            String string = this.f15318c.getString("cached_device", "{}");
            if (string != null) {
                str = string;
            }
            jSONObject = new JSONObject(str);
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.i3
                public final Object invoke() {
                    return v0.h();
                }
            }, 4, (Object) null);
        }
        u0 u0Var = f15316f;
        SharedPreferences sharedPreferences = this.f15319d;
        int i5 = Build.VERSION.SDK_INT;
        final boolean zA = u0Var.a(jSONObject, key, sharedPreferences.getInt("ldov", i5), i5);
        final boolean z4 = this.f15319d.getBoolean("sfone", false);
        if (z4 || zA) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.j3
                public final Object invoke() {
                    return v0.a(z4, zA);
                }
            }, 7, (Object) null);
            jSONObjectA = u0Var.a(new JSONObject(), key);
        } else {
            jSONObjectA = u0Var.a(jSONObject, key);
        }
        if (jSONObjectA == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.k3
                public final Object invoke() {
                    return v0.i();
                }
            }, 7, (Object) null);
            return this.f15320e;
        }
        BrazeConfigurationProvider brazeConfigurationProvider = this.f15317b;
        kotlin.jvm.internal.t.f(brazeConfigurationProvider, "configurationProvider");
        kotlin.jvm.internal.t.f(jSONObjectA, "jsonObject");
        kotlin.jvm.internal.t.f(brazeConfigurationProvider, "configurationProvider");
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
            switch (com.braze.models.outgoing.f.f14809a[deviceKey.ordinal()]) {
                case 1:
                    optionalString5 = JsonUtils.getOptionalString(jSONObjectA, key2);
                    break;
                case 2:
                    optionalString2 = JsonUtils.getOptionalString(jSONObjectA, key2);
                    break;
                case 3:
                    optionalString = JsonUtils.getOptionalString(jSONObjectA, key2);
                    break;
                case 4:
                    optionalString4 = JsonUtils.getOptionalString(jSONObjectA, key2);
                    break;
                case 5:
                    String optionalString7 = JsonUtils.getOptionalString(jSONObjectA, key2);
                    if (optionalString7 != null && !Ua.s.i0(optionalString7)) {
                        str2 = optionalString7;
                    }
                    break;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    optionalString3 = JsonUtils.getOptionalString(jSONObjectA, key2);
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (jSONObjectA.has(key2)) {
                        boolValueOf = Boolean.valueOf(jSONObjectA.optBoolean(key2, true));
                    }
                    G g5 = G.a;
                    break;
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (jSONObjectA.has(key2)) {
                        boolValueOf2 = Boolean.valueOf(jSONObjectA.optBoolean(key2, false));
                    }
                    G g6 = G.a;
                    break;
                case 9:
                    optionalString6 = JsonUtils.getOptionalString(jSONObjectA, key2);
                    break;
                case 10:
                    if (jSONObjectA.has(key2)) {
                        boolValueOf3 = Boolean.valueOf(jSONObjectA.optBoolean(key2));
                    }
                    G g7 = G.a;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        com.braze.models.outgoing.h hVar2 = new com.braze.models.outgoing.h(brazeConfigurationProvider, optionalString, optionalString2, str2, optionalString3, optionalString4, optionalString5, boolValueOf, boolValueOf2, optionalString6, boolValueOf3);
        if (zA) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.l3
                public final Object invoke() {
                    return v0.j();
                }
            }, 6, (Object) null);
            hVar2.f14822l = true;
        }
        return hVar2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void c(com.braze.models.outgoing.h hVar, boolean z4) throws NoWhenBranchMatchedException {
        String str = "{}";
        kotlin.jvm.internal.t.f(hVar, "outboundObject");
        if (z4) {
            try {
                String string = this.f15318c.getString("cached_device", "{}");
                if (string != null) {
                    str = string;
                }
                this.f15318c.edit().putString("cached_device", JsonUtils.mergeJsonObjects(new JSONObject(str), hVar.getKey()).toString()).apply();
                this.f15319d.edit().putBoolean("sfone", false).putInt("ldov", Build.VERSION.SDK_INT).apply();
            } catch (JSONException e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.h3
                    public final Object invoke() {
                        return v0.d();
                    }
                }, 4, (Object) null);
            }
        }
    }
}
