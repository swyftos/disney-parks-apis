package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class k0<K, V> extends m0<K, V> implements t0<K, V> {
    private static final long serialVersionUID = 0;

    public static final class a<K, V> extends m0.c<K, V> {
        public k0<K, V> e() {
            return (k0) super.a();
        }

        public a<K, V> f(K k, V v) {
            super.d(k, v);
            return this;
        }
    }

    k0(l0<K, j0<V>> l0Var, int i) {
        super(l0Var, i);
    }

    public static <K, V> a<K, V> D() {
        return new a<>();
    }

    public static <K, V> k0<K, V> E(w0<? extends K, ? extends V> w0Var) {
        if (w0Var.isEmpty()) {
            return I();
        }
        if (w0Var instanceof k0) {
            k0<K, V> k0Var = (k0) w0Var;
            if (!k0Var.x()) {
                return k0Var;
            }
        }
        return G(w0Var.e().entrySet(), null);
    }

    static <K, V> k0<K, V> F(Collection<? extends Map.Entry<K, h0.b<V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return I();
        }
        l0.a aVar = new l0.a(collection.size());
        int size = 0;
        for (Map.Entry<K, h0.b<V>> entry : collection) {
            K key = entry.getKey();
            j0.a aVar2 = (j0.a) entry.getValue();
            j0 j0VarM = comparator == null ? aVar2.m() : aVar2.n(comparator);
            aVar.g(key, j0VarM);
            size += j0VarM.size();
        }
        return new k0<>(aVar.d(), size);
    }

    static <K, V> k0<K, V> G(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return I();
        }
        l0.a aVar = new l0.a(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            j0 j0VarQ = comparator == null ? j0.q(value) : j0.E(comparator, value);
            if (!j0VarQ.isEmpty()) {
                aVar.g(key, j0VarQ);
                size += j0VarQ.size();
            }
        }
        return new k0<>(aVar.d(), size);
    }

    public static <K, V> k0<K, V> I() {
        return w.h;
    }

    public static <K, V> k0<K, V> J(K k, V v) {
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
        l0.a aVarB = l0.b();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            int i4 = objectInputStream.readInt();
            if (i4 <= 0) {
                throw new InvalidObjectException("Invalid value count " + i4);
            }
            j0.a aVarM = j0.m();
            for (int i5 = 0; i5 < i4; i5++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                aVarM.a(object2);
            }
            aVarB.g(object, aVarM.m());
            i2 += i4;
        }
        try {
            m0.e.a.b(this, aVarB.d());
            m0.e.b.a(this, i2);
        } catch (IllegalArgumentException e) {
            throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        s1.g(this, objectOutputStream);
    }

    @Override // com.google.common.collect.m0
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public j0<V> get(K k) {
        j0<V> j0Var = (j0) this.f.get(k);
        return j0Var == null ? j0.w() : j0Var;
    }

    @Override // com.google.common.collect.m0, com.google.common.collect.w0
    @Deprecated
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final j0<V> d(Object obj) {
        throw new UnsupportedOperationException();
    }
}
