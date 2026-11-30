package com.snap.camerakit.internal;

import io.jsonwebtoken.JwtParser;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bi5 implements xr1, b85 {
    public static final Map b;
    public static final HashMap c;
    public final Class a;

    static {
        String strSubstring;
        List listC = ss5.c(hc.class, hx.class, fv3.class, hi4.class, j25.class, jq1.class, fm5.class, ql0.class, kw5.class, e66.class, sm.class, r70.class, nh0.class, zr0.class, x11.class, xb1.class, dm1.class, bw1.class, i62.class, cg2.class, n03.class, ka3.class, kl3.class);
        ArrayList arrayList = new ArrayList(listC.size());
        int i = 0;
        for (Object obj : listC) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new y56((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = i45.c(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        vc0.i(collectionValues, "primitiveFqNames.values");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            vc0.i(str, "kotlinName");
            int iF = rn.f(str, JwtParser.SEPARATOR_CHAR, 0, 6);
            if (iF == -1) {
                strSubstring = str;
            } else {
                strSubstring = str.substring(iF + 1, str.length());
                vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            map3.put(ej1.a(sb, strSubstring, "CompanionObject"), str.concat(".Companion"));
        }
        for (Map.Entry entry : b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        c = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(i45.a(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key = entry2.getKey();
            String strSubstring2 = (String) entry2.getValue();
            vc0.j(strSubstring2, "<this>");
            int iF2 = rn.f(strSubstring2, JwtParser.SEPARATOR_CHAR, 0, 6);
            if (iF2 != -1) {
                strSubstring2 = strSubstring2.substring(iF2 + 1, strSubstring2.length());
                vc0.i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            linkedHashMap.put(key, strSubstring2);
        }
    }

    public bi5(Class cls) {
        vc0.j(cls, "jClass");
        this.a = cls;
    }

    @Override // com.snap.camerakit.internal.b85
    public final Class a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof bi5) && u71.a(this).equals(u71.a((xr1) obj));
    }

    public final int hashCode() {
        return u71.a(this).hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
