package com.google.common.collect;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
public class p0<R, C, V> extends b3<R, C, V> {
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
            return t1.y(this.a);
        }
    }

    p0(Map<R, Map<C, V>> map, a<C, V> aVar) {
        super(map, aVar);
    }

    public static <R, C, V> p0<R, C, V> l() {
        return new p0<>(new LinkedHashMap(), new a(0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.b3, com.google.common.collect.c3
    public /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        return super.a(obj, obj2, obj3);
    }

    @Override // com.google.common.collect.b3, com.google.common.collect.c3
    public /* bridge */ /* synthetic */ Map b() {
        return super.b();
    }

    @Override // com.google.common.collect.b3, com.google.common.collect.m, com.google.common.collect.c3
    public /* bridge */ /* synthetic */ boolean c(Object obj, Object obj2) {
        return super.c(obj, obj2);
    }

    @Override // com.google.common.collect.b3, com.google.common.collect.m, com.google.common.collect.c3
    public /* bridge */ /* synthetic */ Set d() {
        return super.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.b3, com.google.common.collect.c3
    public /* bridge */ /* synthetic */ Map e(Object obj) {
        return super.e(obj);
    }

    @Override // com.google.common.collect.m
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.b3, com.google.common.collect.m
    public /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.google.common.collect.b3, com.google.common.collect.m, com.google.common.collect.c3
    public /* bridge */ /* synthetic */ Object get(Object obj, Object obj2) {
        return super.get(obj, obj2);
    }

    @Override // com.google.common.collect.m
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.b3
    public /* bridge */ /* synthetic */ boolean i(Object obj) {
        return super.i(obj);
    }

    @Override // com.google.common.collect.b3, com.google.common.collect.c3
    public /* bridge */ /* synthetic */ Object remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.b3, com.google.common.collect.c3
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.m
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
