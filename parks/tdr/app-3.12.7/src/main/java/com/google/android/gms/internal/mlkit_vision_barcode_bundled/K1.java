package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class K1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f27792a;

    static {
        char[] cArr = new char[80];
        f27792a = cArr;
        Arrays.fill(cArr, ' ');
    }

    static String a(I1 i10, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        d(i10, sb2, 0);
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
            sb2.append(C2906n2.a(new C0(((String) obj).getBytes(C2900m1.f28629a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof D0) {
            sb2.append(": \"");
            sb2.append(C2906n2.a((D0) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC2860e1) {
            sb2.append(" {");
            d((AbstractC2860e1) obj, sb2, i10 + 2);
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
            sb2.append(f27792a, 0, i11);
            i10 -= i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    private static void d(I1 i10, StringBuilder sb2, int i11) {
        int i12;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = i10.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i13 = 0;
        while (true) {
            i12 = 3;
            if (i13 >= length) {
                break;
            }
            Method method3 = declaredMethods[i13];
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
            i13++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i12);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                b(sb2, i11, strSubstring.substring(0, strSubstring.length() - 4), AbstractC2860e1.y(method2, i10, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                b(sb2, i11, strSubstring.substring(0, strSubstring.length() - 3), AbstractC2860e1.y(method, i10, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objY = AbstractC2860e1.y(method4, i10, new Object[0]);
                    if (method5 == null) {
                        if (objY instanceof Boolean) {
                            if (((Boolean) objY).booleanValue()) {
                                b(sb2, i11, strSubstring, objY);
                            }
                        } else if (objY instanceof Integer) {
                            if (((Integer) objY).intValue() != 0) {
                                b(sb2, i11, strSubstring, objY);
                            }
                        } else if (objY instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objY).floatValue()) != 0) {
                                b(sb2, i11, strSubstring, objY);
                            }
                        } else if (!(objY instanceof Double)) {
                            if (objY instanceof String) {
                                zEquals = objY.equals("");
                            } else if (objY instanceof D0) {
                                zEquals = objY.equals(D0.f27767b);
                            } else if (objY instanceof I1) {
                                if (objY != ((I1) objY).e()) {
                                    b(sb2, i11, strSubstring, objY);
                                }
                            } else if (!(objY instanceof Enum) || ((Enum) objY).ordinal() != 0) {
                                b(sb2, i11, strSubstring, objY);
                            }
                            if (!zEquals) {
                                b(sb2, i11, strSubstring, objY);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objY).doubleValue()) != 0) {
                            b(sb2, i11, strSubstring, objY);
                        }
                    } else if (((Boolean) AbstractC2860e1.y(method5, i10, new Object[0])).booleanValue()) {
                        b(sb2, i11, strSubstring, objY);
                    }
                }
            }
            i12 = 3;
        }
        if (i10 instanceof AbstractC2845b1) {
            Iterator itF = ((AbstractC2845b1) i10).zzb.f();
            while (itF.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itF.next();
                b(sb2, i11, "[" + ((C2850c1) entry2.getKey()).f27929a + "]", entry2.getValue());
            }
        }
        C2916p2 c2916p2 = ((AbstractC2860e1) i10).zzc;
        if (c2916p2 != null) {
            c2916p2.i(sb2, i11);
        }
    }
}
