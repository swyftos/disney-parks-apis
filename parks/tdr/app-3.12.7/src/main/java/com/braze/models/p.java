package com.braze.models;

import com.braze.models.p;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class p implements IPutIntoJson {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f24312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f24313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Double f24314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f24315d;

    public p(q sessionId, double d10, Double d11, boolean z10) {
        C4448t.f(sessionId, "sessionId");
        this.f24312a = sessionId;
        this.f24313b = d10;
        ((n) this).f24314c = d11;
        this.f24315d = z10;
    }

    public static final String a(double d10, p pVar) {
        return "End time '" + d10 + "' for session is less than the start time '" + pVar.f24313b + "' for this session.";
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
        long j10 = (long) (dDoubleValue - this.f24313b);
        if (j10 < 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.m
                @Override // Ka.a
                public final Object invoke() {
                    return p.a(dDoubleValue, this);
                }
            }, 6, (Object) null);
        }
        return j10;
    }

    public Double e() {
        return this.f24314c;
    }

    public final q f() {
        return this.f24312a;
    }

    public final double g() {
        return this.f24313b;
    }

    public final boolean h() {
        return this.f24315d;
    }

    public String toString() {
        return "\nSession(sessionId=" + this.f24312a + ", startTime=" + this.f24313b + ", endTime=" + e() + ", isSealed=" + this.f24315d + ", duration=" + d() + ")";
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONObject getValue() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("session_id", this.f24312a);
            jSONObject.put("start_time", this.f24313b);
            jSONObject.put("is_sealed", this.f24315d);
            if (e() != null) {
                jSONObject.put("end_time", e());
                return jSONObject;
            }
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: M2.l
                @Override // Ka.a
                public final Object invoke() {
                    return p.c();
                }
            }, 4, (Object) null);
        }
        return jSONObject;
    }

    public p(JSONObject sessionData) throws JSONException {
        C4448t.f(sessionData, "sessionData");
        String sessionId = sessionData.getString("session_id");
        C4448t.e(sessionId, "getString(...)");
        C4448t.f(sessionId, "sessionId");
        UUID uuidFromString = UUID.fromString(sessionId);
        C4448t.e(uuidFromString, "fromString(...)");
        this.f24312a = new q(uuidFromString);
        this.f24313b = sessionData.getDouble("start_time");
        this.f24315d = sessionData.getBoolean("is_sealed");
        this.f24314c = JsonUtils.getDoubleOrNull(sessionData, "end_time");
    }
}
