package org.chromium.net.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class w1 extends org.chromium.net.k0 {
    private final List<String> a;
    private final int b;
    private final String c;
    private final boolean d;
    private final String e;
    private final String f;
    private final AtomicLong g;
    private final a h;

    public static final class a extends org.chromium.net.k0.a {
        private final List<Map.Entry<String, String>> a;
        private Map<String, List<String>> b;

        a(List<Map.Entry<String, String>> list) {
            this.a = list;
        }

        public List<Map.Entry<String, String>> a() {
            return this.a;
        }

        public Map<String, List<String>> b() {
            Map<String, List<String>> map = this.b;
            if (map != null) {
                return map;
            }
            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            for (Map.Entry<String, String> entry : this.a) {
                ArrayList arrayList = new ArrayList();
                if (treeMap.containsKey(entry.getKey())) {
                    arrayList.addAll((Collection) treeMap.get(entry.getKey()));
                }
                arrayList.add(entry.getValue());
                treeMap.put(entry.getKey(), Collections.unmodifiableList(arrayList));
            }
            Map<String, List<String>> mapUnmodifiableMap = Collections.unmodifiableMap(treeMap);
            this.b = mapUnmodifiableMap;
            return mapUnmodifiableMap;
        }
    }

    public w1(List<String> list, int i, String str, List<Map.Entry<String, String>> list2, boolean z, String str2, String str3, long j) {
        this.a = Collections.unmodifiableList(list);
        this.b = i;
        this.c = str;
        this.h = new a(Collections.unmodifiableList(list2));
        this.d = z;
        this.e = str2;
        this.f = str3;
        this.g = new AtomicLong(j);
    }

    @Override // org.chromium.net.k0
    public Map<String, List<String>> a() {
        return this.h.b();
    }

    @Override // org.chromium.net.k0
    public List<Map.Entry<String, String>> b() {
        return this.h.a();
    }

    @Override // org.chromium.net.k0
    public int c() {
        return this.b;
    }

    @Override // org.chromium.net.k0
    public String d() {
        return this.c;
    }

    @Override // org.chromium.net.k0
    public String e() {
        return this.e;
    }

    public String f() {
        return this.f;
    }

    public long g() {
        return this.g.get();
    }

    public String h() {
        List<String> list = this.a;
        return list.get(list.size() - 1);
    }

    public List<String> i() {
        return this.a;
    }

    public void j(long j) {
        this.g.set(j);
    }

    public boolean k() {
        return this.d;
    }

    public String toString() {
        return String.format(Locale.ROOT, "UrlResponseInfo@[%s][%s]: urlChain = %s, httpStatus = %d %s, headers = %s, wasCached = %b, negotiatedProtocol = %s, proxyServer= %s, receivedByteCount = %d", Integer.toHexString(System.identityHashCode(this)), h(), i().toString(), Integer.valueOf(c()), d(), b().toString(), Boolean.valueOf(k()), e(), f(), Long.valueOf(g()));
    }
}
