package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ld extends ec2 implements hx {
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(String str) {
        super(1);
        this.b = str;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        ev2 ev2Var = (ev2) obj;
        vc0.j(ev2Var, "it");
        String str = this.b;
        vc0.j(str, "<this>");
        return str.subSequence(ev2Var.a, ev2Var.b + 1).toString();
    }
}
