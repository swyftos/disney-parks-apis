package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import p165m6.e;
import p165m6.k;
import p165m6.o;
import p165m6.v;
import p165m6.w;
import p190o6.h;
import p190o6.l;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class MapTypeAdapterFactory implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p190o6.c f32138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f32139b;

    private final class a<K, V> extends v<Map<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v<K> f32140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final v<V> f32141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final h<? extends Map<K, V>> f32142c;

        public a(e eVar, Type type, v<K> vVar, Type type2, v<V> vVar2, h<? extends Map<K, V>> hVar) {
            this.f32140a = new d(eVar, vVar, type);
            this.f32141b = new d(eVar, vVar2, type2);
            this.f32142c = hVar;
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

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map<K, V> b(p229r6.a aVar) throws IOException {
            p229r6.b bVarN0 = aVar.N0();
            if (bVarN0 == p229r6.b.NULL) {
                aVar.G0();
                return null;
            }
            Map<K, V> mapA = this.f32142c.a();
            if (bVarN0 != p229r6.b.BEGIN_ARRAY) {
                aVar.c();
                while (aVar.S()) {
                    p190o6.e.f49486a.a(aVar);
                    K kB = this.f32140a.b(aVar);
                    if (mapA.put(kB, this.f32141b.b(aVar)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + kB);
                    }
                }
                aVar.H();
                return mapA;
            }
            aVar.a();
            while (aVar.S()) {
                aVar.a();
                K kB2 = this.f32140a.b(aVar);
                if (mapA.put(kB2, this.f32141b.b(aVar)) != null) {
                    throw new JsonSyntaxException("duplicate key: " + kB2);
                }
                aVar.D();
            }
            aVar.D();
            return mapA;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Map<K, V> map) throws IOException {
            if (map == null) {
                cVar.W();
                return;
            }
            if (!MapTypeAdapterFactory.this.f32139b) {
                cVar.i();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.T(String.valueOf(entry.getKey()));
                    this.f32141b.d(cVar, entry.getValue());
                }
                cVar.H();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i10 = 0;
            boolean z10 = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                k kVarC = this.f32140a.c(entry2.getKey());
                arrayList.add(kVarC);
                arrayList2.add(entry2.getValue());
                z10 |= kVarC.k() || kVarC.r();
            }
            if (!z10) {
                cVar.i();
                int size = arrayList.size();
                while (i10 < size) {
                    cVar.T(e((k) arrayList.get(i10)));
                    this.f32141b.d(cVar, (V) arrayList2.get(i10));
                    i10++;
                }
                cVar.H();
                return;
            }
            cVar.h();
            int size2 = arrayList.size();
            while (i10 < size2) {
                cVar.h();
                l.b((k) arrayList.get(i10), cVar);
                this.f32141b.d(cVar, (V) arrayList2.get(i10));
                cVar.D();
                i10++;
            }
            cVar.D();
        }
    }

    public MapTypeAdapterFactory(p190o6.c cVar, boolean z10) {
        this.f32138a = cVar;
        this.f32139b = z10;
    }

    private v<?> a(e eVar, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? TypeAdapters.f32213f : eVar.l(TypeToken.get(type));
    }

    @Override // p165m6.w
    public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        Class<? super T> rawType = typeToken.getRawType();
        if (!Map.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type[] typeArrJ = p190o6.b.j(type, rawType);
        return new a(eVar, typeArrJ[0], a(eVar, typeArrJ[0]), typeArrJ[1], eVar.l(TypeToken.get(typeArrJ[1])), this.f32138a.a(typeToken));
    }
}
