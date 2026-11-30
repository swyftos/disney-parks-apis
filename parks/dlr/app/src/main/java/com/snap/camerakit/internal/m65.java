package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class m65 {
    public static final char[] a;

    static {
        char[] cArr = new char[80];
        a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:102:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:105:0x0202  */
    /* JADX WARN: Code duplicated, block: B:106:0x0204  */
    /* JADX WARN: Code duplicated, block: B:108:0x0212  */
    /* JADX WARN: Code duplicated, block: B:127:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0166  */
    /* JADX WARN: Code duplicated, block: B:66:0x0178  */
    /* JADX WARN: Code duplicated, block: B:68:0x0180  */
    /* JADX WARN: Code duplicated, block: B:70:0x0185  */
    /* JADX WARN: Code duplicated, block: B:71:0x018f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0193  */
    /* JADX WARN: Code duplicated, block: B:76:0x019d  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01af  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:92:0x01db  */
    public static void a(sm1 sm1Var, StringBuilder sb, int i) {
        int i2;
        int i3;
        Method method;
        Method method2;
        Object objI;
        boolean zBooleanValue;
        boolean zEquals;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = sm1Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i2 = 3;
            if (i4 >= length) {
                break;
            }
            Method method5 = declaredMethods[i4];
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
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i2);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method4 = (Method) entry.getValue()) == null) {
                i3 = i2;
            } else {
                i3 = i2;
                if (method4.getReturnType().equals(List.class)) {
                    b(sb, i, strSubstring.substring(0, strSubstring.length() - 4), sm1.i(method4, sm1Var, new Object[0]));
                }
                i2 = i3;
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method3 = (Method) entry.getValue()) != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                b(sb, i, strSubstring.substring(0, strSubstring.length() - 3), sm1.i(method3, sm1Var, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring))) {
                if (strSubstring.endsWith("Bytes")) {
                    if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has".concat(strSubstring));
                        if (method != null) {
                            objI = sm1.i(method, sm1Var, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = true;
                                if (objI instanceof Boolean) {
                                    zEquals = !((Boolean) objI).booleanValue();
                                } else if (objI instanceof Integer) {
                                    if (((Integer) objI).intValue() == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objI instanceof Float) {
                                    if (Float.floatToRawIntBits(((Float) objI).floatValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objI instanceof Double) {
                                    if (Double.doubleToRawLongBits(((Double) objI).doubleValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objI instanceof String) {
                                    zEquals = objI.equals(Utils.Str.EMPTY_STRING);
                                } else if (objI instanceof cy3) {
                                    zEquals = objI.equals(cy3.b);
                                } else if ((objI instanceof t40) ? !((objI instanceof Enum) && ((Enum) objI).ordinal() == 0) : objI != ((sm1) ((sm1) ((t40) objI)).h(lc1.GET_DEFAULT_INSTANCE))) {
                                    zEquals = false;
                                } else {
                                    zEquals = true;
                                }
                                if (zEquals) {
                                    zBooleanValue = false;
                                }
                            } else {
                                zBooleanValue = ((Boolean) sm1.i(method2, sm1Var, new Object[0])).booleanValue();
                            }
                            if (zBooleanValue) {
                                b(sb, i, strSubstring, objI);
                            }
                        }
                    }
                } else {
                    method = (Method) entry.getValue();
                    method2 = (Method) map.get("has".concat(strSubstring));
                    if (method != null) {
                        objI = sm1.i(method, sm1Var, new Object[0]);
                        if (method2 == null) {
                            zBooleanValue = true;
                            if (objI instanceof Boolean) {
                                zEquals = !((Boolean) objI).booleanValue();
                            } else if (objI instanceof Integer) {
                                if (((Integer) objI).intValue() == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objI instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) objI).floatValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objI instanceof Double) {
                                if (Double.doubleToRawLongBits(((Double) objI).doubleValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objI instanceof String) {
                                zEquals = objI.equals(Utils.Str.EMPTY_STRING);
                            } else if (objI instanceof cy3) {
                                zEquals = objI.equals(cy3.b);
                            } else if (objI instanceof t40) {
                                zEquals = false;
                            } else {
                                zEquals = false;
                            }
                            if (zEquals) {
                                zBooleanValue = false;
                            }
                        } else {
                            zBooleanValue = ((Boolean) sm1.i(method2, sm1Var, new Object[0])).booleanValue();
                        }
                        if (zBooleanValue) {
                            b(sb, i, strSubstring, objI);
                        }
                    }
                }
            }
            i2 = i3;
        }
        du2 du2Var = sm1Var.unknownFields;
        if (du2Var != null) {
            for (int i5 = 0; i5 < du2Var.a; i5++) {
                b(sb, i, String.valueOf(du2Var.b[i5] >>> 3), du2Var.c[i5]);
            }
        }
    }

    public static void b(StringBuilder sb, int i, String str, Object obj) {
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
        int i2 = i;
        while (true) {
            int i3 = 80;
            if (i2 <= 0) {
                break;
            }
            char[] cArr = a;
            if (i2 <= 80) {
                i3 = i2;
            }
            sb.append(cArr, 0, i3);
            i2 -= i3;
        }
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i4 = 1; i4 < str.length(); i4++) {
                char cCharAt = str.charAt(i4);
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
            a33 a33Var = cy3.b;
            sb.append(gh2.a(new a33(((String) obj).getBytes(bh5.a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof cy3) {
            sb.append(": \"");
            sb.append(gh2.a((cy3) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof sm1) {
            sb.append(" {");
            a((sm1) obj, sb, i + 2);
            sb.append("\n");
            while (i > 0) {
                char[] cArr2 = a;
                int i5 = i > 80 ? 80 : i;
                sb.append(cArr2, 0, i5);
                i -= i5;
            }
            sb.append(Constants.URL_TOKEN_CHARACTER_END);
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i6 = i + 2;
        b(sb, i6, "key", entry.getKey());
        b(sb, i6, "value", entry.getValue());
        sb.append("\n");
        while (i > 0) {
            char[] cArr3 = a;
            int i7 = i > 80 ? 80 : i;
            sb.append(cArr3, 0, i7);
            i -= i7;
        }
        sb.append(Constants.URL_TOKEN_CHARACTER_END);
    }
}
