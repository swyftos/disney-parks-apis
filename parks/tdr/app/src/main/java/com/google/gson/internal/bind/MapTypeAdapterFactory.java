package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import p047q6.e;
import p047q6.k;
import p047q6.o;
import p047q6.v;
import p047q6.w;
import p053s6.h;
import p053s6.l;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class MapTypeAdapterFactory implements w {
    private final p053s6.c a;
    final boolean b;

    private final class a<K, V> extends v<Map<K, V>> {
        private final v<K> a;
        private final v<V> b;
        private final h<? extends Map<K, V>> c;

        public a(e eVar, Type type, v<K> vVar, Type type2, v<V> vVar2, h<? extends Map<K, V>> hVar) {
            this.a = new d(eVar, vVar, type);
            this.b = new d(eVar, vVar2, type2);
            this.c = hVar;
        }

        private String e(k kVar) {
            if (!kVar.s()) {
                if (kVar.n()) {
                    return "null";
                }
                throw new AssertionError();
            }
            o oVarI = kVar.i();
            if (oVarI.C()) {
                return String.valueOf(oVarI.x());
            }
            if (oVarI.y()) {
                return Boolean.toString(oVarI.u());
            }
            if (oVarI.D()) {
                return oVarI.j();
            }
            throw new AssertionError();
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map<K, V> b(p064v6.a aVar) throws IOException {
            p064v6.b bVarU0 = aVar.U0();
            if (bVarU0 == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            Map<K, V> mapA = this.c.a();
            if (bVarU0 != p064v6.b.BEGIN_ARRAY) {
                aVar.c();
                while (aVar.R()) {
                    p053s6.e.a.a(aVar);
                    K kB = this.a.b(aVar);
                    if (mapA.put(kB, this.b.b(aVar)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + kB);
                    }
                }
                aVar.G();
                return mapA;
            }
            aVar.a();
            while (aVar.R()) {
                aVar.a();
                K kB2 = this.a.b(aVar);
                if (mapA.put(kB2, this.b.b(aVar)) != null) {
                    throw new JsonSyntaxException("duplicate key: " + kB2);
                }
                aVar.E();
            }
            aVar.E();
            return mapA;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Map<K, V> map) throws IOException {
            if (map == null) {
                cVar.Y();
                return;
            }
            if (!MapTypeAdapterFactory.this.b) {
                cVar.i();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.T(String.valueOf(entry.getKey()));
                    this.b.d(cVar, entry.getValue());
                }
                cVar.G();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i = 0;
            boolean z = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                k kVarC = this.a.c(entry2.getKey());
                arrayList.add(kVarC);
                arrayList2.add(entry2.getValue());
                z |= kVarC.k() || kVarC.r();
            }
            if (!z) {
                cVar.i();
                int size = arrayList.size();
                while (i < size) {
                    cVar.T(e((k) arrayList.get(i)));
                    this.b.d(cVar, (V) arrayList2.get(i));
                    i++;
                }
                cVar.G();
                return;
            }
            cVar.h();
            int size2 = arrayList.size();
            while (i < size2) {
                cVar.h();
                l.b((k) arrayList.get(i), cVar);
                this.b.d(cVar, (V) arrayList2.get(i));
                cVar.E();
                i++;
            }
            cVar.E();
        }
    }

    public MapTypeAdapterFactory(p053s6.c cVar, boolean z) {
        this.a = cVar;
        this.b = z;
    }

    private v<?> a(e eVar, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? TypeAdapters.f : eVar.k(TypeToken.get(type));
    }

    @Override // p047q6.w
    public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        Class<? super T> rawType = typeToken.getRawType();
        if (!Map.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type[] typeArrJ = p053s6.b.j(type, rawType);
        return new a(eVar, typeArrJ[0], a(eVar, typeArrJ[0]), typeArrJ[1], eVar.k(TypeToken.get(typeArrJ[1])), this.a.a(typeToken));
    }
}
