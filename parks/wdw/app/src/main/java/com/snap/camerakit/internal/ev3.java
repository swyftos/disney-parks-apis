package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: classes31.dex */
public final class ev3 extends ec2 implements hx {
    public final /* synthetic */ Consumer b;
    public final /* synthetic */ a7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev3(Consumer consumer, a7 a7Var) {
        super(1);
        this.b = consumer;
        this.c = a7Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        lg2 lg2Var = (lg2) obj;
        vc0.j(lg2Var, "status");
        om1 om1Var = lg2Var.a;
        if (om1Var == lg2.j.a || om1Var == lg2.k.a) {
            Consumer consumer = this.b;
            i42 i42Var = this.c.b;
            consumer.accept(new wl0.u("", i42Var.a, i42Var.b));
        }
        return u92.a;
    }
}
