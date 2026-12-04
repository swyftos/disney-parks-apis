package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MapFieldLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class J<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final J<?, ?> f8704b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8705a;

    static {
        J<?, ?> j5 = new J<>();
        f8704b = j5;
        j5.o();
    }

    private J() {
        this.f8705a = true;
    }

    static <K, V> int b(Map<K, V> map) {
        int iD = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            iD += d(entry.getValue()) ^ d(entry.getKey());
        }
        return iD;
    }

    private static int d(Object obj) {
        if (obj instanceof byte[]) {
            return C0827y.d((byte[]) obj);
        }
        if (obj instanceof C0827y.c) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    private static void e(Map<?, ?> map) {
        for (Object obj : map.keySet()) {
            C0827y.a(obj);
            C0827y.a(map.get(obj));
        }
    }

    public static <K, V> J<K, V> f() {
        return (J<K, V>) f8704b;
    }

    private void g() {
        if (!n()) {
            throw new UnsupportedOperationException();
        }
    }

    private static boolean l(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    static <K, V> boolean m(Map<K, V> map, Map<K, V> map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !l(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && m(this, (Map) obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return b(this);
    }

    public boolean n() {
        return this.f8705a;
    }

    public void o() {
        this.f8705a = false;
    }

    public void p(J<K, V> j5) {
        g();
        if (j5.isEmpty()) {
            return;
        }
        putAll(j5);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k5, V v4) {
        g();
        C0827y.a(k5);
        C0827y.a(v4);
        return (V) super.put(k5, v4);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        g();
        e(map);
        super.putAll(map);
    }

    public J<K, V> q() {
        return isEmpty() ? new J<>() : new J<>(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g();
        return (V) super.remove(obj);
    }

    private J(Map<K, V> map) {
        super(map);
        this.f8705a = true;
    }
}
