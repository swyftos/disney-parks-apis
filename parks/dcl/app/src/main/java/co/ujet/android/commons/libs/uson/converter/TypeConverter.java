package co.ujet.android.commons.libs.uson.converter;

import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public interface TypeConverter<T> {
    T convert(Object obj);

    void toJson(Object obj, JSONStringer jSONStringer);
}
