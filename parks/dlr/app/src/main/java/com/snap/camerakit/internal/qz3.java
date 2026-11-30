package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qz3 implements d03 {
    public final /* synthetic */ y22 a;
    public final /* synthetic */ hc b;
    public final /* synthetic */ hx c;
    public final /* synthetic */ cs1 d;
    public final /* synthetic */ r8 e;

    public qz3(y22 y22Var, hc hcVar, hx hxVar, cs1 cs1Var, r8 r8Var) {
        this.a = y22Var;
        this.b = hcVar;
        this.c = hxVar;
        this.d = cs1Var;
        this.e = r8Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        gc0 gc0VarL = this.a.l(new jw4(this.b, this.c, this.d, this.e));
        vc0.i(gc0VarL, "diagnosticsEventReporter…        }\n        }\n    }");
        return gc0VarL;
    }
}
