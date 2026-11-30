package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tc2 extends ec2 implements hx {
    public final /* synthetic */ AtomicLong b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc2(AtomicLong atomicLong) {
        super(1);
        this.b = atomicLong;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        ss1 ss1Var = (ss1) obj;
        vc0.j(ss1Var, "converter");
        return new uq0(ss1Var, this.b);
    }
}
