package com.adobe.marketing.mobile.analytics.internal;

import ed.t;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import td.m;
import td.p;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class i {
    private static final String a = "i";
    private static final boolean[] b = {false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, true, true, true, true, true, true, true, true, true, true, false, false, false, false, false, false, false, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, false, false, false, false, true, false, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false};
    private static final Map<String, String> c = new HashMap(256);
    private static int d = 0;

    private static void a(Object obj, h hVar, List<String> list, int i) {
        if (hVar == null || list == null) {
            return;
        }
        int size = list.size();
        String str = i < size ? list.get(i) : null;
        if (str == null) {
            return;
        }
        h hVar2 = new h();
        if (hVar.a(str)) {
            hVar2 = hVar.b(str);
        }
        if (size - 1 == i) {
            hVar2.a = obj;
            hVar.c(str, hVar2);
        } else {
            hVar.c(str, hVar2);
            a(obj, hVar2, list, i + 1);
        }
    }

    static String b(Map<String, String> map, String str) {
        if (!m.a(str) && map != null && !map.isEmpty()) {
            Matcher matcher = Pattern.compile(".*(&c\\.(.*)&\\.c).*").matcher(str);
            try {
                if (!matcher.matches() || matcher.group(2) == null) {
                    StringBuilder sb2 = new StringBuilder(str);
                    HashMap map2 = new HashMap();
                    map2.put("c", j(map));
                    i(map2, sb2);
                    return sb2.toString();
                }
            } catch (IllegalStateException e) {
                t.a("Analytics", a, "Context data matcher failed with %s", e);
            } catch (IndexOutOfBoundsException e2) {
                t.a("Analytics", a, "Context data matcher failed with %s", e2);
            }
            try {
                Map<String, String> mapF = f(matcher.group(2));
                mapF.putAll(map);
                StringBuilder sb3 = new StringBuilder(str.substring(0, matcher.start(1)));
                HashMap map3 = new HashMap();
                map3.put("c", j(mapF));
                i(map3, sb3);
                sb3.append(str.substring(matcher.end(1)));
                return sb3.toString();
            } catch (IllegalStateException e3) {
                t.a("Analytics", a, "Context data matcher failed with %s", e3);
            } catch (IndexOutOfBoundsException e4) {
                t.a("Analytics", a, "Context data matcher failed with %s", e4);
            }
        }
        return str;
    }

    public static Map<String, Object> c(Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String strD = d(entry.getKey());
                if (strD != null) {
                    map2.put(strD, entry.getValue());
                }
            }
        }
        return map2;
    }

    public static String d(String str) {
        if (str == null) {
            return null;
        }
        Map<String, String> map = c;
        synchronized (map) {
            try {
                String str2 = map.get(str);
                if (str2 != null) {
                    return str2;
                }
                byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                byte[] bArr = new byte[bytes.length];
                int i = 0;
                byte b2 = 0;
                for (byte b3 : bytes) {
                    if ((b3 != 46 || b2 != 46) && b[b3 & 255]) {
                        bArr[i] = b3;
                        i++;
                        b2 = b3;
                    }
                }
                if (i == 0) {
                    return null;
                }
                int i2 = bArr[0] == 46 ? 1 : 0;
                int i3 = (i - (bArr[i + (-1)] == 46 ? 1 : 0)) - i2;
                if (i3 <= 0) {
                    return null;
                }
                String str3 = new String(bArr, i2, i3, StandardCharsets.UTF_8);
                Map<String, String> map2 = c;
                synchronized (map2) {
                    try {
                        if (d > 250) {
                            map2.clear();
                            d = 0;
                        }
                        map2.put(str, str3);
                        d++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static String e(List<String> list, String str) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
        }
        sb2.append(str);
        return sb2.toString();
    }

    public static Map<String, String> f(String str) {
        HashMap map = new HashMap(64);
        ArrayList arrayList = new ArrayList(16);
        for (String str2 : str.split("&")) {
            if (str2.endsWith(".") && !str2.contains("=")) {
                arrayList.add(str2);
            } else if (!str2.startsWith(".")) {
                String[] strArrSplit = str2.split("=");
                if (strArrSplit.length == 2) {
                    try {
                        map.put(e(arrayList, strArrSplit[0]), URLDecoder.decode(strArrSplit[1], String.valueOf(StandardCharsets.UTF_8)));
                    } catch (Exception e) {
                        t.f("Analytics", a, "Appending the context data information failed with %s", e);
                    }
                }
            } else if (!arrayList.isEmpty()) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
        return map;
    }

    static String g(Iterable<?> iterable, String str) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<?> it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (!it.hasNext()) {
                break;
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    private static void h(String str, Object obj, StringBuilder sb2) {
        if (str == null || obj == null || (obj instanceof h) || str.length() <= 0) {
            return;
        }
        if (!(obj instanceof String) || ((String) obj).length() > 0) {
            sb2.append("&");
            sb2.append(str);
            sb2.append("=");
            if (obj instanceof List) {
                sb2.append(p.b(g((List) obj, ",")));
            } else {
                sb2.append(p.b(obj.toString()));
            }
        }
    }

    public static void i(Map<String, Object> map, StringBuilder sb2) {
        if (map == null) {
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String strB = p.b(entry.getKey());
            if (strB != null) {
                Object value = entry.getValue();
                if (value instanceof h) {
                    h hVar = (h) value;
                    Object obj = hVar.a;
                    if (obj != null) {
                        h(strB, obj, sb2);
                    }
                    Map<String, Object> map2 = hVar.b;
                    if (map2 != null && map2.size() > 0) {
                        sb2.append("&");
                        sb2.append(strB);
                        sb2.append(".");
                        i(hVar.b, sb2);
                        sb2.append("&.");
                        sb2.append(strB);
                    }
                } else {
                    h(strB, value, sb2);
                }
            }
        }
    }

    public static h j(Map<String, String> map) {
        h hVar = new h();
        for (Map.Entry<String, Object> entry : c(map).entrySet()) {
            String key = entry.getKey();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                int iIndexOf = key.indexOf(46, i);
                if (iIndexOf >= 0) {
                    arrayList.add(key.substring(i, iIndexOf));
                    i = iIndexOf + 1;
                }
            }
            arrayList.add(key.substring(i, key.length()));
            a(entry.getValue(), hVar, arrayList, 0);
        }
        return hVar;
    }
}
