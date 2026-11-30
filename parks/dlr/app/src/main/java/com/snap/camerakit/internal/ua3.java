package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ua3 {
    public final qj0 a;
    public final int b;
    public final String c;

    public ua3(qj0 qj0Var, int i, String str) {
        vc0.j(qj0Var, "protocol");
        this.a = qj0Var;
        this.b = i;
        this.c = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.a == qj0.HTTP_1_0) {
            sb.append("HTTP/1.0");
        } else {
            sb.append("HTTP/1.1");
        }
        sb.append(' ');
        sb.append(this.b);
        sb.append(' ');
        sb.append(this.c);
        String string = sb.toString();
        vc0.i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
