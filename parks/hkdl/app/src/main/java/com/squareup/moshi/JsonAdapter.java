package com.squareup.moshi;

import com.squareup.moshi.internal.NonNullJsonAdapter;
import com.squareup.moshi.internal.NullSafeJsonAdapter;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Set;
import okio.BufferedSource;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public abstract class JsonAdapter<T> {

    class a extends JsonAdapter<T> {
        final /* synthetic */ JsonAdapter a;

        a(JsonAdapter jsonAdapter) {
            this.a = jsonAdapter;
        }

        @Override // com.squareup.moshi.JsonAdapter
        public T fromJson(i iVar) throws IOException {
            return (T) this.a.fromJson(iVar);
        }

        @Override // com.squareup.moshi.JsonAdapter
        boolean isLenient() {
            return this.a.isLenient();
        }

        @Override // com.squareup.moshi.JsonAdapter
        public void toJson(o oVar, T t) throws IOException {
            boolean zY = oVar.y();
            oVar.Y(true);
            try {
                this.a.toJson(oVar, t);
            } finally {
                oVar.Y(zY);
            }
        }

        public String toString() {
            return this.a + ".serializeNulls()";
        }
    }

    class b extends JsonAdapter<T> {
        final /* synthetic */ JsonAdapter a;

        b(JsonAdapter jsonAdapter) {
            this.a = jsonAdapter;
        }

        @Override // com.squareup.moshi.JsonAdapter
        public T fromJson(i iVar) throws IOException {
            boolean zQ = iVar.q();
            iVar.f0(true);
            try {
                return (T) this.a.fromJson(iVar);
            } finally {
                iVar.f0(zQ);
            }
        }

        @Override // com.squareup.moshi.JsonAdapter
        boolean isLenient() {
            return true;
        }

        @Override // com.squareup.moshi.JsonAdapter
        public void toJson(o oVar, T t) throws IOException {
            boolean zA = oVar.A();
            oVar.X(true);
            try {
                this.a.toJson(oVar, t);
            } finally {
                oVar.X(zA);
            }
        }

        public String toString() {
            return this.a + ".lenient()";
        }
    }

    class c extends JsonAdapter<T> {
        final /* synthetic */ JsonAdapter a;

        c(JsonAdapter jsonAdapter) {
            this.a = jsonAdapter;
        }

        @Override // com.squareup.moshi.JsonAdapter
        public T fromJson(i iVar) throws IOException {
            boolean zK = iVar.k();
            iVar.a0(true);
            try {
                return (T) this.a.fromJson(iVar);
            } finally {
                iVar.a0(zK);
            }
        }

        @Override // com.squareup.moshi.JsonAdapter
        boolean isLenient() {
            return this.a.isLenient();
        }

        @Override // com.squareup.moshi.JsonAdapter
        public void toJson(o oVar, T t) throws IOException {
            this.a.toJson(oVar, t);
        }

        public String toString() {
            return this.a + ".failOnUnknown()";
        }
    }

    class d extends JsonAdapter<T> {
        final /* synthetic */ JsonAdapter a;
        final /* synthetic */ String b;

        d(JsonAdapter jsonAdapter, String str) {
            this.a = jsonAdapter;
            this.b = str;
        }

        @Override // com.squareup.moshi.JsonAdapter
        public T fromJson(i iVar) throws IOException {
            return (T) this.a.fromJson(iVar);
        }

        @Override // com.squareup.moshi.JsonAdapter
        boolean isLenient() {
            return this.a.isLenient();
        }

        @Override // com.squareup.moshi.JsonAdapter
        public void toJson(o oVar, T t) throws IOException {
            String strS = oVar.s();
            oVar.W(this.b);
            try {
                this.a.toJson(oVar, t);
            } finally {
                oVar.W(strS);
            }
        }

        public String toString() {
            return this.a + ".indent(\"" + this.b + "\")";
        }
    }

    public interface e {
        JsonAdapter<?> create(Type type, Set<? extends Annotation> set, q qVar);
    }

    public final JsonAdapter<T> failOnUnknown() {
        return new c(this);
    }

    public abstract T fromJson(i iVar) throws IOException;

    public final T fromJson(BufferedSource bufferedSource) throws IOException {
        return fromJson(i.O(bufferedSource));
    }

    public final T fromJsonValue(Object obj) {
        try {
            return fromJson(new m(obj));
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public JsonAdapter<T> indent(String str) {
        if (str != null) {
            return new d(this, str);
        }
        throw new NullPointerException("indent == null");
    }

    boolean isLenient() {
        return false;
    }

    public final JsonAdapter<T> lenient() {
        return new b(this);
    }

    public final JsonAdapter<T> nonNull() {
        return this instanceof NonNullJsonAdapter ? this : new NonNullJsonAdapter(this);
    }

    public final JsonAdapter<T> nullSafe() {
        return this instanceof NullSafeJsonAdapter ? this : new NullSafeJsonAdapter(this);
    }

    public final JsonAdapter<T> serializeNulls() {
        return new a(this);
    }

    public abstract void toJson(o oVar, T t) throws IOException;

    public final void toJson(okio.f fVar, T t) throws IOException {
        toJson(o.M(fVar), t);
    }

    public final Object toJsonValue(T t) {
        n nVar = new n();
        try {
            toJson(nVar, t);
            return nVar.n0();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public final T fromJson(String str) throws IOException {
        i iVarO = i.O(new okio.e().r1(str));
        T tFromJson = fromJson(iVarO);
        if (isLenient() || iVarO.S() == i.b.END_DOCUMENT) {
            return tFromJson;
        }
        throw new f("JSON document was not fully consumed.");
    }

    public final String toJson(T t) {
        okio.e eVar = new okio.e();
        try {
            toJson((okio.f) eVar, (Object) t);
            return eVar.o0();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }
}
