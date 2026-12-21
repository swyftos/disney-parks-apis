package org.minidns.util;

import java.util.Iterator;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class CollectionsUtil {
    public static <T> T getRandomFrom(Set<T> set, Random random) {
        int iNextInt = random.nextInt(set.size());
        Iterator<T> it = set.iterator();
        for (int i = 0; i < iNextInt && it.hasNext(); i++) {
            it.next();
        }
        return it.next();
    }
}
