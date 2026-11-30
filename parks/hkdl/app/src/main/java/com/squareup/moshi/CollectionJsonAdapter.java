package com.squareup.moshi;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
abstract class CollectionJsonAdapter<C extends Collection<T>, T> extends JsonAdapter<C> {
    public static final JsonAdapter.e FACTORY = new a();
    private final JsonAdapter<T> elementAdapter;

    class a implements JsonAdapter.e {
        a() {
        }

        @Override // com.squareup.moshi.JsonAdapter.e
        public JsonAdapter<?> create(Type type, Set<? extends Annotation> set, q qVar) {
            Class<?> clsG = s.g(type);
            if (!set.isEmpty()) {
                return null;
            }
            if (clsG == List.class || clsG == Collection.class) {
                return CollectionJsonAdapter.newArrayListAdapter(type, qVar).nullSafe();
            }
            if (clsG == Set.class) {
                return CollectionJsonAdapter.newLinkedHashSetAdapter(type, qVar).nullSafe();
            }
            return null;
        }
    }

    class b extends CollectionJsonAdapter<Collection<T>, T> {
        b(JsonAdapter jsonAdapter) {
            super(jsonAdapter, null);
        }

        @Override // com.squareup.moshi.CollectionJsonAdapter, com.squareup.moshi.JsonAdapter
        public /* bridge */ /* synthetic */ Object fromJson(i iVar) throws IOException {
            return super.fromJson(iVar);
        }

        @Override // com.squareup.moshi.CollectionJsonAdapter
        Collection<T> newCollection() {
            return new ArrayList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.squareup.moshi.CollectionJsonAdapter, com.squareup.moshi.JsonAdapter
        public /* bridge */ /* synthetic */ void toJson(o oVar, Object obj) throws IOException {
            super.toJson(oVar, (Collection) obj);
        }
    }

    class c extends CollectionJsonAdapter<Set<T>, T> {
        c(JsonAdapter jsonAdapter) {
            super(jsonAdapter, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.squareup.moshi.CollectionJsonAdapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Set<T> newCollection() {
            return new LinkedHashSet();
        }

        @Override // com.squareup.moshi.CollectionJsonAdapter, com.squareup.moshi.JsonAdapter
        public /* bridge */ /* synthetic */ Object fromJson(i iVar) throws IOException {
            return super.fromJson(iVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.squareup.moshi.CollectionJsonAdapter, com.squareup.moshi.JsonAdapter
        public /* bridge */ /* synthetic */ void toJson(o oVar, Object obj) throws IOException {
            super.toJson(oVar, (Collection) obj);
        }
    }

    /* synthetic */ CollectionJsonAdapter(JsonAdapter jsonAdapter, a aVar) {
        this(jsonAdapter);
    }

    static <T> JsonAdapter<Collection<T>> newArrayListAdapter(Type type, q qVar) {
        return new b(qVar.d(s.c(type, Collection.class)));
    }

    static <T> JsonAdapter<Set<T>> newLinkedHashSetAdapter(Type type, q qVar) {
        return new c(qVar.d(s.c(type, Collection.class)));
    }

    abstract C newCollection();

    public String toString() {
        return this.elementAdapter + ".collection()";
    }

    private CollectionJsonAdapter(JsonAdapter<T> jsonAdapter) {
        this.elementAdapter = jsonAdapter;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public C fromJson(i iVar) throws IOException {
        C c2 = (C) newCollection();
        iVar.a();
        while (iVar.l()) {
            c2.add(this.elementAdapter.fromJson(iVar));
        }
        iVar.f();
        return c2;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(o oVar, C c2) throws IOException {
        oVar.a();
        Iterator it = c2.iterator();
        while (it.hasNext()) {
            this.elementAdapter.toJson(oVar, (T) it.next());
        }
        oVar.k();
    }
}
