package com.snap.camerakit.internal;

import android.os.Build;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a7 {
    public final sl3 a;
    public final i42 b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;

    public a7(sl3 sl3Var, i42 i42Var) {
        String str = Build.MODEL;
        vc0.i(str, "MODEL");
        String str2 = Build.VERSION.RELEASE;
        vc0.i(str2, "RELEASE");
        String str3 = Build.VERSION.INCREMENTAL;
        vc0.i(str3, "INCREMENTAL");
        int i = Build.VERSION.SDK_INT;
        this.a = sl3Var;
        this.b = i42Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = i;
    }

    public final i42 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a7)) {
            return false;
        }
        a7 a7Var = (a7) obj;
        return vc0.f(this.a, a7Var.a) && vc0.f(this.b, a7Var.b) && vc0.f(this.c, a7Var.c) && vc0.f(this.d, a7Var.d) && vc0.f(this.e, a7Var.e) && this.f == a7Var.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + c21.a(this.e, c21.a(this.d, c21.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraKit/1.42.0 ");
        this.a.getClass();
        sb.append(this.b.e ? "DEBUG " : Utils.Str.EMPTY_STRING);
        sb.append('(');
        sb.append(this.c);
        sb.append("; Android ");
        sb.append(this.d);
        sb.append('#');
        String str = this.e;
        qy3 qy3Var = zg.a;
        qy3Var.getClass();
        vc0.j(str, "input");
        String strReplaceAll = qy3Var.a.matcher(str).replaceAll("_");
        vc0.i(strReplaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        sb.append(strReplaceAll);
        sb.append('#');
        sb.append(this.f);
        sb.append(") Core/321 Variant/Partner AppId/");
        this.a.getClass();
        sb.append(this.b.b);
        return sb.toString();
    }
}
