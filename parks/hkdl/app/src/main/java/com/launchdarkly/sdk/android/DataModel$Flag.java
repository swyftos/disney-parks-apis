package com.launchdarkly.sdk.android;

import com.google.gson.Gson;
import com.launchdarkly.sdk.EvaluationReason;
import com.launchdarkly.sdk.LDValue;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Instrumented
public final class DataModel$Flag {
    private final Long debugEventsUntilDate;
    private final Boolean deleted;
    private final Integer flagVersion;
    private final String key;
    private final String[] prerequisites;
    private final EvaluationReason reason;
    private final Boolean trackEvents;
    private final Boolean trackReason;
    private final LDValue value;
    private final Integer variation;
    private final int version;

    private DataModel$Flag(String str, LDValue lDValue, int i, Integer num, Integer num2, EvaluationReason evaluationReason, boolean z, boolean z2, Long l, String[] strArr, boolean z3) {
        this.key = str;
        this.value = lDValue;
        this.version = i;
        this.flagVersion = num;
        this.variation = num2;
        this.reason = evaluationReason;
        this.trackEvents = z ? Boolean.TRUE : null;
        this.trackReason = z2 ? Boolean.TRUE : null;
        this.debugEventsUntilDate = l;
        this.prerequisites = strArr;
        this.deleted = z3 ? Boolean.TRUE : null;
    }

    public static DataModel$Flag a(String str, int i) {
        return new DataModel$Flag(str, null, i, null, null, null, false, false, null, null, true);
    }

    public static DataModel$Flag b(String str) throws com.launchdarkly.sdk.json.g {
        try {
            Gson gsonA = lf0.a.a();
            return (DataModel$Flag) (gsonA == null ? gsonA.fromJson(str, DataModel$Flag.class) : GsonInstrumentation.fromJson(gsonA, str, DataModel$Flag.class));
        } catch (Exception e) {
            throw new com.launchdarkly.sdk.json.g(e);
        }
    }

    Long c() {
        return this.debugEventsUntilDate;
    }

    Integer d() {
        return this.flagVersion;
    }

    String e() {
        return this.key;
    }

    public boolean equals(Object obj) {
        if (obj instanceof DataModel$Flag) {
            DataModel$Flag dataModel$Flag = (DataModel$Flag) obj;
            if (Objects.equals(this.key, dataModel$Flag.key) && Objects.equals(this.value, dataModel$Flag.value) && this.version == dataModel$Flag.version && Objects.equals(this.variation, dataModel$Flag.variation) && Objects.equals(this.reason, dataModel$Flag.reason) && this.trackEvents == dataModel$Flag.trackEvents && this.trackReason == dataModel$Flag.trackReason && Objects.equals(this.debugEventsUntilDate, dataModel$Flag.debugEventsUntilDate) && Objects.equals(this.prerequisites, dataModel$Flag.prerequisites) && this.deleted == dataModel$Flag.deleted) {
                return true;
            }
        }
        return false;
    }

    String[] f() {
        return this.prerequisites;
    }

    EvaluationReason g() {
        return this.reason;
    }

    LDValue h() {
        return LDValue.p(this.value);
    }

    Integer i() {
        return this.variation;
    }

    int j() {
        return this.version;
    }

    int k() {
        Integer num = this.flagVersion;
        return num == null ? this.version : num.intValue();
    }

    boolean l() {
        Boolean bool = this.deleted;
        return bool != null && bool.booleanValue();
    }

    boolean m() {
        Boolean bool = this.trackEvents;
        return bool != null && bool.booleanValue();
    }

    boolean n() {
        Boolean bool = this.trackReason;
        return bool != null && bool.booleanValue();
    }

    public String o() {
        Gson gsonA = lf0.a.a();
        return gsonA == null ? gsonA.toJson(this) : GsonInstrumentation.toJson(gsonA, this);
    }

    public String toString() {
        return o();
    }

    public DataModel$Flag(String str, LDValue lDValue, int i, Integer num, Integer num2, boolean z, boolean z2, Long l, EvaluationReason evaluationReason, String[] strArr) {
        this(str, lDValue, i, num, num2, evaluationReason, z, z2, l, strArr, false);
    }
}
