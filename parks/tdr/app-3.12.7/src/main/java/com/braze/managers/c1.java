package com.braze.managers;

import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c1 {
    public static final String b() {
        return "Error getting required SDK debugging fields in SdkDebugManager. Disabling SDK debugging.";
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d A[Catch: JSONException -> 0x001f, TryCatch #0 {JSONException -> 0x001f, blocks: (B:4:0x0014, B:11:0x0025, B:13:0x002d, B:14:0x0033, B:16:0x0039, B:17:0x0043, B:19:0x0069, B:24:0x0085, B:26:0x0089, B:28:0x0095, B:23:0x0073), top: B:35:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039 A[Catch: JSONException -> 0x001f, TryCatch #0 {JSONException -> 0x001f, blocks: (B:4:0x0014, B:11:0x0025, B:13:0x002d, B:14:0x0033, B:16:0x0039, B:17:0x0043, B:19:0x0069, B:24:0x0085, B:26:0x0089, B:28:0x0095, B:23:0x0073), top: B:35:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0073 A[Catch: JSONException -> 0x001f, TryCatch #0 {JSONException -> 0x001f, blocks: (B:4:0x0014, B:11:0x0025, B:13:0x002d, B:14:0x0033, B:16:0x0039, B:17:0x0043, B:19:0x0069, B:24:0x0085, B:26:0x0089, B:28:0x0095, B:23:0x0073), top: B:35:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    public final d1 a(final JSONObject jsonData, boolean z10) {
        Long l10;
        C4448t.f(jsonData, "jsonData");
        d1 d1Var = new d1();
        boolean z11 = true;
        boolean z12 = false;
        if (z10) {
            d1Var.f24060a = z;
            if (jsonData.has("authorization_code")) {
                d1Var.f24062c = jsonData.getString("authorization_code");
            }
            if (jsonData.has("expiration_time")) {
                d1Var.f24061b = Long.valueOf(jsonData.getLong("expiration_time"));
            }
            JSONObject jSONObject = jsonData.getJSONObject("batching_config");
            d1Var.f24063d = jSONObject.getLong("flush_interval_size");
            d1Var.f24064e = jSONObject.getLong("flush_interval_seconds");
            long j10 = jSONObject.getLong("max_payload_size");
            d1Var.f24065f = j10;
            if (d1Var.f24063d > 0) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.S
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.c1.a(jsonData);
                    }
                }, 7, (Object) null);
                z12 = true;
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.S
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.c1.a(jsonData);
                    }
                }, 7, (Object) null);
                z12 = true;
            }
            l10 = d1Var.f24061b;
            if (l10 != null) {
                z11 = z12;
            } else {
                z11 = z12;
            }
        } else {
            try {
                boolean z13 = jsonData.getBoolean("enabled");
                d1Var.f24060a = z13;
                if (jsonData.has("authorization_code")) {
                    d1Var.f24062c = jsonData.getString("authorization_code");
                }
                if (jsonData.has("expiration_time")) {
                    d1Var.f24061b = Long.valueOf(jsonData.getLong("expiration_time"));
                }
                JSONObject jSONObject2 = jsonData.getJSONObject("batching_config");
                d1Var.f24063d = jSONObject2.getLong("flush_interval_size");
                d1Var.f24064e = jSONObject2.getLong("flush_interval_seconds");
                long j11 = jSONObject2.getLong("max_payload_size");
                d1Var.f24065f = j11;
                if (d1Var.f24063d > 0 || d1Var.f24064e <= 0 || j11 <= 0) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.S
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.c1.a(jsonData);
                        }
                    }, 7, (Object) null);
                    z12 = true;
                }
                l10 = d1Var.f24061b;
                if (l10 != null || l10.longValue() >= DateTimeUtils.nowInSeconds()) {
                    z11 = z12;
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.T
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.c1.a();
                        }
                    }, 7, (Object) null);
                }
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: L2.U
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.c1.b();
                    }
                }, 4, (Object) null);
            }
        }
        return z11 ? new d1() : d1Var;
    }

    public static final String a(JSONObject jSONObject) {
        return "sdkDebuggerObject contains invalid values. Disabling SDK debugging. " + jSONObject;
    }

    public static final String a() {
        return "SDK Debugger expiration time is in the past. Disabling SDK debugging.";
    }
}
