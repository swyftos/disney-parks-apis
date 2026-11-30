package com.braze.storage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DeviceKey;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.support.StringUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.security.NoSuchAlgorithmException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public final class s0 extends b {
    public static final r0 f = new r0();
    public final BrazeConfigurationProvider b;
    public final SharedPreferences c;
    public final SharedPreferences d;
    public com.braze.models.outgoing.h e;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public s0(Context context, String str, String str2) throws NoWhenBranchMatchedException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new BrazeConfigurationProvider(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.storage.device_cache.v3" + StringUtils.getCacheFileSuffix(context, str, str2), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.c = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.braze.storage.device_cache.metadata" + StringUtils.getCacheFileSuffix(context, str, str2), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
        this.d = sharedPreferences2;
    }

    public static final String a(boolean z, boolean z2) {
        return "Exporting the full device due to either: shouldShouldFullDeviceOnNextExport: " + z + ", shouldReportPushPermissionsAsGranted: " + z2;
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
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: vf.q4
            public final Object invoke() {
                return com.braze.storage.s0.f();
            }
        }, 6, (Object) null);
        this.d.edit().putBoolean("sfone", true).apply();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final com.braze.models.outgoing.h c() throws NoWhenBranchMatchedException {
        JSONObject jSONObjectA;
        String str = "{}";
        JSONObject jSONObject = new JSONObject();
        com.braze.models.outgoing.h hVar = this.e;
        JSONObject key = hVar != null ? hVar.getKey() : new JSONObject();
        try {
            String string = this.c.getString("cached_device", "{}");
            if (string != null) {
                str = string;
            }
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.s4
                public final Object invoke() {
                    return com.braze.storage.s0.h();
                }
            }, 4, (Object) null);
        }
        r0 r0Var = f;
        SharedPreferences sharedPreferences = this.d;
        int i = Build.VERSION.SDK_INT;
        final boolean zA = r0Var.a(jSONObject, key, sharedPreferences.getInt("ldov", i), i);
        final boolean z = this.d.getBoolean("sfone", false);
        if (z || zA) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: vf.t4
                public final Object invoke() {
                    return com.braze.storage.s0.a(z, zA);
                }
            }, 7, (Object) null);
            jSONObjectA = r0Var.a(new JSONObject(), key);
        } else {
            jSONObjectA = r0Var.a(jSONObject, key);
        }
        if (jSONObjectA == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: vf.u4
                public final Object invoke() {
                    return com.braze.storage.s0.i();
                }
            }, 7, (Object) null);
            return this.e;
        }
        BrazeConfigurationProvider brazeConfigurationProvider = this.b;
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter(jSONObjectA, "jsonObject");
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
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
            switch (com.braze.models.outgoing.f.a[deviceKey.ordinal()]) {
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
                    if (optionalString7 != null && !StringsKt.isBlank(optionalString7)) {
                        str2 = optionalString7;
                    }
                    break;
                case 6:
                    optionalString3 = JsonUtils.getOptionalString(jSONObjectA, key2);
                    break;
                case 7:
                    if (jSONObjectA.has(key2)) {
                        boolValueOf = Boolean.valueOf(jSONObjectA.optBoolean(key2, true));
                    }
                    Unit unit = Unit.INSTANCE;
                    break;
                case 8:
                    if (jSONObjectA.has(key2)) {
                        boolValueOf2 = Boolean.valueOf(jSONObjectA.optBoolean(key2, false));
                    }
                    Unit unit2 = Unit.INSTANCE;
                    break;
                case 9:
                    optionalString6 = JsonUtils.getOptionalString(jSONObjectA, key2);
                    break;
                case 10:
                    if (jSONObjectA.has(key2)) {
                        boolValueOf3 = Boolean.valueOf(jSONObjectA.optBoolean(key2));
                    }
                    Unit unit3 = Unit.INSTANCE;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        com.braze.models.outgoing.h hVar2 = new com.braze.models.outgoing.h(brazeConfigurationProvider, optionalString, optionalString2, str2, optionalString3, optionalString4, optionalString5, boolValueOf, boolValueOf2, optionalString6, boolValueOf3);
        if (zA) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: vf.v4
                public final Object invoke() {
                    return com.braze.storage.s0.j();
                }
            }, 6, (Object) null);
            hVar2.l = true;
        }
        return hVar2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void c(com.braze.models.outgoing.h hVar, boolean z) throws NoWhenBranchMatchedException {
        String str = "{}";
        Intrinsics.checkNotNullParameter(hVar, "outboundObject");
        if (z) {
            try {
                String string = this.c.getString("cached_device", "{}");
                if (string != null) {
                    str = string;
                }
                JSONObject jSONObject = new JSONObject(str);
                JSONObject key = hVar.getKey();
                SharedPreferences.Editor editorEdit = this.c.edit();
                JSONObject jSONObjectMergeJsonObjects = JsonUtils.mergeJsonObjects(jSONObject, key);
                editorEdit.putString("cached_device", jSONObjectMergeJsonObjects == null ? jSONObjectMergeJsonObjects.toString() : JSONObjectInstrumentation.toString(jSONObjectMergeJsonObjects)).apply();
                this.d.edit().putBoolean("sfone", false).putInt("ldov", Build.VERSION.SDK_INT).apply();
            } catch (JSONException e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.r4
                    public final Object invoke() {
                        return com.braze.storage.s0.d();
                    }
                }, 4, (Object) null);
            }
        }
    }
}
