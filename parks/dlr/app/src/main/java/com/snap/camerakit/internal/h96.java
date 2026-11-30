package com.snap.camerakit.internal;

import com.looksery.sdk.DeviceClass;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h96 implements pq2 {
    public static final h96 a = new h96();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        zq4 zq4Var = z5.a;
        DeviceClass deviceClass = DeviceClass.LOW_END;
        if (iIntValue >= 0) {
            DeviceClass[] deviceClassArrValues = DeviceClass.values();
            if (deviceClassArrValues.length >= iIntValue + 1) {
                return deviceClassArrValues[iIntValue];
            }
        }
        return deviceClass;
    }
}
