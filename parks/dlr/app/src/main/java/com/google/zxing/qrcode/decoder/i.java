package com.google.zxing.qrcode.decoder;

import com.google.zxing.t;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class i {
    private final boolean a;

    i(boolean z) {
        this.a = z;
    }

    public void a(t[] tVarArr) {
        if (!this.a || tVarArr == null || tVarArr.length < 3) {
            return;
        }
        t tVar = tVarArr[0];
        tVarArr[0] = tVarArr[2];
        tVarArr[2] = tVar;
    }
}
