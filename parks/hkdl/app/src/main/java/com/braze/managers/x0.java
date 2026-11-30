package com.braze.managers;

import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class x0 {
    public static final String b() {
        return "Error getting required SDK debugging fields in SdkDebugManager. Disabling SDK debugging.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:13:0x002d A[Catch: JSONException -> 0x001f, TryCatch #0 {JSONException -> 0x001f, blocks: (B:4:0x0014, B:11:0x0025, B:13:0x002d, B:14:0x0033, B:16:0x0039, B:17:0x0043, B:19:0x0069, B:24:0x0085, B:26:0x0089, B:28:0x0095, B:23:0x0073), top: B:35:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039 A[Catch: JSONException -> 0x001f, TryCatch #0 {JSONException -> 0x001f, blocks: (B:4:0x0014, B:11:0x0025, B:13:0x002d, B:14:0x0033, B:16:0x0039, B:17:0x0043, B:19:0x0069, B:24:0x0085, B:26:0x0089, B:28:0x0095, B:23:0x0073), top: B:35:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0073 A[Catch: JSONException -> 0x001f, TryCatch #0 {JSONException -> 0x001f, blocks: (B:4:0x0014, B:11:0x0025, B:13:0x002d, B:14:0x0033, B:16:0x0039, B:17:0x0043, B:19:0x0069, B:24:0x0085, B:26:0x0089, B:28:0x0095, B:23:0x0073), top: B:35:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    public final y0 a(final JSONObject jSONObject, boolean z) throws NoWhenBranchMatchedException {
        Long l;
        Intrinsics.checkNotNullParameter(jSONObject, "jsonData");
        y0 y0Var = new y0();
        boolean z2 = true;
        boolean z3 = false;
        if (z) {
            y0Var.a = z;
            if (jSONObject.has("authorization_code")) {
                y0Var.c = jSONObject.getString("authorization_code");
            }
            if (jSONObject.has("expiration_time")) {
                y0Var.b = Long.valueOf(jSONObject.getLong("expiration_time"));
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("batching_config");
            y0Var.d = jSONObject2.getLong("flush_interval_size");
            y0Var.e = jSONObject2.getLong("flush_interval_seconds");
            long j = jSONObject2.getLong("max_payload_size");
            y0Var.f = j;
            if (y0Var.d > 0) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.v7
                    public final Object invoke() {
                        return com.braze.managers.x0.a(jSONObject);
                    }
                }, 7, (Object) null);
                z3 = true;
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.v7
                    public final Object invoke() {
                        return com.braze.managers.x0.a(jSONObject);
                    }
                }, 7, (Object) null);
                z3 = true;
            }
            l = y0Var.b;
            if (l != null) {
                z2 = z3;
            } else {
                z2 = z3;
            }
        } else {
            try {
                boolean z4 = jSONObject.getBoolean("enabled");
                y0Var.a = z4;
                if (jSONObject.has("authorization_code")) {
                    y0Var.c = jSONObject.getString("authorization_code");
                }
                if (jSONObject.has("expiration_time")) {
                    y0Var.b = Long.valueOf(jSONObject.getLong("expiration_time"));
                }
                JSONObject jSONObject3 = jSONObject.getJSONObject("batching_config");
                y0Var.d = jSONObject3.getLong("flush_interval_size");
                y0Var.e = jSONObject3.getLong("flush_interval_seconds");
                long j2 = jSONObject3.getLong("max_payload_size");
                y0Var.f = j2;
                if (y0Var.d > 0 || y0Var.e <= 0 || j2 <= 0) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.v7
                        public final Object invoke() {
                            return com.braze.managers.x0.a(jSONObject);
                        }
                    }, 7, (Object) null);
                    z3 = true;
                }
                l = y0Var.b;
                if (l != null || l.longValue() >= DateTimeUtils.nowInSeconds()) {
                    z2 = z3;
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.w7
                        public final Object invoke() {
                            return com.braze.managers.x0.a();
                        }
                    }, 7, (Object) null);
                }
            } catch (JSONException e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ff.x7
                    public final Object invoke() {
                        return com.braze.managers.x0.b();
                    }
                }, 4, (Object) null);
            }
        }
        return z2 ? new y0() : y0Var;
    }

    public static final String a(JSONObject jSONObject) {
        return "sdkDebuggerObject contains invalid values. Disabling SDK debugging. " + jSONObject;
    }

    public static final String a() {
        return "SDK Debugger expiration time is in the past. Disabling SDK debugging.";
    }
}
