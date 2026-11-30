package com.disney.wdpro.analytics;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class AnalyticsContextDataBuilder {
    private boolean allowNull;
    private List<Map.Entry<String, Object>> entries;

    public AnalyticsContextDataBuilder(boolean z) {
        this(z, null);
    }

    public AnalyticsContextDataBuilder(boolean z, Map<? extends String, String> map) {
        this.entries = Lists.newArrayList();
        this.allowNull = z;
        addEntries(map);
    }

    public AnalyticsContextDataBuilder addEntries(Map<? extends String, String> map) {
        if (map != null) {
            Iterator<Map.Entry<? extends String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                addEntry(it.next());
            }
        }
        return this;
    }

    public AnalyticsContextDataBuilder addEntry(String str, Object obj) {
        if (!this.allowNull && (str == null || obj == null)) {
            return this;
        }
        this.entries.add(new AbstractMap.SimpleImmutableEntry(str, obj));
        return this;
    }

    public AnalyticsContextDataBuilder addEntry(String str, int i) {
        addEntry(str, Integer.valueOf(i));
        return this;
    }

    public AnalyticsContextDataBuilder addEntry(String str, double d) {
        addEntry(str, Double.valueOf(d));
        return this;
    }

    public AnalyticsContextDataBuilder addEntry(String str, long j) {
        addEntry(str, Long.valueOf(j));
        return this;
    }

    public AnalyticsContextDataBuilder addEntry(String str, char c) {
        addEntry(str, Character.valueOf(c));
        return this;
    }

    public AnalyticsContextDataBuilder addEntry(Map.Entry<? extends String, ?> entry) {
        if (!this.allowNull && (entry == null || entry.getKey() == null || entry.getValue() == null)) {
            return this;
        }
        this.entries.add(new AbstractMap.SimpleImmutableEntry(entry));
        return this;
    }

    public Map.Entry<String, Object>[] buildEntryArray() {
        Map.Entry<String, Object>[] entryArr = new Map.Entry[this.entries.size()];
        this.entries.toArray(entryArr);
        return entryArr;
    }

    public Map<String, String> buildMap() {
        HashMap mapNewHashMap = Maps.newHashMap();
        for (Map.Entry<String, Object> entry : this.entries) {
            mapNewHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return mapNewHashMap;
    }
}
