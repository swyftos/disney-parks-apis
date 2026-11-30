package com.snap.camerakit.internal;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fk4 extends ec2 implements hx {
    public static final fk4 b = new fk4();

    public fk4() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        ArrayDeque arrayDeque = (ArrayDeque) obj;
        vc0.j(arrayDeque, "it");
        if (!arrayDeque.isEmpty()) {
            arrayDeque.removeLast();
        }
        return u92.a;
    }
}
