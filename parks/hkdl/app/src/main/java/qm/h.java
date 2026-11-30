package qm;

import com.google.common.collect.u0;
import com.google.common.collect.v0;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class h {
    private boolean allowNull;
    private List<Map.Entry<String, Object>> entries;

    public h(boolean z) {
        this(z, null);
    }

    public h a(Map<? extends String, String> map) {
        if (map != null) {
            Iterator<Map.Entry<? extends String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                d(it.next());
            }
        }
        return this;
    }

    public h b(String str, int i) {
        c(str, Integer.valueOf(i));
        return this;
    }

    public h c(String str, Object obj) {
        if (!this.allowNull && (str == null || obj == null)) {
            return this;
        }
        this.entries.add(new AbstractMap.SimpleImmutableEntry(str, obj));
        return this;
    }

    public h d(Map.Entry<? extends String, ?> entry) {
        if (!this.allowNull && (entry == null || entry.getKey() == null || entry.getValue() == null)) {
            return this;
        }
        this.entries.add(new AbstractMap.SimpleImmutableEntry(entry));
        return this;
    }

    public Map<String, String> e() {
        HashMap mapN = v0.n();
        for (Map.Entry<String, Object> entry : this.entries) {
            mapN.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return mapN;
    }

    public h(boolean z, Map<? extends String, String> map) {
        this.entries = u0.h();
        this.allowNull = z;
        a(map);
    }
}
