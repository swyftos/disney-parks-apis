package com.snap.camerakit.internal;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class b73 extends AbstractMap {
    public transient cn2 a;
    public transient lk4 b;
    public final transient SortedMap c;
    public final /* synthetic */ u d;

    public b73(u uVar, SortedMap sortedMap) {
        this.d = uVar;
        this.c = sortedMap;
    }

    public final l02 b(Map.Entry entry) {
        Object key = entry.getKey();
        u uVar = this.d;
        Collection collection = (Collection) entry.getValue();
        tq3 tq3Var = (tq3) uVar;
        tq3Var.getClass();
        List list = (List) collection;
        return new l02(key, list instanceof RandomAccess ? new dp4(tq3Var, key, list, null) : new z26(tq3Var, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        SortedMap sortedMap = this.c;
        u uVar = this.d;
        TreeMap treeMap = uVar.d;
        if (sortedMap != treeMap) {
            ix2 ix2Var = new ix2(this);
            while (ix2Var.hasNext()) {
                ix2Var.next();
                ix2Var.remove();
            }
            return;
        }
        Iterator it = treeMap.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        uVar.d.clear();
        uVar.e = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        SortedMap sortedMap = this.c;
        sortedMap.getClass();
        try {
            return sortedMap.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        cn2 cn2Var = this.a;
        if (cn2Var != null) {
            return cn2Var;
        }
        cn2 cn2Var2 = new cn2(this);
        this.a = cn2Var2;
        return cn2Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        SortedMap sortedMap = this.c;
        sortedMap.getClass();
        try {
            obj2 = sortedMap.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        tq3 tq3Var = (tq3) this.d;
        tq3Var.getClass();
        List list = (List) collection;
        return list instanceof RandomAccess ? new dp4(tq3Var, obj, list, null) : new z26(tq3Var, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        u uVar = this.d;
        wr3 wr3Var = uVar.a;
        if (wr3Var != null) {
            return wr3Var;
        }
        wr3 wr3VarC = ((tq3) uVar).c();
        uVar.a = wr3VarC;
        return wr3VarC;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.c.remove(obj);
        if (collection == null) {
            return null;
        }
        List listA = this.d.a();
        listA.addAll(collection);
        this.d.e -= collection.size();
        collection.clear();
        return listA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.c.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        lk4 lk4Var = this.b;
        if (lk4Var != null) {
            return lk4Var;
        }
        lk4 lk4Var2 = new lk4(this);
        this.b = lk4Var2;
        return lk4Var2;
    }
}
