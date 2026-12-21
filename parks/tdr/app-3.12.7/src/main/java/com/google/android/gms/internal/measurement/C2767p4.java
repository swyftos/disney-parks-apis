package com.google.android.gms.internal.measurement;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2767p4 {
    static String a(InterfaceC2753n4 interfaceC2753n4, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        d(interfaceC2753n4, sb2, 0);
        return sb2.toString();
    }

    static final void b(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                b(sb2, i10, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                b(sb2, i10, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append(' ');
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(O4.a(AbstractC2721j3.u((String) obj)));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC2721j3) {
            sb2.append(": \"");
            sb2.append(O4.a((AbstractC2721j3) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof J3) {
            sb2.append(" {");
            d((J3) obj, sb2, i10 + 2);
            sb2.append("\n");
            while (i11 < i10) {
                sb2.append(' ');
                i11++;
            }
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj);
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i13 = i10 + 2;
        b(sb2, i13, "key", entry.getKey());
        b(sb2, i13, "value", entry.getValue());
        sb2.append("\n");
        while (i11 < i10) {
            sb2.append(' ');
            i11++;
        }
        sb2.append("}");
    }

    private static final String c(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isUpperCase(cCharAt)) {
                sb2.append("_");
            }
            sb2.append(Character.toLowerCase(cCharAt));
        }
        return sb2.toString();
    }

    private static void d(InterfaceC2753n4 interfaceC2753n4, StringBuilder sb2, int i10) {
        boolean zEquals;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : interfaceC2753n4.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String strSubstring = str.startsWith("get") ? str.substring(3) : str;
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List")) {
                String strConcat = String.valueOf(strSubstring.substring(0, 1).toLowerCase()).concat(String.valueOf(strSubstring.substring(1, strSubstring.length() - 4)));
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    b(sb2, i10, c(strConcat), J3.p(method2, interfaceC2753n4, new Object[0]));
                }
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                String strConcat2 = String.valueOf(strSubstring.substring(0, 1).toLowerCase()).concat(String.valueOf(strSubstring.substring(1, strSubstring.length() - 3)));
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    b(sb2, i10, c(strConcat2), J3.p(method3, interfaceC2753n4, new Object[0]));
                }
            }
            if (((Method) map2.get("set".concat(strSubstring))) != null && (!strSubstring.endsWith("Bytes") || !map.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                String strConcat3 = String.valueOf(strSubstring.substring(0, 1).toLowerCase()).concat(String.valueOf(strSubstring.substring(1)));
                Method method4 = (Method) map.get("get".concat(strSubstring));
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objP = J3.p(method4, interfaceC2753n4, new Object[0]);
                    if (method5 == null) {
                        if (objP instanceof Boolean) {
                            if (((Boolean) objP).booleanValue()) {
                                b(sb2, i10, c(strConcat3), objP);
                            }
                        } else if (objP instanceof Integer) {
                            if (((Integer) objP).intValue() != 0) {
                                b(sb2, i10, c(strConcat3), objP);
                            }
                        } else if (objP instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objP).floatValue()) != 0) {
                                b(sb2, i10, c(strConcat3), objP);
                            }
                        } else if (!(objP instanceof Double)) {
                            if (objP instanceof String) {
                                zEquals = objP.equals("");
                            } else if (objP instanceof AbstractC2721j3) {
                                zEquals = objP.equals(AbstractC2721j3.f27483b);
                            } else if (objP instanceof InterfaceC2753n4) {
                                if (objP != ((InterfaceC2753n4) objP).g()) {
                                    b(sb2, i10, c(strConcat3), objP);
                                }
                            } else if (!(objP instanceof Enum) || ((Enum) objP).ordinal() != 0) {
                                b(sb2, i10, c(strConcat3), objP);
                            }
                            if (!zEquals) {
                                b(sb2, i10, c(strConcat3), objP);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objP).doubleValue()) != 0) {
                            b(sb2, i10, c(strConcat3), objP);
                        }
                    } else if (((Boolean) J3.p(method5, interfaceC2753n4, new Object[0])).booleanValue()) {
                        b(sb2, i10, c(strConcat3), objP);
                    }
                }
            }
        }
        if (interfaceC2753n4 instanceof H3) {
            throw null;
        }
        Q4 q10 = ((J3) interfaceC2753n4).zzc;
        if (q10 != null) {
            q10.g(sb2, i10);
        }
    }
}
