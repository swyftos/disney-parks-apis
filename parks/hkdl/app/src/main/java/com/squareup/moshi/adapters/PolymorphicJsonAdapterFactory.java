package com.squareup.moshi.adapters;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class PolymorphicJsonAdapterFactory<T> implements JsonAdapter.e {
    final Class<T> a;
    final String b;
    final List<String> c;
    final List<Type> d;
    final JsonAdapter<Object> e;

    static final class PolymorphicJsonAdapter extends JsonAdapter<Object> {
        final JsonAdapter<Object> fallbackJsonAdapter;
        final List<JsonAdapter<Object>> jsonAdapters;
        final String labelKey;
        final i.a labelKeyOptions;
        final i.a labelOptions;
        final List<String> labels;
        final List<Type> subtypes;

        PolymorphicJsonAdapter(String str, List<String> list, List<Type> list2, List<JsonAdapter<Object>> list3, JsonAdapter<Object> jsonAdapter) {
            this.labelKey = str;
            this.labels = list;
            this.subtypes = list2;
            this.jsonAdapters = list3;
            this.fallbackJsonAdapter = jsonAdapter;
            this.labelKeyOptions = i.a.a(str);
            this.labelOptions = i.a.a((String[]) list.toArray(new String[0]));
        }

        private int labelIndex(i iVar) throws IOException {
            iVar.b();
            while (iVar.l()) {
                if (iVar.X(this.labelKeyOptions) != -1) {
                    int iY = iVar.Y(this.labelOptions);
                    if (iY != -1 || this.fallbackJsonAdapter != null) {
                        return iY;
                    }
                    throw new f("Expected one of " + this.labels + " for key '" + this.labelKey + "' but found '" + iVar.M() + "'. Register a subtype for this label.");
                }
                iVar.i0();
                iVar.j0();
            }
            throw new f("Missing label for " + this.labelKey);
        }

        @Override // com.squareup.moshi.JsonAdapter
        public Object fromJson(i iVar) throws IOException {
            i iVarT = iVar.T();
            iVarT.a0(false);
            try {
                int iLabelIndex = labelIndex(iVarT);
                iVarT.close();
                return iLabelIndex == -1 ? this.fallbackJsonAdapter.fromJson(iVar) : this.jsonAdapters.get(iLabelIndex).fromJson(iVar);
            } catch (Throwable th) {
                iVarT.close();
                throw th;
            }
        }

        @Override // com.squareup.moshi.JsonAdapter
        public void toJson(o oVar, Object obj) throws IOException {
            JsonAdapter<Object> jsonAdapter;
            int iIndexOf = this.subtypes.indexOf(obj.getClass());
            if (iIndexOf == -1) {
                jsonAdapter = this.fallbackJsonAdapter;
                if (jsonAdapter == null) {
                    throw new IllegalArgumentException("Expected one of " + this.subtypes + " but found " + obj + ", a " + obj.getClass() + ". Register this subtype.");
                }
            } else {
                jsonAdapter = this.jsonAdapters.get(iIndexOf);
            }
            oVar.f();
            if (jsonAdapter != this.fallbackJsonAdapter) {
                oVar.B(this.labelKey).j0(this.labels.get(iIndexOf));
            }
            int iB = oVar.b();
            jsonAdapter.toJson(oVar, obj);
            oVar.l(iB);
            oVar.q();
        }

        public String toString() {
            return "PolymorphicJsonAdapter(" + this.labelKey + ")";
        }
    }

    PolymorphicJsonAdapterFactory(Class<T> cls, String str, List<String> list, List<Type> list2, JsonAdapter<Object> jsonAdapter) {
        this.a = cls;
        this.b = str;
        this.c = list;
        this.d = list2;
        this.e = jsonAdapter;
    }

    public static <T> PolymorphicJsonAdapterFactory<T> a(Class<T> cls, String str) {
        if (cls == null) {
            throw new NullPointerException("baseType == null");
        }
        if (str == null) {
            throw new NullPointerException("labelKey == null");
        }
        List list = Collections.EMPTY_LIST;
        return new PolymorphicJsonAdapterFactory<>(cls, str, list, list, null);
    }

    public PolymorphicJsonAdapterFactory<T> b(JsonAdapter<Object> jsonAdapter) {
        return new PolymorphicJsonAdapterFactory<>(this.a, this.b, this.c, this.d, jsonAdapter);
    }

    public PolymorphicJsonAdapterFactory<T> c(Class<? extends T> cls, String str) {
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
        return new PolymorphicJsonAdapterFactory<>(this.a, this.b, arrayList, arrayList2, this.e);
    }

    @Override // com.squareup.moshi.JsonAdapter.e
    public JsonAdapter<?> create(Type type, Set<? extends Annotation> set, q qVar) {
        if (s.g(type) != this.a || !set.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.d.size());
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(qVar.d(this.d.get(i)));
        }
        return new PolymorphicJsonAdapter(this.b, this.c, this.d, arrayList, this.e).nullSafe();
    }
}
