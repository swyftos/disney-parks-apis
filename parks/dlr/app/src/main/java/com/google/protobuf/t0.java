package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class t0 extends d<String> implements u0, RandomAccess {
    private static final t0 c;

    @Deprecated
    public static final u0 d;
    private final List<Object> b;

    static {
        t0 t0Var = new t0(false);
        c = t0Var;
        d = t0Var;
    }

    private t0(boolean z) {
        super(z);
        this.b = Collections.EMPTY_LIST;
    }

    private static j e(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        return obj instanceof String ? j.q((String) obj) : j.o((byte[]) obj);
    }

    private static String f(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof j ? ((j) obj).M() : m0.l((byte[]) obj);
    }

    public static t0 g() {
        return c;
    }

    @Override // com.google.protobuf.d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.protobuf.d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        a();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i, String str) {
        a();
        this.b.add(i, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.d, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.protobuf.u0
    public j getByteString(int i) {
        Object obj = this.b.get(i);
        j jVarE = e(obj);
        if (jVarE != obj) {
            this.b.set(i, jVarE);
        }
        return jVarE;
    }

    @Override // com.google.protobuf.u0
    public Object getRaw(int i) {
        return this.b.get(i);
    }

    @Override // com.google.protobuf.u0
    public List<?> getUnderlyingElements() {
        return Collections.unmodifiableList(this.b);
    }

    @Override // com.google.protobuf.u0
    public u0 getUnmodifiableView() {
        return isModifiable() ? new b3(this) : this;
    }

    @Override // com.google.protobuf.m0.j
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public t0 b2(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.b);
        return new t0((ArrayList<Object>) arrayList);
    }

    @Override // com.google.protobuf.d, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.protobuf.d, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public String remove(int i) {
        a();
        Object objRemove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        return f(objRemove);
    }

    @Override // com.google.protobuf.d, com.google.protobuf.m0.j
    public /* bridge */ /* synthetic */ boolean isModifiable() {
        return super.isModifiable();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public String set(int i, String str) {
        a();
        return f(this.b.set(i, str));
    }

    @Override // com.google.protobuf.d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.protobuf.d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.b.size();
    }

    @Override // com.google.protobuf.u0
    public void w(j jVar) {
        a();
        this.b.add(jVar);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.protobuf.d, java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends String> collection) {
        a();
        if (collection instanceof u0) {
            collection = ((u0) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int i) {
        Object obj = this.b.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.b.set(i, strM);
            }
            return strM;
        }
        byte[] bArr = (byte[]) obj;
        String strL = m0.l(bArr);
        if (m0.i(bArr)) {
            this.b.set(i, strL);
        }
        return strL;
    }

    @Override // com.google.protobuf.d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public t0(int i) {
        this((ArrayList<Object>) new ArrayList(i));
    }

    public t0(u0 u0Var) {
        this.b = new ArrayList(u0Var.size());
        addAll(u0Var);
    }

    private t0(ArrayList<Object> arrayList) {
        this.b = arrayList;
    }
}
