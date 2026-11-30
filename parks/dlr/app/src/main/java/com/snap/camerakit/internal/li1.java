package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class li1 extends ec2 implements hx {
    public final /* synthetic */ hx b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li1(hx hxVar) {
        super(1);
        this.b = hxVar;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        cv5 cv5Var = (cv5) obj;
        vc0.j(cv5Var, "audioComponent");
        d83 d83VarQ0 = ((bd4) ((zc) cv5Var.b.get()).c.getValue()).P(cm5.class).q0(ky0.a);
        final hx hxVar = this.b;
        return d83VarQ0.i(new mo2() { // from class: com.snap.camerakit.internal.h81
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj2) {
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                hxVar.a(bool);
            }
        }, oi4.e, oi4.c);
    }
}
