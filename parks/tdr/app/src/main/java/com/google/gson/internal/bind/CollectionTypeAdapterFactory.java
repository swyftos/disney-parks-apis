package com.google.gson.internal.bind;

import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import p047q6.e;
import p047q6.v;
import p047q6.w;
import p053s6.h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class CollectionTypeAdapterFactory implements w {
    private final p053s6.c a;

    private static final class a<E> extends v<Collection<E>> {
        private final v<E> a;
        private final h<? extends Collection<E>> b;

        public a(e eVar, Type type, v<E> vVar, h<? extends Collection<E>> hVar) {
            this.a = new d(eVar, vVar, type);
            this.b = hVar;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection<E> b(p064v6.a aVar) throws IOException {
            if (aVar.U0() == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            Collection<E> collectionA = this.b.a();
            aVar.a();
            while (aVar.R()) {
                collectionA.add(this.a.b(aVar));
            }
            aVar.E();
            return collectionA;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                cVar.Y();
                return;
            }
            cVar.h();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.a.d(cVar, it.next());
            }
            cVar.E();
        }
    }

    public CollectionTypeAdapterFactory(p053s6.c cVar) {
        this.a = cVar;
    }

    @Override // p047q6.w
    public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        Class<? super T> rawType = typeToken.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type typeH = p053s6.b.h(type, rawType);
        return new a(eVar, typeH, eVar.k(TypeToken.get(typeH)), this.a.a(typeToken));
    }
}
