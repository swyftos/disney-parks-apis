package co.ujet.android.commons.libs.uson.converter;

import co.ujet.android.commons.util.TimeUtil;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class DateTypeConverter implements TypeConverter<Date> {
    private static final String DATE_KEY_NAME = "date";

    @Override // co.ujet.android.commons.libs.uson.converter.TypeConverter
    public Date convert(Object obj) {
        JSONObject jSONObject;
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof String) {
            Date time = TimeUtil.INSTANCE.parseTime((String) obj);
            if (time != null) {
                return time;
            }
            try {
                jSONObject = new JSONObject((String) obj);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } else {
            jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        }
        if (jSONObject == null) {
            return null;
        }
        return TimeUtil.INSTANCE.parseTime(jSONObject.optString(DATE_KEY_NAME));
    }

    @Override // co.ujet.android.commons.libs.uson.converter.TypeConverter
    public void toJson(Object obj, JSONStringer jSONStringer) {
        try {
            jSONStringer.object();
            jSONStringer.key(DATE_KEY_NAME);
            if (obj == null) {
                jSONStringer.value(JSONObject.NULL);
            } else if (obj instanceof Date) {
                jSONStringer.value(TimeUtil.INSTANCE.getUjetServerFormat((Date) obj));
            } else if (obj instanceof String) {
                jSONStringer.value(obj);
            } else {
                jSONStringer.value(JSONObject.NULL);
            }
            jSONStringer.endObject();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
