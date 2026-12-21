package co.ujet.android.commons.libs.uson;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class UsonUtil {
    public static Type getMapKeyType(TypeToken typeToken) {
        Type type = typeToken.getType();
        if (!(type instanceof ParameterizedType)) {
            return String.class;
        }
        return ((ParameterizedType) type).getActualTypeArguments()[0];
    }

    public static Type getMapValueType(TypeToken typeToken) {
        Type type = typeToken.getType();
        if (!(type instanceof ParameterizedType)) {
            return Object.class;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type type2 = parameterizedType.getActualTypeArguments()[1];
        if (type2 instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
            if (upperBounds.length <= 0) {
                return Object.class;
            }
            Type type3 = upperBounds[0];
            return !(type3 instanceof ParameterizedType) ? Object.class : ((ParameterizedType) type3).getRawType();
        }
        return parameterizedType.getActualTypeArguments()[1];
    }

    public static Type getArrayComponentType(TypeToken typeToken) {
        if (typeToken.getType() instanceof GenericArrayType) {
            return ((GenericArrayType) typeToken.getType()).getGenericComponentType();
        }
        return typeToken.getRawType().getComponentType();
    }

    public static Class<?> getArrayComponentRawType(TypeToken typeToken) {
        return getRawType(getArrayComponentType(typeToken));
    }

    public static Type getListComponentType(TypeToken typeToken) {
        if (typeToken.getType() instanceof ParameterizedType) {
            return ((ParameterizedType) typeToken.getType()).getActualTypeArguments()[0];
        }
        return Object.class;
    }

    public static Class<?> getListComponentRawType(TypeToken typeToken) {
        return getRawType(getListComponentType(typeToken));
    }

    public static Class<?> getRawType(Type type) {
        if (type instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(getRawType(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            return upperBounds.length == 0 ? Object.class : getRawType(upperBounds[0]);
        }
        throw new UsonException("Can't get the raw type of " + type);
    }

    public static boolean isPrimitiveType(Class<?> cls) {
        return cls == Integer.TYPE || cls == Float.TYPE || cls == Double.TYPE || cls == Boolean.TYPE || cls == Long.TYPE;
    }

    public static boolean isBoxedPrimitiveType(Class<?> cls) {
        return cls == Integer.class || cls == Float.class || cls == Double.class || cls == Boolean.class || cls == Long.class;
    }

    public static JSONArray toJsonArray(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        if (obj instanceof String) {
            try {
                return new JSONArray((String) obj);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public static JSONObject toJsonObject(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        if (obj instanceof String) {
            try {
                return new JSONObject((String) obj);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public static <T> T newInstance(TypeToken<T> typeToken) {
        try {
            if (typeToken.getRawType() == List.class) {
                return (T) new ArrayList();
            }
            if (typeToken.getRawType() == Map.class) {
                return (T) new HashMap();
            }
            return typeToken.getRawType().newInstance();
        } catch (IllegalAccessException e) {
            throw new UsonException(e);
        } catch (InstantiationException e2) {
            throw new UsonException(e2);
        }
    }

    public static void setField(Field field, Object obj, Object obj2) {
        try {
            field.set(obj, obj2);
        } catch (IllegalAccessException e) {
            throw new UsonException(e);
        }
    }

    public static Object get(Field field, Object obj) {
        try {
            return field.get(obj);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        }
    }
}
