package com.squareup.moshi.adapters;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import java.io.IOException;
import java.lang.Enum;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class EnumJsonAdapter<T extends Enum<T>> extends JsonAdapter<T> {
    final T[] constants;
    final Class<T> enumType;
    final T fallbackValue;
    final String[] nameStrings;
    final i.a options;
    final boolean useFallbackValue;

    EnumJsonAdapter(Class<T> cls, T t, boolean z) {
        this.enumType = cls;
        this.fallbackValue = t;
        this.useFallbackValue = z;
        try {
            T[] enumConstants = cls.getEnumConstants();
            this.constants = enumConstants;
            this.nameStrings = new String[enumConstants.length];
            int i = 0;
            while (true) {
                T[] tArr = this.constants;
                if (i >= tArr.length) {
                    this.options = i.a.a(this.nameStrings);
                    return;
                } else {
                    String strName = tArr[i].name();
                    this.nameStrings[i] = tk0.a.n(strName, cls.getField(strName));
                    i++;
                }
            }
        } catch (NoSuchFieldException e) {
            throw new AssertionError("Missing field in " + cls.getName(), e);
        }
    }

    public static <T extends Enum<T>> EnumJsonAdapter<T> create(Class<T> cls) {
        return new EnumJsonAdapter<>(cls, null, false);
    }

    public String toString() {
        return "EnumJsonAdapter(" + this.enumType.getName() + ")";
    }

    public EnumJsonAdapter<T> withUnknownFallback(T t) {
        return new EnumJsonAdapter<>(this.enumType, t, true);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public T fromJson(i iVar) throws IOException {
        int iY = iVar.Y(this.options);
        if (iY != -1) {
            return this.constants[iY];
        }
        String path = iVar.getPath();
        if (this.useFallbackValue) {
            if (iVar.S() == i.b.STRING) {
                iVar.j0();
                return this.fallbackValue;
            }
            throw new f("Expected a string but was " + iVar.S() + " at path " + path);
        }
        throw new f("Expected one of " + Arrays.asList(this.nameStrings) + " but was " + iVar.M() + " at path " + path);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(o oVar, T t) throws IOException {
        if (t == null) {
            throw new NullPointerException("value was null! Wrap in .nullSafe() to write nullable values.");
        }
        oVar.j0(this.nameStrings[t.ordinal()]);
    }
}
