package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1216h2 {
    private static final char[] a;

    static {
        char[] cArr = new char[80];
        a = cArr;
        Arrays.fill(cArr, ' ');
    }

    static String a(InterfaceC1206f2 interfaceC1206f2, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        d(interfaceC1206f2, sb, 0);
        return sb.toString();
    }

    static void b(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                b(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                b(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        c(i, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            AbstractC1195d1 abstractC1195d1 = AbstractC1195d1.b;
            sb.append(A2.a(new C1185b1(((String) obj).getBytes(J1.a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC1195d1) {
            sb.append(": \"");
            sb.append(A2.a((AbstractC1195d1) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof D1) {
            sb.append(" {");
            d((D1) obj, sb, i + 2);
            sb.append("\n");
            c(i, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i3 = i + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        b(sb, i3, "key", entry.getKey());
        b(sb, i3, "value", entry.getValue());
        sb.append("\n");
        c(i, sb);
        sb.append("}");
    }

    private static void c(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(a, 0, i2);
            i -= i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    private static void d(InterfaceC1206f2 interfaceC1206f2, StringBuilder sb, int i) {
        int i2;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = interfaceC1206f2.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i3 = 0;
        while (true) {
            i2 = 3;
            if (i3 >= length) {
                break;
            }
            Method method3 = declaredMethods[i3];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i3++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i2);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                b(sb, i, strSubstring.substring(0, strSubstring.length() - 4), D1.w(method2, interfaceC1206f2, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                b(sb, i, strSubstring.substring(0, strSubstring.length() - 3), D1.w(method, interfaceC1206f2, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objW = D1.w(method4, interfaceC1206f2, new Object[0]);
                    if (method5 == null) {
                        if (objW instanceof Boolean) {
                            if (((Boolean) objW).booleanValue()) {
                                b(sb, i, strSubstring, objW);
                            }
                        } else if (objW instanceof Integer) {
                            if (((Integer) objW).intValue() != 0) {
                                b(sb, i, strSubstring, objW);
                            }
                        } else if (objW instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objW).floatValue()) != 0) {
                                b(sb, i, strSubstring, objW);
                            }
                        } else if (!(objW instanceof Double)) {
                            if (objW instanceof String) {
                                zEquals = objW.equals("");
                            } else if (objW instanceof AbstractC1195d1) {
                                zEquals = objW.equals(AbstractC1195d1.b);
                            } else if (objW instanceof InterfaceC1206f2) {
                                if (objW != ((InterfaceC1206f2) objW).b()) {
                                    b(sb, i, strSubstring, objW);
                                }
                            } else if (!(objW instanceof Enum) || ((Enum) objW).ordinal() != 0) {
                                b(sb, i, strSubstring, objW);
                            }
                            if (!zEquals) {
                                b(sb, i, strSubstring, objW);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objW).doubleValue()) != 0) {
                            b(sb, i, strSubstring, objW);
                        }
                    } else if (((Boolean) D1.w(method5, interfaceC1206f2, new Object[0])).booleanValue()) {
                        b(sb, i, strSubstring, objW);
                    }
                }
            }
            i2 = 3;
        }
        if (interfaceC1206f2 instanceof A1) {
            Iterator itF = ((A1) interfaceC1206f2).zzb.f();
            if (itF.hasNext()) {
                throw null;
            }
        }
        C2 c2 = ((D1) interfaceC1206f2).zzc;
        if (c2 != null) {
            c2.i(sb, i);
        }
    }
}
