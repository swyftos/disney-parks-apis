package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class W3 extends AbstractC2650a4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class f27306c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* synthetic */ W3(V3 v10) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2650a4
    final void a(Object obj, long j10) {
        Object objUnmodifiableList;
        List list = (List) Z4.k(obj, j10);
        if (list instanceof U3) {
            objUnmodifiableList = ((U3) list).e();
        } else {
            if (f27306c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof InterfaceC2801u4) && (list instanceof P3)) {
                P3 p10 = (P3) list;
                if (p10.c()) {
                    p10.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        Z4.x(obj, j10, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2650a4
    final void b(Object obj, Object obj2, long j10) {
        List list;
        List list2;
        List listF;
        List list3 = (List) Z4.k(obj2, j10);
        int size = list3.size();
        List list4 = (List) Z4.k(obj, j10);
        if (list4.isEmpty()) {
            if (list4 instanceof U3) {
                listF = new T3(size);
            } else {
                listF = ((list4 instanceof InterfaceC2801u4) && (list4 instanceof P3)) ? ((P3) list4).f(size) : new ArrayList(size);
            }
            Z4.x(obj, j10, listF);
            list2 = listF;
        } else {
            if (f27306c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                Z4.x(obj, j10, arrayList);
                list = arrayList;
            } else if (list4 instanceof U4) {
                T3 t10 = new T3(list4.size() + size);
                t10.addAll(t10.size(), (U4) list4);
                Z4.x(obj, j10, t10);
                list = t10;
            } else if ((list4 instanceof InterfaceC2801u4) && (list4 instanceof P3)) {
                P3 p10 = (P3) list4;
                if (!p10.c()) {
                    list2 = list4;
                    list2 = list4;
                    list2 = list4;
                    P3 p3F = p10.f(list4.size() + size);
                    Z4.x(obj, j10, p3F);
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
        Z4.x(obj, j10, list3);
    }
}
