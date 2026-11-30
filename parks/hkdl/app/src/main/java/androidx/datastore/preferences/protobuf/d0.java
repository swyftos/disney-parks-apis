package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f7699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f7700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile r0 f7701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile g f7702d;

    protected void a(r0 r0Var) {
        if (this.f7701c != null) {
            return;
        }
        synchronized (this) {
            if (this.f7701c != null) {
                return;
            }
            try {
                if (this.f7699a != null) {
                    this.f7701c = r0Var.getParserForType().b(this.f7699a, this.f7700b);
                    this.f7702d = this.f7699a;
                } else {
                    this.f7701c = r0Var;
                    this.f7702d = g.f7710b;
                }
            } catch (a0 unused) {
                this.f7701c = r0Var;
                this.f7702d = g.f7710b;
            }
        }
    }

    public int b() {
        if (this.f7702d != null) {
            return this.f7702d.size();
        }
        g gVar = this.f7699a;
        if (gVar != null) {
            return gVar.size();
        }
        if (this.f7701c != null) {
            return this.f7701c.getSerializedSize();
        }
        return 0;
    }

    public r0 c(r0 r0Var) {
        a(r0Var);
        return this.f7701c;
    }

    public r0 d(r0 r0Var) {
        r0 r0Var2 = this.f7701c;
        this.f7699a = null;
        this.f7702d = null;
        this.f7701c = r0Var;
        return r0Var2;
    }

    public g e() {
        if (this.f7702d != null) {
            return this.f7702d;
        }
        g gVar = this.f7699a;
        if (gVar != null) {
            return gVar;
        }
        synchronized (this) {
            try {
                if (this.f7702d != null) {
                    return this.f7702d;
                }
                if (this.f7701c == null) {
                    this.f7702d = g.f7710b;
                } else {
                    this.f7702d = this.f7701c.toByteString();
                }
                return this.f7702d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
