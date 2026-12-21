package com.google.gson.internal.bind;

import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import p165m6.e;
import p165m6.v;
import p165m6.w;
import p190o6.h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class CollectionTypeAdapterFactory implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p190o6.c f32132a;

    private static final class a<E> extends v<Collection<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v<E> f32133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h<? extends Collection<E>> f32134b;

        public a(e eVar, Type type, v<E> vVar, h<? extends Collection<E>> hVar) {
            this.f32133a = new d(eVar, vVar, type);
            this.f32134b = hVar;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection<E> b(p229r6.a aVar) throws IOException {
            if (aVar.N0() == p229r6.b.NULL) {
                aVar.G0();
                return null;
            }
            Collection<E> collectionA = this.f32134b.a();
            aVar.a();
            while (aVar.S()) {
                collectionA.add(this.f32133a.b(aVar));
            }
            aVar.D();
            return collectionA;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                cVar.W();
                return;
            }
            cVar.h();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f32133a.d(cVar, it.next());
            }
            cVar.D();
        }
    }

    public CollectionTypeAdapterFactory(p190o6.c cVar) {
        this.f32132a = cVar;
    }

    @Override // p165m6.w
    public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        Class<? super T> rawType = typeToken.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type typeH = p190o6.b.h(type, rawType);
        return new a(eVar, typeH, eVar.l(TypeToken.get(typeH)), this.f32132a.a(typeToken));
    }
}
