package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v45 {
    public static final yn3 d;
    public static final yn3 e;
    public static final yn3 f;
    public static final yn3 g;
    public static final yn3 h;
    public static final yn3 i;
    public final yn3 a;
    public final yn3 b;
    public final int c;

    static {
        yn3 yn3Var = new yn3(by0.b(":"));
        yn3Var.c = ":";
        d = yn3Var;
        yn3 yn3Var2 = new yn3(by0.b(":status"));
        yn3Var2.c = ":status";
        e = yn3Var2;
        yn3 yn3Var3 = new yn3(by0.b(":method"));
        yn3Var3.c = ":method";
        f = yn3Var3;
        yn3 yn3Var4 = new yn3(by0.b(":path"));
        yn3Var4.c = ":path";
        g = yn3Var4;
        yn3 yn3Var5 = new yn3(by0.b(":scheme"));
        yn3Var5.c = ":scheme";
        h = yn3Var5;
        yn3 yn3Var6 = new yn3(by0.b(":authority"));
        yn3Var6.c = ":authority";
        i = yn3Var6;
    }

    public v45(yn3 yn3Var, yn3 yn3Var2) {
        vc0.j(yn3Var, "name");
        vc0.j(yn3Var2, "value");
        this.a = yn3Var;
        this.b = yn3Var2;
        this.c = yn3Var2.h() + yn3Var.h() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v45)) {
            return false;
        }
        v45 v45Var = (v45) obj;
        return vc0.f(this.a, v45Var.a) && vc0.f(this.b, v45Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.o() + ": " + this.b.o();
    }

    public v45(String str, String str2) {
        vc0.j(str, "name");
        vc0.j(str2, "value");
        yn3 yn3Var = new yn3(by0.b(str));
        yn3Var.c = str;
        yn3 yn3Var2 = new yn3(by0.b(str2));
        yn3Var2.c = str2;
        this(yn3Var, yn3Var2);
    }

    public v45(yn3 yn3Var, String str) {
        vc0.j(yn3Var, "name");
        vc0.j(str, "value");
        yn3 yn3Var2 = new yn3(by0.b(str));
        yn3Var2.c = str;
        this(yn3Var, yn3Var2);
    }
}
