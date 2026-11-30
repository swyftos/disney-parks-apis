package co.ujet.android.commons.libs.uson.converter;

import co.ujet.android.commons.libs.uson.TypeConverters;
import co.ujet.android.commons.libs.uson.TypeToken;
import co.ujet.android.commons.libs.uson.UsonUtil;
import java.lang.reflect.Array;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public class ArrayTypeConverter<T> implements TypeConverter<T> {
    private TypeConverters typeConverters;
    private TypeToken<T> typeToken;

    public ArrayTypeConverter(TypeToken<T> typeToken, TypeConverters typeConverters) {
        this.typeToken = typeToken;
        this.typeConverters = typeConverters;
    }

    @Override // co.ujet.android.commons.libs.uson.converter.TypeConverter
    public T convert(Object obj) {
        JSONArray jsonArray = UsonUtil.toJsonArray(obj);
        if (jsonArray == null) {
            return null;
        }
        Class<?> arrayComponentRawType = UsonUtil.getArrayComponentRawType(this.typeToken);
        TypeToken<T> typeToken = new TypeToken<>(arrayComponentRawType);
        T t = (T) Array.newInstance(arrayComponentRawType, jsonArray.length());
        for (int i = 0; i < jsonArray.length(); i++) {
            Object objOpt = jsonArray.opt(i);
            TypeConverter<T> converter = this.typeConverters.getConverter(typeToken);
            if (converter != null) {
                Array.set(t, i, converter.convert(objOpt));
            } else {
                Array.set(t, i, objOpt);
            }
        }
        return t;
    }

    @Override // co.ujet.android.commons.libs.uson.converter.TypeConverter
    public void toJson(Object obj, JSONStringer jSONStringer) {
        try {
            TypeToken<T> typeToken = new TypeToken<>(UsonUtil.getArrayComponentType(this.typeToken));
            jSONStringer.array();
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                this.typeConverters.getConverter(typeToken).toJson(Array.get(obj, i), jSONStringer);
            }
            jSONStringer.endArray();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
