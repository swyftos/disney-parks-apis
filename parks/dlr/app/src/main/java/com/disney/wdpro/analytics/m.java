package com.disney.wdpro.analytics;

import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class m {
    private Map<String, String> analyticsContext = q1.t();
    protected final a builder;

    public static class a {
        protected String action;
        protected List<Map.Entry<String, String>> contextEntries = n1.i();
        protected boolean removeNullValues;

        public a(String str) {
            this.action = str;
        }

        public a a(Map<String, String> map) {
            return (map == null || map.isEmpty()) ? this : b((Map.Entry[]) map.entrySet().toArray(new Map.Entry[map.size()]));
        }

        public a b(Map.Entry<String, String>... entryArr) {
            if (entryArr != null) {
                this.contextEntries.addAll(n1.l(entryArr));
            }
            return this;
        }

        public a c(String str, String str2) {
            if (str != null) {
                List<Map.Entry<String, String>> list = this.contextEntries;
                if (str2 == null) {
                    str2 = "";
                }
                list.add(q1.m(str, str2));
            }
            return this;
        }

        public m d() {
            return new m(this);
        }
    }

    protected m(a aVar) {
        this.builder = aVar;
        for (Map.Entry<String, String> entry : aVar.contextEntries) {
            if (!aVar.removeNullValues || entry.getValue() != null) {
                this.analyticsContext.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public String a() {
        return this.builder.action;
    }

    public Map<String, String> b() {
        return this.analyticsContext;
    }
}
