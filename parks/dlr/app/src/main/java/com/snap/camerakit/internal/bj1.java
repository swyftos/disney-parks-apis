package com.snap.camerakit.internal;

import android.content.ContentResolver;
import android.net.Uri;
import java.net.URI;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bj1 implements z04 {
    public final ContentResolver a;
    public final URI b;
    public final hx c;

    public bj1(ContentResolver contentResolver, URI uri) {
        w81 w81Var = w81.b;
        this.a = contentResolver;
        this.b = uri;
        this.c = w81Var;
    }

    public static final hr5 d(bj1 bj1Var, gr grVar, fl2 fl2Var) {
        vc0.j(bj1Var, "this$0");
        vc0.j(grVar, "$uri");
        vc0.j(fl2Var, "$request");
        l01 l01Var = new l01(bj1Var.a, (Uri) bj1Var.c.a(((bq5) grVar).a()));
        xm0 xm0Var = fl2Var.a;
        vc0.j(xm0Var, "payload");
        return new jh5(l01Var, grVar, xm0Var, k75.b);
    }

    @Override // com.snap.camerakit.internal.z04
    public final bd4 a(xm0 xm0Var) {
        vc0.j(xm0Var, "payload");
        return b(xm0Var) instanceof bq5 ? bd4.j0(t7.a) : lt5.a;
    }

    @Override // com.snap.camerakit.internal.z04
    public final gr b(xm0 xm0Var) {
        vc0.j(xm0Var, "payload");
        if (!(xm0Var instanceof cx4)) {
            return ea4.a;
        }
        cx4 cx4Var = (cx4) xm0Var;
        String str = cx4Var.a.a;
        String authority = this.b.getAuthority();
        vc0.i(authority, "internalBaseContentUri.authority");
        return rn.n(str, authority) ? ea4.a : cx4Var.a;
    }

    @Override // com.snap.camerakit.internal.z04
    public final wj0 c(final fl2 fl2Var) {
        vc0.j(fl2Var, "request");
        final gr grVarB = b(fl2Var.a);
        return grVarB instanceof bq5 ? rp.a(new Callable() { // from class: com.snap.camerakit.internal.aj1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return bj1.d(this.a, grVarB, fl2Var);
            }
        }) : q23.a;
    }
}
