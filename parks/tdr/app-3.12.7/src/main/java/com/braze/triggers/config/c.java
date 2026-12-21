package com.braze.triggers.config;

import com.braze.models.IPutIntoJson;
import com.braze.support.BrazeLogger;
import com.braze.triggers.config.c;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c implements IPutIntoJson {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f24904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f24905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f24906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f24907g;

    public c(JSONObject json) {
        C4448t.f(json, "json");
        this.f24901a = json.optLong("start_time", -1L);
        this.f24902b = json.optLong("end_time", -1L);
        this.f24903c = json.optInt("priority", 0);
        this.f24907g = json.optInt("min_seconds_since_last_trigger", -1);
        this.f24904d = json.optInt("delay", 0);
        this.f24905e = json.optInt("timeout", -1);
        this.f24906f = new b(json);
    }

    public static final String c() {
        return "Could not convert ScheduleConfig to JSON";
    }

    public final int d() {
        return this.f24904d;
    }

    public final b e() {
        return this.f24906f;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONObject getPropertiesJSONObject() {
        try {
            JSONObject value = this.f24906f.getPropertiesJSONObject();
            if (value == null) {
                return null;
            }
            value.put("start_time", this.f24901a);
            value.put("end_time", this.f24902b);
            value.put("priority", this.f24903c);
            value.put("min_seconds_since_last_trigger", this.f24907g);
            value.put("timeout", this.f24905e);
            value.put("delay", this.f24904d);
            return value;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: e3.b
                @Override // Ka.a
                public final Object invoke() {
                    return c.c();
                }
            }, 4, (Object) null);
            return null;
        }
    }
}
