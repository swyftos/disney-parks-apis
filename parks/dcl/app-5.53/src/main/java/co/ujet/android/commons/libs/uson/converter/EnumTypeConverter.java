package co.ujet.android.commons.libs.uson.converter;

import co.ujet.android.commons.libs.uson.TypeToken;
import java.lang.Enum;
import org.json.JSONException;
import org.json.JSONStringer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class EnumTypeConverter<T extends Enum> implements TypeConverter<T> {
    private TypeToken<T> typeToken;

    public EnumTypeConverter(TypeToken<T> typeToken) {
        this.typeToken = typeToken;
    }

    @Override // co.ujet.android.commons.libs.uson.converter.TypeConverter
    public T convert(Object obj) {
        if (obj instanceof Enum) {
            return (T) obj;
        }
        if (obj instanceof String) {
            return (T) Enum.valueOf(this.typeToken.getRawType(), (String) obj);
        }
        return null;
    }

    @Override // co.ujet.android.commons.libs.uson.converter.TypeConverter
    public void toJson(Object obj, JSONStringer jSONStringer) {
        try {
            if (!this.typeToken.getRawType().isInstance(obj)) {
                if (obj instanceof String) {
                    Enum[] enumArr = (Enum[]) this.typeToken.getRawType().getEnumConstants();
                    if (enumArr == null) {
                        jSONStringer.value((Object) null);
                        return;
                    }
                    for (Enum r0 : enumArr) {
                        if (r0.name().equals(obj)) {
                            jSONStringer.value(obj);
                            return;
                        }
                    }
                    jSONStringer.value((Object) null);
                    return;
                }
                jSONStringer.value((Object) null);
                return;
            }
            jSONStringer.value(((Enum) obj).name());
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }
}
