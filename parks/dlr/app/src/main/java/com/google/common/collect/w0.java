package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public class w0<K, V> extends b1<K, V> implements m1<K, V> {
    private static final long serialVersionUID = 0;

    public static final class a<K, V> extends b1.c<K, V> {
        public w0<K, V> e() {
            return (w0) super.a();
        }

        public a<K, V> f(K k, V v) {
            super.d(k, v);
            return this;
        }
    }

    w0(x0<K, v0<V>> x0Var, int i) {
        super(x0Var, i);
    }

    public static <K, V> a<K, V> E() {
        return new a<>();
    }

    public static <K, V> w0<K, V> F(r1<? extends K, ? extends V> r1Var) {
        if (r1Var.isEmpty()) {
            return J();
        }
        if (r1Var instanceof w0) {
            w0<K, V> w0Var = (w0) r1Var;
            if (!w0Var.y()) {
                return w0Var;
            }
        }
        return H(r1Var.e().entrySet(), null);
    }

    static <K, V> w0<K, V> G(Collection<? extends Map.Entry<K, s0.b<V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return J();
        }
        x0.b bVar = new x0.b(collection.size());
        int size = 0;
        for (Map.Entry<K, s0.b<V>> entry : collection) {
            K key = entry.getKey();
            v0.a aVar = (v0.a) entry.getValue();
            v0 v0VarM = comparator == null ? aVar.m() : aVar.n(comparator);
            bVar.g(key, v0VarM);
            size += v0VarM.size();
        }
        return new w0<>(bVar.d(), size);
    }

    static <K, V> w0<K, V> H(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return J();
        }
        x0.b bVar = new x0.b(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            v0 v0VarR = comparator == null ? v0.r(value) : v0.G(comparator, value);
            if (!v0VarR.isEmpty()) {
                bVar.g(key, v0VarR);
                size += v0VarR.size();
            }
        }
        return new w0<>(bVar.d(), size);
    }

    public static <K, V> w0<K, V> J() {
        return c0.h;
    }

    public static <K, V> w0<K, V> L(K k, V v) {
        a aVarE = E();
        aVarE.f(k, v);
        return aVarE.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new InvalidObjectException("Invalid key count " + i);
        }
        x0.b bVarB = x0.b();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            int i4 = objectInputStream.readInt();
            if (i4 <= 0) {
                throw new InvalidObjectException("Invalid value count " + i4);
            }
            v0.a aVarM = v0.m();
            for (int i5 = 0; i5 < i4; i5++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                aVarM.a(object2);
            }
            bVarB.g(object, aVarM.m());
            i2 += i4;
        }
        try {
            b1.e.a.b(this, bVarB.d());
            b1.e.b.a(this, i2);
        } catch (IllegalArgumentException e) {
            throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        q2.g(this, objectOutputStream);
    }

    @Override // com.google.common.collect.b1
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public v0<V> get(K k) {
        v0<V> v0Var = (v0) this.f.get(k);
        return v0Var == null ? v0.y() : v0Var;
    }

    @Override // com.google.common.collect.b1, com.google.common.collect.r1
    @Deprecated
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final v0<V> d(Object obj) {
        throw new UnsupportedOperationException();
    }
}
