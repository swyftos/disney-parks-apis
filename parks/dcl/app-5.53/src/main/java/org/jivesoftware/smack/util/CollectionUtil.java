package org.jivesoftware.smack.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class CollectionUtil {

    public interface Predicate<T> {
        boolean test(T t);
    }

    public static <T> Collection<T> requireNotEmpty(Collection<T> collection, String str) {
        if (collection == null) {
            throw new NullPointerException(str + " must not be null.");
        }
        if (!collection.isEmpty()) {
            return collection;
        }
        throw new IllegalArgumentException(str + " must not be empty.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T, C extends Collection<T>> List<T> removeUntil(C c, Predicate<T> predicate) {
        ArrayList arrayList = new ArrayList(c.size());
        Iterator it = c.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (predicate.test(next)) {
                break;
            }
            arrayList.add(next);
            it.remove();
        }
        return arrayList;
    }

    public static <T> ArrayList<T> newListWith(Collection<? extends T> collection) {
        if (collection == null) {
            return null;
        }
        return new ArrayList<>(collection);
    }

    public static <T> List<T> cloneAndSeal(Collection<? extends T> collection) {
        if (collection == null) {
            return Collections.EMPTY_LIST;
        }
        return Collections.unmodifiableList(newListWith(collection));
    }

    public static <K, V> Map<K, V> cloneAndSeal(Map<K, V> map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    public static <T> Set<T> newSetWith(Collection<? extends T> collection) {
        if (collection == null) {
            return null;
        }
        return new HashSet(collection);
    }

    public static <T> List<T> emptyOrSingletonListFrom(T t) {
        if (t == null) {
            return Collections.EMPTY_LIST;
        }
        return Collections.singletonList(t);
    }
}
