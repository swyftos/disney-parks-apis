package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2649a3 implements Comparator {
    C2649a3() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        AbstractC2721j3 abstractC2721j3 = (AbstractC2721j3) obj;
        AbstractC2721j3 abstractC2721j4 = (AbstractC2721j3) obj2;
        Z2 z10 = new Z2(abstractC2721j3);
        Z2 z11 = new Z2(abstractC2721j4);
        while (z10.hasNext() && z11.hasNext()) {
            int iCompareTo = Integer.valueOf(z10.zza() & 255).compareTo(Integer.valueOf(z11.zza() & 255));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.valueOf(abstractC2721j3.g()).compareTo(Integer.valueOf(abstractC2721j4.g()));
    }
}
