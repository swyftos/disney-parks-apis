package com.snap.camerakit.internal;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class du4 extends ec2 implements hx {
    public final /* synthetic */ l2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du4(l2 l2Var) {
        super(1);
        this.b = l2Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        ArrayDeque arrayDeque = (ArrayDeque) obj;
        vc0.j(arrayDeque, "it");
        return Boolean.valueOf(arrayDeque.add(this.b));
    }
}
