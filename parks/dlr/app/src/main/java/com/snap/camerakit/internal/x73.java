package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class x73 {
    public static o8 a(List list, zw5 zw5Var) {
        vc5 vc5Var;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wn2 wn2Var = (wn2) it.next();
            String str = wn2Var.a;
            synchronized (zw5Var) {
                vc5Var = (vc5) zw5Var.b.get(gt0.a(str, "policy"));
            }
            if (vc5Var != null) {
                if (!arrayList.isEmpty()) {
                    Logger.getLogger(x73.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", arrayList);
                }
                o8 o8VarA = vc5Var.a(wn2Var.b);
                return o8VarA.a != null ? o8VarA : new o8(new cy2(vc5Var, o8VarA.b));
            }
            arrayList.add(str);
        }
        return new o8(lg2.g.e("None of " + arrayList + " specified by Service Config are available."));
    }

    public static List b(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            if (map.size() != 1) {
                throw new RuntimeException("There are " + map.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + map);
            }
            String str = (String) ((Map.Entry) map.entrySet().iterator().next()).getKey();
            arrayList.add(new wn2(str, l30.f(str, map)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static List c(Map map) {
        String strG;
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("loadBalancingConfig")) {
            List listC = l30.c("loadBalancingConfig", map);
            if (listC == null) {
                listC = null;
            } else {
                for (int i = 0; i < listC.size(); i++) {
                    if (!(listC.get(i) instanceof Map)) {
                        throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", listC.get(i), Integer.valueOf(i), listC));
                    }
                }
            }
            arrayList.addAll(listC);
        }
        if (arrayList.isEmpty() && (strG = l30.g("loadBalancingPolicy", map)) != null) {
            arrayList.add(Collections.singletonMap(strG.toLowerCase(Locale.ROOT), Collections.EMPTY_MAP));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x004c, please report this as an issue */
    public static Set d(String str, Map map) {
        om1 om1VarValueOf;
        lg2 lg2VarE;
        List listC = l30.c(str, map);
        if (listC == null) {
            return null;
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(om1.class);
        for (Object obj : listC) {
            if (obj instanceof Double) {
                Double d = (Double) obj;
                int iIntValue = d.intValue();
                vq5.a(obj, "Status code %s is not integral", ((double) iIntValue) == d.doubleValue());
                if (iIntValue >= 0) {
                    List list = lg2.d;
                    if (iIntValue >= list.size()) {
                        lg2VarE = lg2.g.e("Unknown code " + iIntValue);
                    } else {
                        lg2VarE = (lg2) list.get(iIntValue);
                    }
                } else {
                    lg2VarE = lg2.g.e("Unknown code " + iIntValue);
                }
                om1VarValueOf = lg2VarE.a;
                vq5.a(obj, "Status code %s is not valid", om1VarValueOf.b() == d.intValue());
            } else {
                if (!(obj instanceof String)) {
                    throw new hh("Can not convert status code " + obj + " to Status.Code, because its type is " + obj.getClass());
                }
                try {
                    om1VarValueOf = om1.valueOf((String) obj);
                } catch (IllegalArgumentException e) {
                    throw new hh("Status code " + obj + " is not valid", e);
                }
            }
            enumSetNoneOf.add(om1VarValueOf);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }
}
