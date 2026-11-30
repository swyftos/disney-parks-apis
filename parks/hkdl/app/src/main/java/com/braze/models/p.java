package com.braze.models;

import com.braze.models.p;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class p implements IPutIntoJson {
    public final q a;
    public final double b;
    public Double c;
    public boolean d;

    public p(q qVar, double d, Double d2, boolean z) {
        Intrinsics.checkNotNullParameter(qVar, "sessionId");
        this.a = qVar;
        this.b = d;
        ((n) this).c = d2;
        this.d = z;
    }

    public static final String a(double d, p pVar) {
        return "End time '" + d + "' for session is less than the start time '" + pVar.b + "' for this session.";
    }

    public static final String b() {
        return "Caught exception creating Session Json.";
    }

    public final long c() {
        Double d = d();
        if (d == null) {
            return -1L;
        }
        final double dDoubleValue = d.doubleValue();
        long j = (long) (dDoubleValue - this.b);
        if (j < 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: gf.m
                public final Object invoke() {
                    return p.a(dDoubleValue, this);
                }
            }, 6, (Object) null);
        }
        return j;
    }

    public Double d() {
        return this.c;
    }

    public final q e() {
        return this.a;
    }

    public final double f() {
        return this.b;
    }

    public final boolean g() {
        return this.d;
    }

    public String toString() {
        return "\nSession(sessionId=" + this.a + ", startTime=" + this.b + ", endTime=" + d() + ", isSealed=" + this.d + ", duration=" + c() + ")";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONObject getValue() throws NoWhenBranchMatchedException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("session_id", this.a);
            jSONObject.put("start_time", this.b);
            jSONObject.put("is_sealed", this.d);
            if (d() == null) {
                return jSONObject;
            }
            jSONObject.put("end_time", d());
            return jSONObject;
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: gf.l
                public final Object invoke() {
                    return p.b();
                }
            }, 4, (Object) null);
            return jSONObject;
        }
    }

    public p(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "sessionData");
        String string = jSONObject.getString("session_id");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Intrinsics.checkNotNullParameter(string, "sessionId");
        UUID uuidFromString = UUID.fromString(string);
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
        this.a = new q(uuidFromString);
        this.b = jSONObject.getDouble("start_time");
        this.d = jSONObject.getBoolean("is_sealed");
        this.c = JsonUtils.getDoubleOrNull(jSONObject, "end_time");
    }
}
