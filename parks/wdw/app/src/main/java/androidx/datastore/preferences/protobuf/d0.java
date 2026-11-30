package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f7434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f7435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile r0 f7436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile g f7437d;

    protected void a(r0 r0Var) {
        if (this.f7436c != null) {
            return;
        }
        synchronized (this) {
            if (this.f7436c != null) {
                return;
            }
            try {
                if (this.f7434a != null) {
                    this.f7436c = r0Var.getParserForType().b(this.f7434a, this.f7435b);
                    this.f7437d = this.f7434a;
                } else {
                    this.f7436c = r0Var;
                    this.f7437d = g.f7445b;
                }
            } catch (a0 unused) {
                this.f7436c = r0Var;
                this.f7437d = g.f7445b;
            }
        }
    }

    public int b() {
        if (this.f7437d != null) {
            return this.f7437d.size();
        }
        g gVar = this.f7434a;
        if (gVar != null) {
            return gVar.size();
        }
        if (this.f7436c != null) {
            return this.f7436c.getSerializedSize();
        }
        return 0;
    }

    public r0 c(r0 r0Var) {
        a(r0Var);
        return this.f7436c;
    }

    public r0 d(r0 r0Var) {
        r0 r0Var2 = this.f7436c;
        this.f7434a = null;
        this.f7437d = null;
        this.f7436c = r0Var;
        return r0Var2;
    }

    public g e() {
        if (this.f7437d != null) {
            return this.f7437d;
        }
        g gVar = this.f7434a;
        if (gVar != null) {
            return gVar;
        }
        synchronized (this) {
            try {
                if (this.f7437d != null) {
                    return this.f7437d;
                }
                if (this.f7436c == null) {
                    this.f7437d = g.f7445b;
                } else {
                    this.f7437d = this.f7436c.toByteString();
                }
                return this.f7437d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
