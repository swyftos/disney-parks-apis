package com.snap.camerakit.internal;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l02 extends l9 implements Serializable {
    public final Object a;
    public final List b;

    public l02(Object obj, List list) {
        this.a = obj;
        this.b = list;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
