package com.squareup.moshi;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
final class u<K, V> extends h<Map<K, V>> {
    public static final h.e c = new a();
    private final h<K> a;
    private final h<V> b;

    class a implements h.e {
        a() {
        }

        @Override // com.squareup.moshi.h.e
        public h<?> a(Type type, Set<? extends Annotation> set, v vVar) {
            Class<?> clsG;
            if (!set.isEmpty() || (clsG = z.g(type)) != Map.class) {
                return null;
            }
            Type[] typeArrI = z.i(type, clsG);
            return new u(vVar, typeArrI[0], typeArrI[1]).nullSafe();
        }
    }

    u(v vVar, Type type, Type type2) {
        this.a = vVar.d(type);
        this.b = vVar.d(type2);
    }

    @Override // com.squareup.moshi.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Map<K, V> fromJson(m mVar) throws IOException {
        t tVar = new t();
        mVar.n();
        while (mVar.D()) {
            mVar.d0();
            K kFromJson = this.a.fromJson(mVar);
            V vFromJson = this.b.fromJson(mVar);
            V vPut = tVar.put(kFromJson, vFromJson);
            if (vPut != null) {
                throw new j("Map key '" + kFromJson + "' has multiple values at path " + mVar.getPath() + ": " + vPut + " and " + vFromJson);
            }
        }
        mVar.u();
        return tVar;
    }

    @Override // com.squareup.moshi.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(s sVar, Map<K, V> map) throws IOException {
        sVar.q();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (entry.getKey() == null) {
                throw new j("Map key is null at " + sVar.getPath());
            }
            sVar.b0();
            this.a.toJson(sVar, entry.getKey());
            this.b.toJson(sVar, entry.getValue());
        }
        sVar.H();
    }

    public String toString() {
        return "JsonAdapter(" + this.a + "=" + this.b + ")";
    }
}
