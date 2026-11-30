package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonSetter;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class DashboardConfiguration implements Serializable {
    private Configuration config;
    private String id;
    private Map<String, String> strings;

    public static class Analytics implements Serializable {
        private Map<String, String> analyticsListValueMapping;

        public Map<String, String> getAnalyticsListValueMapping() {
            return this.analyticsListValueMapping;
        }
    }

    public static class Configuration implements Serializable {
        private Analytics analytics;
        private Map<String, String> maxAppVersions;
        private Map<String, String> minAppVersions;

        public Analytics getAnalytics() {
            return this.analytics;
        }

        public Map<String, String> getMaxAppVersions() {
            return this.maxAppVersions;
        }

        public Map<String, String> getMinAppVersions() {
            return this.minAppVersions;
        }
    }

    public static /* synthetic */ String a(Map.Entry entry) {
        return (String) entry.getValue();
    }

    public static /* synthetic */ String b(String str, String str2) {
        return str;
    }

    public static /* synthetic */ boolean c(Map.Entry entry) {
        return (entry.getKey() instanceof String) && (entry.getValue() instanceof String);
    }

    public static /* synthetic */ String d(Map.Entry entry) {
        return (String) entry.getKey();
    }

    public Configuration getConfig() {
        return this.config;
    }

    public String getId() {
        return this.id;
    }

    public Map<String, String> getStrings() {
        return this.strings;
    }

    @JsonSetter("strings")
    public void setStrings(Object obj) {
        if ((obj instanceof String) && ((String) obj).isEmpty()) {
            this.strings = new LinkedHashMap();
        } else if (obj instanceof Map) {
            this.strings = (Map) ((Map) obj).entrySet().stream().filter(new Predicate() { // from class: com.disney.wdpro.facility.model.k
                @Override // java.util.function.Predicate
                public final boolean test(Object obj2) {
                    return DashboardConfiguration.c((Map.Entry) obj2);
                }
            }).collect(Collectors.toMap(new Function() { // from class: com.disney.wdpro.facility.model.l
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return DashboardConfiguration.d((Map.Entry) obj2);
                }
            }, new Function() { // from class: com.disney.wdpro.facility.model.m
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return DashboardConfiguration.a((Map.Entry) obj2);
                }
            }, new BinaryOperator() { // from class: com.disney.wdpro.facility.model.n
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj2, Object obj3) {
                    return DashboardConfiguration.b((String) obj2, (String) obj3);
                }
            }, new Supplier() { // from class: com.disney.wdpro.facility.model.o
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new LinkedHashMap();
                }
            }));
        }
    }
}
