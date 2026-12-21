package co.ujet.android.commons.libs.uson.converter;

import org.json.JSONStringer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public interface TypeConverter<T> {
    T convert(Object obj);

    void toJson(Object obj, JSONStringer jSONStringer);
}
