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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class K1 {
    private static final char[] a;

    static {
        char[] cArr = new char[80];
        a = cArr;
        Arrays.fill(cArr, ' ');
    }

    static String a(I1 i1, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        d(i1, sb, 0);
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
            sb.append(C1117n2.a(new C0(((String) obj).getBytes(C1111m1.a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof D0) {
            sb.append(": \"");
            sb.append(C1117n2.a((D0) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC1071e1) {
            sb.append(" {");
            d((AbstractC1071e1) obj, sb, i + 2);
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
    private static void d(I1 i1, StringBuilder sb, int i) {
        int i2;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = i1.getClass().getDeclaredMethods();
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
                b(sb, i, strSubstring.substring(0, strSubstring.length() - 4), AbstractC1071e1.y(method2, i1, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                b(sb, i, strSubstring.substring(0, strSubstring.length() - 3), AbstractC1071e1.y(method, i1, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objY = AbstractC1071e1.y(method4, i1, new Object[0]);
                    if (method5 == null) {
                        if (objY instanceof Boolean) {
                            if (((Boolean) objY).booleanValue()) {
                                b(sb, i, strSubstring, objY);
                            }
                        } else if (objY instanceof Integer) {
                            if (((Integer) objY).intValue() != 0) {
                                b(sb, i, strSubstring, objY);
                            }
                        } else if (objY instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objY).floatValue()) != 0) {
                                b(sb, i, strSubstring, objY);
                            }
                        } else if (!(objY instanceof Double)) {
                            if (objY instanceof String) {
                                zEquals = objY.equals("");
                            } else if (objY instanceof D0) {
                                zEquals = objY.equals(D0.b);
                            } else if (objY instanceof I1) {
                                if (objY != ((I1) objY).e()) {
                                    b(sb, i, strSubstring, objY);
                                }
                            } else if (!(objY instanceof Enum) || ((Enum) objY).ordinal() != 0) {
                                b(sb, i, strSubstring, objY);
                            }
                            if (!zEquals) {
                                b(sb, i, strSubstring, objY);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objY).doubleValue()) != 0) {
                            b(sb, i, strSubstring, objY);
                        }
                    } else if (((Boolean) AbstractC1071e1.y(method5, i1, new Object[0])).booleanValue()) {
                        b(sb, i, strSubstring, objY);
                    }
                }
            }
            i2 = 3;
        }
        if (i1 instanceof AbstractC1056b1) {
            Iterator itF = ((AbstractC1056b1) i1).zzb.f();
            while (itF.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itF.next();
                b(sb, i, "[" + ((C1061c1) entry2.getKey()).a + "]", entry2.getValue());
            }
        }
        C1127p2 c1127p2 = ((AbstractC1071e1) i1).zzc;
        if (c1127p2 != null) {
            c1127p2.i(sb, i);
        }
    }
}
