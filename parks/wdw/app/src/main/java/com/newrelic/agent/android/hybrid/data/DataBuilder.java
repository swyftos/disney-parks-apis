package com.newrelic.agent.android.hybrid.data;

import bi0.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ji0.b;
import ji0.c;
import ji0.d;
import ji0.e;
import ji0.f;
import ji0.g;

/* JADX INFO: loaded from: classes4.dex */
public class DataBuilder {
    public static Map<String, Object> attributesMapFromAgentData(d dVar) {
        HashMap map = new HashMap();
        for (int i = 0; i < dVar.N(); i++) {
            g gVarL = dVar.L(i);
            map.put(gVarL.l(), gVarL.m());
        }
        for (int i2 = 0; i2 < dVar.J(); i2++) {
            f fVarH = dVar.H(i2);
            map.put(fVarH.l(), Long.valueOf(fVarH.m()));
        }
        for (int i3 = 0; i3 < dVar.z(); i3++) {
            c cVarX = dVar.x(i3);
            map.put(cVarX.l(), Double.valueOf(cVarX.m()));
        }
        for (int i4 = 0; i4 < dVar.q(); i4++) {
            b bVarO = dVar.o(i4);
            map.put(bVarO.l(), Boolean.valueOf(bVarO.m()));
        }
        for (int i5 = 0; i5 < dVar.G(); i5++) {
            li0.b bVarE = dVar.E(i5);
            map.put("name", bVarE.s());
            map.put("message", bVarE.r());
            map.put(HexAttribute.HEX_ATTR_JSERROR_FATAL, Boolean.valueOf(bVarE.q()));
            map.put(HexAttribute.HEX_ATTR_JSERROR_BUILDID, bVarE.n());
            map.put(HexAttribute.HEX_ATTR_JSERROR_BUNDLEID, bVarE.o());
            Thread threadCurrentThread = Thread.currentThread();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (int i6 = 0; i6 < bVarE.u().n(); i6++) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("fileName", bVarE.u().l(i6).n());
                linkedHashMap2.put("lineNumber", Integer.valueOf(bVarE.u().l(i6).o()));
                linkedHashMap2.put(HexAttribute.HEX_ATTR_JSERROR_METHOD, bVarE.u().l(i6).p());
                linkedHashMap2.put(HexAttribute.HEX_ATTR_JSERROR_COLUMN, Integer.valueOf(bVarE.u().l(i6).l()));
                linkedHashMap.put("frame " + i6, linkedHashMap2);
            }
            linkedHashMap.put("crashed", Boolean.FALSE);
            linkedHashMap.put("state", threadCurrentThread.getState().toString());
            linkedHashMap.put("threadNumber", Long.valueOf(threadCurrentThread.getId()));
            linkedHashMap.put("threadId", threadCurrentThread.getName());
            linkedHashMap.put("priority", Integer.valueOf(threadCurrentThread.getPriority()));
            map.put("thread 0", linkedHashMap);
        }
        return map;
    }

    protected static void computeIfAbsent(String str, Map<String, Integer> map, a aVar) {
        if (str == null || map.containsValue(str)) {
            return;
        }
        map.put(str, Integer.valueOf(aVar.n(str)));
    }

    public static a startAndFinishAgentData(Map<String, Object> map, Set<Map<String, Object>> set) {
        String str;
        HashMap map2 = new HashMap();
        a aVar = new a();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            computeIfAbsent(key, map2, aVar);
            if (value instanceof String) {
                computeIfAbsent((String) value, map2, aVar);
            }
        }
        Iterator<Map<String, Object>> it = set.iterator();
        List<Map> list = null;
        while (true) {
            str = "message";
            if (!it.hasNext()) {
                break;
            }
            Map<String, Object> next = it.next();
            computeIfAbsent((String) next.get("name"), map2, aVar);
            computeIfAbsent((String) next.get("message"), map2, aVar);
            list = (List) next.get("thread");
        }
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        if (list != null) {
            for (Map map3 : list) {
                HashMap map4 = new HashMap();
                map4.put("fileName", Integer.valueOf(aVar.n("")));
                for (Map.Entry entry2 : map3.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (value2 instanceof String) {
                        map4.put(str2, Integer.valueOf(aVar.n((String) value2)));
                    }
                }
                li0.a.q(aVar);
                if (map4.get(HexAttribute.HEX_ATTR_JSERROR_METHOD) != null) {
                    li0.a.k(aVar, ((Integer) map4.get(HexAttribute.HEX_ATTR_JSERROR_METHOD)).intValue());
                }
                if (map4.get("fileName") != null) {
                    li0.a.i(aVar, ((Integer) map4.get("fileName")).intValue());
                }
                if (map3.get("lineNumber") != null) {
                    li0.a.j(aVar, ((Integer) map3.get("lineNumber")).intValue());
                }
                if (map3.get(HexAttribute.HEX_ATTR_JSERROR_COLUMN) != null) {
                    li0.a.h(aVar, ((Integer) map3.get(HexAttribute.HEX_ATTR_JSERROR_COLUMN)).intValue());
                }
                arrayList.add(Integer.valueOf(li0.a.m(aVar)));
            }
        }
        int iJ = li0.c.j(aVar, li0.c.i(aVar, toArray(arrayList)));
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        for (Map.Entry<String, Object> entry3 : map.entrySet()) {
            int iIntValue = ((Integer) map2.get(entry3.getKey())).intValue();
            Object value3 = entry3.getValue();
            if (value3 instanceof String) {
                hashSet.add(Integer.valueOf(g.j(aVar, iIntValue, ((Integer) map2.get(value3)).intValue())));
            } else if ((value3 instanceof Double) || (value3 instanceof Float)) {
                hashSet2.add(Integer.valueOf(c.j(aVar, iIntValue, ((Number) value3).doubleValue())));
            } else if (value3 instanceof Number) {
                hashSet3.add(Integer.valueOf(f.j(aVar, iIntValue, ((Number) value3).longValue())));
            } else if (value3 instanceof Boolean) {
                hashSet4.add(Integer.valueOf(b.j(aVar, iIntValue, ((Boolean) value3).booleanValue())));
            }
        }
        int iW = !hashSet.isEmpty() ? d.w(aVar, toArray(hashSet)) : -1;
        int iS = !hashSet2.isEmpty() ? d.s(aVar, toArray(hashSet2)) : -1;
        int iV = !hashSet3.isEmpty() ? d.v(aVar, toArray(hashSet3)) : -1;
        int iR = !hashSet4.isEmpty() ? d.r(aVar, toArray(hashSet4)) : -1;
        HashSet hashSet5 = new HashSet();
        if (!set.isEmpty()) {
            for (Map<String, Object> map5 : set) {
                int iStringIndexMapOffset = stringIndexMapOffset(map2, map5.get("name"));
                int iStringIndexMapOffset2 = stringIndexMapOffset(map2, map5.get(str));
                boolean zBooleanValue = ((Boolean) map5.get(HexAttribute.HEX_ATTR_JSERROR_FATAL)).booleanValue();
                int iStringIndexMapOffset3 = stringIndexMapOffset(map2, map5.get(HexAttribute.HEX_ATTR_JSERROR_BUILDID));
                String str3 = str;
                int iStringIndexMapOffset4 = stringIndexMapOffset(map2, map5.get(HexAttribute.HEX_ATTR_JSERROR_BUNDLEID));
                li0.b.t(aVar);
                li0.b.j(aVar, zBooleanValue);
                if (-1 != iStringIndexMapOffset) {
                    li0.b.l(aVar, iStringIndexMapOffset);
                }
                if (-1 != iStringIndexMapOffset2) {
                    li0.b.k(aVar, iStringIndexMapOffset2);
                }
                if (-1 != iStringIndexMapOffset3) {
                    li0.b.h(aVar, iStringIndexMapOffset3);
                }
                if (-1 != iStringIndexMapOffset4) {
                    li0.b.i(aVar, iStringIndexMapOffset4);
                }
                li0.b.m(aVar, iJ);
                hashSet5.add(Integer.valueOf(li0.b.p(aVar)));
                str = str3;
            }
        }
        int iU = !hashSet5.isEmpty() ? d.u(aVar, toArray(hashSet5)) : -1;
        ji0.a.i(aVar);
        ji0.a.g(aVar, 0);
        ji0.a.f(aVar, 1);
        int iH = ji0.a.h(aVar);
        d.K(aVar);
        if (iW != -1) {
            d.n(aVar, iW);
        }
        if (iS != -1) {
            d.j(aVar, iS);
        }
        if (iV != -1) {
            d.m(aVar, iV);
        }
        if (iR != -1) {
            d.i(aVar, iR);
        }
        if (iU != -1) {
            d.l(aVar, iU);
        }
        d.h(aVar, iH);
        HashSet hashSet6 = new HashSet();
        hashSet6.add(Integer.valueOf(d.A(aVar)));
        int i = e.i(aVar, toArray(hashSet6));
        e.o(aVar);
        e.h(aVar, i);
        aVar.r(e.j(aVar));
        return aVar;
    }

    private static int stringIndexMapOffset(Map<String, Integer> map, Object obj) {
        Integer num;
        Integer num2 = -1;
        if (obj != null && (num = map.get(obj)) != null) {
            num2 = num;
        }
        return num2.intValue();
    }

    private static int[] toArray(Collection<Integer> collection) {
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        return iArr;
    }

    public static String toJsonString(e eVar, int i) {
        return new com.newrelic.com.google.gson.f().c().e().f().b().s(attributesMapFromAgentData(eVar.m(i)));
    }
}
