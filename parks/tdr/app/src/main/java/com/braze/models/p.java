package com.braze.models;

import com.braze.models.p;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class p implements IPutIntoJson {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f14834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f14835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Double f14836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14837d;

    public p(q qVar, double d5, Double d6, boolean z4) {
        t.f(qVar, "sessionId");
        this.f14834a = qVar;
        this.f14835b = d5;
        ((n) this).f14836c = d6;
        this.f14837d = z4;
    }

    public static final String a(double d5, p pVar) {
        return "End time '" + d5 + "' for session is less than the start time '" + pVar.f14835b + "' for this session.";
    }

    public static final String c() {
        return "Caught exception creating Session Json.";
    }

    public final long d() {
        Double dE = e();
        if (dE == null) {
            return -1L;
        }
        final double dDoubleValue = dE.doubleValue();
        long j5 = (long) (dDoubleValue - this.f14835b);
        if (j5 < 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: N2.m
                public final Object invoke() {
                    return p.a(dDoubleValue, this);
                }
            }, 6, (Object) null);
        }
        return j5;
    }

    public Double e() {
        return this.f14836c;
    }

    public final q f() {
        return this.f14834a;
    }

    public final double g() {
        return this.f14835b;
    }

    public final boolean h() {
        return this.f14837d;
    }

    public String toString() {
        return "\nSession(sessionId=" + this.f14834a + ", startTime=" + this.f14835b + ", endTime=" + e() + ", isSealed=" + this.f14837d + ", duration=" + d() + ")";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONObject getJsonKey() throws NoWhenBranchMatchedException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("session_id", this.f14834a);
            jSONObject.put("start_time", this.f14835b);
            jSONObject.put("is_sealed", this.f14837d);
            if (e() != null) {
                jSONObject.put("end_time", e());
                return jSONObject;
            }
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: N2.l
                public final Object invoke() {
                    return p.c();
                }
            }, 4, (Object) null);
        }
        return jSONObject;
    }

    public p(JSONObject jSONObject) throws JSONException {
        t.f(jSONObject, "sessionData");
        String string = jSONObject.getString("session_id");
        t.e(string, "getString(...)");
        t.f(string, "sessionId");
        UUID uuidFromString = UUID.fromString(string);
        t.e(uuidFromString, "fromString(...)");
        this.f14834a = new q(uuidFromString);
        this.f14835b = jSONObject.getDouble("start_time");
        this.f14837d = jSONObject.getBoolean("is_sealed");
        this.f14836c = JsonUtils.getDoubleOrNull(jSONObject, "end_time");
    }
}
