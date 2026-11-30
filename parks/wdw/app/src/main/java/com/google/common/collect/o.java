package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
public final class o<K, V> extends p<K, V> {
    private static final long serialVersionUID = 0;
    transient int h;

    private o() {
        this(12, 3);
    }

    public static <K, V> o<K, V> K() {
        return new o<>();
    }

    public static <K, V> o<K, V> L(u1<? extends K, ? extends V> u1Var) {
        return new o<>(u1Var);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.h = 3;
        int iF = t2.f(objectInputStream);
        E(v.u());
        t2.d(this, objectInputStream, iF);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        t2.h(this, objectOutputStream);
    }

    @Override // com.google.common.collect.c
    /* JADX INFO: renamed from: J */
    public /* bridge */ /* synthetic */ List d(Object obj) {
        return super.d(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.d
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public List<V> x() {
        return new ArrayList(this.h);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.g, com.google.common.collect.u1
    public /* bridge */ /* synthetic */ Collection a() {
        return super.a();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    public /* bridge */ /* synthetic */ y1 b() {
        return super.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.g, com.google.common.collect.u1
    public /* bridge */ /* synthetic */ boolean c(Object obj, Iterable iterable) {
        return super.c(obj, iterable);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.u1
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.u1
    public /* bridge */ /* synthetic */ boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.g, com.google.common.collect.u1
    public /* bridge */ /* synthetic */ Map e() {
        return super.e();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.g
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    public /* bridge */ /* synthetic */ boolean f(Object obj, Object obj2) {
        return super.f(obj, obj2);
    }

    @Override // com.google.common.collect.g
    public /* bridge */ /* synthetic */ boolean g(Object obj) {
        return super.g(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.c, com.google.common.collect.d, com.google.common.collect.u1
    public /* bridge */ /* synthetic */ List get(Object obj) {
        return super.get(obj);
    }

    @Override // com.google.common.collect.g
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.g
    public /* bridge */ /* synthetic */ boolean n(u1 u1Var) {
        return super.n(u1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.c, com.google.common.collect.d, com.google.common.collect.g, com.google.common.collect.u1
    public /* bridge */ /* synthetic */ boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // com.google.common.collect.g, com.google.common.collect.u1
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.u1
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.g
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.g, com.google.common.collect.u1
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    private o(int i, int i2) {
        super(h2.c(i));
        t.b(i2, "expectedValuesPerKey");
        this.h = i2;
    }

    private o(u1<? extends K, ? extends V> u1Var) {
        this(u1Var.keySet().size(), u1Var instanceof o ? ((o) u1Var).h : 3);
        n(u1Var);
    }
}
