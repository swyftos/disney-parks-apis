package com.adobe.marketing.mobile;

import ed.t;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public final class ExperienceEvent {
    private Map<String, Object> a;
    private Map<String, Object> b;
    private String c;
    private String d;
    private Map<String, Object> e;

    public static class Builder {
        private final ExperienceEvent a = new ExperienceEvent();
        private boolean b = false;

        private void e() {
            if (this.b) {
                throw new UnsupportedOperationException("ExperienceEvent - attempted to call methods on ExperienceEvent.Builder after build() was called");
            }
        }

        public ExperienceEvent a() {
            e();
            if (this.a.b == null) {
                t.f("Edge", "ExperienceEvent", "Unable to create the ExperienceEvent without required 'XdmSchema', use setXdmSchema API to set it.", new Object[0]);
                return null;
            }
            this.b = true;
            return this.a;
        }

        public Builder b(Map<String, Object> map) {
            e();
            this.a.a = map == null ? null : Utils.b(map);
            return this;
        }

        public Builder c(Map<String, Object> map) {
            return d(map, null);
        }

        public Builder d(Map<String, Object> map, String str) {
            e();
            this.a.b = map == null ? null : Utils.b(map);
            this.a.c = str;
            return this;
        }
    }

    public Map<String, Object> e() {
        Map<String, Object> map = this.b;
        return map != null ? Utils.b(map) : Collections.EMPTY_MAP;
    }

    Map<String, Object> f() {
        HashMap map = new HashMap();
        td.h.b(map, "data", this.a);
        Map<String, Object> map2 = this.b;
        if (map2 != null) {
            td.h.b(map, "xdm", map2);
        }
        HashMap map3 = new HashMap();
        if (!m.a(this.d)) {
            map3.put("datastreamIdOverride", this.d);
        }
        Map<String, Object> map4 = this.e;
        if (map4 != null) {
            map3.put("datastreamConfigOverride", map4);
        }
        if (!map3.isEmpty()) {
            map.put("config", map3);
        }
        if (!m.a(this.c)) {
            map.put("datasetId", this.c);
        }
        return map;
    }

    private ExperienceEvent() {
    }
}
