package com.adobe.marketing.mobile.util;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class DataReader {
    private DataReader() {
    }

    private static boolean checkOverflow(Class<?> cls, Number number) {
        if (Double.class.equals(cls)) {
            return false;
        }
        if (Float.class.equals(cls)) {
            if (!(number instanceof Double)) {
                return false;
            }
            double dDoubleValue = number.doubleValue();
            return dDoubleValue < 1.401298464324817E-45d || dDoubleValue > 3.4028234663852886E38d;
        }
        if (Long.class.equals(cls)) {
            if (!(number instanceof Double) && !(number instanceof Float)) {
                return false;
            }
            double dDoubleValue2 = number.doubleValue();
            return dDoubleValue2 < -9.223372036854776E18d || dDoubleValue2 > 9.223372036854776E18d;
        }
        if (Integer.class.equals(cls)) {
            if ((number instanceof Double) || (number instanceof Float)) {
                double dDoubleValue3 = number.doubleValue();
                return dDoubleValue3 < -2.147483648E9d || dDoubleValue3 > 2.147483647E9d;
            }
            long jLongValue = number.longValue();
            return jLongValue < -2147483648L || jLongValue > 2147483647L;
        }
        if (Short.class.equals(cls)) {
            if ((number instanceof Double) || (number instanceof Float)) {
                double dDoubleValue4 = number.doubleValue();
                return dDoubleValue4 < -32768.0d || dDoubleValue4 > 32767.0d;
            }
            long jLongValue2 = number.longValue();
            return jLongValue2 < -32768 || jLongValue2 > 32767;
        }
        if (!Byte.class.equals(cls)) {
            return false;
        }
        if ((number instanceof Double) || (number instanceof Float)) {
            double dDoubleValue5 = number.doubleValue();
            return dDoubleValue5 < -128.0d || dDoubleValue5 > 127.0d;
        }
        long jLongValue3 = number.longValue();
        return jLongValue3 < -128 || jLongValue3 > 127;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T castObject(Class<T> cls, Object obj) throws DataReaderException {
        if (obj == 0) {
            return null;
        }
        try {
            if (!Number.class.isAssignableFrom(cls) || !(obj instanceof Number)) {
                return (String.class.equals(cls) && (obj instanceof String)) ? obj : cls.cast(obj);
            }
            Number number = (Number) obj;
            if (checkOverflow(cls, number)) {
                throw new DataReaderException("Value overflows type " + cls);
            }
            if (Byte.class.equals(cls)) {
                return (T) Byte.valueOf(number.byteValue());
            }
            if (Short.class.equals(cls)) {
                return (T) Short.valueOf(number.shortValue());
            }
            if (Integer.class.equals(cls)) {
                return (T) Integer.valueOf(number.intValue());
            }
            if (Long.class.equals(cls)) {
                return (T) Long.valueOf(number.longValue());
            }
            if (Double.class.equals(cls)) {
                return (T) Double.valueOf(number.doubleValue());
            }
            if (Float.class.equals(cls)) {
                return (T) Float.valueOf(number.floatValue());
            }
            return null;
        } catch (ClassCastException e) {
            throw new DataReaderException(e);
        }
    }

    private static <T> T getTypedObject(Class<T> cls, Map<String, ?> map, String str) throws DataReaderException {
        if (map == null || str == null) {
            throw new DataReaderException("Map or key is null");
        }
        return (T) castObject(cls, map.get(str));
    }

    private static <T> T optTypedObject(Class<T> cls, Map<String, ?> map, String str, T t) {
        Object typedObject;
        try {
            typedObject = getTypedObject(cls, map, str);
        } catch (DataReaderException unused) {
            typedObject = null;
        }
        return typedObject != null ? (T) typedObject : t;
    }

    public static <T> Map<String, T> getTypedMap(Class<T> cls, Map<String, ?> map, String str) throws DataReaderException {
        if (cls == null) {
            throw new DataReaderException("Class type is null");
        }
        if (map == null || str == null) {
            throw new DataReaderException("Map or key is null");
        }
        Object obj = map.get(str);
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Map)) {
            throw new DataReaderException("Value is not a map");
        }
        Map<String, T> map2 = (Map) obj;
        for (Map.Entry<String, T> entry : map2.entrySet()) {
            if (!(entry.getKey() instanceof String)) {
                throw new DataReaderException("Map entry is not of expected type");
            }
            if (entry.getValue() != null && !cls.isInstance(entry.getValue())) {
                throw new DataReaderException("Map entry is not of expected type");
            }
        }
        return map2;
    }

    public static <T> Map<String, T> optTypedMap(Class<T> cls, Map<String, ?> map, String str, Map<String, T> map2) {
        Map<String, T> typedMap;
        try {
            typedMap = getTypedMap(cls, map, str);
        } catch (DataReaderException unused) {
            typedMap = null;
        }
        return typedMap != null ? typedMap : map2;
    }

    public static <T> List<T> getTypedList(Class<T> cls, Map<String, ?> map, String str) throws DataReaderException {
        if (cls == null) {
            throw new DataReaderException("Class type is null");
        }
        if (map == null || str == null) {
            throw new DataReaderException("Map or key is null");
        }
        Object obj = map.get(str);
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof List)) {
            throw new DataReaderException("Value is not a list");
        }
        List<T> list = (List) obj;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!cls.isInstance(it.next())) {
                throw new DataReaderException("List entry is not of expected type");
            }
        }
        return list;
    }

    public static <T> List<T> optTypedList(Class<T> cls, Map<String, ?> map, String str, List<T> list) {
        List<T> typedList;
        try {
            typedList = getTypedList(cls, map, str);
        } catch (DataReaderException unused) {
            typedList = null;
        }
        return typedList != null ? typedList : list;
    }

    public static <T> List<Map<String, T>> getTypedListOfMap(Class<T> cls, Map<String, ?> map, String str) throws DataReaderException {
        if (cls == null) {
            throw new DataReaderException("Class type is null");
        }
        if (map == null || str == null) {
            throw new DataReaderException("Map or key is null");
        }
        Object obj = map.get(str);
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof List)) {
            throw new DataReaderException("Value is not a list");
        }
        List<Map<String, T>> list = (List) obj;
        for (Map<String, T> map2 : list) {
            if (!(map2 instanceof Map)) {
                throw new DataReaderException("List entry is not of expected type");
            }
            for (Map.Entry<String, T> entry : map2.entrySet()) {
                if (!(entry.getKey() instanceof String)) {
                    throw new DataReaderException("Map entry is not of expected type");
                }
                if (entry.getValue() != null && !cls.isInstance(entry.getValue())) {
                    throw new DataReaderException("Map entry is not of expected type");
                }
            }
        }
        return list;
    }

    public static <T> List<Map<String, T>> optTypedListOfMap(Class<T> cls, Map<String, ?> map, String str, List<Map<String, T>> list) {
        List<Map<String, T>> typedListOfMap;
        try {
            typedListOfMap = getTypedListOfMap(cls, map, str);
        } catch (DataReaderException unused) {
            typedListOfMap = null;
        }
        return typedListOfMap != null ? typedListOfMap : list;
    }

    public static boolean getBoolean(Map<String, ?> map, String str) throws DataReaderException {
        Boolean bool = (Boolean) getTypedObject(Boolean.class, map, str);
        if (bool == null) {
            throw new DataReaderException("Map contains null value for key");
        }
        return bool.booleanValue();
    }

    public static boolean optBoolean(Map<String, ?> map, String str, boolean z) {
        return ((Boolean) optTypedObject(Boolean.class, map, str, Boolean.valueOf(z))).booleanValue();
    }

    public static int getInt(Map<String, ?> map, String str) throws DataReaderException {
        Integer num = (Integer) getTypedObject(Integer.class, map, str);
        if (num == null) {
            throw new DataReaderException("Map contains null value for key");
        }
        return num.intValue();
    }

    public static int optInt(Map<String, ?> map, String str, int i) {
        return ((Integer) optTypedObject(Integer.class, map, str, Integer.valueOf(i))).intValue();
    }

    public static long getLong(Map<String, ?> map, String str) throws DataReaderException {
        Long l = (Long) getTypedObject(Long.class, map, str);
        if (l == null) {
            throw new DataReaderException("Map contains null value for key");
        }
        return l.longValue();
    }

    public static long optLong(Map<String, ?> map, String str, long j) {
        return ((Long) optTypedObject(Long.class, map, str, Long.valueOf(j))).longValue();
    }

    public static float getFloat(Map<String, ?> map, String str) throws DataReaderException {
        Float f = (Float) getTypedObject(Float.class, map, str);
        if (f == null) {
            throw new DataReaderException("Map contains null value for key");
        }
        return f.floatValue();
    }

    public static float optFloat(Map<String, ?> map, String str, float f) {
        return ((Float) optTypedObject(Float.class, map, str, Float.valueOf(f))).floatValue();
    }

    public static double getDouble(Map<String, ?> map, String str) throws DataReaderException {
        Double d = (Double) getTypedObject(Double.class, map, str);
        if (d == null) {
            throw new DataReaderException("Map contains null value for key");
        }
        return d.doubleValue();
    }

    public static double optDouble(Map<String, ?> map, String str, double d) {
        return ((Double) optTypedObject(Double.class, map, str, Double.valueOf(d))).doubleValue();
    }

    public static String getString(Map<String, ?> map, String str) throws DataReaderException {
        return (String) getTypedObject(String.class, map, str);
    }

    public static String optString(Map<String, ?> map, String str, String str2) {
        return (String) optTypedObject(String.class, map, str, str2);
    }

    public static Map<String, String> getStringMap(Map<String, ?> map, String str) throws DataReaderException {
        return getTypedMap(String.class, map, str);
    }

    public static Map<String, String> optStringMap(Map<String, ?> map, String str, Map<String, String> map2) {
        return optTypedMap(String.class, map, str, map2);
    }

    public static List<String> getStringList(Map<String, ?> map, String str) throws DataReaderException {
        return getTypedList(String.class, map, str);
    }

    public static List<String> optStringList(Map<String, ?> map, String str, List<String> list) {
        return optTypedList(String.class, map, str, list);
    }
}
