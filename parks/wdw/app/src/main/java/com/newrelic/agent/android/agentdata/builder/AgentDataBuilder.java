package com.newrelic.agent.android.agentdata.builder;

import bi0.a;
import com.newrelic.agent.android.agentdata.HexAttribute;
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
public class AgentDataBuilder {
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
        for (int i5 = 0; i5 < dVar.D(); i5++) {
            ki0.b bVarB = dVar.B(i5);
            map.put(HexAttribute.HEX_ATTR_TIMESTAMP_MS, Long.valueOf(bVarB.z()));
            map.put(HexAttribute.HEX_ATTR_APP_UUID_HI, Long.valueOf(bVarB.o()));
            map.put(HexAttribute.HEX_ATTR_APP_UUID_LO, Long.valueOf(bVarB.p()));
            map.put("name", bVarB.u());
            map.put(HexAttribute.HEX_ATTR_CAUSE, bVarB.q());
            map.put("message", bVarB.t());
            for (int i6 = 0; i6 < bVarB.y(); i6++) {
                Thread threadCurrentThread = Thread.currentThread();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (int i7 = 0; i7 < bVarB.w(i6).n(); i7++) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("fileName", bVarB.w(i6).l(i7).n());
                    linkedHashMap2.put("lineNumber", Long.valueOf(bVarB.w(i6).l(i7).o()));
                    linkedHashMap2.put(HexAttribute.HEX_ATTR_CLASS_NAME, bVarB.w(i6).l(i7).l());
                    linkedHashMap2.put(HexAttribute.HEX_ATTR_METHOD_NAME, bVarB.w(i6).l(i7).p());
                    linkedHashMap.put("frame " + i7, linkedHashMap2);
                }
                linkedHashMap.put("crashed", Boolean.FALSE);
                linkedHashMap.put("state", threadCurrentThread.getState().toString());
                linkedHashMap.put("threadNumber", Long.valueOf(threadCurrentThread.getId()));
                linkedHashMap.put("threadId", threadCurrentThread.getName());
                linkedHashMap.put("priority", Integer.valueOf(threadCurrentThread.getPriority()));
                map.put("thread " + i6, linkedHashMap);
            }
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
        String str2;
        String str3;
        long jLongValue;
        long jLongValue2;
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
            boolean zHasNext = it.hasNext();
            str = HexAttribute.HEX_ATTR_CAUSE;
            str2 = "message";
            str3 = "name";
            if (!zHasNext) {
                break;
            }
            Map<String, Object> next = it.next();
            computeIfAbsent((String) next.get("name"), map2, aVar);
            computeIfAbsent((String) next.get("message"), map2, aVar);
            computeIfAbsent((String) next.get(HexAttribute.HEX_ATTR_CAUSE), map2, aVar);
            list = (List) next.get("thread");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            for (Map map3 : list) {
                HashMap map4 = new HashMap();
                map4.put("fileName", Integer.valueOf(aVar.n("")));
                for (Map.Entry entry2 : map3.entrySet()) {
                    String str4 = (String) entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (value2 instanceof String) {
                        map4.put(str4, Integer.valueOf(aVar.n((String) value2)));
                    }
                }
                ki0.a.q(aVar);
                if (map4.get(HexAttribute.HEX_ATTR_CLASS_NAME) != null) {
                    ki0.a.h(aVar, ((Integer) map4.get(HexAttribute.HEX_ATTR_CLASS_NAME)).intValue());
                }
                if (map4.get(HexAttribute.HEX_ATTR_METHOD_NAME) != null) {
                    ki0.a.k(aVar, ((Integer) map4.get(HexAttribute.HEX_ATTR_METHOD_NAME)).intValue());
                }
                if (map4.get("fileName") != null) {
                    ki0.a.i(aVar, ((Integer) map4.get("fileName")).intValue());
                }
                if (map3.get("lineNumber") != null) {
                    ki0.a.j(aVar, ((Integer) map3.get("lineNumber")).intValue());
                }
                arrayList.add(Integer.valueOf(ki0.a.m(aVar)));
            }
        }
        arrayList2.add(Integer.valueOf(ki0.c.j(aVar, ki0.c.i(aVar, toArray(arrayList)))));
        int iR = ki0.b.r(aVar, toArray(arrayList2));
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
        int iR2 = !hashSet4.isEmpty() ? d.r(aVar, toArray(hashSet4)) : -1;
        HashSet hashSet5 = new HashSet();
        if (!set.isEmpty()) {
            Iterator<Map<String, Object>> it2 = set.iterator();
            while (it2.hasNext()) {
                Map<String, Object> next2 = it2.next();
                int iStringIndexMapOffset = stringIndexMapOffset(map2, next2.get(str3));
                int iStringIndexMapOffset2 = stringIndexMapOffset(map2, next2.get(str2));
                int iStringIndexMapOffset3 = stringIndexMapOffset(map2, next2.get(str));
                HashMap map5 = map2;
                String str5 = str;
                String str6 = str2;
                long jLongValue3 = ((Long) (next2.containsKey(HexAttribute.HEX_ATTR_TIMESTAMP_MS) ? next2.get(HexAttribute.HEX_ATTR_TIMESTAMP_MS) : Long.valueOf(System.currentTimeMillis()))).longValue();
                try {
                    jLongValue = ((Long) next2.get(HexAttribute.HEX_ATTR_APP_UUID_HI)).longValue();
                    jLongValue2 = ((Long) next2.get(HexAttribute.HEX_ATTR_APP_UUID_LO)).longValue();
                } catch (ClassCastException unused) {
                    jLongValue = 0;
                    jLongValue2 = 0;
                }
                ki0.b.v(aVar);
                ki0.b.h(aVar, jLongValue);
                ki0.b.i(aVar, jLongValue2);
                if (-1 != jLongValue3) {
                    ki0.b.n(aVar, jLongValue3);
                }
                if (-1 != iStringIndexMapOffset) {
                    ki0.b.l(aVar, iStringIndexMapOffset);
                }
                if (-1 != iStringIndexMapOffset2) {
                    ki0.b.k(aVar, iStringIndexMapOffset2);
                }
                if (-1 != iStringIndexMapOffset3) {
                    ki0.b.j(aVar, iStringIndexMapOffset3);
                }
                ki0.b.m(aVar, iR);
                hashSet5.add(Integer.valueOf(ki0.b.s(aVar)));
                it2 = it2;
                str3 = str3;
                map2 = map5;
                str2 = str6;
                str = str5;
                iV = iV;
            }
        }
        int i = iV;
        int iT = !hashSet5.isEmpty() ? d.t(aVar, toArray(hashSet5)) : -1;
        ji0.a.i(aVar);
        ji0.a.g(aVar, 0);
        int iH = ji0.a.h(aVar);
        d.K(aVar);
        if (iW != -1) {
            d.n(aVar, iW);
        }
        if (iS != -1) {
            d.j(aVar, iS);
        }
        if (i != -1) {
            d.m(aVar, i);
        }
        if (iR2 != -1) {
            d.i(aVar, iR2);
        }
        if (iT != -1) {
            d.k(aVar, iT);
        }
        d.h(aVar, iH);
        HashSet hashSet6 = new HashSet();
        hashSet6.add(Integer.valueOf(d.A(aVar)));
        int i2 = e.i(aVar, toArray(hashSet6));
        e.o(aVar);
        e.h(aVar, i2);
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
