package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
final class x0<K extends Enum<K>, V> extends a1.c<K, V> {
    private final transient EnumMap<K, V> e;

    private static class b<K extends Enum<K>, V> implements Serializable {
        private static final long serialVersionUID = 0;
        final EnumMap<K, V> a;

        b(EnumMap<K, V> enumMap) {
            this.a = enumMap;
        }

        Object readResolve() {
            return new x0(this.a);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EnumSerializedForm");
    }

    static <K extends Enum<K>, V> a1<K, V> x(EnumMap<K, V> enumMap) {
        int size = enumMap.size();
        if (size == 0) {
            return a1.p();
        }
        if (size != 1) {
            return new x0(enumMap);
        }
        Map.Entry entry = (Map.Entry) k1.l(enumMap.entrySet());
        return a1.q((Enum) entry.getKey(), entry.getValue());
    }

    @Override // com.google.common.collect.a1, java.util.Map
    public boolean containsKey(Object obj) {
        return this.e.containsKey(obj);
    }

    @Override // com.google.common.collect.a1, java.util.Map
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x0) {
            obj = ((x0) obj).e;
        }
        return this.e.equals(obj);
    }

    @Override // com.google.common.collect.a1, java.util.Map
    public V get(Object obj) {
        return this.e.get(obj);
    }

    @Override // com.google.common.collect.a1
    boolean m() {
        return false;
    }

    @Override // com.google.common.collect.a1
    i3<K> n() {
        return l1.C(this.e.keySet().iterator());
    }

    @Override // java.util.Map
    public int size() {
        return this.e.size();
    }

    @Override // com.google.common.collect.a1.c
    i3<Map.Entry<K, V>> w() {
        return t1.O(this.e.entrySet().iterator());
    }

    @Override // com.google.common.collect.a1.c, com.google.common.collect.a1
    Object writeReplace() {
        return new b(this.e);
    }

    private x0(EnumMap<K, V> enumMap) {
        this.e = enumMap;
        com.google.common.base.s.d(!enumMap.isEmpty());
    }
}
