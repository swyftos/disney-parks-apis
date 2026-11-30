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

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
abstract class e<C extends Collection<T>, T> extends h<C> {
    public static final h.e b = new a();
    private final h<T> a;

    class a implements h.e {
        a() {
        }

        @Override // com.squareup.moshi.h.e
        public h<?> a(Type type, Set<? extends Annotation> set, v vVar) {
            Class<?> clsG = z.g(type);
            if (!set.isEmpty()) {
                return null;
            }
            if (clsG == List.class || clsG == Collection.class) {
                return e.b(type, vVar).nullSafe();
            }
            if (clsG == Set.class) {
                return e.d(type, vVar).nullSafe();
            }
            return null;
        }
    }

    class b extends e<Collection<T>, T> {
        b(h hVar) {
            super(hVar, null);
        }

        @Override // com.squareup.moshi.e
        Collection<T> c() {
            return new ArrayList();
        }

        @Override // com.squareup.moshi.h
        public /* bridge */ /* synthetic */ Object fromJson(m mVar) throws IOException {
            return super.a(mVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.squareup.moshi.h
        public /* bridge */ /* synthetic */ void toJson(s sVar, Object obj) throws IOException {
            super.e(sVar, (Collection) obj);
        }
    }

    class c extends e<Set<T>, T> {
        c(h hVar) {
            super(hVar, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.squareup.moshi.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Set<T> c() {
            return new LinkedHashSet();
        }

        @Override // com.squareup.moshi.h
        public /* bridge */ /* synthetic */ Object fromJson(m mVar) throws IOException {
            return super.a(mVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.squareup.moshi.h
        public /* bridge */ /* synthetic */ void toJson(s sVar, Object obj) throws IOException {
            super.e(sVar, (Collection) obj);
        }
    }

    /* synthetic */ e(h hVar, a aVar) {
        this(hVar);
    }

    static <T> h<Collection<T>> b(Type type, v vVar) {
        return new b(vVar.d(z.c(type, Collection.class)));
    }

    static <T> h<Set<T>> d(Type type, v vVar) {
        return new c(vVar.d(z.c(type, Collection.class)));
    }

    public C a(m mVar) throws IOException {
        C c2 = (C) c();
        mVar.b();
        while (mVar.D()) {
            c2.add(this.a.fromJson(mVar));
        }
        mVar.q();
        return c2;
    }

    abstract C c();

    public void e(s sVar, C c2) throws IOException {
        sVar.b();
        Iterator it = c2.iterator();
        while (it.hasNext()) {
            this.a.toJson(sVar, (T) it.next());
        }
        sVar.w();
    }

    public String toString() {
        return this.a + ".collection()";
    }

    private e(h<T> hVar) {
        this.a = hVar;
    }
}
