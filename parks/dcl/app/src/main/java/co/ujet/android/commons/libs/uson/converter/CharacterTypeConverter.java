package co.ujet.android.commons.libs.uson.converter;

import org.json.JSONException;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public class CharacterTypeConverter implements TypeConverter<Character> {
    private Character defaultValue;

    public CharacterTypeConverter(Character ch) {
        this.defaultValue = ch;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // co.ujet.android.commons.libs.uson.converter.TypeConverter
    public Character convert(Object obj) {
        if (obj instanceof Character) {
            return (Character) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 1) {
                return Character.valueOf(str.charAt(0));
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
            if (obj instanceof Character) {
                jSONStringer.value(obj.toString());
            } else if (obj.getClass() == Character.TYPE) {
                jSONStringer.value(String.valueOf(obj));
            } else {
                jSONStringer.value(this.defaultValue);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
