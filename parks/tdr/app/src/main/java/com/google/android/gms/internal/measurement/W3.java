package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class W3 extends AbstractC0861a4 {
    private static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* synthetic */ W3(V3 v3) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0861a4
    final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) Z4.k(obj, j);
        if (list instanceof U3) {
            objUnmodifiableList = ((U3) list).e();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof InterfaceC1012u4) && (list instanceof P3)) {
                P3 p3 = (P3) list;
                if (p3.c()) {
                    p3.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        Z4.x(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0861a4
    final void b(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List listF;
        List list3 = (List) Z4.k(obj2, j);
        int size = list3.size();
        List list4 = (List) Z4.k(obj, j);
        if (list4.isEmpty()) {
            if (list4 instanceof U3) {
                listF = new T3(size);
            } else {
                listF = ((list4 instanceof InterfaceC1012u4) && (list4 instanceof P3)) ? ((P3) list4).f(size) : new ArrayList(size);
            }
            Z4.x(obj, j, listF);
            list2 = listF;
        } else {
            if (c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                Z4.x(obj, j, arrayList);
                list = arrayList;
            } else if (list4 instanceof U4) {
                T3 t3 = new T3(list4.size() + size);
                t3.addAll(t3.size(), (U4) list4);
                Z4.x(obj, j, t3);
                list = t3;
            } else if ((list4 instanceof InterfaceC1012u4) && (list4 instanceof P3)) {
                P3 p3 = (P3) list4;
                if (!p3.c()) {
                    list2 = list4;
                    list2 = list4;
                    list2 = list4;
                    P3 p3F = p3.f(list4.size() + size);
                    Z4.x(obj, j, p3F);
                    list2 = p3F;
                }
            }
            list2 = list;
        }
        list2 = list4;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        Z4.x(obj, j, list3);
    }
}
