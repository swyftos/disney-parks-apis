package com.snap.camerakit.internal;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lo3 implements tk0 {
    public final ge2 a;
    public final v9 b;
    public final c c;
    public final qr1 d;
    public final g92 e = g92.a;

    public lo3(ge2 ge2Var, v9 v9Var, c cVar, qr1 qr1Var) {
        this.a = ge2Var;
        this.b = v9Var;
        this.c = cVar;
        this.d = qr1Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:44:0x0101  */
    /* JADX WARN: Code duplicated, block: B:46:0x0104  */
    /* JADX WARN: Code duplicated, block: B:50:0x0131  */
    /* JADX WARN: Code duplicated, block: B:61:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r23v0 */
    @Override // com.snap.camerakit.internal.tk0
    public final va0 a(rk4 rk4Var, np5 np5Var) {
        np5 np5Var2;
        ?? arrayList;
        List listSingletonList;
        int size;
        int i;
        m33 m33Var;
        ?? r1;
        int i2;
        int i3;
        m33 m33Var2;
        Class<?> cls;
        np5 np5Var3;
        boolean z;
        Type type;
        np5 np5Var4;
        Class cls2;
        boolean z2;
        jh1 jh1Var;
        va0 va0VarA;
        boolean z3;
        m33 m33Var3;
        lo3 lo3Var = this;
        np5 np5Var5 = np5Var;
        Class<?> cls3 = np5Var5.a;
        Class<?> cls4 = Object.class;
        if (!cls4.isAssignableFrom(cls3)) {
            return null;
        }
        to0 to0VarA = lo3Var.a.a(np5Var5);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls3.isInterface()) {
            Type type2 = np5Var5.b;
            while (cls3 != cls4) {
                Field[] declaredFields = cls3.getDeclaredFields();
                int length = declaredFields.length;
                boolean z4 = false;
                int i4 = 0;
                while (i4 < length) {
                    int i5 = length;
                    Field field = declaredFields[i4];
                    boolean zB = lo3Var.b(field, true);
                    Field[] fieldArr = declaredFields;
                    boolean zB2 = lo3Var.b(field, z4);
                    if (zB || zB2) {
                        lo3Var.e.a(field);
                        boolean z5 = true;
                        Type typeC = jw.c(np5Var5.b, cls3, field.getGenericType(), new HashMap());
                        ip0 ip0Var = (ip0) field.getAnnotation(ip0.class);
                        if (ip0Var == null) {
                            listSingletonList = Collections.singletonList(lo3Var.b.a(field));
                            np5Var2 = np5Var5;
                        } else {
                            String strValue = ip0Var.value();
                            String[] strArrAlternate = ip0Var.alternate();
                            np5Var2 = np5Var5;
                            if (strArrAlternate.length == 0) {
                                listSingletonList = Collections.singletonList(strValue);
                            } else {
                                arrayList = new ArrayList(strArrAlternate.length + 1);
                                arrayList.add(strValue);
                                int i6 = 0;
                                for (int length2 = strArrAlternate.length; i6 < length2; length2 = length2) {
                                    arrayList.add(strArrAlternate[i6]);
                                    i6++;
                                }
                            }
                            size = arrayList.size();
                            i = 0;
                            m33Var = null;
                            r1 = arrayList;
                            while (i < size) {
                                String str = (String) r1.get(i);
                                if (i != 0) {
                                    zB = false;
                                }
                                int i7 = i5;
                                np5Var4 = new np5(typeC);
                                ?? r23 = r1;
                                cls2 = np5Var4.a;
                                if (cls2 == null && cls2.isPrimitive()) {
                                    z2 = z5;
                                } else {
                                    z2 = false;
                                }
                                jh1Var = (jh1) field.getAnnotation(jh1.class);
                                int i8 = size;
                                if (jh1Var != null) {
                                    qr1 qr1Var = lo3Var.d;
                                    ge2 ge2Var = lo3Var.a;
                                    qr1Var.getClass();
                                    va0VarA = qr1.b(ge2Var, rk4Var, np5Var4, jh1Var);
                                } else {
                                    va0VarA = null;
                                }
                                int i9 = i;
                                if (va0VarA != null) {
                                    z3 = z5;
                                } else {
                                    z3 = false;
                                }
                                if (va0VarA == null) {
                                    va0VarA = rk4Var.a(np5Var4);
                                }
                                Class<?> cls5 = cls4;
                                Type type3 = type2;
                                boolean z6 = zB;
                                Type type4 = typeC;
                                np5 np5Var6 = np5Var2;
                                m33Var3 = m33Var;
                                boolean z7 = z5;
                                int i10 = i4;
                                m33Var = (m33) linkedHashMap.put(str, new m33(str, z6, zB2, field, z3, va0VarA, rk4Var, np5Var4, z2));
                                if (m33Var3 == null) {
                                    m33Var = m33Var3;
                                }
                                i = i9 + 1;
                                zB = z6;
                                type2 = type3;
                                cls4 = cls5;
                                lo3Var = this;
                                rk4Var = rk4Var;
                                np5Var2 = np5Var6;
                                i4 = i10;
                                z5 = z7;
                                i5 = i7;
                                r1 = r23;
                                size = i8;
                                typeC = type4;
                            }
                            i2 = i4;
                            i3 = i5;
                            m33Var2 = m33Var;
                            cls = cls4;
                            np5Var3 = np5Var2;
                            z = false;
                            type = type2;
                            if (m33Var2 == null) {
                                throw new IllegalArgumentException(type + " declares multiple JSON fields named " + m33Var2.a);
                            }
                        }
                        arrayList = listSingletonList;
                        size = arrayList.size();
                        i = 0;
                        m33Var = null;
                        r1 = arrayList;
                        while (i < size) {
                            String str2 = (String) r1.get(i);
                            if (i != 0) {
                                zB = false;
                            }
                            int i11 = i5;
                            np5Var4 = new np5(typeC);
                            ?? r24 = r1;
                            cls2 = np5Var4.a;
                            if (cls2 == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            jh1Var = (jh1) field.getAnnotation(jh1.class);
                            int i12 = size;
                            if (jh1Var != null) {
                                qr1 qr1Var2 = lo3Var.d;
                                ge2 ge2Var2 = lo3Var.a;
                                qr1Var2.getClass();
                                va0VarA = qr1.b(ge2Var2, rk4Var, np5Var4, jh1Var);
                            } else {
                                va0VarA = null;
                            }
                            int i13 = i;
                            if (va0VarA != null) {
                                z3 = z5;
                            } else {
                                z3 = false;
                            }
                            if (va0VarA == null) {
                                va0VarA = rk4Var.a(np5Var4);
                            }
                            Class<?> cls6 = cls4;
                            Type type5 = type2;
                            boolean z8 = zB;
                            Type type6 = typeC;
                            np5 np5Var7 = np5Var2;
                            m33Var3 = m33Var;
                            boolean z9 = z5;
                            int i14 = i4;
                            m33Var = (m33) linkedHashMap.put(str2, new m33(str2, z8, zB2, field, z3, va0VarA, rk4Var, np5Var4, z2));
                            if (m33Var3 == null) {
                                m33Var = m33Var3;
                            }
                            i = i13 + 1;
                            zB = z8;
                            type2 = type5;
                            cls4 = cls6;
                            lo3Var = this;
                            rk4Var = rk4Var;
                            np5Var2 = np5Var7;
                            i4 = i14;
                            z5 = z9;
                            i5 = i11;
                            r1 = r24;
                            size = i12;
                            typeC = type6;
                        }
                        i2 = i4;
                        i3 = i5;
                        m33Var2 = m33Var;
                        cls = cls4;
                        np5Var3 = np5Var2;
                        z = false;
                        type = type2;
                        if (m33Var2 == null) {
                            throw new IllegalArgumentException(type + " declares multiple JSON fields named " + m33Var2.a);
                        }
                    } else {
                        np5Var3 = np5Var5;
                        cls3 = cls3;
                        z = z4;
                        i2 = i4;
                        i3 = i5;
                        cls = cls4;
                        type = type2;
                    }
                    i4 = i2 + 1;
                    lo3Var = this;
                    rk4Var = rk4Var;
                    type2 = type;
                    np5Var5 = np5Var3;
                    cls4 = cls;
                    declaredFields = fieldArr;
                    cls3 = cls3;
                    length = i3;
                    z4 = z;
                }
                Class<?> cls7 = cls3;
                np5Var5 = new np5(jw.c(np5Var5.b, cls7, cls7.getGenericSuperclass(), new HashMap()));
                cls3 = np5Var5.a;
                lo3Var = this;
                type2 = type2;
                cls4 = cls4;
            }
        }
        return new nd3(to0VarA, linkedHashMap);
    }

    public final boolean b(Field field, boolean z) {
        c cVar = this.c;
        Class<?> type = field.getType();
        cVar.getClass();
        if (!Enum.class.isAssignableFrom(type) && (type.getModifiers() & 8) == 0 && (type.isAnonymousClass() || type.isLocalClass())) {
            return false;
        }
        Iterator it = (z ? cVar.a : cVar.b).iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        if ((field.getModifiers() & n36.BITMOJI_APP_STICKER_PICKER_VIEW_FIELD_NUMBER) != 0 || field.isSynthetic()) {
            return false;
        }
        Class<?> type2 = field.getType();
        if (!Enum.class.isAssignableFrom(type2) && (type2.getModifiers() & 8) == 0 && (type2.isAnonymousClass() || type2.isLocalClass())) {
            return false;
        }
        List list = z ? cVar.a : cVar.b;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            return true;
        }
        it2.next().getClass();
        throw new ClassCastException();
    }
}
