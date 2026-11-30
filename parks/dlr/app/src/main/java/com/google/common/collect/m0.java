package com.google.common.collect;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public class m0<R, C, V> extends x2<R, C, V> {
    private static final long serialVersionUID = 0;

    private static class a<C, V> implements com.google.common.base.z<Map<C, V>>, Serializable {
        private static final long serialVersionUID = 0;
        final int a;

        a(int i) {
            this.a = i;
        }

        @Override // com.google.common.base.z
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<C, V> get() {
            return q1.y(this.a);
        }
    }

    m0(Map<R, Map<C, V>> map, a<C, V> aVar) {
        super(map, aVar);
    }

    public static <R, C, V> m0<R, C, V> l() {
        return new m0<>(new LinkedHashMap(), new a(0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.x2, com.google.common.collect.y2
    public /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        return super.a(obj, obj2, obj3);
    }

    @Override // com.google.common.collect.x2, com.google.common.collect.y2
    public /* bridge */ /* synthetic */ Map b() {
        return super.b();
    }

    @Override // com.google.common.collect.x2, com.google.common.collect.k, com.google.common.collect.y2
    public /* bridge */ /* synthetic */ boolean c(Object obj, Object obj2) {
        return super.c(obj, obj2);
    }

    @Override // com.google.common.collect.x2, com.google.common.collect.k, com.google.common.collect.y2
    public /* bridge */ /* synthetic */ Set d() {
        return super.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.x2, com.google.common.collect.y2
    public /* bridge */ /* synthetic */ Map e(Object obj) {
        return super.e(obj);
    }

    @Override // com.google.common.collect.k
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.x2, com.google.common.collect.k
    public /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.google.common.collect.x2, com.google.common.collect.k, com.google.common.collect.y2
    public /* bridge */ /* synthetic */ Object get(Object obj, Object obj2) {
        return super.get(obj, obj2);
    }

    @Override // com.google.common.collect.k
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.x2
    public /* bridge */ /* synthetic */ boolean i(Object obj) {
        return super.i(obj);
    }

    @Override // com.google.common.collect.x2, com.google.common.collect.y2
    public /* bridge */ /* synthetic */ Object remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.x2, com.google.common.collect.y2
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.k
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
