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

/* JADX INFO: compiled from: MessageLiteToString.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f8708a;

    static {
        char[] cArr = new char[80];
        f8708a = cArr;
        Arrays.fill(cArr, ' ');
    }

    private static void a(int i5, StringBuilder sb) {
        while (i5 > 0) {
            char[] cArr = f8708a;
            int length = i5 > cArr.length ? cArr.length : i5;
            sb.append(cArr, 0, length);
            i5 -= length;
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
        if (obj instanceof AbstractC0810g) {
            return obj.equals(AbstractC0810g.f8758b);
        }
        if (obj instanceof P) {
            return obj == ((P) obj).getDefaultInstanceForType();
        }
        return (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    private static String c(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Character.toLowerCase(str.charAt(0)));
        for (int i5 = 1; i5 < str.length(); i5++) {
            char cCharAt = str.charAt(i5);
            if (Character.isUpperCase(cCharAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(cCharAt));
        }
        return sb.toString();
    }

    static void d(StringBuilder sb, int i5, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                d(sb, i5, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                d(sb, i5, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        a(i5, sb);
        sb.append(c(str));
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(k0.c((String) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC0810g) {
            sb.append(": \"");
            sb.append(k0.a((AbstractC0810g) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC0825w) {
            sb.append(" {");
            e((AbstractC0825w) obj, sb, i5 + 2);
            sb.append("\n");
            a(i5, sb);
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
        int i6 = i5 + 2;
        d(sb, i6, "key", entry.getKey());
        d(sb, i6, "value", entry.getValue());
        sb.append("\n");
        a(i5, sb);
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
    private static void e(P p5, StringBuilder sb, int i5) {
        int i6;
        int i7;
        Method method;
        Method method2;
        Object objZ;
        boolean zBooleanValue;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = p5.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i8 = 0;
        while (true) {
            i6 = 3;
            if (i8 >= length) {
                break;
            }
            Method method5 = declaredMethods[i8];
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
            i8++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i6);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method4 = (Method) entry.getValue()) == null) {
                i7 = i6;
            } else {
                i7 = i6;
                if (method4.getReturnType().equals(List.class)) {
                    d(sb, i5, strSubstring.substring(0, strSubstring.length() - 4), AbstractC0825w.z(method4, p5, new Object[0]));
                }
                i6 = i7;
            }
            if (!strSubstring.endsWith("Map") || strSubstring.equals("Map") || (method3 = (Method) entry.getValue()) == null || !method3.getReturnType().equals(Map.class) || method3.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method3.getModifiers())) {
                if (hashSet.contains("set" + strSubstring)) {
                    if (strSubstring.endsWith("Bytes")) {
                        if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                            method = (Method) entry.getValue();
                            method2 = (Method) map.get("has" + strSubstring);
                            if (method != null) {
                                objZ = AbstractC0825w.z(method, p5, new Object[0]);
                                if (method2 == null) {
                                    zBooleanValue = ((Boolean) AbstractC0825w.z(method2, p5, new Object[0])).booleanValue();
                                } else if (b(objZ)) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = true;
                                }
                                if (zBooleanValue) {
                                    d(sb, i5, strSubstring, objZ);
                                }
                            }
                        }
                    } else {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has" + strSubstring);
                        if (method != null) {
                            objZ = AbstractC0825w.z(method, p5, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = ((Boolean) AbstractC0825w.z(method2, p5, new Object[0])).booleanValue();
                            } else if (b(objZ)) {
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = false;
                            }
                            if (zBooleanValue) {
                                d(sb, i5, strSubstring, objZ);
                            }
                        }
                    }
                }
            } else {
                d(sb, i5, strSubstring.substring(0, strSubstring.length() - 3), AbstractC0825w.z(method3, p5, new Object[0]));
            }
            i6 = i7;
        }
        if (p5 instanceof AbstractC0825w.c) {
            Iterator<Map.Entry<T, Object>> itT = ((AbstractC0825w.c) p5).extensions.t();
            while (itT.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itT.next();
                d(sb, i5, "[" + ((AbstractC0825w.d) entry2.getKey()).getNumber() + "]", entry2.getValue());
            }
        }
        m0 m0Var = ((AbstractC0825w) p5).unknownFields;
        if (m0Var != null) {
            m0Var.m(sb, i5);
        }
    }

    static String f(P p5, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        e(p5, sb, 0);
        return sb.toString();
    }
}
