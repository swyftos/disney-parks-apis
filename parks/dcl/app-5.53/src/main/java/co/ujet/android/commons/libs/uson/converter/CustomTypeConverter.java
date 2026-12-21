package co.ujet.android.commons.libs.uson.converter;

import co.ujet.android.commons.libs.uson.ClassMetadata;
import co.ujet.android.commons.libs.uson.ClassMetadataCache;
import co.ujet.android.commons.libs.uson.TypeConverters;
import co.ujet.android.commons.libs.uson.TypeToken;
import co.ujet.android.commons.libs.uson.UsonUtil;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import java.lang.reflect.Field;
import java.util.Stack;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class CustomTypeConverter<T> implements TypeConverter<T> {
    private static final String CLASS_NAME_KEY = "__clazz__";
    private final ClassMetadataCache classMetadataCache;
    private final Logger logger = (Logger) EntryPointFactory.INSTANCE.provideEntryPoint(Logger.class);
    private final TypeConverters typeConverters;
    private final TypeToken<T> typeToken;

    public CustomTypeConverter(TypeToken<T> typeToken, TypeConverters typeConverters, ClassMetadataCache classMetadataCache) {
        this.typeConverters = typeConverters;
        this.classMetadataCache = classMetadataCache;
        this.typeToken = typeToken;
    }

    @Override // co.ujet.android.commons.libs.uson.converter.TypeConverter
    public T convert(Object obj) {
        JSONObject jsonObject = UsonUtil.toJsonObject(obj);
        if (jsonObject == null) {
            return null;
        }
        if (jsonObject.has(CLASS_NAME_KEY)) {
            String strOptString = jsonObject.optString(CLASS_NAME_KEY);
            if (!strOptString.equals(this.typeToken.getRawType().getName())) {
                try {
                    return this.typeConverters.getConverter(Class.forName(strOptString)).convert(obj);
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
        T t = (T) UsonUtil.newInstance(this.typeToken);
        Stack<TypeToken> typeHierarchy = getTypeHierarchy(this.typeToken);
        while (!typeHierarchy.empty()) {
            ClassMetadata classMetadata = this.classMetadataCache.get(typeHierarchy.pop().getRawType());
            for (int i = 0; i < classMetadata.size(); i++) {
                Object objOpt = jsonObject.opt(classMetadata.getSerializedName(i));
                if (objOpt != null) {
                    Field field = classMetadata.getField(i);
                    TypeConverter<T> converter = this.typeConverters.getConverter(new TypeToken<>(field.getGenericType()));
                    if (converter != null) {
                        UsonUtil.setField(field, t, converter.convert(objOpt));
                    }
                }
            }
        }
        return t;
    }

    @Override // co.ujet.android.commons.libs.uson.converter.TypeConverter
    public void toJson(Object obj, JSONStringer jSONStringer) {
        try {
            if (obj == null) {
                jSONStringer.value(JSONObject.NULL);
                return;
            }
            if (!this.typeToken.getRawType().isInstance(obj)) {
                jSONStringer.value(JSONObject.NULL);
                this.logger.w("Invalid instance type: " + obj + ", Expected type: " + this.typeToken.getRawType(), new Object[0]);
                return;
            }
            objectToJson(obj, jSONStringer);
        } catch (JSONException unused) {
        }
    }

    private void objectToJson(Object obj, JSONStringer jSONStringer) throws JSONException {
        Stack<TypeToken> typeHierarchy;
        jSONStringer.object();
        if (this.typeToken.getRawType() != obj.getClass() && this.typeToken.getRawType().isAssignableFrom(obj.getClass())) {
            jSONStringer.key(CLASS_NAME_KEY);
            jSONStringer.value(obj.getClass().getName());
            typeHierarchy = getTypeHierarchy(new TypeToken(obj.getClass()));
        } else {
            typeHierarchy = getTypeHierarchy(this.typeToken);
        }
        while (!typeHierarchy.empty()) {
            ClassMetadata classMetadata = this.classMetadataCache.get(typeHierarchy.pop().getRawType());
            for (int i = 0; i < classMetadata.size(); i++) {
                Field field = classMetadata.getField(i);
                Object obj2 = UsonUtil.get(field, obj);
                if (obj2 != null) {
                    TypeConverter<T> converter = this.typeConverters.getConverter(new TypeToken<>(field.getGenericType()));
                    jSONStringer.key(classMetadata.getSerializedName(i));
                    converter.toJson(obj2, jSONStringer);
                }
            }
        }
        jSONStringer.endObject();
    }

    private Stack<TypeToken> getTypeHierarchy(TypeToken typeToken) {
        Stack<TypeToken> stack = new Stack<>();
        stack.add(typeToken);
        while (typeToken.getRawType().getSuperclass() != Object.class) {
            TypeToken typeToken2 = new TypeToken(typeToken.getRawType().getGenericSuperclass());
            stack.add(typeToken2);
            typeToken = typeToken2;
        }
        return stack;
    }
}
