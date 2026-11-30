package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f7864a;

    static {
        char[] cArr = new char[80];
        f7864a = cArr;
        Arrays.fill(cArr, ' ');
    }

    private static void a(int i6, StringBuilder sb) {
        while (i6 > 0) {
            char[] cArr = f7864a;
            int length = i6 > cArr.length ? cArr.length : i6;
            sb.append(cArr, 0, length);
            i6 -= length;
        }
    }

    private static boolean b(Object obj) {
        if (obj instanceof Boolean) {
            return !((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() == 0;
        }
        if (obj instanceof Float) {
            return Float.floatToRawIntBits(((Float) obj).floatValue()) == 0;
        }
        if (obj instanceof Double) {
            return Double.doubleToRawLongBits(((Double) obj).doubleValue()) == 0;
        }
        if (obj instanceof String) {
            return obj.equals("");
        }
        if (obj instanceof g) {
            return obj.equals(g.f7710b);
        }
        if (obj instanceof r0) {
            return obj == ((r0) obj).getDefaultInstanceForType();
        }
        return (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    private static String c(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Character.toLowerCase(str.charAt(0)));
        for (int i6 = 1; i6 < str.length(); i6++) {
            char cCharAt = str.charAt(i6);
            if (Character.isUpperCase(cCharAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(cCharAt));
        }
        return sb.toString();
    }

    static void d(StringBuilder sb, int i6, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                d(sb, i6, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                d(sb, i6, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        a(i6, sb);
        sb.append(c(str));
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(l1.c((String) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof g) {
            sb.append(": \"");
            sb.append(l1.a((g) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof x) {
            sb.append(" {");
            e((x) obj, sb, i6 + 2);
            sb.append("\n");
            a(i6, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i7 = i6 + 2;
        d(sb, i7, "key", entry.getKey());
        d(sb, i7, "value", entry.getValue());
        sb.append("\n");
        a(i6, sb);
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0174  */
    /* JADX WARN: Code duplicated, block: B:66:0x0191  */
    /* JADX WARN: Code duplicated, block: B:68:0x0199  */
    /* JADX WARN: Code duplicated, block: B:70:0x019f  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:97:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0174, please report this as an issue */
    private static void e(r0 r0Var, StringBuilder sb, int i6) {
        int i7;
        int i8;
        Method method;
        Method method2;
        Object objZ;
        boolean zBooleanValue;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = r0Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i9 = 0;
        while (true) {
            i7 = 3;
            if (i9 >= length) {
                break;
            }
            Method method5 = declaredMethods[i9];
            if (!Modifier.isStatic(method5.getModifiers()) && method5.getName().length() >= 3) {
                if (method5.getName().startsWith("set")) {
                    hashSet.add(method5.getName());
                } else if (Modifier.isPublic(method5.getModifiers()) && method5.getParameterTypes().length == 0) {
                    if (method5.getName().startsWith("has")) {
                        map.put(method5.getName(), method5);
                    } else if (method5.getName().startsWith("get")) {
                        treeMap.put(method5.getName(), method5);
                    }
                }
            }
            i9++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i7);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method4 = (Method) entry.getValue()) == null) {
                i8 = i7;
            } else {
                i8 = i7;
                if (method4.getReturnType().equals(List.class)) {
                    d(sb, i6, strSubstring.substring(0, strSubstring.length() - 4), x.z(method4, r0Var, new Object[0]));
                }
                i7 = i8;
            }
            if (!strSubstring.endsWith("Map") || strSubstring.equals("Map") || (method3 = (Method) entry.getValue()) == null || !method3.getReturnType().equals(Map.class) || method3.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method3.getModifiers())) {
                if (hashSet.contains("set" + strSubstring)) {
                    if (strSubstring.endsWith("Bytes")) {
                        if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                            method = (Method) entry.getValue();
                            method2 = (Method) map.get("has" + strSubstring);
                            if (method != null) {
                                objZ = x.z(method, r0Var, new Object[0]);
                                if (method2 == null) {
                                    zBooleanValue = ((Boolean) x.z(method2, r0Var, new Object[0])).booleanValue();
                                } else if (b(objZ)) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = true;
                                }
                                if (zBooleanValue) {
                                    d(sb, i6, strSubstring, objZ);
                                }
                            }
                        }
                    } else {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has" + strSubstring);
                        if (method != null) {
                            objZ = x.z(method, r0Var, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = ((Boolean) x.z(method2, r0Var, new Object[0])).booleanValue();
                            } else if (b(objZ)) {
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = false;
                            }
                            if (zBooleanValue) {
                                d(sb, i6, strSubstring, objZ);
                            }
                        }
                    }
                }
            } else {
                d(sb, i6, strSubstring.substring(0, strSubstring.length() - 3), x.z(method3, r0Var, new Object[0]));
            }
            i7 = i8;
        }
        if (r0Var instanceof x.c) {
            Iterator<Map.Entry<T, Object>> itT = ((x.c) r0Var).extensions.t();
            while (itT.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itT.next();
                d(sb, i6, "[" + ((x.d) entry2.getKey()).getNumber() + "]", entry2.getValue());
            }
        }
        o1 o1Var = ((x) r0Var).unknownFields;
        if (o1Var != null) {
            o1Var.m(sb, i6);
        }
    }

    static String f(r0 r0Var, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        e(r0Var, sb, 0);
        return sb.toString();
    }
}
