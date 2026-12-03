package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AbstractC0810g f8669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0817n f8670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile P f8671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile AbstractC0810g f8672d;

    protected void a(P p5) {
        if (this.f8671c != null) {
            return;
        }
        synchronized (this) {
            if (this.f8671c != null) {
                return;
            }
            try {
                if (this.f8669a != null) {
                    this.f8671c = p5.getParserForType().a(this.f8669a, this.f8670b);
                    this.f8672d = this.f8669a;
                } else {
                    this.f8671c = p5;
                    this.f8672d = AbstractC0810g.f8758b;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f8671c = p5;
                this.f8672d = AbstractC0810g.f8758b;
            }
        }
    }

    public int b() {
        if (this.f8672d != null) {
            return this.f8672d.size();
        }
        AbstractC0810g abstractC0810g = this.f8669a;
        if (abstractC0810g != null) {
            return abstractC0810g.size();
        }
        if (this.f8671c != null) {
            return this.f8671c.getSerializedSize();
        }
        return 0;
    }

    public P c(P p5) {
        a(p5);
        return this.f8671c;
    }

    public P d(P p5) {
        P p6 = this.f8671c;
        this.f8669a = null;
        this.f8672d = null;
        this.f8671c = p5;
        return p6;
    }

    public AbstractC0810g e() {
        if (this.f8672d != null) {
            return this.f8672d;
        }
        AbstractC0810g abstractC0810g = this.f8669a;
        if (abstractC0810g != null) {
            return abstractC0810g;
        }
        synchronized (this) {
            try {
                if (this.f8672d != null) {
                    return this.f8672d;
                }
                if (this.f8671c == null) {
                    this.f8672d = AbstractC0810g.f8758b;
                } else {
                    this.f8672d = this.f8671c.b();
                }
                return this.f8672d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b5 = (B) obj;
        P p5 = this.f8671c;
        P p6 = b5.f8671c;
        if (p5 == null && p6 == null) {
            return e().equals(b5.e());
        }
        if (p5 == null || p6 == null) {
            return p5 != null ? p5.equals(b5.c(p5.getDefaultInstanceForType())) : c(p6.getDefaultInstanceForType()).equals(p6);
        }
        return p5.equals(p6);
    }

    public int hashCode() {
        return 1;
    }
}
