package co.ujet.android.commons.libs.uson.converter;

import org.json.JSONException;
import org.json.JSONStringer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class LongTypeConverter implements TypeConverter<Long> {
    private Long defaultValue;

    public LongTypeConverter(Long l) {
        this.defaultValue = l;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // co.ujet.android.commons.libs.uson.converter.TypeConverter
    public Long convert(Object obj) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            try {
                return Long.valueOf((String) obj);
            } catch (NumberFormatException unused) {
            }
        }
        return this.defaultValue;
    }

    @Override // co.ujet.android.commons.libs.uson.converter.TypeConverter
    public void toJson(Object obj, JSONStringer jSONStringer) {
        try {
            if (obj == null) {
                jSONStringer.value(this.defaultValue);
                return;
            }
            if (obj instanceof Number) {
                jSONStringer.value(((Number) obj).longValue());
            } else if (obj instanceof String) {
                jSONStringer.value(Long.parseLong((String) obj));
            } else {
                jSONStringer.value(this.defaultValue);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
