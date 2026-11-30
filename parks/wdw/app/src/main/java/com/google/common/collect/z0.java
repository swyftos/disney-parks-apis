package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes34.dex */
public class z0<K, V> extends e1<K, V> implements p1<K, V> {
    private static final long serialVersionUID = 0;

    public static final class a<K, V> extends e1.c<K, V> {
        public z0<K, V> e() {
            return (z0) super.a();
        }

        public a<K, V> f(K k, V v) {
            super.d(k, v);
            return this;
        }
    }

    z0(a1<K, y0<V>> a1Var, int i) {
        super(a1Var, i);
    }

    public static <K, V> a<K, V> D() {
        return new a<>();
    }

    public static <K, V> z0<K, V> E(u1<? extends K, ? extends V> u1Var) {
        if (u1Var.isEmpty()) {
            return I();
        }
        if (u1Var instanceof z0) {
            z0<K, V> z0Var = (z0) u1Var;
            if (!z0Var.x()) {
                return z0Var;
            }
        }
        return G(u1Var.e().entrySet(), null);
    }

    static <K, V> z0<K, V> F(Collection<? extends Map.Entry<K, v0.b<V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return I();
        }
        a1.b bVar = new a1.b(collection.size());
        int size = 0;
        for (Map.Entry<K, v0.b<V>> entry : collection) {
            K key = entry.getKey();
            y0.a aVar = (y0.a) entry.getValue();
            y0 y0VarM = comparator == null ? aVar.m() : aVar.n(comparator);
            bVar.g(key, y0VarM);
            size += y0VarM.size();
        }
        return new z0<>(bVar.d(), size);
    }

    static <K, V> z0<K, V> G(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return I();
        }
        a1.b bVar = new a1.b(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            y0 y0VarS = comparator == null ? y0.s(value) : y0.F(comparator, value);
            if (!y0VarS.isEmpty()) {
                bVar.g(key, y0VarS);
                size += y0VarS.size();
            }
        }
        return new z0<>(bVar.d(), size);
    }

    public static <K, V> z0<K, V> I() {
        return e0.h;
    }

    public static <K, V> z0<K, V> J(K k, V v) {
        a aVarD = D();
        aVarD.f(k, v);
        return aVarD.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new InvalidObjectException("Invalid key count " + i);
        }
        a1.b bVarB = a1.b();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            int i4 = objectInputStream.readInt();
            if (i4 <= 0) {
                throw new InvalidObjectException("Invalid value count " + i4);
            }
            y0.a aVarO = y0.o();
            for (int i5 = 0; i5 < i4; i5++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                aVarO.a(object2);
            }
            bVarB.g(object, aVarO.m());
            i2 += i4;
        }
        try {
            e1.e.a.b(this, bVarB.d());
            e1.e.b.a(this, i2);
        } catch (IllegalArgumentException e) {
            throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        t2.h(this, objectOutputStream);
    }

    @Override // com.google.common.collect.e1
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public y0<V> get(K k) {
        y0<V> y0Var = (y0) this.f.get(k);
        return y0Var == null ? y0.x() : y0Var;
    }

    @Override // com.google.common.collect.e1, com.google.common.collect.u1
    @Deprecated
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final y0<V> d(Object obj) {
        throw new UnsupportedOperationException();
    }
}
