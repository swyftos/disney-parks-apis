package ei0;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.com.google.gson.q;
import com.newrelic.com.google.gson.reflect.TypeToken;
import com.newrelic.com.google.gson.t;
import com.newrelic.com.google.gson.x;
import com.newrelic.com.google.gson.y;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements y {
    private final di0.c a;
    final boolean b;

    private final class a<K, V> extends x<Map<K, V>> {
        private final x<K> a;
        private final x<V> b;
        private final di0.i<? extends Map<K, V>> c;

        public a(com.newrelic.com.google.gson.e eVar, Type type, x<K> xVar, Type type2, x<V> xVar2, di0.i<? extends Map<K, V>> iVar) {
            this.a = new m(eVar, xVar, type);
            this.b = new m(eVar, xVar2, type2);
            this.c = iVar;
        }

        private String e(com.newrelic.com.google.gson.k kVar) {
            if (!kVar.p()) {
                if (kVar.l()) {
                    return SafeJsonPrimitive.NULL_STRING;
                }
                throw new AssertionError();
            }
            q qVarH = kVar.h();
            if (qVarH.v()) {
                return String.valueOf(qVarH.s());
            }
            if (qVarH.t()) {
                return Boolean.toString(qVarH.a());
            }
            if (qVarH.w()) {
                return qVarH.j();
            }
            throw new AssertionError();
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map<K, V> b(ii0.a aVar) throws IOException {
            ii0.b bVarZ0 = aVar.z0();
            if (bVarZ0 == ii0.b.NULL) {
                aVar.o0();
                return null;
            }
            Map<K, V> mapConstruct = this.c.construct();
            if (bVarZ0 != ii0.b.BEGIN_ARRAY) {
                aVar.n();
                while (aVar.Q()) {
                    di0.f.a.a(aVar);
                    K kB = this.a.b(aVar);
                    if (mapConstruct.put(kB, this.b.b(aVar)) != null) {
                        throw new t("duplicate key: " + kB);
                    }
                }
                aVar.K();
                return mapConstruct;
            }
            aVar.b();
            while (aVar.Q()) {
                aVar.b();
                K kB2 = this.a.b(aVar);
                if (mapConstruct.put(kB2, this.b.b(aVar)) != null) {
                    throw new t("duplicate key: " + kB2);
                }
                aVar.H();
            }
            aVar.H();
            return mapConstruct;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Map<K, V> map) throws IOException {
            if (map == null) {
                cVar.b0();
                return;
            }
            if (!h.this.b) {
                cVar.E();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.V(String.valueOf(entry.getKey()));
                    this.b.d(cVar, entry.getValue());
                }
                cVar.K();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i = 0;
            boolean z = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                com.newrelic.com.google.gson.k kVarC = this.a.c(entry2.getKey());
                arrayList.add(kVarC);
                arrayList2.add(entry2.getValue());
                z |= kVarC.k() || kVarC.o();
            }
            if (!z) {
                cVar.E();
                int size = arrayList.size();
                while (i < size) {
                    cVar.V(e((com.newrelic.com.google.gson.k) arrayList.get(i)));
                    this.b.d(cVar, (V) arrayList2.get(i));
                    i++;
                }
                cVar.K();
                return;
            }
            cVar.q();
            int size2 = arrayList.size();
            while (i < size2) {
                cVar.q();
                di0.l.b((com.newrelic.com.google.gson.k) arrayList.get(i), cVar);
                this.b.d(cVar, (V) arrayList2.get(i));
                cVar.H();
                i++;
            }
            cVar.H();
        }
    }

    public h(di0.c cVar, boolean z) {
        this.a = cVar;
        this.b = z;
    }

    private x<?> b(com.newrelic.com.google.gson.e eVar, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? n.f : eVar.l(TypeToken.get(type));
    }

    @Override // com.newrelic.com.google.gson.y
    public <T> x<T> a(com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        if (!Map.class.isAssignableFrom(typeToken.getRawType())) {
            return null;
        }
        Type[] typeArrJ = di0.b.j(type, di0.b.k(type));
        return new a(eVar, typeArrJ[0], b(eVar, typeArrJ[0]), typeArrJ[1], eVar.l(TypeToken.get(typeArrJ[1])), this.a.a(typeToken));
    }
}
