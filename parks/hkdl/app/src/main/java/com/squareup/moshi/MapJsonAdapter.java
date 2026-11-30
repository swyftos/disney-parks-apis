package com.squareup.moshi;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
final class MapJsonAdapter<K, V> extends JsonAdapter<Map<K, V>> {
    public static final JsonAdapter.e FACTORY = new a();
    private final JsonAdapter<K> keyAdapter;
    private final JsonAdapter<V> valueAdapter;

    class a implements JsonAdapter.e {
        a() {
        }

        @Override // com.squareup.moshi.JsonAdapter.e
        public JsonAdapter<?> create(Type type, Set<? extends Annotation> set, q qVar) {
            Class<?> clsG;
            if (!set.isEmpty() || (clsG = s.g(type)) != Map.class) {
                return null;
            }
            Type[] typeArrI = s.i(type, clsG);
            return new MapJsonAdapter(qVar, typeArrI[0], typeArrI[1]).nullSafe();
        }
    }

    MapJsonAdapter(q qVar, Type type, Type type2) {
        this.keyAdapter = qVar.d(type);
        this.valueAdapter = qVar.d(type2);
    }

    public String toString() {
        return "JsonAdapter(" + this.keyAdapter + "=" + this.valueAdapter + ")";
    }

    @Override // com.squareup.moshi.JsonAdapter
    public Map<K, V> fromJson(i iVar) throws IOException {
        p pVar = new p();
        iVar.b();
        while (iVar.l()) {
            iVar.V();
            K kFromJson = this.keyAdapter.fromJson(iVar);
            V vFromJson = this.valueAdapter.fromJson(iVar);
            V vPut = pVar.put(kFromJson, vFromJson);
            if (vPut != null) {
                throw new f("Map key '" + kFromJson + "' has multiple values at path " + iVar.getPath() + ": " + vPut + " and " + vFromJson);
            }
        }
        iVar.i();
        return pVar;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(o oVar, Map<K, V> map) throws IOException {
        oVar.f();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (entry.getKey() == null) {
                throw new f("Map key is null at " + oVar.getPath());
            }
            oVar.S();
            this.keyAdapter.toJson(oVar, entry.getKey());
            this.valueAdapter.toJson(oVar, entry.getValue());
        }
        oVar.q();
    }
}
