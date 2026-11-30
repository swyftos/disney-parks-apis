package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w43 {
    public final g43 a;
    public final String b;
    public final ff c;
    public final sp3 d;
    public final Map e;
    public we5 f;

    public w43(g43 g43Var, String str, ff ffVar, sp3 sp3Var, Map map) {
        vc0.j(g43Var, "url");
        vc0.j(str, "method");
        this.a = g43Var;
        this.b = str;
        this.c = ffVar;
        this.d = sp3Var;
        this.e = map;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.a);
        if (this.c.a.length / 2 != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (Object obj : this.c) {
                int i2 = i + 1;
                if (i < 0) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                y56 y56Var = (y56) obj;
                String str = (String) y56Var.a;
                String str2 = (String) y56Var.b;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i = i2;
            }
            sb.append(']');
        }
        if (!this.e.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.e);
        }
        sb.append('}');
        String string = sb.toString();
        vc0.i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
