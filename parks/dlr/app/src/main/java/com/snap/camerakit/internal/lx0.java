package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lx0 {
    public final String a;
    public final en0 b;
    public en0 c;
    public boolean d;

    public lx0(String str) {
        en0 en0Var = new en0();
        this.b = en0Var;
        this.c = en0Var;
        this.d = false;
        this.a = str;
    }

    public final lx0 a(Object obj, String str) {
        en0 en0Var = new en0();
        this.c.c = en0Var;
        this.c = en0Var;
        en0Var.b = obj;
        en0Var.a = str;
        return this;
    }

    public final String toString() {
        boolean z = this.d;
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.a);
        sb.append('{');
        String str = Utils.Str.EMPTY_STRING;
        for (en0 en0Var = this.b.c; en0Var != null; en0Var = en0Var.c) {
            Object obj = en0Var.b;
            if (!z || obj != null) {
                sb.append(str);
                String str2 = en0Var.a;
                if (str2 != null) {
                    sb.append(str2);
                    sb.append('=');
                }
                if (obj == null || !obj.getClass().isArray()) {
                    sb.append(obj);
                } else {
                    String strDeepToString = Arrays.deepToString(new Object[]{obj});
                    sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                }
                str = ", ";
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
