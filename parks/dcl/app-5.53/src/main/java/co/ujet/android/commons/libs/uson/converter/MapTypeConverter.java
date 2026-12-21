package co.ujet.android.commons.libs.uson.converter;

import co.ujet.android.commons.libs.uson.TypeConverters;
import co.ujet.android.commons.libs.uson.TypeToken;
import co.ujet.android.commons.libs.uson.UsonUtil;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class MapTypeConverter<T extends Map> implements TypeConverter<T> {
    private TypeConverters typeConverters;
    private TypeToken<T> typeToken;

    public MapTypeConverter(TypeToken<T> typeToken, TypeConverters typeConverters) {
        this.typeToken = typeToken;
        this.typeConverters = typeConverters;
    }

    @Override // co.ujet.android.commons.libs.uson.converter.TypeConverter
    public T convert(Object obj) {
        T t;
        JSONObject jsonObject = UsonUtil.toJsonObject(obj);
        if (jsonObject == null || (t = (T) UsonUtil.newInstance(this.typeToken)) == null) {
            return null;
        }
        Type mapKeyType = UsonUtil.getMapKeyType(this.typeToken);
        Type mapValueType = UsonUtil.getMapValueType(this.typeToken);
        Class<?> rawType = UsonUtil.getRawType(mapKeyType);
        Class<?> rawType2 = UsonUtil.getRawType(mapValueType);
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            t.put(this.typeConverters.getConverter(rawType).convert(next), this.typeConverters.getConverter(rawType2).convert(jsonObject.opt(next)));
        }
        return t;
    }

    @Override // co.ujet.android.commons.libs.uson.converter.TypeConverter
    public void toJson(Object obj, JSONStringer jSONStringer) {
        try {
            if (obj == null) {
                jSONStringer.value((Object) null);
            } else if (this.typeToken.getRawType().isInstance(obj)) {
                mapToJson((Map) obj, new TypeToken<>(UsonUtil.getMapKeyType(this.typeToken)), new TypeToken<>(UsonUtil.getMapValueType(this.typeToken)), jSONStringer);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private <K, V> void mapToJson(Map<K, V> map, TypeToken<K> typeToken, TypeToken<V> typeToken2, JSONStringer jSONStringer) throws JSONException {
        jSONStringer.object();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            jSONStringer.key(entry.getKey().toString());
            this.typeConverters.getConverter(typeToken2).toJson(entry.getValue(), jSONStringer);
        }
        jSONStringer.endObject();
    }
}
