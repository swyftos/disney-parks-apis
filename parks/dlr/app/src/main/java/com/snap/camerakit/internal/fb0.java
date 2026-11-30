package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fb0 implements pq2 {
    public static final fb0 a = new fb0();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        int i;
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue == 0) {
            i = 0;
        } else if (iIntValue == 90) {
            i = 1;
        } else if (iIntValue == 180) {
            i = 2;
        } else {
            if (iIntValue != 270) {
                throw new IllegalArgumentException(ue5.a(iIntValue, "Unexpected display rotation: "));
            }
            i = 3;
        }
        return Integer.valueOf(i);
    }
}
