package com.braze.managers;

import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c1 {
    public static final String b() {
        return "Error getting required SDK debugging fields in SdkDebugManager. Disabling SDK debugging.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:13:0x002d A[Catch: JSONException -> 0x001f, TryCatch #0 {JSONException -> 0x001f, blocks: (B:4:0x0014, B:11:0x0025, B:13:0x002d, B:14:0x0033, B:16:0x0039, B:17:0x0043, B:19:0x0069, B:24:0x0085, B:26:0x0089, B:28:0x0095, B:23:0x0073), top: B:35:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039 A[Catch: JSONException -> 0x001f, TryCatch #0 {JSONException -> 0x001f, blocks: (B:4:0x0014, B:11:0x0025, B:13:0x002d, B:14:0x0033, B:16:0x0039, B:17:0x0043, B:19:0x0069, B:24:0x0085, B:26:0x0089, B:28:0x0095, B:23:0x0073), top: B:35:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0073 A[Catch: JSONException -> 0x001f, TryCatch #0 {JSONException -> 0x001f, blocks: (B:4:0x0014, B:11:0x0025, B:13:0x002d, B:14:0x0033, B:16:0x0039, B:17:0x0043, B:19:0x0069, B:24:0x0085, B:26:0x0089, B:28:0x0095, B:23:0x0073), top: B:35:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    public final d1 a(final JSONObject jSONObject, boolean z4) throws NoWhenBranchMatchedException {
        Long l5;
        kotlin.jvm.internal.t.f(jSONObject, "jsonData");
        d1 d1Var = new d1();
        boolean z5 = true;
        boolean z6 = false;
        if (z4) {
            d1Var.f14582a = z;
            if (jSONObject.has("authorization_code")) {
                d1Var.f14584c = jSONObject.getString("authorization_code");
            }
            if (jSONObject.has("expiration_time")) {
                d1Var.f14583b = Long.valueOf(jSONObject.getLong("expiration_time"));
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("batching_config");
            d1Var.f14585d = jSONObject2.getLong("flush_interval_size");
            d1Var.f14586e = jSONObject2.getLong("flush_interval_seconds");
            long j5 = jSONObject2.getLong("max_payload_size");
            d1Var.f14587f = j5;
            if (d1Var.f14585d > 0) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.S
                    public final Object invoke() {
                        return com.braze.managers.c1.a(jSONObject);
                    }
                }, 7, (Object) null);
                z6 = true;
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.S
                    public final Object invoke() {
                        return com.braze.managers.c1.a(jSONObject);
                    }
                }, 7, (Object) null);
                z6 = true;
            }
            l5 = d1Var.f14583b;
            if (l5 != null) {
                z5 = z6;
            } else {
                z5 = z6;
            }
        } else {
            try {
                boolean z7 = jSONObject.getBoolean("enabled");
                d1Var.f14582a = z7;
                if (jSONObject.has("authorization_code")) {
                    d1Var.f14584c = jSONObject.getString("authorization_code");
                }
                if (jSONObject.has("expiration_time")) {
                    d1Var.f14583b = Long.valueOf(jSONObject.getLong("expiration_time"));
                }
                JSONObject jSONObject3 = jSONObject.getJSONObject("batching_config");
                d1Var.f14585d = jSONObject3.getLong("flush_interval_size");
                d1Var.f14586e = jSONObject3.getLong("flush_interval_seconds");
                long j6 = jSONObject3.getLong("max_payload_size");
                d1Var.f14587f = j6;
                if (d1Var.f14585d > 0 || d1Var.f14586e <= 0 || j6 <= 0) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.S
                        public final Object invoke() {
                            return com.braze.managers.c1.a(jSONObject);
                        }
                    }, 7, (Object) null);
                    z6 = true;
                }
                l5 = d1Var.f14583b;
                if (l5 != null || l5.longValue() >= DateTimeUtils.nowInSeconds()) {
                    z5 = z6;
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.T
                        public final Object invoke() {
                            return com.braze.managers.c1.a();
                        }
                    }, 7, (Object) null);
                }
            } catch (JSONException e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: M2.U
                    public final Object invoke() {
                        return com.braze.managers.c1.b();
                    }
                }, 4, (Object) null);
            }
        }
        return z5 ? new d1() : d1Var;
    }

    public static final String a(JSONObject jSONObject) {
        return "sdkDebuggerObject contains invalid values. Disabling SDK debugging. " + jSONObject;
    }

    public static final String a() {
        return "SDK Debugger expiration time is in the past. Disabling SDK debugging.";
    }
}
