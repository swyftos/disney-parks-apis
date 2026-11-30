package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zy5 implements b53 {
    @Override // com.snap.camerakit.internal.b53
    public final z20 a(b94 b94Var) {
        z20 z20Var;
        String str;
        String str2;
        w43 w43Var;
        qj0 qj0Var;
        z20 z20Var2;
        String str3;
        int i;
        z82 z82Var = b94Var.a;
        System.currentTimeMillis();
        w43 w43Var2 = b94Var.e;
        r86 r86Var = new r86(w43Var2, null);
        we5 we5VarA = w43Var2.f;
        if (we5VarA == null) {
            int i2 = we5.n;
            we5VarA = z45.a(w43Var2.c);
            w43Var2.f = we5VarA;
        }
        if (we5VarA.j) {
            r86Var = new r86(null, null);
        }
        w43 w43Var3 = r86Var.a;
        z20 z20Var3 = r86Var.b;
        if (w43Var3 == null && z20Var3 == null) {
            ArrayList arrayList = new ArrayList(20);
            w43 w43Var4 = b94Var.e;
            qj0 qj0Var2 = qj0.HTTP_1_1;
            vc0.j(qj0Var2, "protocol");
            z20 z20Var4 = new z20(w43Var4, qj0Var2, "Unsatisfiable Request (only-if-cached)", n36.ARES_PRODUCT_VIEW_TIME_FIELD_NUMBER, null, new ff((String[]) arrayList.toArray(new String[0])), bf3.c, null, null, null, -1L, System.currentTimeMillis(), null);
            vc0.j(z82Var, "call");
            return z20Var4;
        }
        String str4 = "code < 0: ";
        String str5 = "request == null";
        if (w43Var3 == null) {
            vc0.d(z20Var3);
            w43 w43Var5 = z20Var3.a;
            qj0 qj0Var3 = z20Var3.b;
            int i3 = z20Var3.d;
            String str6 = z20Var3.c;
            qo1 qo1Var = z20Var3.e;
            qo5 qo5VarA = z20Var3.f.a();
            fn0 fn0Var = z20Var3.g;
            z20 z20Var5 = z20Var3.h;
            z20 z20Var6 = z20Var3.j;
            long j = z20Var3.k;
            long j2 = z20Var3.l;
            ki5 ki5Var = z20Var3.m;
            z20 z20VarA = to5.a(z20Var3);
            ks.b(z20VarA, "cacheResponse");
            if (i3 < 0) {
                throw new IllegalStateException(ue5.a(i3, "code < 0: ").toString());
            }
            if (w43Var5 == null) {
                throw new IllegalStateException("request == null");
            }
            if (qj0Var3 == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (str6 == null) {
                throw new IllegalStateException("message == null");
            }
            z20 z20Var7 = new z20(w43Var5, qj0Var3, str6, i3, qo1Var, qo5VarA.a(), fn0Var, z20Var5, z20VarA, z20Var6, j, j2, ki5Var);
            vc0.j(z82Var, "call");
            return z20Var7;
        }
        if (z20Var3 != null) {
            vc0.j(z82Var, "call");
        }
        z20 z20VarA2 = b94Var.a(w43Var3);
        if (z20Var3 == null) {
            z20Var = z20Var3;
            str = "code < 0: ";
            str2 = "request == null";
        } else {
            if (z20VarA2.d == 304) {
                w43 w43Var6 = z20Var3.a;
                qj0 qj0Var4 = z20Var3.b;
                int i4 = z20Var3.d;
                String str7 = z20Var3.c;
                qo1 qo1Var2 = z20Var3.e;
                z20Var3.f.a();
                fn0 fn0Var2 = z20Var3.g;
                z20 z20Var8 = z20Var3.j;
                ki5 ki5Var2 = z20Var3.m;
                ff ffVar = z20Var3.f;
                ff ffVar2 = z20VarA2.f;
                ArrayList arrayList2 = new ArrayList(20);
                int length = ffVar.a.length / 2;
                int i5 = 0;
                while (true) {
                    w43Var = w43Var6;
                    qj0Var = qj0Var4;
                    z20Var2 = z20Var3;
                    str3 = str4;
                    if (i5 >= length) {
                        break;
                    }
                    int i6 = length;
                    String str8 = ffVar.a[i5 * 2];
                    String str9 = str5;
                    String strE = ffVar.e(i5);
                    ff ffVar3 = ffVar;
                    if ("Warning".equalsIgnoreCase(str8)) {
                        i = i5;
                        if (rn.r(strE, "1", false)) {
                        }
                        i5 = i + 1;
                        length = i6;
                        w43Var6 = w43Var;
                        qj0Var4 = qj0Var;
                        z20Var3 = z20Var2;
                        str4 = str3;
                        str5 = str9;
                        ffVar = ffVar3;
                    } else {
                        i = i5;
                    }
                    if ("Content-Length".equalsIgnoreCase(str8) || "Content-Encoding".equalsIgnoreCase(str8) || "Content-Type".equalsIgnoreCase(str8) || !to5.b(str8) || ffVar2.d(str8) == null) {
                        vc0.j(str8, "name");
                        vc0.j(strE, "value");
                        arrayList2.add(str8);
                        arrayList2.add(rn.v(strE).toString());
                    }
                    i5 = i + 1;
                    length = i6;
                    w43Var6 = w43Var;
                    qj0Var4 = qj0Var;
                    z20Var3 = z20Var2;
                    str4 = str3;
                    str5 = str9;
                    ffVar = ffVar3;
                }
                String str10 = str5;
                int length2 = ffVar2.a.length / 2;
                for (int i7 = 0; i7 < length2; i7++) {
                    String str11 = ffVar2.a[i7 * 2];
                    if (!"Content-Length".equalsIgnoreCase(str11) && !"Content-Encoding".equalsIgnoreCase(str11) && !"Content-Type".equalsIgnoreCase(str11) && to5.b(str11)) {
                        String strE2 = ffVar2.e(i7);
                        vc0.j(str11, "name");
                        vc0.j(strE2, "value");
                        arrayList2.add(str11);
                        arrayList2.add(rn.v(strE2).toString());
                    }
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[0]);
                ArrayList arrayList3 = new ArrayList(20);
                vc0.j(strArr, "elements");
                List listAsList = Arrays.asList(strArr);
                vc0.i(listAsList, "asList(this)");
                arrayList3.addAll(listAsList);
                long j3 = z20VarA2.k;
                long j4 = z20VarA2.l;
                z20 z20VarA3 = to5.a(z20Var2);
                ks.b(z20VarA3, "cacheResponse");
                z20 z20VarA4 = to5.a(z20VarA2);
                ks.b(z20VarA4, "networkResponse");
                if (i4 < 0) {
                    throw new IllegalStateException(ue5.a(i4, str3).toString());
                }
                if (w43Var == null) {
                    throw new IllegalStateException(str10);
                }
                if (qj0Var == null) {
                    throw new IllegalStateException("protocol == null");
                }
                if (str7 == null) {
                    throw new IllegalStateException("message == null");
                }
                new z20(w43Var, qj0Var, str7, i4, qo1Var2, new ff((String[]) arrayList3.toArray(new String[0])), fn0Var2, z20VarA4, z20VarA3, z20Var8, j3, j4, ki5Var2);
                fn0 fn0Var3 = z20VarA2.g;
                vc0.d(fn0Var3);
                bf3.o(fn0Var3.q());
                vc0.d(null);
                throw null;
            }
            z20Var = z20Var3;
            str = "code < 0: ";
            str2 = "request == null";
            fn0 fn0Var4 = z20Var.g;
            if (fn0Var4 != null) {
                bf3.o(fn0Var4);
            }
        }
        w43 w43Var7 = z20VarA2.a;
        qj0 qj0Var5 = z20VarA2.b;
        int i8 = z20VarA2.d;
        String str12 = z20VarA2.c;
        qo1 qo1Var3 = z20VarA2.e;
        qo5 qo5VarA2 = z20VarA2.f.a();
        fn0 fn0Var5 = z20VarA2.g;
        z20 z20Var9 = z20VarA2.j;
        z20 z20Var10 = z20Var;
        long j5 = z20VarA2.k;
        long j6 = z20VarA2.l;
        ki5 ki5Var3 = z20VarA2.m;
        z20 z20VarA5 = to5.a(z20Var10);
        ks.b(z20VarA5, "cacheResponse");
        z20 z20VarA6 = to5.a(z20VarA2);
        ks.b(z20VarA6, "networkResponse");
        if (i8 < 0) {
            throw new IllegalStateException(ue5.a(i8, str).toString());
        }
        if (w43Var7 == null) {
            throw new IllegalStateException(str2);
        }
        if (qj0Var5 == null) {
            throw new IllegalStateException("protocol == null");
        }
        if (str12 != null) {
            return new z20(w43Var7, qj0Var5, str12, i8, qo1Var3, qo5VarA2.a(), fn0Var5, z20VarA6, z20VarA5, z20Var9, j5, j6, ki5Var3);
        }
        throw new IllegalStateException("message == null");
    }
}
