package co.ujet.android.commons.libs.uson.converter;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public class StringTypeConverter implements TypeConverter<String> {
    @Override // co.ujet.android.commons.libs.uson.converter.TypeConverter
    public String convert(Object obj) {
        if (JSONObject.NULL.equals(obj)) {
            return null;
        }
        String strValueOf = String.valueOf(obj);
        if ("null".equals(strValueOf)) {
            return null;
        }
        return strValueOf;
    }

    @Override // co.ujet.android.commons.libs.uson.converter.TypeConverter
    public void toJson(Object obj, JSONStringer jSONStringer) {
        try {
            if (obj == null) {
                jSONStringer.value(JSONObject.NULL);
            } else if (obj instanceof String) {
                jSONStringer.value(obj);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
