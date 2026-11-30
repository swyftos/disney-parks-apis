package com.snap.camerakit.internal;

import android.net.Uri;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v33 implements pq2 {
    public final /* synthetic */ wd3 a;

    public v33(wd3 wd3Var) {
        this.a = wd3Var;
    }

    public static final void b(wd3 wd3Var, wb0 wb0Var, pi0 pi0Var) {
        mo2 mo2VarB;
        vc0.j(wd3Var, "this$0");
        vc0.j(wb0Var, "$request");
        ik2 ik2Var = wd3Var.d;
        if (ik2Var != null && (mo2VarB = ik2Var.b()) != null) {
            mo2VarB.accept(wb0Var);
        }
        pi0Var.a();
    }

    @Override // com.snap.camerakit.internal.pq2
    public final mx3 a(final wb0 wb0Var) {
        vc0.j(wb0Var, "request");
        kw0 kw0Var = wb0Var.b;
        if (!(kw0Var instanceof tb0)) {
            int i = ae2.a;
            return p44.b;
        }
        this.a.getClass();
        Uri uri = Uri.parse(wb0Var.c);
        if (uri == null || uri.getPathSegments().size() != 3) {
            fu0.a.a("RemoteApiServiceUriDataHandler", "Failure while parsing PerformApiRequest URI", new Object[0]);
            int i2 = ae2.a;
            return p44.b;
        }
        ae2 ae2VarD = this.a.e.t(new n92(kw0Var)).g(1L).D(new wt2(kw0Var, uri.getPathSegments().get(1), wb0Var, uri.getPathSegments().get(2), this.a));
        final wd3 wd3Var = this.a;
        return ae2VarD.y(new mx3() { // from class: com.snap.camerakit.internal.u33
            @Override // com.snap.camerakit.internal.mx3
            public final void b(pi0 pi0Var) {
                v33.b(wd3Var, wb0Var, pi0Var);
            }
        });
    }
}
