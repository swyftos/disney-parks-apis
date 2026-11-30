package com.snap.camerakit.internal;

import android.net.Uri;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cu4 implements ew0 {
    public final il3 b;
    public final hs2 c;
    public final wm3 d;
    public final oa e;
    public final int f;

    public cu4(il3 il3Var, final x xVar) {
        hs2 hs2Var = new hs2() { // from class: com.snap.camerakit.internal.bu4
            @Override // com.snap.camerakit.internal.hs2
            public final ve a() {
                return cu4.a(xVar);
            }
        };
        this.b = il3Var;
        this.c = hs2Var;
        this.d = new wm3();
        this.e = new oa();
        this.f = 1048576;
    }

    public static /* synthetic */ ve a(x xVar) {
        return new ve(xVar);
    }

    public final c45 b(Uri uri) {
        dz1 dz1Var = new dz1();
        new ot2();
        List list = Collections.EMPTY_LIST;
        if5 if5Var = if5.e;
        md3 md3Var = new md3();
        jv4 jv4Var = new jv4(Utils.Str.EMPTY_STRING, new dj2(dz1Var), uri != null ? new py3(uri, null, list, if5Var) : null, new ko3(md3Var.a, md3Var.b, md3Var.c, md3Var.d, md3Var.e), kq.F);
        jv4Var.b.getClass();
        jv4Var.b.getClass();
        il3 il3Var = this.b;
        hs2 hs2Var = this.c;
        this.d.getClass();
        jv4Var.b.getClass();
        jv4Var.b.getClass();
        return new c45(jv4Var, il3Var, hs2Var, ya6.a, this.e, this.f);
    }
}
