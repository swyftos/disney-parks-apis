package lk0;

import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import java.io.IOException;
import java.lang.Enum;
import java.util.Arrays;
import mk0.c;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a<T extends Enum<T>> extends h<T> {
    final Class<T> a;
    final String[] b;
    final T[] c;
    final m.a d;
    final boolean e;
    final T f;

    a(Class<T> cls, T t, boolean z) {
        this.a = cls;
        this.f = t;
        this.e = z;
        try {
            T[] enumConstants = cls.getEnumConstants();
            this.c = enumConstants;
            this.b = new String[enumConstants.length];
            int i = 0;
            while (true) {
                T[] tArr = this.c;
                if (i >= tArr.length) {
                    this.d = m.a.a(this.b);
                    return;
                } else {
                    String strName = tArr[i].name();
                    this.b[i] = c.n(strName, cls.getField(strName));
                    i++;
                }
            }
        } catch (NoSuchFieldException e) {
            throw new AssertionError("Missing field in " + cls.getName(), e);
        }
    }

    public static <T extends Enum<T>> a<T> a(Class<T> cls) {
        return new a<>(cls, null, false);
    }

    @Override // com.squareup.moshi.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T fromJson(m mVar) throws IOException {
        int iN0 = mVar.n0(this.d);
        if (iN0 != -1) {
            return this.c[iN0];
        }
        String path = mVar.getPath();
        if (this.e) {
            if (mVar.b0() == m.b.STRING) {
                mVar.v0();
                return this.f;
            }
            throw new j("Expected a string but was " + mVar.b0() + " at path " + path);
        }
        throw new j("Expected one of " + Arrays.asList(this.b) + " but was " + mVar.W() + " at path " + path);
    }

    @Override // com.squareup.moshi.h
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void toJson(s sVar, T t) throws IOException {
        if (t == null) {
            throw new NullPointerException("value was null! Wrap in .nullSafe() to write nullable values.");
        }
        sVar.v0(this.b[t.ordinal()]);
    }

    public a<T> d(T t) {
        return new a<>(this.a, t, true);
    }

    public String toString() {
        return "EnumJsonAdapter(" + this.a.getName() + ")";
    }
}
