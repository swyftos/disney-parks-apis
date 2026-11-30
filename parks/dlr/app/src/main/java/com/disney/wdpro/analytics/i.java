package com.disney.wdpro.analytics;

import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class i {
    private boolean allowNull;
    private List<Map.Entry<String, Object>> entries;

    public i(boolean z) {
        this(z, null);
    }

    public i a(Map<? extends String, String> map) {
        if (map != null) {
            Iterator<Map.Entry<? extends String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                d(it.next());
            }
        }
        return this;
    }

    public i b(String str, int i) {
        c(str, Integer.valueOf(i));
        return this;
    }

    public i c(String str, Object obj) {
        if (!this.allowNull && (str == null || obj == null)) {
            return this;
        }
        this.entries.add(new AbstractMap.SimpleImmutableEntry(str, obj));
        return this;
    }

    public i d(Map.Entry<? extends String, ?> entry) {
        if (!this.allowNull && (entry == null || entry.getKey() == null || entry.getValue() == null)) {
            return this;
        }
        this.entries.add(new AbstractMap.SimpleImmutableEntry(entry));
        return this;
    }

    public Map.Entry<String, Object>[] e() {
        Map.Entry<String, Object>[] entryArr = new Map.Entry[this.entries.size()];
        this.entries.toArray(entryArr);
        return entryArr;
    }

    public Map<String, String> f() {
        HashMap mapT = q1.t();
        for (Map.Entry<String, Object> entry : this.entries) {
            mapT.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return mapT;
    }

    public i(boolean z, Map<? extends String, String> map) {
        this.entries = n1.i();
        this.allowNull = z;
        a(map);
    }
}
