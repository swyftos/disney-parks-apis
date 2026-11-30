package com.snap.camerakit.internal;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jj1 implements gs4 {
    @Override // com.snap.camerakit.internal.gs4
    public final Object b(Object obj, Object obj2, Object obj3) {
        gp0 gp0VarB;
        gp0 gp0VarB2;
        gp0 gp0VarB3;
        vc0.k(obj, "t1");
        vc0.k(obj2, "t2");
        vc0.k(obj3, "t3");
        byte[] bArr = (byte[]) obj3;
        byte[] bArr2 = (byte[]) obj2;
        byte[] bArr3 = (byte[]) obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (bArr3.length != 0 && (gp0VarB3 = t54.b("adjustments", bArr3)) != null) {
        }
        if (bArr2.length != 0 && (gp0VarB2 = t54.b("adjustments", bArr2)) != null) {
        }
        if (bArr.length != 0 && (gp0VarB = t54.b("watermarks", bArr)) != null) {
        }
        return i45.d(linkedHashMap);
    }
}
