package com.launchdarkly.sdk.android;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Instrumented
final class EnvironmentData {
    static final Type FLAGS_MAP_TYPE = new TypeToken<Map<String, DataModel$Flag>>() { // from class: com.launchdarkly.sdk.android.EnvironmentData.1
    }.getType();
    private final Map<String, DataModel$Flag> flags;

    public EnvironmentData() {
        this(new HashMap());
    }

    public static EnvironmentData a(String str) throws com.launchdarkly.sdk.json.g {
        try {
            Gson gsonA = lf0.a.a();
            Type type = FLAGS_MAP_TYPE;
            Map map = (Map) (gsonA == null ? gsonA.fromJson(str, type) : GsonInstrumentation.fromJson(gsonA, str, type));
            for (Map.Entry entry : map.entrySet()) {
                DataModel$Flag dataModel$Flag = (DataModel$Flag) entry.getValue();
                if (dataModel$Flag.e() == null) {
                    entry.setValue(new DataModel$Flag((String) entry.getKey(), dataModel$Flag.h(), dataModel$Flag.j(), dataModel$Flag.d(), dataModel$Flag.i(), dataModel$Flag.m(), dataModel$Flag.n(), dataModel$Flag.c(), dataModel$Flag.g(), dataModel$Flag.f()));
                }
            }
            return new EnvironmentData(map);
        } catch (Exception e) {
            throw new com.launchdarkly.sdk.json.g(e);
        }
    }

    public static EnvironmentData e(Map<String, DataModel$Flag> map) {
        return new EnvironmentData(map);
    }

    public Map<String, DataModel$Flag> b() {
        return new HashMap(this.flags);
    }

    public DataModel$Flag c(String str) {
        return this.flags.get(str);
    }

    public String d() {
        Gson gsonA = lf0.a.a();
        Map<String, DataModel$Flag> map = this.flags;
        return gsonA == null ? gsonA.toJson(map) : GsonInstrumentation.toJson(gsonA, map);
    }

    public Collection<DataModel$Flag> f() {
        return this.flags.values();
    }

    public EnvironmentData g(DataModel$Flag dataModel$Flag) {
        if (dataModel$Flag == null) {
            return this;
        }
        HashMap map = new HashMap(this.flags);
        map.put(dataModel$Flag.e(), dataModel$Flag);
        return new EnvironmentData(map);
    }

    private EnvironmentData(Map<String, DataModel$Flag> map) {
        this.flags = map == null ? new HashMap<>() : map;
    }
}
