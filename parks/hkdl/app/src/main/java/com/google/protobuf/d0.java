package com.google.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class d0 {
    private static final p e = p.b();
    private h a;
    private p b;
    protected volatile q0 c;
    private volatile h d;

    protected void a(q0 q0Var) {
        if (this.c != null) {
            return;
        }
        synchronized (this) {
            if (this.c != null) {
                return;
            }
            try {
                if (this.a != null) {
                    this.c = q0Var.getParserForType().a(this.a, this.b);
                    this.d = this.a;
                } else {
                    this.c = q0Var;
                    this.d = h.b;
                }
            } catch (a0 unused) {
                this.c = q0Var;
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

    public q0 c(q0 q0Var) {
        a(q0Var);
        return this.c;
    }

    public q0 d(q0 q0Var) {
        q0 q0Var2 = this.c;
        this.a = null;
        this.d = null;
        this.c = q0Var;
        return q0Var2;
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
