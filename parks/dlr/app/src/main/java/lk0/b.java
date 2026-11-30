package lk0;

import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import com.squareup.moshi.v;
import com.squareup.moshi.z;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b<T> implements h.e {
    final Class<T> a;
    final String b;
    final List<String> c;
    final List<Type> d;
    final h<Object> e;

    static final class a extends h<Object> {
        final String a;
        final List<String> b;
        final List<Type> c;
        final List<h<Object>> d;
        final h<Object> e;
        final m.a f;
        final m.a g;

        a(String str, List<String> list, List<Type> list2, List<h<Object>> list3, h<Object> hVar) {
            this.a = str;
            this.b = list;
            this.c = list2;
            this.d = list3;
            this.e = hVar;
            this.f = m.a.a(str);
            this.g = m.a.a((String[]) list.toArray(new String[0]));
        }

        private int a(m mVar) throws IOException {
            mVar.n();
            while (mVar.D()) {
                if (mVar.k0(this.f) != -1) {
                    int iN0 = mVar.n0(this.g);
                    if (iN0 != -1 || this.e != null) {
                        return iN0;
                    }
                    throw new j("Expected one of " + this.b + " for key '" + this.a + "' but found '" + mVar.W() + "'. Register a subtype for this label.");
                }
                mVar.r0();
                mVar.v0();
            }
            throw new j("Missing label for " + this.a);
        }

        @Override // com.squareup.moshi.h
        public Object fromJson(m mVar) throws IOException {
            m mVarC0 = mVar.c0();
            mVarC0.o0(false);
            try {
                int iA = a(mVarC0);
                mVarC0.close();
                return iA == -1 ? this.e.fromJson(mVar) : this.d.get(iA).fromJson(mVar);
            } catch (Throwable th) {
                mVarC0.close();
                throw th;
            }
        }

        @Override // com.squareup.moshi.h
        public void toJson(s sVar, Object obj) throws IOException {
            h<Object> hVar;
            int iIndexOf = this.c.indexOf(obj.getClass());
            if (iIndexOf == -1) {
                hVar = this.e;
                if (hVar == null) {
                    throw new IllegalArgumentException("Expected one of " + this.c + " but found " + obj + ", a " + obj.getClass() + ". Register this subtype.");
                }
            } else {
                hVar = this.d.get(iIndexOf);
            }
            sVar.q();
            if (hVar != this.e) {
                sVar.Q(this.a).v0(this.b.get(iIndexOf));
            }
            int iN = sVar.n();
            hVar.toJson(sVar, obj);
            sVar.D(iN);
            sVar.H();
        }

        public String toString() {
            return "PolymorphicJsonAdapter(" + this.a + ")";
        }
    }

    b(Class<T> cls, String str, List<String> list, List<Type> list2, h<Object> hVar) {
        this.a = cls;
        this.b = str;
        this.c = list;
        this.d = list2;
        this.e = hVar;
    }

    public static <T> b<T> b(Class<T> cls, String str) {
        if (cls == null) {
            throw new NullPointerException("baseType == null");
        }
        if (str == null) {
            throw new NullPointerException("labelKey == null");
        }
        List list = Collections.EMPTY_LIST;
        return new b<>(cls, str, list, list, null);
    }

    @Override // com.squareup.moshi.h.e
    public h<?> a(Type type, Set<? extends Annotation> set, v vVar) {
        if (z.g(type) != this.a || !set.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.d.size());
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(vVar.d(this.d.get(i)));
        }
        return new a(this.b, this.c, this.d, arrayList, this.e).nullSafe();
    }

    public b<T> c(h<Object> hVar) {
        return new b<>(this.a, this.b, this.c, this.d, hVar);
    }

    public b<T> d(Class<? extends T> cls, String str) {
        if (cls == null) {
            throw new NullPointerException("subtype == null");
        }
        if (str == null) {
            throw new NullPointerException("label == null");
        }
        if (this.c.contains(str)) {
            throw new IllegalArgumentException("Labels must be unique.");
        }
        ArrayList arrayList = new ArrayList(this.c);
        arrayList.add(str);
        ArrayList arrayList2 = new ArrayList(this.d);
        arrayList2.add(cls);
        return new b<>(this.a, this.b, arrayList, arrayList2, this.e);
    }
}
