package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class se5 {
    public static final yn3 d;
    public static final yn3 e;
    public static final yn3 f;
    public static final yn3 g;
    public static final yn3 h;
    public final yn3 a;
    public final yn3 b;
    public final int c;

    static {
        yn3 yn3Var = new yn3(by0.b(":status"));
        yn3Var.c = ":status";
        d = yn3Var;
        yn3 yn3Var2 = new yn3(by0.b(":method"));
        yn3Var2.c = ":method";
        e = yn3Var2;
        yn3 yn3Var3 = new yn3(by0.b(":path"));
        yn3Var3.c = ":path";
        f = yn3Var3;
        yn3 yn3Var4 = new yn3(by0.b(":scheme"));
        yn3Var4.c = ":scheme";
        g = yn3Var4;
        yn3 yn3Var5 = new yn3(by0.b(":authority"));
        yn3Var5.c = ":authority";
        h = yn3Var5;
        new yn3(by0.b(":host")).c = ":host";
        new yn3(by0.b(":version")).c = ":version";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public se5(yn3 yn3Var, String str) {
        this(yn3Var, si2.c(str));
        yn3 yn3Var2 = yn3.d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof se5) {
            se5 se5Var = (se5) obj;
            if (this.a.equals(se5Var.a) && this.b.equals(se5Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31);
    }

    public final String toString() {
        return this.a.o() + ": " + this.b.o();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public se5(String str, String str2) {
        this(si2.c(str), si2.c(str2));
        yn3 yn3Var = yn3.d;
    }

    public se5(yn3 yn3Var, yn3 yn3Var2) {
        this.a = yn3Var;
        this.b = yn3Var2;
        this.c = yn3Var2.h() + yn3Var.h() + 32;
    }
}
