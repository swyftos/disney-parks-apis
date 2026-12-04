package com.braze.triggers.config;

import com.braze.models.IPutIntoJson;
import com.braze.support.BrazeLogger;
import com.braze.triggers.config.c;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c implements IPutIntoJson {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f15423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f15428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f15429g;

    public c(JSONObject jSONObject) {
        t.f(jSONObject, "json");
        this.f15423a = jSONObject.optLong("start_time", -1L);
        this.f15424b = jSONObject.optLong("end_time", -1L);
        this.f15425c = jSONObject.optInt("priority", 0);
        this.f15429g = jSONObject.optInt("min_seconds_since_last_trigger", -1);
        this.f15426d = jSONObject.optInt("delay", 0);
        this.f15427e = jSONObject.optInt("timeout", -1);
        this.f15428f = new b(jSONObject);
    }

    public static final String c() {
        return "Could not convert ScheduleConfig to JSON";
    }

    public final int d() {
        return this.f15426d;
    }

    public final b e() {
        return this.f15428f;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONObject getJsonKey() throws NoWhenBranchMatchedException {
        try {
            JSONObject jsonKey = this.f15428f.getJsonKey();
            if (jsonKey == null) {
                return null;
            }
            jsonKey.put("start_time", this.f15423a);
            jsonKey.put("end_time", this.f15424b);
            jsonKey.put("priority", this.f15425c);
            jsonKey.put("min_seconds_since_last_trigger", this.f15429g);
            jsonKey.put("timeout", this.f15427e);
            jsonKey.put("delay", this.f15426d);
            return jsonKey;
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: f3.b
                public final Object invoke() {
                    return c.c();
                }
            }, 4, (Object) null);
            return null;
        }
    }
}
