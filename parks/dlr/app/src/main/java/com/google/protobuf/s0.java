package com.google.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class s0 {
    private static final z e = z.b();
    private j a;
    private z b;
    protected volatile k1 c;
    private volatile j d;

    public s0(z zVar, j jVar) {
        a(zVar, jVar);
        this.b = zVar;
        this.a = jVar;
    }

    private static void a(z zVar, j jVar) {
        if (zVar == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if (jVar == null) {
            throw new NullPointerException("found null ByteString");
        }
    }

    protected void b(k1 k1Var) {
        if (this.c != null) {
            return;
        }
        synchronized (this) {
            if (this.c != null) {
                return;
            }
            try {
                if (this.a != null) {
                    this.c = k1Var.getParserForType().b(this.a, this.b);
                    this.d = this.a;
                } else {
                    this.c = k1Var;
                    this.d = j.b;
                }
            } catch (n0 unused) {
                this.c = k1Var;
                this.d = j.b;
            }
        }
    }

    public int c() {
        if (this.d != null) {
            return this.d.size();
        }
        j jVar = this.a;
        if (jVar != null) {
            return jVar.size();
        }
        if (this.c != null) {
            return this.c.getSerializedSize();
        }
        return 0;
    }

    public k1 d(k1 k1Var) {
        b(k1Var);
        return this.c;
    }

    public k1 e(k1 k1Var) {
        k1 k1Var2 = this.c;
        this.a = null;
        this.d = null;
        this.c = k1Var;
        return k1Var2;
    }

    public j f() {
        if (this.d != null) {
            return this.d;
        }
        j jVar = this.a;
        if (jVar != null) {
            return jVar;
        }
        synchronized (this) {
            try {
                if (this.d != null) {
                    return this.d;
                }
                if (this.c == null) {
                    this.d = j.b;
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
