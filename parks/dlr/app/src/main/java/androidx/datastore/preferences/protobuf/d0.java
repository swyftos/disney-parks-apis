package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f7617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f7618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile r0 f7619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile g f7620d;

    protected void a(r0 r0Var) {
        if (this.f7619c != null) {
            return;
        }
        synchronized (this) {
            if (this.f7619c != null) {
                return;
            }
            try {
                if (this.f7617a != null) {
                    this.f7619c = r0Var.getParserForType().b(this.f7617a, this.f7618b);
                    this.f7620d = this.f7617a;
                } else {
                    this.f7619c = r0Var;
                    this.f7620d = g.f7628b;
                }
            } catch (a0 unused) {
                this.f7619c = r0Var;
                this.f7620d = g.f7628b;
            }
        }
    }

    public int b() {
        if (this.f7620d != null) {
            return this.f7620d.size();
        }
        g gVar = this.f7617a;
        if (gVar != null) {
            return gVar.size();
        }
        if (this.f7619c != null) {
            return this.f7619c.getSerializedSize();
        }
        return 0;
    }

    public r0 c(r0 r0Var) {
        a(r0Var);
        return this.f7619c;
    }

    public r0 d(r0 r0Var) {
        r0 r0Var2 = this.f7619c;
        this.f7617a = null;
        this.f7620d = null;
        this.f7619c = r0Var;
        return r0Var2;
    }

    public g e() {
        if (this.f7620d != null) {
            return this.f7620d;
        }
        g gVar = this.f7617a;
        if (gVar != null) {
            return gVar;
        }
        synchronized (this) {
            try {
                if (this.f7620d != null) {
                    return this.f7620d;
                }
                if (this.f7619c == null) {
                    this.f7620d = g.f7628b;
                } else {
                    this.f7620d = this.f7619c.toByteString();
                }
                return this.f7620d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
