package com.snap.camerakit.internal;

import java.util.Comparator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d23 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        tg0 tg0Var = (tg0) obj2;
        ((tg0) obj).getClass();
        int i = v34.b(tg0.class.getClassLoader()) ? 8 : 3;
        tg0Var.getClass();
        return i - (v34.b(tg0.class.getClassLoader()) ? 8 : 3);
    }
}
