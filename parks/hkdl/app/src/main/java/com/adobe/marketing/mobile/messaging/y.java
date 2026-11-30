package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.Message;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class y {

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends ArrayList<T> {
        final /* synthetic */ Object a;

        a(Object obj) {
            this.a = obj;
            add(obj);
        }
    }

    static <T> List<T> a(T t) {
        return new a(t);
    }

    static <T> List<T> b(List<T> list) {
        return new ArrayList(list);
    }

    public static Message c(id.m<id.j> mVar) {
        if (mVar == null) {
            return null;
        }
        return c0.c().d(((id.j) mVar.a()).getId());
    }

    static boolean d(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public static o0 e(String str) {
        if (td.m.a(str)) {
            return null;
        }
        return o0.b(str);
    }

    public static Map<o0, List<d0>> f(o0 o0Var, d0 d0Var, Map<o0, List<d0>> map) {
        if (d0Var == null || map == null) {
            return map;
        }
        HashMap map2 = new HashMap(map);
        List list = (List) map2.get(o0Var);
        List listA = list != null ? list : a(d0Var);
        if (list != null) {
            listA.add(d0Var);
        }
        map2.put(o0Var, listA);
        return map2;
    }

    public static Map<o0, List<d0>> g(o0 o0Var, List<d0> list, Map<o0, List<d0>> map) {
        if (d(list) || map == null) {
            return map;
        }
        HashMap map2 = new HashMap(map);
        List list2 = (List) map2.get(o0Var);
        List listB = list2 != null ? list2 : b(list);
        if (list2 != null) {
            for (d0 d0Var : list) {
                if (listB.contains(d0Var)) {
                    listB.set(listB.indexOf(d0Var), d0Var);
                } else {
                    listB.add(d0Var);
                }
            }
        }
        map2.put(o0Var, listB);
        return map2;
    }
}
