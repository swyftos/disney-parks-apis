package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class a21 {
    public static final void a(g43 g43Var, b75 b75Var) throws au2 {
        Collection collectionUnmodifiableSet;
        if (g43Var.g == null) {
            collectionUnmodifiableSet = d30.a;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ua2 ua2VarA = qy1.a(qy1.b(0, g43Var.g.size()), 2);
            int i = ua2VarA.a;
            int i2 = ua2VarA.b;
            int i3 = ua2VarA.c;
            if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
                while (true) {
                    Object obj = g43Var.g.get(i);
                    vc0.d(obj);
                    linkedHashSet.add(obj);
                    if (i == i2) {
                        break;
                    } else {
                        i += i3;
                    }
                }
            }
            collectionUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
            vc0.i(collectionUnmodifiableSet, "unmodifiableSet(result)");
        }
        int iA = i45.a(collectionUnmodifiableSet.size());
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        Iterator it = collectionUnmodifiableSet.iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str2 = (String) next;
            vc0.j(str2, "name");
            ArrayList arrayList = g43Var.g;
            if (arrayList != null) {
                ua2 ua2VarA2 = qy1.a(qy1.b(0, arrayList.size()), 2);
                int i4 = ua2VarA2.a;
                int i5 = ua2VarA2.b;
                int i6 = ua2VarA2.c;
                if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                    while (true) {
                        if (!str2.equals(g43Var.g.get(i4))) {
                            if (i4 == i5) {
                                break;
                            } else {
                                i4 += i6;
                            }
                        } else {
                            str = (String) g43Var.g.get(i4 + 1);
                            break;
                        }
                    }
                }
            }
            linkedHashMap.put(next, str);
        }
        Iterator it2 = b75Var.iterator();
        while (it2.hasNext()) {
            j6 j6Var = (j6) it2.next();
            if (j6Var.v() == r96.QUERY) {
                String str3 = (String) linkedHashMap.get(j6Var.w());
                if (j6Var.t() && !vc0.f(str3, j6Var.u())) {
                    throw new au2("Expected constant query parameter '" + j6Var.w() + "' with value '" + j6Var.u() + "', but found '" + str3 + "'.");
                }
                if (!j6Var.t() && !j6Var.x()) {
                    if (str3 != null) {
                        if (str3.length() <= 0) {
                            str3 = null;
                        }
                        if (str3 != null) {
                        }
                    }
                    throw new au2("Required query parameter '" + j6Var.w() + "' is missing or empty.");
                }
            }
        }
    }

    public static final void b(g43 g43Var, String str, b75 b75Var) throws au2 {
        List listL = wy4.l(rn.k(str, new String[]{Constants.SEPARATOR}).size(), g43Var.f);
        Iterator it = b75Var.iterator();
        int i = 0;
        while (it.hasNext()) {
            j6 j6Var = (j6) it.next();
            if (j6Var.v() == r96.PATH) {
                Object obj = null;
                String str2 = (String) ((i < 0 || i > listL.size() - 1) ? null : listL.get(i));
                int i2 = i + 1;
                if (i2 >= 0 && i2 <= listL.size() - 1) {
                    obj = listL.get(i2);
                }
                String str3 = (String) obj;
                if (j6Var.t()) {
                    if (!vc0.f(str2, j6Var.w()) || !vc0.f(str3, j6Var.u())) {
                        throw new au2("Expected constant parameter '" + j6Var.w() + "' with value '" + j6Var.u() + "' at position " + i + ", but found '" + str2 + "' and '" + str3 + "'.");
                    }
                } else if (j6Var.x()) {
                    if (vc0.f(str2, j6Var.w())) {
                        i += str3 != null ? 2 : 1;
                    }
                } else if (!vc0.f(str2, j6Var.w()) || str3 == null) {
                    throw new au2("Expected parameter '" + j6Var.w() + "' with a value at position " + i + ", but found '" + str2 + "' and '" + str3 + "'.");
                }
                i += 2;
            }
        }
        if (i == listL.size()) {
            return;
        }
        throw new au2("Unexpected extra path components starting at position " + i + ": '" + wy4.i(wy4.l(i, listL), Constants.SEPARATOR, null, null, null, 62) + "'.");
    }
}
