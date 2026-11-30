package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class u0<K extends Enum<K>, V> extends x0.c<K, V> {
    private final transient EnumMap<K, V> e;

    private static class b<K extends Enum<K>, V> implements Serializable {
        private static final long serialVersionUID = 0;
        final EnumMap<K, V> a;

        b(EnumMap<K, V> enumMap) {
            this.a = enumMap;
        }

        Object readResolve() {
            return new u0(this.a);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EnumSerializedForm");
    }

    static <K extends Enum<K>, V> x0<K, V> y(EnumMap<K, V> enumMap) {
        int size = enumMap.size();
        if (size == 0) {
            return x0.p();
        }
        if (size != 1) {
            return new u0(enumMap);
        }
        Map.Entry entry = (Map.Entry) h1.l(enumMap.entrySet());
        return x0.q((Enum) entry.getKey(), entry.getValue());
    }

    @Override // com.google.common.collect.x0, java.util.Map
    public boolean containsKey(Object obj) {
        return this.e.containsKey(obj);
    }

    @Override // com.google.common.collect.x0, java.util.Map
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u0) {
            obj = ((u0) obj).e;
        }
        return this.e.equals(obj);
    }

    @Override // com.google.common.collect.x0, java.util.Map
    public V get(Object obj) {
        return this.e.get(obj);
    }

    @Override // com.google.common.collect.x0
    boolean m() {
        return false;
    }

    @Override // com.google.common.collect.x0
    d3<K> n() {
        return i1.C(this.e.keySet().iterator());
    }

    @Override // java.util.Map
    public int size() {
        return this.e.size();
    }

    @Override // com.google.common.collect.x0.c, com.google.common.collect.x0
    Object writeReplace() {
        return new b(this.e);
    }

    @Override // com.google.common.collect.x0.c
    d3<Map.Entry<K, V>> x() {
        return q1.N(this.e.entrySet().iterator());
    }

    private u0(EnumMap<K, V> enumMap) {
        this.e = enumMap;
        com.google.common.base.s.d(!enumMap.isEmpty());
    }
}
