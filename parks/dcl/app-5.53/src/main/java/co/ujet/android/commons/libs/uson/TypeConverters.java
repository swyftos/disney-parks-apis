package co.ujet.android.commons.libs.uson;

import co.ujet.android.commons.libs.uson.converter.ArrayTypeConverter;
import co.ujet.android.commons.libs.uson.converter.BooleanTypeConverter;
import co.ujet.android.commons.libs.uson.converter.CharacterTypeConverter;
import co.ujet.android.commons.libs.uson.converter.CustomTypeConverter;
import co.ujet.android.commons.libs.uson.converter.DateTypeConverter;
import co.ujet.android.commons.libs.uson.converter.DoubleTypeConverter;
import co.ujet.android.commons.libs.uson.converter.EnumTypeConverter;
import co.ujet.android.commons.libs.uson.converter.FloatTypeConverter;
import co.ujet.android.commons.libs.uson.converter.IntegerTypeConverter;
import co.ujet.android.commons.libs.uson.converter.ListTypeConverter;
import co.ujet.android.commons.libs.uson.converter.LongTypeConverter;
import co.ujet.android.commons.libs.uson.converter.MapTypeConverter;
import co.ujet.android.commons.libs.uson.converter.ObjectTypeConverter;
import co.ujet.android.commons.libs.uson.converter.StringTypeConverter;
import co.ujet.android.commons.libs.uson.converter.TypeConverter;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class TypeConverters {
    private ClassMetadataCache classMetadataCache;
    private HashMap<Class<?>, TypeConverter> converters;

    public TypeConverters(ClassMetadataCache classMetadataCache) {
        this.classMetadataCache = classMetadataCache;
        HashMap<Class<?>, TypeConverter> map = new HashMap<>();
        this.converters = map;
        map.put(Object.class, new ObjectTypeConverter());
        this.converters.put(Integer.TYPE, new IntegerTypeConverter(0));
        this.converters.put(Long.TYPE, new LongTypeConverter(0L));
        this.converters.put(Float.TYPE, new FloatTypeConverter(Float.valueOf(0.0f)));
        this.converters.put(Double.TYPE, new DoubleTypeConverter(Double.valueOf(0.0d)));
        this.converters.put(Boolean.TYPE, new BooleanTypeConverter(Boolean.FALSE));
        this.converters.put(Integer.class, new IntegerTypeConverter(null));
        this.converters.put(Long.class, new LongTypeConverter(null));
        this.converters.put(Float.class, new FloatTypeConverter(null));
        this.converters.put(Double.class, new DoubleTypeConverter(null));
        this.converters.put(Boolean.class, new BooleanTypeConverter(null));
        this.converters.put(Character.TYPE, new CharacterTypeConverter((char) 0));
        this.converters.put(Character.class, new CharacterTypeConverter(null));
        this.converters.put(String.class, new StringTypeConverter());
        this.converters.put(Date.class, new DateTypeConverter());
    }

    public <T> TypeConverter<T> getConverter(Class<T> cls) {
        return getConverter(new TypeToken<>(cls));
    }

    public <T> TypeConverter<T> getConverter(TypeToken<T> typeToken) {
        if (this.converters.containsKey(typeToken.getRawType())) {
            return this.converters.get(typeToken.getRawType());
        }
        if (List.class.isAssignableFrom(typeToken.getRawType())) {
            return new ListTypeConverter(typeToken, this);
        }
        if (Enum.class.isAssignableFrom(typeToken.getRawType())) {
            return new EnumTypeConverter(typeToken);
        }
        if (typeToken.getRawType().isArray()) {
            return new ArrayTypeConverter(typeToken, this);
        }
        if (Map.class.isAssignableFrom(typeToken.getRawType())) {
            return new MapTypeConverter(typeToken, this);
        }
        return new CustomTypeConverter(typeToken, this, this.classMetadataCache);
    }
}
