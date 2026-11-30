package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
abstract class y0<K, V> extends e1<Map.Entry<K, V>> {

    private static class a<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        final x0<K, V> a;

        a(x0<K, V> x0Var) {
            this.a = x0Var;
        }

        Object readResolve() {
            return this.a.entrySet();
        }
    }

    y0() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EntrySetSerializedForm");
    }

    abstract x0<K, V> G();

    @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            V v = G().get(entry.getKey());
            if (v != null && v.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.e1, java.util.Collection, java.util.Set
    public int hashCode() {
        return G().hashCode();
    }

    @Override // com.google.common.collect.s0
    boolean i() {
        return G().m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return G().size();
    }

    @Override // com.google.common.collect.e1, com.google.common.collect.s0
    Object writeReplace() {
        return new a(G());
    }

    @Override // com.google.common.collect.e1
    boolean y() {
        return G().l();
    }
}
