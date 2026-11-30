package com.snap.camerakit.internal;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tc0 extends ec2 implements hx {
    public final /* synthetic */ bd4 b;
    public final /* synthetic */ bd4 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ q32 e;
    public final /* synthetic */ af1 f;
    public final /* synthetic */ boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc0(bd4 bd4Var, bd4 bd4Var2, Context context, q32 q32Var, af1 af1Var, boolean z) {
        super(1);
        this.b = bd4Var;
        this.c = bd4Var2;
        this.d = context;
        this.e = q32Var;
        this.f = af1Var;
        this.g = z;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        gb2 gb2Var = (gb2) obj;
        vc0.j(gb2Var, "lensCore");
        final pn4 pn4Var = new pn4(-1);
        bd4 bd4Var = this.b;
        mo2 mo2Var = new mo2() { // from class: com.snap.camerakit.internal.th
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj2) {
                int iIntValue = ((Number) obj2).intValue();
                pn4 pn4Var2 = pn4Var;
                Integer numValueOf = Integer.valueOf(iIntValue);
                pn4Var2.getClass();
                pn4Var2.a = numValueOf;
            }
        };
        mv3 mv3Var = oi4.e;
        jw1 jw1Var = oi4.c;
        gb2Var.d.a(bd4Var.i(mo2Var, mv3Var, jw1Var));
        final pn4 pn4Var2 = new pn4(0);
        gb2Var.d.a(this.c.i(new mo2() { // from class: com.snap.camerakit.internal.gs
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj2) {
                int iIntValue = ((Number) obj2).intValue();
                pn4 pn4Var3 = pn4Var2;
                Integer numValueOf = Integer.valueOf(iIntValue);
                pn4Var3.getClass();
                pn4Var3.a = numValueOf;
            }
        }, mv3Var, jw1Var));
        return new yt4(this.d, gb2Var, this.e, (hc) this.f.a, new w20(pn4Var2, pn4Var), this.g);
    }
}
