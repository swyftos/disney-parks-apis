package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0860a3 implements Comparator {
    C0860a3() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        AbstractC0932j3 abstractC0932j3 = (AbstractC0932j3) obj;
        AbstractC0932j3 abstractC0932j4 = (AbstractC0932j3) obj2;
        Z2 z2 = new Z2(abstractC0932j3);
        Z2 z3 = new Z2(abstractC0932j4);
        while (z2.hasNext() && z3.hasNext()) {
            int iCompareTo = Integer.valueOf(z2.zza() & 255).compareTo(Integer.valueOf(z3.zza() & 255));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.valueOf(abstractC0932j3.g()).compareTo(Integer.valueOf(abstractC0932j4.g()));
    }
}
