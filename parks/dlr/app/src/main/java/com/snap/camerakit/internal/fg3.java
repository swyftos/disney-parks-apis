package com.snap.camerakit.internal;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fg3 implements zg2, Serializable {
    public final int a = qr3.a(2, "expectedValuesPerKey");

    @Override // com.snap.camerakit.internal.zg2
    public final Object get() {
        return new ArrayList(this.a);
    }
}
