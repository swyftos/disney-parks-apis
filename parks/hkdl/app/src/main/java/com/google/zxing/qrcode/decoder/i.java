package com.google.zxing.qrcode.decoder;

import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class i {
    private final boolean a;

    i(boolean z) {
        this.a = z;
    }

    public void a(s[] sVarArr) {
        if (!this.a || sVarArr == null || sVarArr.length < 3) {
            return;
        }
        s sVar = sVarArr[0];
        sVarArr[0] = sVarArr[2];
        sVarArr[2] = sVar;
    }
}
