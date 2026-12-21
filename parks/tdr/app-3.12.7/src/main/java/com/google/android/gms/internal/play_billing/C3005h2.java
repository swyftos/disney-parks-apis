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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3005h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f29125a;

    static {
        char[] cArr = new char[80];
        f29125a = cArr;
        Arrays.fill(cArr, ' ');
    }

    static String a(InterfaceC2995f2 interfaceC2995f2, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        d(interfaceC2995f2, sb2, 0);
        return sb2.toString();
    }

    static void b(StringBuilder sb2, int i10, String str, Object obj) {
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
        c(i10, sb2);
        if (!str.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Character.toLowerCase(str.charAt(0)));
            for (int i11 = 1; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (Character.isUpperCase(cCharAt)) {
                    sb3.append("_");
                }
                sb3.append(Character.toLowerCase(cCharAt));
            }
            str = sb3.toString();
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            AbstractC2984d1 abstractC2984d1 = AbstractC2984d1.f29088b;
            sb2.append(A2.a(new C2974b1(((String) obj).getBytes(J1.f28799a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC2984d1) {
            sb2.append(": \"");
            sb2.append(A2.a((AbstractC2984d1) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof D1) {
            sb2.append(" {");
            d((D1) obj, sb2, i10 + 2);
            sb2.append("\n");
            c(i10, sb2);
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj);
            return;
        }
        int i12 = i10 + 2;
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        b(sb2, i12, "key", entry.getKey());
        b(sb2, i12, "value", entry.getValue());
        sb2.append("\n");
        c(i10, sb2);
        sb2.append("}");
    }

    private static void c(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(f29125a, 0, i11);
            i10 -= i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    private static void d(InterfaceC2995f2 interfaceC2995f2, StringBuilder sb2, int i10) {
        int i11;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = interfaceC2995f2.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i12 = 0;
        while (true) {
            i11 = 3;
            if (i12 >= length) {
                break;
            }
            Method method3 = declaredMethods[i12];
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
            i12++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i11);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                b(sb2, i10, strSubstring.substring(0, strSubstring.length() - 4), D1.w(method2, interfaceC2995f2, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                b(sb2, i10, strSubstring.substring(0, strSubstring.length() - 3), D1.w(method, interfaceC2995f2, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objW = D1.w(method4, interfaceC2995f2, new Object[0]);
                    if (method5 == null) {
                        if (objW instanceof Boolean) {
                            if (((Boolean) objW).booleanValue()) {
                                b(sb2, i10, strSubstring, objW);
                            }
                        } else if (objW instanceof Integer) {
                            if (((Integer) objW).intValue() != 0) {
                                b(sb2, i10, strSubstring, objW);
                            }
                        } else if (objW instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objW).floatValue()) != 0) {
                                b(sb2, i10, strSubstring, objW);
                            }
                        } else if (!(objW instanceof Double)) {
                            if (objW instanceof String) {
                                zEquals = objW.equals("");
                            } else if (objW instanceof AbstractC2984d1) {
                                zEquals = objW.equals(AbstractC2984d1.f29088b);
                            } else if (objW instanceof InterfaceC2995f2) {
                                if (objW != ((InterfaceC2995f2) objW).b()) {
                                    b(sb2, i10, strSubstring, objW);
                                }
                            } else if (!(objW instanceof Enum) || ((Enum) objW).ordinal() != 0) {
                                b(sb2, i10, strSubstring, objW);
                            }
                            if (!zEquals) {
                                b(sb2, i10, strSubstring, objW);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objW).doubleValue()) != 0) {
                            b(sb2, i10, strSubstring, objW);
                        }
                    } else if (((Boolean) D1.w(method5, interfaceC2995f2, new Object[0])).booleanValue()) {
                        b(sb2, i10, strSubstring, objW);
                    }
                }
            }
            i11 = 3;
        }
        if (interfaceC2995f2 instanceof A1) {
            Iterator itF = ((A1) interfaceC2995f2).zzb.f();
            if (itF.hasNext()) {
                throw null;
            }
        }
        C2 c10 = ((D1) interfaceC2995f2).zzc;
        if (c10 != null) {
            c10.i(sb2, i10);
        }
    }
}
