package com.adobe.marketing.mobile.util;

import com.adobe.marketing.mobile.services.Log;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class EventDataUtils {
    private static final String LOG_SOURCE = "EventDataUtils";
    private static final int MAX_DEPTH = 256;
    private static final Set<Class<?>> immutableClasses;

    private enum CloneMode {
        ImmutableContainer,
        MutableContainer
    }

    static {
        HashSet hashSet = new HashSet();
        immutableClasses = hashSet;
        hashSet.add(Boolean.class);
        hashSet.add(Byte.class);
        hashSet.add(Short.class);
        hashSet.add(Integer.class);
        hashSet.add(Long.class);
        hashSet.add(Float.class);
        hashSet.add(Double.class);
        hashSet.add(BigDecimal.class);
        hashSet.add(BigInteger.class);
        hashSet.add(Character.class);
        hashSet.add(String.class);
        hashSet.add(UUID.class);
    }

    private EventDataUtils() {
    }

    private static Object cloneObject(Object obj, CloneMode cloneMode, int i) throws CloneFailedException {
        if (obj == null) {
            return null;
        }
        if (i > 256) {
            throw new CloneFailedException(CloneFailedException.Reason.MAX_DEPTH_REACHED);
        }
        Class<?> cls = obj.getClass();
        if (immutableClasses.contains(cls)) {
            return obj;
        }
        if (obj instanceof Map) {
            return cloneMap((Map) obj, cloneMode, i);
        }
        if (obj instanceof Collection) {
            return cloneCollection((Collection) obj, cloneMode, i);
        }
        if (obj.getClass().isArray()) {
            return cloneArray(obj, cloneMode, i);
        }
        Log.trace("MobileCore", LOG_SOURCE, "Cannot clone object of type: %s", new Object[]{cls.getSimpleName()});
        throw new CloneFailedException(CloneFailedException.Reason.UNSUPPORTED_TYPE);
    }

    private static Map<String, Object> cloneMap(Map<?, ?> map, CloneMode cloneMode, int i) throws CloneFailedException {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key instanceof String) {
                try {
                    map2.put(key.toString(), cloneObject(entry.getValue(), cloneMode, i + 1));
                } catch (CloneFailedException e) {
                    if (e.getReason() != CloneFailedException.Reason.UNSUPPORTED_TYPE) {
                        throw e;
                    }
                    Log.trace("MobileCore", LOG_SOURCE, "cloneMap - Skipped cloning key %s due to %s", new Object[]{key, e.getMessage()});
                }
            }
        }
        return cloneMode == CloneMode.ImmutableContainer ? Collections.unmodifiableMap(map2) : map2;
    }

    private static Collection<Object> cloneCollection(Collection<?> collection, CloneMode cloneMode, int i) throws CloneFailedException {
        if (collection == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(cloneObject(it.next(), cloneMode, i + 1));
            } catch (CloneFailedException e) {
                if (e.getReason() != CloneFailedException.Reason.UNSUPPORTED_TYPE) {
                    throw e;
                }
                Log.trace("MobileCore", LOG_SOURCE, "cloneCollection - Skipped cloning element due to %s", new Object[]{e.getMessage()});
            }
        }
        return cloneMode == CloneMode.ImmutableContainer ? Collections.unmodifiableList(arrayList) : arrayList;
    }

    private static Collection<Object> cloneArray(Object obj, CloneMode cloneMode, int i) throws CloneFailedException {
        if (obj == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = Array.getLength(obj);
        for (int i2 = 0; i2 < length; i2++) {
            try {
                arrayList.add(cloneObject(Array.get(obj, i2), cloneMode, i + 1));
            } catch (CloneFailedException e) {
                if (e.getReason() != CloneFailedException.Reason.UNSUPPORTED_TYPE) {
                    throw e;
                }
                Log.trace("MobileCore", LOG_SOURCE, "cloneArray - Skipped cloning element due to %s", new Object[]{e.getMessage()});
            }
        }
        return cloneMode == CloneMode.ImmutableContainer ? Collections.unmodifiableList(arrayList) : arrayList;
    }

    public static Map<String, Object> clone(Map<String, ?> map) throws CloneFailedException {
        return cloneMap(map, CloneMode.MutableContainer, 0);
    }

    public static Map<String, Object> immutableClone(Map<String, ?> map) throws CloneFailedException {
        return cloneMap(map, CloneMode.ImmutableContainer, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Map<String, Object> castFromGenericType(Map<?, ?> map) {
        if (map == 0) {
            return null;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (!(((Map.Entry) it.next()).getKey() instanceof String)) {
                return null;
            }
        }
        return map;
    }
}
