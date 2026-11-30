package com.squareup.moshi;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Set;
import okio.BufferedSource;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class h<T> {

    class a extends h<T> {
        final /* synthetic */ h a;

        a(h hVar) {
            this.a = hVar;
        }

        @Override // com.squareup.moshi.h
        public T fromJson(m mVar) throws IOException {
            return (T) this.a.fromJson(mVar);
        }

        @Override // com.squareup.moshi.h
        boolean isLenient() {
            return this.a.isLenient();
        }

        @Override // com.squareup.moshi.h
        public void toJson(s sVar, T t) throws IOException {
            boolean zO = sVar.O();
            sVar.n0(true);
            try {
                this.a.toJson(sVar, t);
            } finally {
                sVar.n0(zO);
            }
        }

        public String toString() {
            return this.a + ".serializeNulls()";
        }
    }

    class b extends h<T> {
        final /* synthetic */ h a;

        b(h hVar) {
            this.a = hVar;
        }

        @Override // com.squareup.moshi.h
        public T fromJson(m mVar) throws IOException {
            boolean zH = mVar.H();
            mVar.p0(true);
            try {
                return (T) this.a.fromJson(mVar);
            } finally {
                mVar.p0(zH);
            }
        }

        @Override // com.squareup.moshi.h
        boolean isLenient() {
            return true;
        }

        @Override // com.squareup.moshi.h
        public void toJson(s sVar, T t) throws IOException {
            boolean zP = sVar.P();
            sVar.k0(true);
            try {
                this.a.toJson(sVar, t);
            } finally {
                sVar.k0(zP);
            }
        }

        public String toString() {
            return this.a + ".lenient()";
        }
    }

    class c extends h<T> {
        final /* synthetic */ h a;

        c(h hVar) {
            this.a = hVar;
        }

        @Override // com.squareup.moshi.h
        public T fromJson(m mVar) throws IOException {
            boolean zW = mVar.w();
            mVar.o0(true);
            try {
                return (T) this.a.fromJson(mVar);
            } finally {
                mVar.o0(zW);
            }
        }

        @Override // com.squareup.moshi.h
        boolean isLenient() {
            return this.a.isLenient();
        }

        @Override // com.squareup.moshi.h
        public void toJson(s sVar, T t) throws IOException {
            this.a.toJson(sVar, t);
        }

        public String toString() {
            return this.a + ".failOnUnknown()";
        }
    }

    class d extends h<T> {
        final /* synthetic */ h a;
        final /* synthetic */ String b;

        d(h hVar, String str) {
            this.a = hVar;
            this.b = str;
        }

        @Override // com.squareup.moshi.h
        public T fromJson(m mVar) throws IOException {
            return (T) this.a.fromJson(mVar);
        }

        @Override // com.squareup.moshi.h
        boolean isLenient() {
            return this.a.isLenient();
        }

        @Override // com.squareup.moshi.h
        public void toJson(s sVar, T t) throws IOException {
            String strK = sVar.K();
            sVar.j0(this.b);
            try {
                this.a.toJson(sVar, t);
            } finally {
                sVar.j0(strK);
            }
        }

        public String toString() {
            return this.a + ".indent(\"" + this.b + "\")";
        }
    }

    public interface e {
        h<?> a(Type type, Set<? extends Annotation> set, v vVar);
    }

    public final h<T> failOnUnknown() {
        return new c(this);
    }

    public abstract T fromJson(m mVar) throws IOException;

    public final T fromJson(BufferedSource bufferedSource) throws IOException {
        return fromJson(m.Y(bufferedSource));
    }

    public final T fromJsonValue(Object obj) {
        try {
            return fromJson(new q(obj));
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public h<T> indent(String str) {
        if (str != null) {
            return new d(this, str);
        }
        throw new NullPointerException("indent == null");
    }

    boolean isLenient() {
        return false;
    }

    public final h<T> lenient() {
        return new b(this);
    }

    public final h<T> nonNull() {
        return this instanceof mk0.a ? this : new mk0.a(this);
    }

    public final h<T> nullSafe() {
        return this instanceof mk0.b ? this : new mk0.b(this);
    }

    public final h<T> serializeNulls() {
        return new a(this);
    }

    public abstract void toJson(s sVar, T t) throws IOException;

    public final void toJson(okio.f fVar, T t) throws IOException {
        toJson(s.W(fVar), t);
    }

    public final Object toJsonValue(T t) {
        r rVar = new r();
        try {
            toJson(rVar, t);
            return rVar.J0();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public final T fromJson(String str) throws IOException {
        m mVarY = m.Y(new okio.e().A1(str));
        T tFromJson = fromJson(mVarY);
        if (isLenient() || mVarY.b0() == m.b.END_DOCUMENT) {
            return tFromJson;
        }
        throw new j("JSON document was not fully consumed.");
    }

    public final String toJson(T t) {
        okio.e eVar = new okio.e();
        try {
            toJson((okio.f) eVar, (Object) t);
            return eVar.q0();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }
}
