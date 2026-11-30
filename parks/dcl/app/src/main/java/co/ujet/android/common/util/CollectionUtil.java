package co.ujet.android.common.util;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CollectionUtil {
    public static ArrayList a(List list, Predicate predicate) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (predicate.a(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
