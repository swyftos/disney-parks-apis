package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class e0 {
    private h a;
    private p b;
    protected volatile s0 c;
    private volatile h d;

    protected void a(s0 s0Var) {
        if (this.c != null) {
            return;
        }
        synchronized (this) {
            if (this.c != null) {
                return;
            }
            try {
                if (this.a != null) {
                    this.c = s0Var.getParserForType().a(this.a, this.b);
                    this.d = this.a;
                } else {
                    this.c = s0Var;
                    this.d = h.b;
                }
            } catch (b0 unused) {
                this.c = s0Var;
                this.d = h.b;
            }
        }
    }

    public int b() {
        if (this.d != null) {
            return this.d.size();
        }
        h hVar = this.a;
        if (hVar != null) {
            return hVar.size();
        }
        if (this.c != null) {
            return this.c.getSerializedSize();
        }
        return 0;
    }

    public s0 c(s0 s0Var) {
        a(s0Var);
        return this.c;
    }

    public s0 d(s0 s0Var) {
        s0 s0Var2 = this.c;
        this.a = null;
        this.d = null;
        this.c = s0Var;
        return s0Var2;
    }

    public h e() {
        if (this.d != null) {
            return this.d;
        }
        h hVar = this.a;
        if (hVar != null) {
            return hVar;
        }
        synchronized (this) {
            try {
                if (this.d != null) {
                    return this.d;
                }
                if (this.c == null) {
                    this.d = h.b;
                } else {
                    this.d = this.c.toByteString();
                }
                return this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
