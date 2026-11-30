package com.snap.camerakit.internal;

import android.net.Uri;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fp1 {
    public String a;
    public Uri b;
    public final dz1 c = new dz1();
    public final ot2 d = new ot2();
    public final List e = Collections.EMPTY_LIST;
    public final if5 f = if5.e;
    public final md3 g = new md3();

    public final jv4 a() {
        this.d.getClass();
        Uri uri = this.b;
        py3 py3Var = uri != null ? new py3(uri, null, this.e, this.f) : null;
        String str = this.a;
        if (str == null) {
            str = Utils.Str.EMPTY_STRING;
        }
        String str2 = str;
        dj2 dj2Var = new dj2(this.c);
        md3 md3Var = this.g;
        md3Var.getClass();
        return new jv4(str2, dj2Var, py3Var, new ko3(md3Var.a, md3Var.b, md3Var.c, md3Var.d, md3Var.e), kq.F);
    }
}
