package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
abstract class b1<K, V> extends h1<Map.Entry<K, V>> {

    private static class a<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        final a1<K, V> a;

        a(a1<K, V> a1Var) {
            this.a = a1Var;
        }

        Object readResolve() {
            return this.a.entrySet();
        }
    }

    b1() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EntrySetSerializedForm");
    }

    abstract a1<K, V> F();

    @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            V v = F().get(entry.getKey());
            if (v != null && v.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.h1, java.util.Collection, java.util.Set
    public int hashCode() {
        return F().hashCode();
    }

    @Override // com.google.common.collect.v0
    boolean i() {
        return F().m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return F().size();
    }

    @Override // com.google.common.collect.h1, com.google.common.collect.v0
    Object writeReplace() {
        return new a(F());
    }

    @Override // com.google.common.collect.h1
    boolean x() {
        return F().l();
    }
}
